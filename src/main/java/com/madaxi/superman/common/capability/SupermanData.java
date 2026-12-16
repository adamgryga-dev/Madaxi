package com.madaxi.superman.common.capability;

import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.util.INBTSerializable;

public class SupermanData implements INBTSerializable<CompoundTag> {
    // Origin Story Progression
    public enum OriginStage {
        KRYPTON_START,
        KRYPTON_DESTRUCTION,
        SPACECRAFT_TRAVEL,
        KENT_FARM_ARRIVAL,
        CHILDHOOD_POWERS,
        NIGHT_LEVITATION,
        FIRST_FLIGHT_RAVINE,
        FORTRESS_DISCOVERY,
        METROPOLIS_ARRIVAL,
        COMPLETE
    }

    // Power System
    public enum PowerType {
        FLIGHT,
        SUPER_STRENGTH,
        HEAT_VISION,
        X_RAY_VISION,
        SUPER_HEARING,
        FROST_BREATH,
        SUPER_SPEED,
        DURABILITY,
        SOLAR_ABSORPTION
    }

    // Flight State
    public enum FlightState {
        GROUNDED,
        HOVERING,
        FLYING,
        SUPER_BOOST,
        CHARGING_BOOST,
        SOLAR_CHARGING,
        CLOUD_SITTING
    }

    // Origin Story
    private OriginStage currentStage = OriginStage.KRYPTON_START;
    private int originProgress = 0;
    private boolean originComplete = false;
    private boolean hasSeenKryptonDestruction = false;
    private boolean hasExperiencedLevitation = false;
    private boolean hasCompletedFirstFlight = false;
    private boolean hasFoundFortress = false;
    private boolean hasMetJorEl = false;

    // Powers
    private boolean[] unlockedPowers = new boolean[PowerType.values().length];
    private int[] powerLevels = new int[PowerType.values().length];
    private int[] powerExperience = new int[PowerType.values().length];
    private int maxPowerLevel = 10;

    // Flight
    private FlightState flightState = FlightState.GROUNDED;
    private float flightSpeed = 0.0f;
    private float maxFlightSpeed = 10.0f;
    private float superBoostSpeed = 50.0f;
    private float flightAcceleration = 0.5f;
    private float flightYaw = 0.0f;
    private float flightPitch = 0.0f;
    private boolean canFly = false;
    private boolean isChargingBoost = false;
    private int boostChargeTime = 0;
    private int maxBoostChargeTime = 60; // 3 seconds at 20 ticks
    private boolean superBoostActive = false;
    private int superBoostDuration = 0;
    private int maxSuperBoostDuration = 200; // 10 seconds
    private float superBoostCooldown = 0.0f;
    private float maxSuperBoostCooldown = 30.0f; // 30 seconds
    // Super Boost phases
    private int superBoostPhase = 0;
    private float superBoostPhaseProgress = 0.0f;
    private boolean superBoostCinematic = false;
    private int superBoostCinematicTimer = 0;
    private boolean superBoostCharging = false;
    private long superBoostChargeStart = 0;

    // Solar Charging
    private boolean isSolarCharging = false;
    private float solarCharge = 0.0f;
    private float maxSolarCharge = 1000.0f;
    private float solarChargeRate = 1.0f;
    private boolean solarChargeMaxReached = false;

    // Super Strength
    private float strengthLevel = 1.0f;
    private float maxStrengthLevel = 100.0f;
    private boolean strengthRestraint = true; // Default to holding back

    // Heat Vision
    private boolean heatVisionActive = false;
    private int heatVisionDuration = 0;
    private float heatVisionCooldown = 0.0f;

    // X-Ray Vision
    private boolean xRayVisionActive = false;
    private int xRayVisionDuration = 0;
    private float xRayVisionCooldown = 0.0f;

    // Super Hearing
    private boolean superHearingActive = false;
    private int hearingRange = 96; // blocks
    private float hearingCooldown = 0.0f;

    // Frost Breath
    private boolean frostBreathActive = false;
    private int frostBreathDuration = 0;
    private float frostBreathCooldown = 0.0f;

    // Transformation
    private boolean isTransformed = false;
    private boolean isTransforming = false;
    private int transformationProgress = 0;
    private int transformationDuration = 100; // 5 seconds

    // Cloud Sitting
    private boolean isCloudSitting = false;
    private net.minecraft.core.BlockPos cloudSitPos = null;

    // Levitation
    private boolean isLevitating = false;
    private int levitationTimer = 0;
    private float levitationHeight = 0.0f;

    // Cinematic
    private boolean inCinematic = false;
    private int cinematicTimer = 0;
    private String currentCinematic = "";

    // Kryptonite
    private float kryptoniteExposure = 0.0f;
    private boolean kryptoniteWeakened = false;

    // Space
    private boolean inSpace = false;
    private boolean inSun = false;
    private boolean onKrypton = false;

    // NPC Interaction
    private String lastInteractedNPC = "";
    private int npcRelationshipLevel = 0;

    // Rescue Missions
    private int completedRescues = 0;
    private int activeRescueId = -1;

    // Flight Animations
    private String currentFlightAnimation = "idle";
    private int flightAnimationTimer = 0;
    private boolean isPerformingAcrobatic = false;
    private String acrobaticType = "";

    // Flight Input (client-side sync)
    private boolean flightInputForward = false;
    private boolean flightInputBackward = false;
    private boolean flightInputLeft = false;
    private boolean flightInputRight = false;
    private boolean flightInputUp = false;
    private boolean flightInputDown = false;
    private boolean flightInputBoost = false;
    private Vec3 flightVelocity = Vec3.ZERO;
    private int flightMode = 0; // 0=grounded, 1=flying, 2=hovering, 3=super_boost

    public SupermanData() {
        // Initialize arrays
        for (int i = 0; i < PowerType.values().length; i++) {
            unlockedPowers[i] = false;
            powerLevels[i] = 0;
            powerExperience[i] = 0;
        }
        // Flight is unlocked by default at level 1
        unlockedPowers[PowerType.FLIGHT.ordinal()] = true;
        powerLevels[PowerType.FLIGHT.ordinal()] = 1;
    }

    // Origin Story Getters/Setters
    public OriginStage getCurrentStage() { return currentStage; }
    public void setCurrentStage(OriginStage stage) { this.currentStage = stage; }
    public int getOriginProgress() { return originProgress; }
    public void setOriginProgress(int progress) { this.originProgress = progress; }
    public boolean isOriginComplete() { return originComplete; }
    public void setOriginComplete(boolean complete) { this.originComplete = complete; }
    public boolean hasSeenKryptonDestruction() { return hasSeenKryptonDestruction; }
    public void setSeenKryptonDestruction(boolean seen) { this.hasSeenKryptonDestruction = seen; }
    public boolean hasExperiencedLevitation() { return hasExperiencedLevitation; }
    public void setExperiencedLevitation(boolean experienced) { this.hasExperiencedLevitation = experienced; }
    public boolean hasCompletedFirstFlight() { return hasCompletedFirstFlight; }
    public void setCompletedFirstFlight(boolean completed) { this.hasCompletedFirstFlight = completed; }
    public boolean hasFoundFortress() { return hasFoundFortress; }
    public void setFoundFortress(boolean found) { this.hasFoundFortress = found; }
    public boolean hasMetJorEl() { return hasMetJorEl; }
    public void setMetJorEl(boolean met) { this.hasMetJorEl = met; }

    // Power Getters/Setters
    public boolean isPowerUnlocked(PowerType type) { return unlockedPowers[type.ordinal()]; }
    public void unlockPower(PowerType type) { unlockedPowers[type.ordinal()] = true; }
    public int getPowerLevel(PowerType type) { return powerLevels[type.ordinal()]; }
    public void setPowerLevel(PowerType type, int level) { powerLevels[type.ordinal()] = Math.min(level, maxPowerLevel); }
    public void addPowerExperience(PowerType type, int exp) {
        powerExperience[type.ordinal()] += exp;
        checkLevelUp(type);
    }
    public int getPowerExperience(PowerType type) { return powerExperience[type.ordinal()]; }
    public int getMaxPowerLevel() { return maxPowerLevel; }
    private void checkLevelUp(PowerType type) {
        int exp = powerExperience[type.ordinal()];
        int level = powerLevels[type.ordinal()];
        int requiredExp = level * 100;
        if (exp >= requiredExp && level < maxPowerLevel) {
            powerLevels[type.ordinal()]++;
            powerExperience[type.ordinal()] -= requiredExp;
        }
    }

    // Flight Getters/Setters
    public FlightState getFlightState() { return flightState; }
    public void setFlightState(FlightState state) { this.flightState = state; }
    public float getFlightSpeed() { return flightSpeed; }
    public void setFlightSpeed(float speed) { this.flightSpeed = Math.min(speed, maxFlightSpeed); }
    public float getMaxFlightSpeed() { return maxFlightSpeed; }
    public void setMaxFlightSpeed(float speed) { this.maxFlightSpeed = speed; }
    public float getSuperBoostSpeed() { return superBoostSpeed; }
    public float getFlightAcceleration() { return flightAcceleration; }
    public float getFlightYaw() { return flightYaw; }
    public void setFlightYaw(float yaw) { this.flightYaw = yaw; }
    public float getFlightPitch() { return flightPitch; }
    public void setFlightPitch(float pitch) { this.flightPitch = pitch; }
    public boolean isChargingBoost() { return isChargingBoost; }
    public void setChargingBoost(boolean charging) { this.isChargingBoost = charging; }
    public int getBoostChargeTime() { return boostChargeTime; }
    public void setBoostChargeTime(int time) { this.boostChargeTime = time; }
    public int getMaxBoostChargeTime() { return maxBoostChargeTime; }
    public boolean isSuperBoostActive() { return superBoostActive; }
    public void setSuperBoostActive(boolean active) { this.superBoostActive = active; }
    public int getSuperBoostDuration() { return superBoostDuration; }
    public void setSuperBoostDuration(int duration) { this.superBoostDuration = duration; }
    public int getMaxSuperBoostDuration() { return maxSuperBoostDuration; }
    public float getSuperBoostCooldown() { return superBoostCooldown; }
    public void setSuperBoostCooldown(float cooldown) { this.superBoostCooldown = cooldown; }
    public float getMaxSuperBoostCooldown() { return maxSuperBoostCooldown; }
    public boolean canFly() { return canFly; }
    public void setCanFly(boolean canFly) { this.canFly = canFly; }
    public int getSuperBoostPhase() { return superBoostPhase; }
    public void setSuperBoostPhase(int phase) { this.superBoostPhase = phase; }
    public float getSuperBoostPhaseProgress() { return superBoostPhaseProgress; }
    public void setSuperBoostPhaseProgress(float progress) { this.superBoostPhaseProgress = progress; }
    public boolean isSuperBoostCinematic() { return superBoostCinematic; }
    public void setSuperBoostCinematic(boolean cinematic) { this.superBoostCinematic = cinematic; }
    public int getSuperBoostCinematicTimer() { return superBoostCinematicTimer; }
    public void setSuperBoostCinematicTimer(int timer) { this.superBoostCinematicTimer = timer; }
    public boolean isSuperBoostCharging() { return superBoostCharging; }
    public void setSuperBoostCharging(boolean charging) { this.superBoostCharging = charging; }
    public long getSuperBoostChargeStart() { return superBoostChargeStart; }
    public void setSuperBoostChargeStart(long time) { this.superBoostChargeStart = time; }

    // Solar Charging
    public boolean isSolarCharging() { return isSolarCharging; }
    public void setSolarCharging(boolean charging) { this.isSolarCharging = charging; }
    public float getSolarCharge() { return solarCharge; }
    public void setSolarCharge(float charge) { this.solarCharge = Math.min(charge, maxSolarCharge); }
    public float getMaxSolarCharge() { return maxSolarCharge; }
    public float getSolarChargeRate() { return solarChargeRate; }
    public void setSolarChargeRate(float rate) { this.solarChargeRate = rate; }
    public boolean isSolarChargeMaxReached() { return solarChargeMaxReached; }
    public void setSolarChargeMaxReached(boolean reached) { this.solarChargeMaxReached = reached; }

    // Super Strength
    public float getStrengthLevel() { return strengthLevel; }
    public void setStrengthLevel(float level) { this.strengthLevel = Math.min(level, maxStrengthLevel); }
    public float getMaxStrengthLevel() { return maxStrengthLevel; }
    public boolean isStrengthRestraint() { return strengthRestraint; }
    public void setStrengthRestraint(boolean restraint) { this.strengthRestraint = restraint; }

    // Heat Vision
    public boolean isHeatVisionActive() { return heatVisionActive; }
    public void setHeatVisionActive(boolean active) { this.heatVisionActive = active; }
    public int getHeatVisionDuration() { return heatVisionDuration; }
    public void setHeatVisionDuration(int duration) { this.heatVisionDuration = duration; }
    public float getHeatVisionCooldown() { return heatVisionCooldown; }
    public void setHeatVisionCooldown(float cooldown) { this.heatVisionCooldown = cooldown; }

    // X-Ray Vision
    public boolean isXRayVisionActive() { return xRayVisionActive; }
    public void setXRayVisionActive(boolean active) { this.xRayVisionActive = active; }
    public int getXRayVisionDuration() { return xRayVisionDuration; }
    public void setXRayVisionDuration(int duration) { this.xRayVisionDuration = duration; }
    public float getXRayVisionCooldown() { return xRayVisionCooldown; }
    public void setXRayVisionCooldown(float cooldown) { this.xRayVisionCooldown = cooldown; }

    // Super Hearing
    public boolean isSuperHearingActive() { return superHearingActive; }
    public void setSuperHearingActive(boolean active) { this.superHearingActive = active; }
    public int getHearingRange() { return hearingRange; }
    public void setHearingRange(int range) { this.hearingRange = range; }
    public float getHearingCooldown() { return hearingCooldown; }
    public void setHearingCooldown(float cooldown) { this.hearingCooldown = cooldown; }

    // Frost Breath
    public boolean isFrostBreathActive() { return frostBreathActive; }
    public void setFrostBreathActive(boolean active) { this.frostBreathActive = active; }
    public int getFrostBreathDuration() { return frostBreathDuration; }
    public void setFrostBreathDuration(int duration) { this.frostBreathDuration = duration; }
    public float getFrostBreathCooldown() { return frostBreathCooldown; }
    public void setFrostBreathCooldown(float cooldown) { this.frostBreathCooldown = cooldown; }

    // Transformation
    public boolean isTransformed() { return isTransformed; }
    public void setTransformed(boolean transformed) { this.isTransformed = transformed; }
    public boolean isTransforming() { return isTransforming; }
    public void setTransforming(boolean transforming) { this.isTransforming = transforming; }
    public int getTransformationProgress() { return transformationProgress; }
    public void setTransformationProgress(int progress) { this.transformationProgress = progress; }
    public int getTransformationDuration() { return transformationDuration; }

    // Cloud Sitting
    public boolean isCloudSitting() { return isCloudSitting; }
    public void setCloudSitting(boolean sitting) { this.isCloudSitting = sitting; }
    public net.minecraft.core.BlockPos getCloudSitPos() { return cloudSitPos; }
    public void setCloudSitPos(net.minecraft.core.BlockPos pos) { this.cloudSitPos = pos; }

    // Levitation
    public boolean isLevitating() { return isLevitating; }
    public void setLevitating(boolean levitating) { this.isLevitating = levitating; }
    public int getLevitationTimer() { return levitationTimer; }
    public void setLevitationTimer(int timer) { this.levitationTimer = timer; }
    public float getLevitationHeight() { return levitationHeight; }
    public void setLevitationHeight(float height) { this.levitationHeight = height; }

    // Cinematic
    public boolean isInCinematic() { return inCinematic; }
    public void setInCinematic(boolean cinematic) { this.inCinematic = cinematic; }
    public int getCinematicTimer() { return cinematicTimer; }
    public void setCinematicTimer(int timer) { this.cinematicTimer = timer; }
    public String getCurrentCinematic() { return currentCinematic; }
    public void setCurrentCinematic(String cinematic) { this.currentCinematic = cinematic; }

    // Kryptonite
    public float getKryptoniteExposure() { return kryptoniteExposure; }
    public void setKryptoniteExposure(float exposure) { this.kryptoniteExposure = exposure; }
    public boolean isKryptoniteWeakened() { return kryptoniteWeakened; }
    public void setKryptoniteWeakened(boolean weakened) { this.kryptoniteWeakened = weakened; }

    // Space
    public boolean isInSpace() { return inSpace; }
    public void setInSpace(boolean space) { this.inSpace = space; }
    public boolean isInSun() { return inSun; }
    public void setInSun(boolean sun) { this.inSun = sun; }
    public boolean isOnKrypton() { return onKrypton; }
    public void setOnKrypton(boolean krypton) { this.onKrypton = krypton; }

    // NPC
    public String getLastInteractedNPC() { return lastInteractedNPC; }
    public void setLastInteractedNPC(String npc) { this.lastInteractedNPC = npc; }
    public int getNpcRelationshipLevel() { return npcRelationshipLevel; }
    public void setNpcRelationshipLevel(int level) { this.npcRelationshipLevel = level; }

    // Rescue
    public int getCompletedRescues() { return completedRescues; }
    public void setCompletedRescues(int rescues) { this.completedRescues = rescues; }
    public void incrementCompletedRescues() { this.completedRescues++; }
    public int getActiveRescueId() { return activeRescueId; }
    public void setActiveRescueId(int id) { this.activeRescueId = id; }

    // Flight Animations
    public String getCurrentFlightAnimation() { return currentFlightAnimation; }
    public void setCurrentFlightAnimation(String animation) { this.currentFlightAnimation = animation; }
    public int getFlightAnimationTimer() { return flightAnimationTimer; }
    public void setFlightAnimationTimer(int timer) { this.flightAnimationTimer = timer; }
    public boolean isPerformingAcrobatic() { return isPerformingAcrobatic; }
    public void setPerformingAcrobatic(boolean performing) { this.isPerformingAcrobatic = performing; }
    public String getAcrobaticType() { return acrobaticType; }
    public void setAcrobaticType(String type) { this.acrobaticType = type; }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putString("currentStage", currentStage.name());
        tag.putInt("originProgress", originProgress);
        tag.putBoolean("originComplete", originComplete);
        tag.putBoolean("seenKryptonDestruction", hasSeenKryptonDestruction);
        tag.putBoolean("experiencedLevitation", hasExperiencedLevitation);
        tag.putBoolean("completedFirstFlight", hasCompletedFirstFlight);
        tag.putBoolean("foundFortress", hasFoundFortress);
        tag.putBoolean("metJorEl", hasMetJorEl);

        tag.putBooleanArray("unlockedPowers", booleanArrayToPrimitive(unlockedPowers));
        tag.putIntArray("powerLevels", powerLevels);
        tag.putIntArray("powerExperience", powerExperience);

        tag.putString("flightState", flightState.name());
        tag.putFloat("flightSpeed", flightSpeed);
        tag.putFloat("maxFlightSpeed", maxFlightSpeed);
        tag.putFloat("superBoostSpeed", superBoostSpeed);
        tag.putFloat("flightAcceleration", flightAcceleration);
        tag.putFloat("flightYaw", flightYaw);
        tag.putFloat("flightPitch", flightPitch);
        tag.putBoolean("chargingBoost", isChargingBoost);
        tag.putInt("boostChargeTime", boostChargeTime);
        tag.putInt("maxBoostChargeTime", maxBoostChargeTime);
        tag.putBoolean("superBoostActive", superBoostActive);
        tag.putInt("superBoostDuration", superBoostDuration);
        tag.putInt("maxSuperBoostDuration", maxSuperBoostDuration);
        tag.putFloat("superBoostCooldown", superBoostCooldown);
        tag.putFloat("maxSuperBoostCooldown", maxSuperBoostCooldown);
        tag.putBoolean("canFly", canFly);
        tag.putInt("superBoostPhase", superBoostPhase);
        tag.putFloat("superBoostPhaseProgress", superBoostPhaseProgress);
        tag.putBoolean("superBoostCinematic", superBoostCinematic);
        tag.putInt("superBoostCinematicTimer", superBoostCinematicTimer);
        tag.putBoolean("superBoostCharging", superBoostCharging);
        tag.putLong("superBoostChargeStart", superBoostChargeStart);

        tag.putBoolean("solarCharging", isSolarCharging);
        tag.putFloat("solarCharge", solarCharge);
        tag.putFloat("maxSolarCharge", maxSolarCharge);
        tag.putFloat("solarChargeRate", solarChargeRate);
        tag.putBoolean("solarChargeMaxReached", solarChargeMaxReached);

        tag.putFloat("strengthLevel", strengthLevel);
        tag.putFloat("maxStrengthLevel", maxStrengthLevel);
        tag.putBoolean("strengthRestraint", strengthRestraint);

        tag.putBoolean("heatVisionActive", heatVisionActive);
        tag.putInt("heatVisionDuration", heatVisionDuration);
        tag.putFloat("heatVisionCooldown", heatVisionCooldown);

        tag.putBoolean("xRayVisionActive", xRayVisionActive);
        tag.putInt("xRayVisionDuration", xRayVisionDuration);
        tag.putFloat("xRayVisionCooldown", xRayVisionCooldown);

        tag.putBoolean("superHearingActive", superHearingActive);
        tag.putInt("hearingRange", hearingRange);
        tag.putFloat("hearingCooldown", hearingCooldown);

        tag.putBoolean("frostBreathActive", frostBreathActive);
        tag.putInt("frostBreathDuration", frostBreathDuration);
        tag.putFloat("frostBreathCooldown", frostBreathCooldown);

        tag.putBoolean("transformed", isTransformed);
        tag.putBoolean("transforming", isTransforming);
        tag.putInt("transformationProgress", transformationProgress);
        tag.putInt("transformationDuration", transformationDuration);

        tag.putBoolean("cloudSitting", isCloudSitting);
        if (cloudSitPos != null) {
            tag.putLong("cloudSitPos", cloudSitPos.asLong());
        }
        tag.putBoolean("levitating", isLevitating);
        tag.putInt("levitationTimer", levitationTimer);
        tag.putFloat("levitationHeight", levitationHeight);

        tag.putBoolean("inCinematic", inCinematic);
        tag.putInt("cinematicTimer", cinematicTimer);
        tag.putString("currentCinematic", currentCinematic);

        tag.putFloat("kryptoniteExposure", kryptoniteExposure);
        tag.putBoolean("kryptoniteWeakened", kryptoniteWeakened);

        tag.putBoolean("inSpace", inSpace);
        tag.putBoolean("inSun", inSun);
        tag.putBoolean("onKrypton", onKrypton);

        tag.putString("lastInteractedNPC", lastInteractedNPC);
        tag.putInt("npcRelationshipLevel", npcRelationshipLevel);

        tag.putInt("completedRescues", completedRescues);
        tag.putInt("activeRescueId", activeRescueId);

        tag.putString("currentFlightAnimation", currentFlightAnimation);
        tag.putInt("flightAnimationTimer", flightAnimationTimer);
        tag.putBoolean("performingAcrobatic", isPerformingAcrobatic);
        tag.putString("acrobaticType", acrobaticType);

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        currentStage = OriginStage.valueOf(tag.getString("currentStage"));
        originProgress = tag.getInt("originProgress");
        originComplete = tag.getBoolean("originComplete");
        hasSeenKryptonDestruction = tag.getBoolean("seenKryptonDestruction");
        hasExperiencedLevitation = tag.getBoolean("experiencedLevitation");
        hasCompletedFirstFlight = tag.getBoolean("completedFirstFlight");
        hasFoundFortress = tag.getBoolean("foundFortress");
        hasMetJorEl = tag.getBoolean("metJorEl");

        boolean[] powers = tag.getBooleanArray("unlockedPowers");
        for (int i = 0; i < Math.min(powers.length, unlockedPowers.length); i++) {
            unlockedPowers[i] = powers[i];
        }
        int[] levels = tag.getIntArray("powerLevels");
        for (int i = 0; i < Math.min(levels.length, powerLevels.length); i++) {
            powerLevels[i] = levels[i];
        }
        int[] exp = tag.getIntArray("powerExperience");
        for (int i = 0; i < Math.min(exp.length, powerExperience.length); i++) {
            powerExperience[i] = exp[i];
        }

        flightState = FlightState.valueOf(tag.getString("flightState"));
        flightSpeed = tag.getFloat("flightSpeed");
        maxFlightSpeed = tag.getFloat("maxFlightSpeed");
        superBoostSpeed = tag.getFloat("superBoostSpeed");
        flightAcceleration = tag.getFloat("flightAcceleration");
        flightYaw = tag.getFloat("flightYaw");
        flightPitch = tag.getFloat("flightPitch");
        isChargingBoost = tag.getBoolean("chargingBoost");
        boostChargeTime = tag.getInt("boostChargeTime");
        maxBoostChargeTime = tag.getInt("maxBoostChargeTime");
        superBoostActive = tag.getBoolean("superBoostActive");
        superBoostDuration = tag.getInt("superBoostDuration");
        maxSuperBoostDuration = tag.getInt("maxSuperBoostDuration");
        superBoostCooldown = tag.getFloat("superBoostCooldown");
        maxSuperBoostCooldown = tag.getFloat("maxSuperBoostCooldown");
        canFly = tag.getBoolean("canFly");
        superBoostPhase = tag.getInt("superBoostPhase");
        superBoostPhaseProgress = tag.getFloat("superBoostPhaseProgress");
        superBoostCinematic = tag.getBoolean("superBoostCinematic");
        superBoostCinematicTimer = tag.getInt("superBoostCinematicTimer");
        superBoostCharging = tag.getBoolean("superBoostCharging");
        superBoostChargeStart = tag.getLong("superBoostChargeStart");

        isSolarCharging = tag.getBoolean("solarCharging");
        solarCharge = tag.getFloat("solarCharge");
        maxSolarCharge = tag.getFloat("maxSolarCharge");
        solarChargeRate = tag.getFloat("solarChargeRate");
        solarChargeMaxReached = tag.getBoolean("solarChargeMaxReached");

        strengthLevel = tag.getFloat("strengthLevel");
        maxStrengthLevel = tag.getFloat("maxStrengthLevel");
        strengthRestraint = tag.getBoolean("strengthRestraint");

        heatVisionActive = tag.getBoolean("heatVisionActive");
        heatVisionDuration = tag.getInt("heatVisionDuration");
        heatVisionCooldown = tag.getFloat("heatVisionCooldown");

        xRayVisionActive = tag.getBoolean("xRayVisionActive");
        xRayVisionDuration = tag.getInt("xRayVisionDuration");
        xRayVisionCooldown = tag.getFloat("xRayVisionCooldown");

        superHearingActive = tag.getBoolean("superHearingActive");
        hearingRange = tag.getInt("hearingRange");
        hearingCooldown = tag.getFloat("hearingCooldown");

        frostBreathActive = tag.getBoolean("frostBreathActive");
        frostBreathDuration = tag.getInt("frostBreathDuration");
        frostBreathCooldown = tag.getFloat("frostBreathCooldown");

        isTransformed = tag.getBoolean("transformed");
        isTransforming = tag.getBoolean("transforming");
        transformationProgress = tag.getInt("transformationProgress");
        transformationDuration = tag.getInt("transformationDuration");

        isCloudSitting = tag.getBoolean("cloudSitting");
        if (tag.contains("cloudSitPos")) {
            cloudSitPos = net.minecraft.core.BlockPos.of(tag.getLong("cloudSitPos"));
        }
        isLevitating = tag.getBoolean("levitating");
        levitationTimer = tag.getInt("levitationTimer");
        levitationHeight = tag.getFloat("levitationHeight");

        inCinematic = tag.getBoolean("inCinematic");
        cinematicTimer = tag.getInt("cinematicTimer");
        currentCinematic = tag.getString("currentCinematic");

        kryptoniteExposure = tag.getFloat("kryptoniteExposure");
        kryptoniteWeakened = tag.getBoolean("kryptoniteWeakened");

        inSpace = tag.getBoolean("inSpace");
        inSun = tag.getBoolean("inSun");
        onKrypton = tag.getBoolean("onKrypton");

        lastInteractedNPC = tag.getString("lastInteractedNPC");
        npcRelationshipLevel = tag.getInt("npcRelationshipLevel");

        completedRescues = tag.getInt("completedRescues");
        activeRescueId = tag.getInt("activeRescueId");

        currentFlightAnimation = tag.getString("currentFlightAnimation");
        flightAnimationTimer = tag.getInt("flightAnimationTimer");
        isPerformingAcrobatic = tag.getBoolean("performingAcrobatic");
        acrobaticType = tag.getString("acrobaticType");
    }

    private boolean[] booleanArrayToPrimitive(Boolean[] array) {
        boolean[] result = new boolean[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}