package com.madaxi.superman.common.world.structure;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.init.ModBlocks;
import com.madaxi.superman.init.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.StructureFeature;
import net.minecraft.world.level.levelgen.feature.configurations.JigsawConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.StructureFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Optional;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class KentFarmStructure {
    public static final ResourceLocation KENT_FARM_LOCATION = new ResourceLocation(SupermanMod.MOD_ID, "kent_farm");
    public static final ResourceLocation SPACECRAFT_LOCATION = new ResourceLocation(SupermanMod.MOD_ID, "kryptonian_spacecraft");

    public static void generateKentFarm(Level level, BlockPos pos) {
        if (level.isClientSide()) return;

        StructureTemplateManager templateManager = level.getStructureManager();
        Optional<StructureTemplate> farmTemplate = templateManager.get(KENT_FARM_LOCATION);
        Optional<StructureTemplate> spacecraftTemplate = templateManager.get(SPACECRAFT_LOCATION);

        if (farmTemplate.isPresent()) {
            StructurePlaceSettings settings = new StructurePlaceSettings()
                    .setRotation(net.minecraft.core.Rotation.NONE)
                    .setMirror(net.minecraft.core.Mirror.NONE)
                    .setIgnoreEntities(false)
                    .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK);

            farmTemplate.get().placeInWorld(level, pos, settings, level.random, 2);
        }

        // Place spacecraft beneath the barn (offset from farm position)
        BlockPos spacecraftPos = pos.offset(-5, -12, -5);
        if (spacecraftTemplate.isPresent()) {
            StructurePlaceSettings settings = new StructurePlaceSettings()
                    .setRotation(net.minecraft.core.Rotation.NONE)
                    .setMirror(net.minecraft.core.Mirror.NONE)
                    .setIgnoreEntities(false)
                    .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK);

            spacecraftTemplate.get().placeInWorld(level, spacecraftPos, settings, level.random, 2);
        }

        // Spawn Jonathan and Martha Kent
        spawnNPCs(level, pos);
    }

    private static void spawnNPCs(Level level, BlockPos farmPos) {
        BlockPos jonathanPos = farmPos.offset(3, 0, 2);
        BlockPos marthaPos = farmPos.offset(5, 0, 2);

        if (level instanceof ServerLevelAccessor serverLevel) {
            var jonathan = ModEntities.JONATHAN_KENT.get().create(serverLevel.getLevel());
            var martha = ModEntities.MARTHA_KENT.get().create(serverLevel.getLevel());

            if (jonathan != null) {
                jonathan.moveTo(jonathanPos.getX() + 0.5, jonathanPos.getY(), jonathanPos.getZ() + 0.5, 0, 0);
                serverLevel.addFreshEntityWithPassengers(jonathan);
            }
            if (martha != null) {
                martha.moveTo(marthaPos.getX() + 0.5, marthaPos.getY(), marthaPos.getZ() + 0.5, 0, 0);
                serverLevel.addFreshEntityWithPassengers(martha);
            }
        }
    }

    public static class BlockIgnoreProcessor implements net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor {
        public static final BlockIgnoreProcessor STRUCTURE_BLOCK = new BlockIgnoreProcessor();

        @Override
        public Optional<StructureTemplate.StructureBlockInfo> processBlock(
                Level level, BlockPos pos, BlockPos pos2,
                StructureTemplate.StructureBlockInfo info,
                StructureTemplate.StructureBlockInfo info2,
                StructurePlaceSettings settings) {
            if (info.state().is(Blocks.STRUCTURE_BLOCK) || info.state().is(Blocks.JIGSAW)) {
                return Optional.empty();
            }
            return Optional.of(info2);
        }
    }
}