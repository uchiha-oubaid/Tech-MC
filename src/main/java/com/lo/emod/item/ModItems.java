package com.lo.emod.item;

import com.lo.emod.EverythingMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    private <T extends Item> T registerModItems(String name, T item) {
        return Registry.register(Registries.ITEM, Identifier.of(EverythingMod.MOD_ID, name), item);
    }

    public static void onItemInitialize() {
        EverythingMod.LOGGER.info("Registering mod items...");
    }
}
