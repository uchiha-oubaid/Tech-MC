package com.lo.emod.block;

import com.lo.emod.EverythingMod;
import com.lo.emod.block.custom.DeviceComputerBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block DEVICE_COMPUTER = registerBlock("device_computer",
            new DeviceComputerBlock(AbstractBlock.Settings.create().nonOpaque()));

    private static Block registerBlockWithoutBlockItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(EverythingMod.MOD_ID, name), block);
    }

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(EverythingMod.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(EverythingMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void onBlockInitialize() {
        EverythingMod.LOGGER.info("Registering mod blocks...");
    }
}
