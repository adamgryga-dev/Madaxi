package com.madaxi.superman.common.world.structure;

import com.madaxi.superman.SupermanMod;
import com.madaxi.superman.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.StructureFeature;
import net.minecraft.world.level.levelgen.feature.configurations.JigsawConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.StructureFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraftforge.event.world.BiomeLoadingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

@Mod.EventBusSubscriber(modid = SupermanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class FirstFlightRavine {
    public static final int RAVINE_LENGTH = 200;
    public static final int RAVINE_WIDTH_MIN = 15;
    public static final int RAVINE_WIDTH_MAX = 35;
    public static final int RAVINE_DEPTH_MIN = 30;
    public static final int RAVINE_DEPTH_MAX = 50;

    public static void generateRavine(LevelAccessor level, BlockPos startPos, Random random) {
        BlockPos currentPos = startPos;
        Direction currentDir = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        
        float currentWidth = RAVINE_WIDTH_MIN + random.nextFloat() * (RAVINE_WIDTH_MAX - RAVINE_WIDTH_MIN);
        float currentDepth = RAVINE_DEPTH_MIN + random.nextFloat() * (RAVINE_DEPTH_MAX - RAVINE_DEPTH_MIN);
        
        for (int i = 0; i < RAVINE_LENGTH; i++) {
            // Vary direction slightly for irregular path
            if (random.nextFloat() < 0.15f) {
                currentDir = currentDir.getClockWise();
                if (random.nextBoolean()) {
                    currentDir = currentDir.getCounterClockWise();
                }
            }
            
            // Vary width and depth
            currentWidth += (random.nextFloat() - 0.5f) * 4;
            currentWidth = Mth.clamp(currentWidth, RAVINE_WIDTH_MIN, RAVINE_WIDTH_MAX);
            
            currentDepth += (random.nextFloat() - 0.5f) * 3;
            currentDepth = Mth.clamp(currentDepth, RAVINE_DEPTH_MIN, RAVINE_DEPTH_MAX);
            
            // Carve ravine cross-section at current position
            carveRavineCrossSection(level, currentPos, currentDir, (int) currentWidth, (int) currentDepth, random);
            
            // Add ice formations
            addIceFormations(level, currentPos, currentDir, (int) currentWidth, (int) currentDepth, random);
            
            // Add kryptonite deposits rarely
            if (random.nextFloat() < 0.02f) {
                addKryptoniteDeposit(level, currentPos, currentDir, (int) currentWidth, (int) currentDepth, random);
            }
            
            // Move to next segment
            currentPos = currentPos.relative(currentDir);
            
            // Occasionally branch
            if (random.nextFloat() < 0.03f && i > 50 && i < RAVINE_LENGTH - 50) {
                Direction branchDir = currentDir.getClockWise();
                if (random.nextBoolean()) branchDir = currentDir.getCounterClockWise();
                generateBranch(level, currentPos, branchDir, random);
            }
        }
    }

    private static void carveRavineCrossSection(LevelAccessor level, BlockPos center, Direction dir, int width, int depth, Random random) {
        Direction perp = dir.getClockWise();
        
        for (int w = -width / 2; w <= width / 2; w++) {
            for (int d = 0; d <= depth; d++) {
                // Create irregular walls
                float wallNoise = (float) (Math.sin(w * 0.3) * Math.cos(d * 0.2) * 2.0);
                int actualDepth = (int) (depth + wallNoise);
                
                for (int h = -actualDepth; h <= 2; h++) {
                    BlockPos pos = center.offset(perp, w).offset(Direction.UP, h);
                    
                    // Don't carve above surface
                    if (h > 0 && level.getBlockState(pos).isAir()) continue;
                    
                    // Carve with some randomness
                    if (random.nextFloat() < 0.95f || h < -2) {
                        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
        }
        
        // Carve floor with irregularities
        for (int w = -width / 2; w <= width / 2; w++) {
            BlockPos floorPos = center.offset(perp, w).offset(Direction.DOWN, depth);
            if (random.nextFloat() < 0.3f) {
                // Deeper pockets
                for (int extra = 1; extra <= 5; extra++) {
                    level.setBlock(floorPos.below(extra), Blocks.AIR.defaultBlockState(), 2);
                }
            }
        }
    }

    private static void addIceFormations(LevelAccessor level, BlockPos center, Direction dir, int width, int depth, Random random) {
        Direction perp = dir.getClockWise();
        
        // Ice on walls
        for (int w = -width / 2; w <= width / 2; w += 2 + random.nextInt(3)) {
            for (int h = -depth + 2; h <= 0; h += 3 + random.nextInt(4)) {
                if (random.nextFloat() < 0.4f) {
                    BlockPos icePos = center.offset(perp, w).offset(Direction.UP, h);
                    placeIceFormation(level, icePos, random);
                }
            }
        }
        
        // Ice spikes on floor
        for (int w = -width / 2; w <= width / 2; w += 4 + random.nextInt(4)) {
            if (random.nextFloat() < 0.3f) {
                BlockPos spikePos = center.offset(perp, w).offset(Direction.DOWN, depth - 1);
                placeIceSpike(level, spikePos, random);
            }
        }
        
        // Large ice columns occasionally
        if (random.nextFloat() < 0.1f) {
            BlockPos columnPos = center.offset(perp, random.nextInt(width) - width / 2).offset(Direction.DOWN, depth / 2);
            placeIceColumn(level, columnPos, random);
        }
    }

    private static void placeIceFormation(LevelAccessor level, BlockPos pos, Random random) {
        BlockState ice = random.nextBoolean() ? Blocks.PACKED_ICE.defaultBlockState() : Blocks.BLUE_ICE.defaultBlockState();
        int size = 1 + random.nextInt(3);
        
        for (int x = -size; x <= size; x++) {
            for (int y = 0; y <= size; y++) {
                for (int z = -size; z <= size; z++) {
                    if (x * x + y * y + z * z <= size * size && random.nextFloat() < 0.7f) {
                        level.setBlock(pos.offset(x, y, z), ice, 2);
                    }
                }
            }
        }
    }

    private static void placeIceSpike(LevelAccessor level, BlockPos pos, Random random) {
        int height = 3 + random.nextInt(6);
        BlockState ice = random.nextBoolean() ? Blocks.PACKED_ICE.defaultBlockState() : Blocks.BLUE_ICE.defaultBlockState();
        
        for (int h = 0; h < height; h++) {
            int radius = Math.max(1, height - h);
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + z * z <= radius * radius) {
                        level.setBlock(pos.offset(x, h, z), ice, 2);
                    }
                }
            }
        }
    }

    private static void placeIceColumn(LevelAccessor level, BlockPos pos, Random random) {
        int height = 10 + random.nextInt(15);
        int baseRadius = 3 + random.nextInt(3);
        BlockState ice = Blocks.BLUE_ICE.defaultBlockState();
        
        for (int h = 0; h < height; h++) {
            float taper = 1.0f - (float) h / height * 0.5f;
            int radius = Math.max(1, (int) (baseRadius * taper));
            
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + z * z <= radius * radius) {
                        level.setBlock(pos.offset(x, h, z), ice, 2);
                    }
                }
            }
        }
    }

    private static void addKryptoniteDeposit(LevelAccessor level, BlockPos center, Direction dir, int width, int depth, Random random) {
        Direction perp = dir.getClockWise();
        BlockPos depositPos = center.offset(perp, random.nextInt(width) - width / 2).offset(Direction.DOWN, depth / 2 + random.nextInt(depth / 4));
        
        int size = 2 + random.nextInt(3);
        for (int x = -size; x <= size; x++) {
            for (int y = -size; y <= size; y++) {
                for (int z = -size; z <= size; z++) {
                    if (x * x + y * y + z * z <= size * size && random.nextFloat() < 0.6f) {
                        level.setBlock(depositPos.offset(x, y, z), ModBlocks.KRYPTONITE_ORE.get().defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private static void generateBranch(LevelAccessor level, BlockPos startPos, Direction dir, Random random) {
        int branchLength = 20 + random.nextInt(30);
        float branchWidth = 8 + random.nextFloat() * 10;
        float branchDepth = 15 + random.nextFloat() * 20;
        
        BlockPos currentPos = startPos;
        for (int i = 0; i < branchLength; i++) {
            carveRavineCrossSection(level, currentPos, dir, (int) branchWidth, (int) branchDepth, random);
            addIceFormations(level, currentPos, dir, (int) branchWidth, (int) branchDepth, random);
            currentPos = currentPos.relative(dir);
        }
    }

    public static BlockPos findRavineStart(Level level, BlockPos nearPos) {
        // Find a suitable location for the ravine (away from structures, in appropriate biome)
        // For now, return a position near the player
        return nearPos.offset(-RAVINE_LENGTH / 2, 0, -50);
    }
}