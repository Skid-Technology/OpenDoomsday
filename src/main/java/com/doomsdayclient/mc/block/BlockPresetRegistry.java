package com.doomsdayclient.mc.block;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public final class BlockPresetRegistry {
  private static HashMap hashMap = new HashMap();
  private static HashMap hashMap2 = new HashMap();

  static {
    hashMap.put(StringTable.STR_AIR, new BlockPresetEntry(StringTable.STR_AIR, 0));
    hashMap.put(StringTable.STR_STONE, new BlockPresetEntry(StringTable.STR_STONE, 0));
    hashMap.put(StringTable.STR_GRANITE, new BlockPresetEntry(StringTable.STR_STONE, 1));
    hashMap.put(StringTable.STR_POLISHED_GRANITE, new BlockPresetEntry(StringTable.STR_STONE, 2));
    hashMap.put(StringTable.STR_DIORITE, new BlockPresetEntry(StringTable.STR_STONE, 3));
    hashMap.put(StringTable.STR_POLISHED_DIORITE, new BlockPresetEntry(StringTable.STR_STONE, 4));
    hashMap.put(StringTable.STR_ANDESITE, new BlockPresetEntry(StringTable.STR_STONE, 5));
    hashMap.put(StringTable.STR_POLISHED_ANDESITE, new BlockPresetEntry(StringTable.STR_STONE, 6));
    hashMap.put(StringTable.STR_GRASS_BLOCK, new BlockPresetEntry(StringTable.STR_GRASS, 0));
    hashMap.put(StringTable.STR_DIRT, new BlockPresetEntry(StringTable.STR_DIRT, 0));
    hashMap.put(StringTable.STR_COARSE_DIRT, new BlockPresetEntry(StringTable.STR_DIRT, 1));
    hashMap.put(StringTable.STR_PODZOL, new BlockPresetEntry(StringTable.STR_DIRT, 2));
    hashMap.put(StringTable.STR_COBBLESTONE, new BlockPresetEntry(StringTable.STR_COBBLESTONE, 0));
    hashMap.put(StringTable.STR_OAK_PLANKS, new BlockPresetEntry(StringTable.STR_PLANKS, 0));
    hashMap.put(StringTable.STR_SPRUCE_PLANKS, new BlockPresetEntry(StringTable.STR_PLANKS, 1));
    hashMap.put(StringTable.STR_BIRCH_PLANKS, new BlockPresetEntry(StringTable.STR_PLANKS, 2));
    hashMap.put(StringTable.STR_JUNGLE_PLANKS, new BlockPresetEntry(StringTable.STR_PLANKS, 3));
    hashMap.put(StringTable.STR_ACACIA_PLANKS, new BlockPresetEntry(StringTable.STR_PLANKS, 4));
    hashMap.put(StringTable.STR_DARK_OAK_PLANKS, new BlockPresetEntry(StringTable.STR_PLANKS, 5));
    hashMap.put(StringTable.STR_OAK_SAPLING, new BlockPresetEntry(StringTable.STR_SAPLING, 0));
    hashMap.put(StringTable.STR_SPRUCE_SAPLING, new BlockPresetEntry(StringTable.STR_SAPLING, 1));
    hashMap.put(StringTable.STR_BIRCH_SAPLING, new BlockPresetEntry(StringTable.STR_SAPLING, 2));
    hashMap.put(StringTable.STR_JUNGLE_SAPLING, new BlockPresetEntry(StringTable.STR_SAPLING, 3));
    hashMap.put(StringTable.STR_ACACIA_SAPLING, new BlockPresetEntry(StringTable.STR_SAPLING, 4));
    hashMap.put(StringTable.STR_DARK_OAK_SAPLING, new BlockPresetEntry(StringTable.STR_SAPLING, 5));
    hashMap.put(StringTable.STR_BEDROCK, new BlockPresetEntry(StringTable.STR_BEDROCK, 0));
    hashMap.put(StringTable.STR_WATER2, new BlockPresetEntry(StringTable.STR_WATER2, 0));
    hashMap.put(
        StringTable.STR_FLOWING_WATER, new BlockPresetEntry(StringTable.STR_FLOWING_WATER, 0));
    hashMap.put(
        StringTable.protectedString65, new BlockPresetEntry(StringTable.protectedString65, 0));
    hashMap.put(
        StringTable.STR_FLOWING_LAVA, new BlockPresetEntry(StringTable.STR_FLOWING_LAVA, 0));
    hashMap.put(StringTable.STR_SAND, new BlockPresetEntry(StringTable.STR_SAND, 0));
    hashMap.put(StringTable.STR_RED_SAND, new BlockPresetEntry(StringTable.STR_SAND, 1));
    hashMap.put(StringTable.STR_GRAVEL, new BlockPresetEntry(StringTable.STR_GRAVEL, 0));
    hashMap.put(StringTable.STR_GOLD_ORE, new BlockPresetEntry(StringTable.STR_GOLD_ORE, 0));
    hashMap.put(StringTable.STR_IRON_ORE, new BlockPresetEntry(StringTable.STR_IRON_ORE, 0));
    hashMap.put(StringTable.STR_COAL_ORE, new BlockPresetEntry(StringTable.STR_COAL_ORE, 0));
    hashMap.put(StringTable.STR_OAK_LOG, new BlockPresetEntry(StringTable.STR_LOG, 0));
    hashMap.put(StringTable.STR_SPRUCE_LOG, new BlockPresetEntry(StringTable.STR_LOG, 1));
    hashMap.put(StringTable.STR_BIRCH_LOG, new BlockPresetEntry(StringTable.STR_LOG, 2));
    hashMap.put(StringTable.STR_JUNGLE_LOG, new BlockPresetEntry(StringTable.STR_LOG, 3));
    hashMap.put(StringTable.STR_ACACIA_LOG, new BlockPresetEntry(StringTable.STR_LOG2, 0));
    hashMap.put(StringTable.STR_DARK_OAK_LOG, new BlockPresetEntry(StringTable.STR_LOG2, 1));
    hashMap.put(StringTable.STR_OAK_LEAVES, new BlockPresetEntry(StringTable.protectedString73, 0));
    hashMap.put(
        StringTable.STR_SPRUCE_LEAVES, new BlockPresetEntry(StringTable.protectedString73, 1));
    hashMap.put(
        StringTable.STR_BIRCH_LEAVES, new BlockPresetEntry(StringTable.protectedString73, 2));
    hashMap.put(
        StringTable.STR_JUNGLE_LEAVES, new BlockPresetEntry(StringTable.protectedString73, 3));
    hashMap.put(
        StringTable.STR_ACACIA_LEAVES, new BlockPresetEntry(StringTable.protectedString74, 0));
    hashMap.put(
        StringTable.STR_DARK_OAK_LEAVES, new BlockPresetEntry(StringTable.protectedString74, 1));
    hashMap.put(StringTable.STR_SPONGE, new BlockPresetEntry(StringTable.STR_SPONGE, 0));
    hashMap.put(StringTable.STR_WET_SPONGE, new BlockPresetEntry(StringTable.STR_SPONGE, 1));
    hashMap.put(StringTable.STR_GLASS, new BlockPresetEntry(StringTable.STR_GLASS, 0));
    hashMap.put(StringTable.STR_LAPIS_ORE, new BlockPresetEntry(StringTable.STR_LAPIS_ORE, 0));
    hashMap.put(StringTable.STR_LAPIS_BLOCK, new BlockPresetEntry(StringTable.STR_LAPIS_BLOCK, 0));
    hashMap.put(StringTable.STR_DISPENSER, new BlockPresetEntry(StringTable.STR_DISPENSER, 0));
    hashMap.put(StringTable.STR_SANDSTONE, new BlockPresetEntry(StringTable.STR_SANDSTONE, 0));
    hashMap.put(
        StringTable.STR_CHISELED_SANDSTONE, new BlockPresetEntry(StringTable.STR_SANDSTONE, 1));
    hashMap.put(StringTable.STR_CUT_SANDSTONE, new BlockPresetEntry(StringTable.STR_SANDSTONE, 2));
    hashMap.put(StringTable.STR_NOTE_BLOCK, new BlockPresetEntry(StringTable.STR_NOTEBLOCK, 0));
    hashMap.put(StringTable.STR_WHITE_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_ORANGE_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_MAGENTA_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.protectedString84, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_YELLOW_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.protectedString111, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_PINK_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_GRAY_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.protectedString96, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_CYAN_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_PURPLE_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_BLUE_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_BROWN_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_GREEN_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_RED_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_BLACK_BED, new BlockPresetEntry(StringTable.STR_BED, 0));
    hashMap.put(StringTable.STR_POWERED_RAIL, new BlockPresetEntry(StringTable.STR_GOLDEN_RAIL, 0));
    hashMap.put(
        StringTable.STR_DETECTOR_RAIL, new BlockPresetEntry(StringTable.STR_DETECTOR_RAIL, 0));
    hashMap.put(
        StringTable.STR_STICKY_PISTON, new BlockPresetEntry(StringTable.STR_STICKY_PISTON, 0));
    hashMap.put(StringTable.STR_COBWEB, new BlockPresetEntry(StringTable.STR_WEB2, 0));
    hashMap.put(StringTable.STR_GRASS, new BlockPresetEntry(StringTable.STR_TALLGRASS, 1));
    hashMap.put(StringTable.STR_FERN, new BlockPresetEntry(StringTable.STR_TALLGRASS, 2));
    hashMap.put(StringTable.STR_DEAD_BUSH, new BlockPresetEntry(StringTable.STR_TALLGRASS, 0));
    hashMap.put(StringTable.STR_PISTON, new BlockPresetEntry(StringTable.STR_PISTON, 0));
    hashMap.put(StringTable.STR_PISTON_HEAD, new BlockPresetEntry(StringTable.STR_PISTON_HEAD, 0));
    hashMap.put(StringTable.STR_WHITE_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 0));
    hashMap.put(StringTable.STR_ORANGE_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 1));
    hashMap.put(StringTable.STR_MAGENTA_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 2));
    hashMap.put(StringTable.protectedString94, new BlockPresetEntry(StringTable.STR_WOOL, 3));
    hashMap.put(StringTable.STR_YELLOW_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 4));
    hashMap.put(StringTable.protectedString121, new BlockPresetEntry(StringTable.STR_WOOL, 5));
    hashMap.put(StringTable.STR_PINK_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 6));
    hashMap.put(StringTable.STR_GRAY_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 7));
    hashMap.put(StringTable.protectedString106, new BlockPresetEntry(StringTable.STR_WOOL, 8));
    hashMap.put(StringTable.protectedString50, new BlockPresetEntry(StringTable.STR_WOOL, 9));
    hashMap.put(StringTable.STR_PURPLE_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 10));
    hashMap.put(StringTable.STR_BLUE_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 11));
    hashMap.put(StringTable.STR_BROWN_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 12));
    hashMap.put(StringTable.STR_GREEN_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 13));
    hashMap.put(StringTable.STR_RED_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 14));
    hashMap.put(StringTable.STR_BLACK_WOOL, new BlockPresetEntry(StringTable.STR_WOOL, 15));
    hashMap.put(
        StringTable.STR_MOVING_PISTON, new BlockPresetEntry(StringTable.STR_PISTON_EXTENSION, 0));
    hashMap.put(StringTable.STR_DANDELION, new BlockPresetEntry(StringTable.STR_YELLOW_FLOWER, 0));
    hashMap.put(StringTable.STR_POPPY, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 0));
    hashMap.put(StringTable.STR_BLUE_ORCHID, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 1));
    hashMap.put(StringTable.STR_ALLIUM, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 2));
    hashMap.put(StringTable.protectedString44, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 3));
    hashMap.put(StringTable.STR_RED_TULIP, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 4));
    hashMap.put(StringTable.STR_ORANGE_TULIP, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 5));
    hashMap.put(StringTable.STR_WHITE_TULIP, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 6));
    hashMap.put(StringTable.STR_PINK_TULIP, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 7));
    hashMap.put(StringTable.STR_OXEYE_DAISY, new BlockPresetEntry(StringTable.STR_RED_FLOWER, 8));
    hashMap.put(
        StringTable.STR_BROWN_MUSHROOM, new BlockPresetEntry(StringTable.STR_BROWN_MUSHROOM, 0));
    hashMap.put(
        StringTable.STR_RED_MUSHROOM, new BlockPresetEntry(StringTable.STR_RED_MUSHROOM, 0));
    hashMap.put(StringTable.STR_GOLD_BLOCK, new BlockPresetEntry(StringTable.STR_GOLD_BLOCK, 0));
    hashMap.put(StringTable.STR_IRON_BLOCK, new BlockPresetEntry(StringTable.STR_IRON_BLOCK, 0));
    hashMap.put(StringTable.STR_BRICKS, new BlockPresetEntry(StringTable.STR_BRICK_BLOCK, 0));
    hashMap.put(StringTable.STR_TNT, new BlockPresetEntry(StringTable.STR_TNT, 0));
    hashMap.put(StringTable.STR_BOOKSHELF, new BlockPresetEntry(StringTable.STR_BOOKSHELF, 0));
    hashMap.put(
        StringTable.STR_MOSSY_COBBLESTONE,
        new BlockPresetEntry(StringTable.STR_MOSSY_COBBLESTONE, 0));
    hashMap.put(StringTable.STR_OBSIDIAN, new BlockPresetEntry(StringTable.STR_OBSIDIAN, 0));
    hashMap.put(StringTable.STR_TORCH, new BlockPresetEntry(StringTable.STR_TORCH, 0));
    hashMap.put(StringTable.STR_WALL_TORCH, new BlockPresetEntry(StringTable.STR_TORCH, 0));
    hashMap.put(StringTable.STR_FIRE2, new BlockPresetEntry(StringTable.STR_FIRE2, 0));
    hashMap.put(StringTable.STR_SPAWNER, new BlockPresetEntry(StringTable.STR_MOB_SPAWNER, 0));
    hashMap.put(StringTable.STR_OAK_STAIRS, new BlockPresetEntry(StringTable.STR_OAK_STAIRS, 0));
    hashMap.put(StringTable.STR_CHEST2, new BlockPresetEntry(StringTable.STR_CHEST2, 0));
    hashMap.put(
        StringTable.STR_REDSTONE_WIRE, new BlockPresetEntry(StringTable.STR_REDSTONE_WIRE, 0));
    hashMap.put(StringTable.STR_DIAMOND_ORE, new BlockPresetEntry(StringTable.STR_DIAMOND_ORE, 0));
    hashMap.put(
        StringTable.STR_DIAMOND_BLOCK, new BlockPresetEntry(StringTable.STR_DIAMOND_BLOCK, 0));
    hashMap.put(
        StringTable.STR_CRAFTING_TABLE, new BlockPresetEntry(StringTable.STR_CRAFTING_TABLE, 0));
    hashMap.put(StringTable.STR_WHEAT, new BlockPresetEntry(StringTable.STR_WHEAT, 0));
    hashMap.put(StringTable.STR_FARMLAND, new BlockPresetEntry(StringTable.STR_FARMLAND, 0));
    hashMap.put(StringTable.STR_FURNACE, new BlockPresetEntry(StringTable.STR_FURNACE, 0));
    hashMap.put(StringTable.STR_SIGN2, new BlockPresetEntry(StringTable.STR_STANDING_SIGN, 0));
    hashMap.put(StringTable.STR_OAK_DOOR, new BlockPresetEntry(StringTable.STR_WOODEN_DOOR, 0));
    hashMap.put(StringTable.STR_LADDER, new BlockPresetEntry(StringTable.STR_LADDER, 0));
    hashMap.put(StringTable.STR_RAIL, new BlockPresetEntry(StringTable.STR_RAIL, 0));
    hashMap.put(
        StringTable.STR_COBBLESTONE_STAIRS, new BlockPresetEntry(StringTable.STR_STONE_STAIRS, 0));
    hashMap.put(StringTable.STR_WALL_SIGN, new BlockPresetEntry(StringTable.STR_WALL_SIGN, 0));
    hashMap.put(
        StringTable.protectedString76, new BlockPresetEntry(StringTable.protectedString76, 0));
    hashMap.put(
        StringTable.STR_STONE_PRESSURE_PLATE,
        new BlockPresetEntry(StringTable.STR_STONE_PRESSURE_PLATE, 0));
    hashMap.put(StringTable.STR_IRON_DOOR, new BlockPresetEntry(StringTable.STR_IRON_DOOR, 0));
    hashMap.put(
        StringTable.STR_OAK_PRESSURE_PLATE,
        new BlockPresetEntry(StringTable.STR_WOODEN_PRESSURE_PLATE, 0));
    hashMap.put(
        StringTable.STR_REDSTONE_ORE, new BlockPresetEntry(StringTable.STR_REDSTONE_ORE, 0));
    hashMap.put(
        StringTable.STR_REDSTONE_TORCH, new BlockPresetEntry(StringTable.STR_REDSTONE_TORCH, 0));
    hashMap.put(
        StringTable.STR_REDSTONE_WALL_TORCH,
        new BlockPresetEntry(StringTable.STR_REDSTONE_TORCH, 0));
    hashMap.put(
        StringTable.STR_STONE_BUTTON, new BlockPresetEntry(StringTable.STR_STONE_BUTTON, 0));
    hashMap.put(StringTable.STR_SNOW, new BlockPresetEntry(StringTable.STR_SNOW, 0));
    hashMap.put(StringTable.STR_ICE2, new BlockPresetEntry(StringTable.STR_ICE2, 0));
    hashMap.put(StringTable.STR_SNOW_BLOCK, new BlockPresetEntry(StringTable.STR_SNOW, 0));
    hashMap.put(StringTable.STR_CACTUS2, new BlockPresetEntry(StringTable.STR_CACTUS2, 0));
    hashMap.put(StringTable.STR_CLAY, new BlockPresetEntry(StringTable.STR_CLAY, 0));
    hashMap.put(StringTable.STR_SUGAR_CANE, new BlockPresetEntry(StringTable.STR_REEDS, 0));
    hashMap.put(StringTable.STR_JUKEBOX, new BlockPresetEntry(StringTable.STR_JUKEBOX, 0));
    hashMap.put(StringTable.STR_OAK_FENCE, new BlockPresetEntry(StringTable.STR_FENCE, 0));
    hashMap.put(StringTable.STR_PUMPKIN2, new BlockPresetEntry(StringTable.STR_PUMPKIN2, 0));
    hashMap.put(StringTable.STR_NETHERRACK, new BlockPresetEntry(StringTable.STR_NETHERRACK, 0));
    hashMap.put(StringTable.STR_SOUL_SAND2, new BlockPresetEntry(StringTable.STR_SOUL_SAND2, 0));
    hashMap.put(StringTable.STR_GLOWSTONE, new BlockPresetEntry(StringTable.STR_GLOWSTONE, 0));
    hashMap.put(StringTable.STR_NETHER_PORTAL, new BlockPresetEntry(StringTable.STR_PORTAL, 0));
    hashMap.put(StringTable.STR_CARVED_PUMPKIN, new BlockPresetEntry(StringTable.STR_PUMPKIN2, 0));
    hashMap.put(
        StringTable.STR_JACK_O_LANTERN, new BlockPresetEntry(StringTable.STR_LIT_PUMPKIN, 0));
    hashMap.put(StringTable.STR_CAKE, new BlockPresetEntry(StringTable.STR_CAKE, 0));
    hashMap.put(
        StringTable.STR_REPEATER, new BlockPresetEntry(StringTable.STR_UNPOWERED_REPEATER, 0));
    hashMap.put(
        StringTable.STR_WHITE_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 0));
    hashMap.put(
        StringTable.STR_ORANGE_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 1));
    hashMap.put(
        StringTable.STR_MAGENTA_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 2));
    hashMap.put(
        StringTable.protectedString90, new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 3));
    hashMap.put(
        StringTable.STR_YELLOW_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 4));
    hashMap.put(
        StringTable.protectedString117, new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 5));
    hashMap.put(
        StringTable.STR_PINK_STAINED_GLASS, new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 6));
    hashMap.put(
        StringTable.STR_GRAY_STAINED_GLASS, new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 7));
    hashMap.put(
        StringTable.protectedString102, new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 8));
    hashMap.put(
        StringTable.STR_CYAN_STAINED_GLASS, new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 9));
    hashMap.put(
        StringTable.STR_PURPLE_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 10));
    hashMap.put(
        StringTable.STR_BLUE_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 11));
    hashMap.put(
        StringTable.STR_BROWN_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 12));
    hashMap.put(
        StringTable.STR_GREEN_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 13));
    hashMap.put(
        StringTable.STR_RED_STAINED_GLASS, new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 14));
    hashMap.put(
        StringTable.STR_BLACK_STAINED_GLASS,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS, 15));
    hashMap.put(StringTable.STR_OAK_TRAPDOOR, new BlockPresetEntry(StringTable.STR_TRAPDOOR, 0));
    hashMap.put(
        StringTable.STR_INFESTED_STONE, new BlockPresetEntry(StringTable.STR_MONSTER_EGG, 0));
    hashMap.put(
        StringTable.STR_INFESTED_COBBLESTONE, new BlockPresetEntry(StringTable.STR_MONSTER_EGG, 1));
    hashMap.put(
        StringTable.STR_INFESTED_MOSSY_STONE_BRICKS,
        new BlockPresetEntry(StringTable.STR_MONSTER_EGG, 3));
    hashMap.put(
        StringTable.STR_INFESTED_CRACKED_STONE_BRICKS,
        new BlockPresetEntry(StringTable.STR_MONSTER_EGG, 4));
    hashMap.put(
        StringTable.STR_INFESTED_CHISELED_STONE_BRICKS,
        new BlockPresetEntry(StringTable.STR_MONSTER_EGG, 5));
    hashMap.put(StringTable.STR_STONE_BRICKS, new BlockPresetEntry(StringTable.STR_STONEBRICK, 0));
    hashMap.put(
        StringTable.STR_MOSSY_STONE_BRICKS, new BlockPresetEntry(StringTable.STR_STONEBRICK, 1));
    hashMap.put(
        StringTable.STR_CRACKED_STONE_BRICKS, new BlockPresetEntry(StringTable.STR_STONEBRICK, 2));
    hashMap.put(
        StringTable.STR_CHISELED_STONE_BRICKS, new BlockPresetEntry(StringTable.STR_STONEBRICK, 3));
    hashMap.put(
        StringTable.STR_BROWN_MUSHROOM_BLOCK,
        new BlockPresetEntry(StringTable.STR_BROWN_MUSHROOM_BLOCK, 0));
    hashMap.put(
        StringTable.STR_RED_MUSHROOM_BLOCK,
        new BlockPresetEntry(StringTable.STR_RED_MUSHROOM_BLOCK, 0));
    hashMap.put(
        StringTable.STR_MUSHROOM_STEM,
        new BlockPresetEntry(StringTable.STR_BROWN_MUSHROOM_BLOCK, 9));
    hashMap.put(StringTable.STR_IRON_BARS, new BlockPresetEntry(StringTable.STR_IRON_BARS, 0));
    hashMap.put(StringTable.STR_GLASS_PANE, new BlockPresetEntry(StringTable.STR_GLASS_PANE, 0));
    hashMap.put(StringTable.STR_MELON, new BlockPresetEntry(StringTable.STR_MELON_BLOCK, 0));
    hashMap.put(
        StringTable.STR_ATTACHED_PUMPKIN_STEM,
        new BlockPresetEntry(StringTable.STR_PUMPKIN_STEM, 0));
    hashMap.put(
        StringTable.STR_ATTACHED_MELON_STEM, new BlockPresetEntry(StringTable.STR_MELON_STEM, 0));
    hashMap.put(
        StringTable.STR_PUMPKIN_STEM, new BlockPresetEntry(StringTable.STR_PUMPKIN_STEM, 0));
    hashMap.put(StringTable.STR_MELON_STEM, new BlockPresetEntry(StringTable.STR_MELON_STEM, 0));
    hashMap.put(StringTable.STR_VINE, new BlockPresetEntry(StringTable.STR_VINE, 0));
    hashMap.put(
        StringTable.STR_OAK_FENCE_GATE, new BlockPresetEntry(StringTable.STR_FENCE_GATE, 0));
    hashMap.put(
        StringTable.STR_BRICK_STAIRS, new BlockPresetEntry(StringTable.STR_BRICK_STAIRS, 0));
    hashMap.put(
        StringTable.STR_STONE_BRICK_STAIRS,
        new BlockPresetEntry(StringTable.STR_STONE_BRICK_STAIRS, 0));
    hashMap.put(StringTable.STR_MYCELIUM, new BlockPresetEntry(StringTable.STR_MYCELIUM, 0));
    hashMap.put(StringTable.protectedString109, new BlockPresetEntry(StringTable.STR_WATERLILY, 0));
    hashMap.put(
        StringTable.STR_NETHER_BRICKS, new BlockPresetEntry(StringTable.STR_NETHER_BRICK, 0));
    hashMap.put(
        StringTable.STR_NETHER_BRICK_FENCE,
        new BlockPresetEntry(StringTable.STR_NETHER_BRICK_FENCE, 0));
    hashMap.put(
        StringTable.STR_NETHER_BRICK_STAIRS,
        new BlockPresetEntry(StringTable.STR_NETHER_BRICK_STAIRS, 0));
    hashMap.put(StringTable.STR_NETHER_WART, new BlockPresetEntry(StringTable.STR_NETHER_WART, 0));
    hashMap.put(
        StringTable.STR_ENCHANTING_TABLE,
        new BlockPresetEntry(StringTable.STR_ENCHANTING_TABLE, 0));
    hashMap.put(
        StringTable.STR_BREWING_STAND, new BlockPresetEntry(StringTable.STR_BREWING_STAND, 0));
    hashMap.put(StringTable.STR_CAULDRON, new BlockPresetEntry(StringTable.STR_CAULDRON, 0));
    hashMap.put(StringTable.STR_END_PORTAL, new BlockPresetEntry(StringTable.STR_END_PORTAL, 0));
    hashMap.put(
        StringTable.STR_END_PORTAL_FRAME,
        new BlockPresetEntry(StringTable.STR_END_PORTAL_FRAME, 0));
    hashMap.put(StringTable.STR_END_STONE, new BlockPresetEntry(StringTable.STR_END_STONE, 0));
    hashMap.put(StringTable.STR_DRAGON_EGG, new BlockPresetEntry(StringTable.STR_DRAGON_EGG, 0));
    hashMap.put(
        StringTable.STR_REDSTONE_LAMP, new BlockPresetEntry(StringTable.STR_REDSTONE_LAMP, 0));
    hashMap.put(StringTable.STR_COCOA, new BlockPresetEntry(StringTable.STR_COCOA, 0));
    hashMap.put(
        StringTable.STR_SANDSTONE_STAIRS,
        new BlockPresetEntry(StringTable.STR_SANDSTONE_STAIRS, 0));
    hashMap.put(StringTable.STR_EMERALD_ORE, new BlockPresetEntry(StringTable.STR_EMERALD_ORE, 0));
    hashMap.put(
        StringTable.STR_ENDER_CHEST2, new BlockPresetEntry(StringTable.STR_ENDER_CHEST2, 0));
    hashMap.put(
        StringTable.STR_TRIPWIRE_HOOK, new BlockPresetEntry(StringTable.STR_TRIPWIRE_HOOK, 0));
    hashMap.put(StringTable.STR_TRIPWIRE, new BlockPresetEntry(StringTable.STR_TRIPWIRE, 0));
    hashMap.put(
        StringTable.STR_EMERALD_BLOCK, new BlockPresetEntry(StringTable.STR_EMERALD_BLOCK, 0));
    hashMap.put(
        StringTable.STR_SPRUCE_STAIRS, new BlockPresetEntry(StringTable.STR_SPRUCE_STAIRS, 0));
    hashMap.put(
        StringTable.STR_BIRCH_STAIRS, new BlockPresetEntry(StringTable.STR_BIRCH_STAIRS, 0));
    hashMap.put(
        StringTable.STR_JUNGLE_STAIRS, new BlockPresetEntry(StringTable.STR_JUNGLE_STAIRS, 0));
    hashMap.put(
        StringTable.STR_COMMAND_BLOCK, new BlockPresetEntry(StringTable.STR_COMMAND_BLOCK, 0));
    hashMap.put(StringTable.STR_BEACON, new BlockPresetEntry(StringTable.STR_BEACON, 0));
    hashMap.put(
        StringTable.STR_COBBLESTONE_WALL,
        new BlockPresetEntry(StringTable.STR_COBBLESTONE_WALL, 0));
    hashMap.put(
        StringTable.STR_MOSSY_COBBLESTONE_WALL,
        new BlockPresetEntry(StringTable.STR_COBBLESTONE_WALL, 1));
    hashMap.put(StringTable.STR_FLOWER_POT, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 0));
    hashMap.put(
        StringTable.STR_POTTED_OAK_SAPLING, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 3));
    hashMap.put(
        StringTable.STR_POTTED_SPRUCE_SAPLING, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 4));
    hashMap.put(
        StringTable.STR_POTTED_BIRCH_SAPLING, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 5));
    hashMap.put(
        StringTable.STR_POTTED_JUNGLE_SAPLING, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 6));
    hashMap.put(
        StringTable.STR_POTTED_ACACIA_SAPLING,
        new BlockPresetEntry(StringTable.STR_FLOWER_POT, 12));
    hashMap.put(
        StringTable.STR_POTTED_DARK_OAK_SAPLING,
        new BlockPresetEntry(StringTable.STR_FLOWER_POT, 13));
    hashMap.put(StringTable.STR_POTTED_FERN, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 11));
    hashMap.put(
        StringTable.STR_POTTED_DANDELION, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 2));
    hashMap.put(StringTable.STR_POTTED_POPPY, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 1));
    hashMap.put(
        StringTable.STR_POTTED_RED_MUSHROOM, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 7));
    hashMap.put(
        StringTable.STR_POTTED_BROWN_MUSHROOM, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 8));
    hashMap.put(
        StringTable.STR_POTTED_DEAD_BUSH, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 10));
    hashMap.put(StringTable.STR_POTTED_CACTUS, new BlockPresetEntry(StringTable.STR_FLOWER_POT, 9));
    hashMap.put(StringTable.STR_CARROTS, new BlockPresetEntry(StringTable.STR_CARROTS, 0));
    hashMap.put(StringTable.STR_POTATOES, new BlockPresetEntry(StringTable.STR_POTATOES, 0));
    hashMap.put(StringTable.STR_OAK_BUTTON, new BlockPresetEntry(StringTable.STR_WOODEN_BUTTON, 0));
    hashMap.put(StringTable.STR_SKELETON_SKULL, new BlockPresetEntry(StringTable.STR_SKULL, 0));
    hashMap.put(StringTable.STR_ANVIL, new BlockPresetEntry(StringTable.STR_ANVIL, 0));
    hashMap.put(StringTable.STR_CHIPPED_ANVIL, new BlockPresetEntry(StringTable.STR_ANVIL, 1));
    hashMap.put(StringTable.STR_DAMAGED_ANVIL, new BlockPresetEntry(StringTable.STR_ANVIL, 2));
    hashMap.put(
        StringTable.STR_TRAPPED_CHEST, new BlockPresetEntry(StringTable.STR_TRAPPED_CHEST, 0));
    hashMap.put(
        StringTable.protectedString107, new BlockPresetEntry(StringTable.protectedString107, 0));
    hashMap.put(
        StringTable.STR_HEAVY_WEIGHTED_PRESSURE_PLATE,
        new BlockPresetEntry(StringTable.STR_HEAVY_WEIGHTED_PRESSURE_PLATE, 0));
    hashMap.put(
        StringTable.STR_COMPARATOR, new BlockPresetEntry(StringTable.STR_UNPOWERED_REPEATER, 0));
    hashMap.put(
        StringTable.STR_DAYLIGHT_DETECTOR,
        new BlockPresetEntry(StringTable.STR_DAYLIGHT_DETECTOR, 0));
    hashMap.put(
        StringTable.STR_REDSTONE_BLOCK, new BlockPresetEntry(StringTable.STR_REDSTONE_BLOCK, 0));
    hashMap.put(
        StringTable.STR_NETHER_QUARTZ_ORE, new BlockPresetEntry(StringTable.STR_QUARTZ_ORE, 0));
    hashMap.put(StringTable.STR_HOPPER2, new BlockPresetEntry(StringTable.STR_HOPPER2, 0));
    hashMap.put(
        StringTable.STR_QUARTZ_BLOCK, new BlockPresetEntry(StringTable.STR_QUARTZ_BLOCK, 0));
    hashMap.put(
        StringTable.STR_CHISELED_QUARTZ_BLOCK,
        new BlockPresetEntry(StringTable.STR_QUARTZ_BLOCK, 1));
    hashMap.put(
        StringTable.STR_QUARTZ_PILLAR, new BlockPresetEntry(StringTable.STR_QUARTZ_BLOCK, 2));
    hashMap.put(
        StringTable.STR_QUARTZ_STAIRS, new BlockPresetEntry(StringTable.STR_QUARTZ_STAIRS, 0));
    hashMap.put(
        StringTable.STR_ACTIVATOR_RAIL, new BlockPresetEntry(StringTable.STR_ACTIVATOR_RAIL, 0));
    hashMap.put(StringTable.STR_DROPPER, new BlockPresetEntry(StringTable.STR_DROPPER, 0));
    hashMap.put(
        StringTable.STR_WHITE_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 0));
    hashMap.put(
        StringTable.STR_ORANGE_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 1));
    hashMap.put(
        StringTable.STR_MAGENTA_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 2));
    hashMap.put(
        StringTable.protectedString92,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 3));
    hashMap.put(
        StringTable.STR_YELLOW_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 4));
    hashMap.put(
        StringTable.protectedString119,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 5));
    hashMap.put(
        StringTable.STR_PINK_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 6));
    hashMap.put(
        StringTable.STR_GRAY_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 7));
    hashMap.put(
        StringTable.protectedString104,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 8));
    hashMap.put(
        StringTable.STR_CYAN_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 9));
    hashMap.put(
        StringTable.STR_PURPLE_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 10));
    hashMap.put(
        StringTable.STR_BLUE_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 11));
    hashMap.put(
        StringTable.STR_BROWN_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 12));
    hashMap.put(
        StringTable.protectedString56,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 13));
    hashMap.put(
        StringTable.STR_RED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 14));
    hashMap.put(
        StringTable.STR_BLACK_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 15));
    hashMap.put(
        StringTable.STR_WHITE_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 0));
    hashMap.put(
        StringTable.STR_ORANGE_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 1));
    hashMap.put(
        StringTable.STR_MAGENTA_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 2));
    hashMap.put(
        StringTable.protectedString91, new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 3));
    hashMap.put(
        StringTable.STR_YELLOW_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 4));
    hashMap.put(
        StringTable.protectedString118,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 5));
    hashMap.put(
        StringTable.STR_PINK_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 6));
    hashMap.put(
        StringTable.STR_GRAY_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 7));
    hashMap.put(
        StringTable.protectedString103,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 8));
    hashMap.put(
        StringTable.STR_CYAN_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 9));
    hashMap.put(
        StringTable.STR_PURPLE_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 10));
    hashMap.put(
        StringTable.protectedString45,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 11));
    hashMap.put(
        StringTable.STR_BROWN_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 12));
    hashMap.put(
        StringTable.STR_GREEN_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 13));
    hashMap.put(
        StringTable.STR_RED_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 14));
    hashMap.put(
        StringTable.STR_BLACK_STAINED_GLASS_PANE,
        new BlockPresetEntry(StringTable.STR_STAINED_GLASS_PANE, 15));
    hashMap.put(
        StringTable.STR_ACACIA_STAIRS, new BlockPresetEntry(StringTable.STR_ACACIA_STAIRS, 0));
    hashMap.put(
        StringTable.STR_DARK_OAK_STAIRS, new BlockPresetEntry(StringTable.STR_DARK_OAK_STAIRS, 0));
    hashMap.put(StringTable.STR_SLIME_BLOCK, new BlockPresetEntry(StringTable.STR_SLIME2, 0));
    hashMap.put(StringTable.STR_BARRIER, new BlockPresetEntry(StringTable.STR_BARRIER, 0));
    hashMap.put(
        StringTable.STR_IRON_TRAPDOOR, new BlockPresetEntry(StringTable.STR_IRON_TRAPDOOR, 0));
    hashMap.put(StringTable.STR_PRISMARINE, new BlockPresetEntry(StringTable.STR_PRISMARINE, 0));
    hashMap.put(
        StringTable.STR_PRISMARINE_BRICKS, new BlockPresetEntry(StringTable.STR_PRISMARINE, 1));
    hashMap.put(
        StringTable.STR_DARK_PRISMARINE, new BlockPresetEntry(StringTable.STR_PRISMARINE, 2));
    hashMap.put(StringTable.STR_SEA_LANTERN, new BlockPresetEntry(StringTable.STR_SEA_LANTERN, 0));
    hashMap.put(StringTable.STR_HAY_BLOCK, new BlockPresetEntry(StringTable.STR_HAY_BLOCK, 0));
    hashMap.put(StringTable.STR_WHITE_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 0));
    hashMap.put(StringTable.STR_ORANGE_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 1));
    hashMap.put(StringTable.STR_MAGENTA_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 2));
    hashMap.put(StringTable.protectedString85, new BlockPresetEntry(StringTable.STR_CARPET, 3));
    hashMap.put(StringTable.STR_YELLOW_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 4));
    hashMap.put(StringTable.protectedString112, new BlockPresetEntry(StringTable.STR_CARPET, 5));
    hashMap.put(StringTable.STR_PINK_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 6));
    hashMap.put(StringTable.STR_GRAY_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 7));
    hashMap.put(StringTable.protectedString97, new BlockPresetEntry(StringTable.STR_CARPET, 8));
    hashMap.put(StringTable.STR_CYAN_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 9));
    hashMap.put(StringTable.STR_PURPLE_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 10));
    hashMap.put(StringTable.STR_BLUE_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 11));
    hashMap.put(StringTable.STR_BROWN_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 12));
    hashMap.put(StringTable.STR_GREEN_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 13));
    hashMap.put(StringTable.STR_RED_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 14));
    hashMap.put(StringTable.STR_BLACK_CARPET, new BlockPresetEntry(StringTable.STR_CARPET, 15));
    hashMap.put(StringTable.STR_TERRACOTTA, new BlockPresetEntry(StringTable.STR_HARDENED_CLAY, 0));
    hashMap.put(StringTable.STR_COAL_BLOCK, new BlockPresetEntry(StringTable.STR_COAL_BLOCK, 0));
    hashMap.put(StringTable.STR_PACKED_ICE, new BlockPresetEntry(StringTable.STR_PACKED_ICE, 0));
    hashMap.put(StringTable.STR_SUNFLOWER, new BlockPresetEntry(StringTable.protectedString51, 0));
    hashMap.put(
        StringTable.protectedString108, new BlockPresetEntry(StringTable.protectedString51, 1));
    hashMap.put(StringTable.STR_ROSE_BUSH, new BlockPresetEntry(StringTable.protectedString51, 4));
    hashMap.put(StringTable.STR_PEONY, new BlockPresetEntry(StringTable.protectedString51, 5));
    hashMap.put(StringTable.STR_TALL_GRASS, new BlockPresetEntry(StringTable.protectedString51, 2));
    hashMap.put(
        StringTable.protectedString64, new BlockPresetEntry(StringTable.protectedString51, 3));
    hashMap.put(
        StringTable.STR_WHITE_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_ORANGE_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_MAGENTA_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.protectedString83, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_YELLOW_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.protectedString110, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_PINK_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_GRAY_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.protectedString95, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_CYAN_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_PURPLE_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_BLUE_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_BROWN_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_GREEN_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_RED_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_BLACK_BANNER, new BlockPresetEntry(StringTable.STR_STANDING_BANNER, 0));
    hashMap.put(
        StringTable.STR_WHITE_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_ORANGE_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_MAGENTA_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.protectedString93, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_YELLOW_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.protectedString120, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_PINK_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_GRAY_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.protectedString105, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_CYAN_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_PURPLE_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_BLUE_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_BROWN_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_GREEN_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_RED_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_BLACK_WALL_BANNER, new BlockPresetEntry(StringTable.STR_WALL_BANNER, 0));
    hashMap.put(
        StringTable.STR_RED_SANDSTONE, new BlockPresetEntry(StringTable.STR_RED_SANDSTONE, 0));
    hashMap.put(
        StringTable.STR_CHISELED_RED_SANDSTONE,
        new BlockPresetEntry(StringTable.STR_RED_SANDSTONE, 1));
    hashMap.put(
        StringTable.STR_CUT_RED_SANDSTONE, new BlockPresetEntry(StringTable.STR_RED_SANDSTONE, 2));
    hashMap.put(
        StringTable.STR_RED_SANDSTONE_STAIRS,
        new BlockPresetEntry(StringTable.STR_RED_SANDSTONE_STAIRS, 0));
    hashMap.put(StringTable.STR_OAK_SLAB, new BlockPresetEntry(StringTable.STR_WOODEN_SLAB, 0));
    hashMap.put(StringTable.STR_SPRUCE_SLAB, new BlockPresetEntry(StringTable.STR_WOODEN_SLAB, 1));
    hashMap.put(StringTable.STR_BIRCH_SLAB, new BlockPresetEntry(StringTable.STR_WOODEN_SLAB, 2));
    hashMap.put(StringTable.STR_JUNGLE_SLAB, new BlockPresetEntry(StringTable.STR_WOODEN_SLAB, 3));
    hashMap.put(StringTable.STR_ACACIA_SLAB, new BlockPresetEntry(StringTable.STR_WOODEN_SLAB, 4));
    hashMap.put(
        StringTable.STR_DARK_OAK_SLAB, new BlockPresetEntry(StringTable.STR_WOODEN_SLAB, 5));
    hashMap.put(StringTable.STR_STONE_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 0));
    hashMap.put(
        StringTable.STR_SANDSTONE_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 1));
    hashMap.put(
        StringTable.STR_PETRIFIED_OAK_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 2));
    hashMap.put(
        StringTable.STR_COBBLESTONE_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 3));
    hashMap.put(StringTable.STR_BRICK_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 4));
    hashMap.put(
        StringTable.STR_STONE_BRICK_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 5));
    hashMap.put(
        StringTable.STR_NETHER_BRICK_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 6));
    hashMap.put(StringTable.STR_QUARTZ_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB, 7));
    hashMap.put(
        StringTable.STR_RED_SANDSTONE_SLAB, new BlockPresetEntry(StringTable.STR_STONE_SLAB2, 0));
    hashMap.put(StringTable.STR_PURPUR_SLAB, new BlockPresetEntry(StringTable.STR_PURPUR_SLAB, 0));
    hashMap.put(
        StringTable.STR_SMOOTH_STONE, new BlockPresetEntry(StringTable.STR_DOUBLE_STONE_SLAB, 0));
    hashMap.put(
        StringTable.STR_SMOOTH_SANDSTONE,
        new BlockPresetEntry(StringTable.STR_DOUBLE_STONE_SLAB, 1));
    hashMap.put(
        StringTable.STR_SMOOTH_QUARTZ, new BlockPresetEntry(StringTable.STR_DOUBLE_STONE_SLAB, 7));
    hashMap.put(
        StringTable.STR_SMOOTH_RED_SANDSTONE,
        new BlockPresetEntry(StringTable.STR_DOUBLE_STONE_SLAB2, 0));
    hashMap.put(
        StringTable.STR_SPRUCE_FENCE_GATE,
        new BlockPresetEntry(StringTable.STR_SPRUCE_FENCE_GATE, 0));
    hashMap.put(
        StringTable.STR_BIRCH_FENCE_GATE,
        new BlockPresetEntry(StringTable.STR_BIRCH_FENCE_GATE, 0));
    hashMap.put(
        StringTable.STR_JUNGLE_FENCE_GATE,
        new BlockPresetEntry(StringTable.STR_JUNGLE_FENCE_GATE, 0));
    hashMap.put(
        StringTable.STR_ACACIA_FENCE_GATE,
        new BlockPresetEntry(StringTable.STR_ACACIA_FENCE_GATE, 0));
    hashMap.put(
        StringTable.STR_DARK_OAK_FENCE_GATE,
        new BlockPresetEntry(StringTable.STR_DARK_OAK_FENCE_GATE, 0));
    hashMap.put(
        StringTable.STR_SPRUCE_FENCE, new BlockPresetEntry(StringTable.STR_SPRUCE_FENCE, 0));
    hashMap.put(StringTable.STR_BIRCH_FENCE, new BlockPresetEntry(StringTable.STR_BIRCH_FENCE, 0));
    hashMap.put(
        StringTable.STR_JUNGLE_FENCE, new BlockPresetEntry(StringTable.STR_JUNGLE_FENCE, 0));
    hashMap.put(
        StringTable.STR_ACACIA_FENCE, new BlockPresetEntry(StringTable.STR_ACACIA_FENCE, 0));
    hashMap.put(
        StringTable.STR_DARK_OAK_FENCE, new BlockPresetEntry(StringTable.STR_DARK_OAK_FENCE, 0));
    hashMap.put(StringTable.STR_SPRUCE_DOOR, new BlockPresetEntry(StringTable.STR_SPRUCE_DOOR, 0));
    hashMap.put(StringTable.STR_BIRCH_DOOR, new BlockPresetEntry(StringTable.STR_BIRCH_DOOR, 0));
    hashMap.put(StringTable.STR_JUNGLE_DOOR, new BlockPresetEntry(StringTable.STR_JUNGLE_DOOR, 0));
    hashMap.put(StringTable.STR_ACACIA_DOOR, new BlockPresetEntry(StringTable.STR_ACACIA_DOOR, 0));
    hashMap.put(
        StringTable.STR_DARK_OAK_DOOR, new BlockPresetEntry(StringTable.STR_DARK_OAK_DOOR, 0));
    hashMap.put(StringTable.STR_END_ROD, new BlockPresetEntry(StringTable.STR_END_ROD, 0));
    hashMap.put(
        StringTable.protectedString46, new BlockPresetEntry(StringTable.protectedString46, 0));
    hashMap.put(
        StringTable.STR_CHORUS_FLOWER, new BlockPresetEntry(StringTable.STR_CHORUS_FLOWER, 0));
    hashMap.put(
        StringTable.STR_PURPUR_BLOCK, new BlockPresetEntry(StringTable.STR_PURPUR_BLOCK, 0));
    hashMap.put(
        StringTable.STR_PURPUR_PILLAR, new BlockPresetEntry(StringTable.STR_PURPUR_PILLAR, 0));
    hashMap.put(
        StringTable.STR_PURPUR_STAIRS, new BlockPresetEntry(StringTable.STR_PURPUR_STAIRS, 0));
    hashMap.put(
        StringTable.STR_END_STONE_BRICKS, new BlockPresetEntry(StringTable.STR_END_BRICKS, 0));
    hashMap.put(StringTable.STR_BEETROOTS, new BlockPresetEntry(StringTable.STR_BEETROOTS, 0));
    hashMap.put(StringTable.STR_GRASS_PATH, new BlockPresetEntry(StringTable.STR_GRASS_PATH, 0));
    hashMap.put(StringTable.STR_END_GATEWAY, new BlockPresetEntry(StringTable.STR_END_GATEWAY, 0));
    hashMap.put(
        StringTable.STR_REPEATING_COMMAND_BLOCK,
        new BlockPresetEntry(StringTable.STR_REPEATING_COMMAND_BLOCK, 0));
    hashMap.put(
        StringTable.STR_CHAIN_COMMAND_BLOCK,
        new BlockPresetEntry(StringTable.STR_CHAIN_COMMAND_BLOCK, 0));
    hashMap.put(StringTable.STR_FROSTED_ICE, new BlockPresetEntry(StringTable.STR_FROSTED_ICE, 0));
    hashMap.put(StringTable.STR_MAGMA_BLOCK, new BlockPresetEntry(StringTable.STR_MAGMA, 0));
    hashMap.put(
        StringTable.STR_NETHER_WART_BLOCK,
        new BlockPresetEntry(StringTable.STR_NETHER_WART_BLOCK, 0));
    hashMap.put(
        StringTable.STR_RED_NETHER_BRICKS,
        new BlockPresetEntry(StringTable.STR_RED_NETHER_BRICK, 0));
    hashMap.put(StringTable.STR_BONE_BLOCK, new BlockPresetEntry(StringTable.STR_BONE_BLOCK, 0));
    hashMap.put(
        StringTable.STR_STRUCTURE_VOID, new BlockPresetEntry(StringTable.STR_STRUCTURE_VOID, 0));
    hashMap.put(StringTable.STR_OBSERVER, new BlockPresetEntry(StringTable.STR_OBSERVER, 0));
    hashMap.put(
        StringTable.STR_SHULKER_BOX, new BlockPresetEntry(StringTable.STR_WHITE_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_WHITE_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_WHITE_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_ORANGE_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_ORANGE_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_MAGENTA_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_MAGENTA_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.protectedString89, new BlockPresetEntry(StringTable.protectedString89, 0));
    hashMap.put(
        StringTable.STR_YELLOW_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_YELLOW_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.protectedString116, new BlockPresetEntry(StringTable.protectedString116, 0));
    hashMap.put(
        StringTable.STR_PINK_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_PINK_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_GRAY_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_GRAY_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.protectedString101,
        new BlockPresetEntry(StringTable.STR_SILVER_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_CYAN_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_CYAN_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_PURPLE_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_PURPLE_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_BLUE_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_BLUE_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_BROWN_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_BROWN_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_GREEN_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_GREEN_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_RED_SHULKER_BOX, new BlockPresetEntry(StringTable.STR_RED_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_BLACK_SHULKER_BOX,
        new BlockPresetEntry(StringTable.STR_BLACK_SHULKER_BOX, 0));
    hashMap.put(
        StringTable.STR_WHITE_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 0));
    hashMap.put(
        StringTable.STR_ORANGE_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 1));
    hashMap.put(
        StringTable.STR_MAGENTA_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 2));
    hashMap.put(
        StringTable.protectedString88,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, -1));
    hashMap.put(
        StringTable.STR_YELLOW_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 4));
    hashMap.put(
        StringTable.protectedString115,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 5));
    hashMap.put(
        StringTable.STR_PINK_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 6));
    hashMap.put(
        StringTable.STR_GRAY_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 7));
    hashMap.put(
        StringTable.protectedString100,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, -1));
    hashMap.put(
        StringTable.STR_CYAN_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 9));
    hashMap.put(
        StringTable.STR_PURPLE_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 10));
    hashMap.put(
        StringTable.STR_BLUE_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 11));
    hashMap.put(
        StringTable.STR_BROWN_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 12));
    hashMap.put(
        StringTable.STR_GREEN_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 13));
    hashMap.put(
        StringTable.STR_RED_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 14));
    hashMap.put(
        StringTable.STR_BLACK_GLAZED_TERRACOTTA,
        new BlockPresetEntry(StringTable.STR_STAINED_HARDENED_CLAY, 15));
    hashMap.put(StringTable.STR_WHITE_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 0));
    hashMap.put(StringTable.STR_ORANGE_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 1));
    hashMap.put(
        StringTable.STR_MAGENTA_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 2));
    hashMap.put(StringTable.protectedString86, new BlockPresetEntry(StringTable.STR_CONCRETE, 3));
    hashMap.put(StringTable.STR_YELLOW_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 4));
    hashMap.put(StringTable.protectedString113, new BlockPresetEntry(StringTable.STR_CONCRETE, 5));
    hashMap.put(StringTable.STR_PINK_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 6));
    hashMap.put(StringTable.STR_GRAY_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 7));
    hashMap.put(StringTable.protectedString98, new BlockPresetEntry(StringTable.STR_CONCRETE, 8));
    hashMap.put(StringTable.STR_CYAN_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 9));
    hashMap.put(
        StringTable.STR_PURPLE_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 10));
    hashMap.put(StringTable.STR_BLUE_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 11));
    hashMap.put(StringTable.STR_BROWN_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 12));
    hashMap.put(StringTable.STR_GREEN_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 13));
    hashMap.put(StringTable.STR_RED_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 14));
    hashMap.put(StringTable.STR_BLACK_CONCRETE, new BlockPresetEntry(StringTable.STR_CONCRETE, 15));
    hashMap.put(
        StringTable.STR_WHITE_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 0));
    hashMap.put(
        StringTable.STR_ORANGE_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 1));
    hashMap.put(
        StringTable.STR_MAGENTA_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 2));
    hashMap.put(
        StringTable.protectedString87, new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 3));
    hashMap.put(
        StringTable.STR_YELLOW_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 4));
    hashMap.put(
        StringTable.protectedString114, new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 5));
    hashMap.put(
        StringTable.STR_PINK_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 6));
    hashMap.put(
        StringTable.STR_GRAY_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 7));
    hashMap.put(
        StringTable.protectedString99, new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 8));
    hashMap.put(
        StringTable.STR_CYAN_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 9));
    hashMap.put(
        StringTable.STR_PURPLE_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 10));
    hashMap.put(
        StringTable.STR_BLUE_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 11));
    hashMap.put(
        StringTable.STR_BROWN_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 12));
    hashMap.put(
        StringTable.STR_GREEN_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 13));
    hashMap.put(
        StringTable.STR_RED_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 14));
    hashMap.put(
        StringTable.STR_BLACK_CONCRETE_POWDER,
        new BlockPresetEntry(StringTable.STR_CONCRETE_POWDER, 15));
    hashMap.put(
        StringTable.STR_STRUCTURE_BLOCK, new BlockPresetEntry(StringTable.STR_STRUCTURE_BLOCK, 0));
    Iterator iterator = hashMap.entrySet().iterator();

    while (iterator.hasNext()) {
      Entry item;
      ProtectedString key = (ProtectedString) (item = (Entry) iterator.next()).getKey();
      BlockPresetEntry value = (BlockPresetEntry) item.getValue();
      hashMap2.put(value, key);
    }
  }

  public static BlockPresetEntry createBlockPresetEntry(ProtectedString text, int intValue) {
    if (intValue < 0) {
      intValue = 0;
    }

    if (text.matchesProtectedCharSeque(StringTable.STR_PISTON_HEAD)) {
      return new BlockPresetEntry(StringTable.STR_PISTON_HEAD, intValue);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_UNPOWERED_REPEATER)) {
      return new BlockPresetEntry(StringTable.STR_REPEATER, 0);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_POWERED_REPEATER)) {
      return new BlockPresetEntry(StringTable.STR_REPEATER, 1);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_UNPOWERED_COMPARATOR)) {
      return new BlockPresetEntry(StringTable.STR_REPEATER, 0);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_POWERED_COMPARATOR)) {
      return new BlockPresetEntry(StringTable.STR_COMPARATOR, 1);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_BROWN_MUSHROOM_BLOCK)) {
      return new BlockPresetEntry(StringTable.STR_BROWN_MUSHROOM_BLOCK, intValue);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_RED_MUSHROOM_BLOCK)) {
      return new BlockPresetEntry(StringTable.STR_RED_MUSHROOM_BLOCK, intValue);
    } else {
      if (text.matchesProtectedCharSeque(StringTable.STR_QUARTZ_BLOCK) && intValue >= 3) {
        intValue = 2;
      }

      ProtectedString text2;
      return (text2 = (ProtectedString) hashMap2.get(new BlockPresetEntry(text, intValue))) != null
          ? new BlockPresetEntry(text2, 0)
          : new BlockPresetEntry(text, intValue);
    }
  }

  public static BlockPresetEntry computeBlockPresetEntry(ProtectedString text, int intValue) {
    if (text.matchesProtectedCharSeque(StringTable.STR_PISTON_HEAD)) {
      return new BlockPresetEntry(StringTable.STR_PISTON_HEAD, intValue);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_REPEATER)) {
      return intValue == 0
          ? new BlockPresetEntry(StringTable.STR_UNPOWERED_REPEATER, 0)
          : new BlockPresetEntry(StringTable.STR_POWERED_REPEATER, 0);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_COMPARATOR)) {
      return intValue == 0
          ? new BlockPresetEntry(StringTable.STR_UNPOWERED_REPEATER, 0)
          : new BlockPresetEntry(StringTable.STR_POWERED_COMPARATOR, 0);
    } else if (text.matchesProtectedCharSeque(StringTable.STR_BROWN_MUSHROOM_BLOCK)) {
      return new BlockPresetEntry(StringTable.STR_BROWN_MUSHROOM_BLOCK, intValue);
    } else {
      return text.matchesProtectedCharSeque(StringTable.STR_RED_MUSHROOM_BLOCK)
          ? new BlockPresetEntry(StringTable.STR_RED_MUSHROOM_BLOCK, intValue)
          : (BlockPresetEntry) hashMap.get(text);
    }
  }
}
