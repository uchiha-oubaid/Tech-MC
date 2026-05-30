package com.lo.emod.item;

import com.lo.emod.EverythingMod;
import com.lo.emod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup MOD_ITEM_GROUP =
            Registry.register(Registries.ITEM_GROUP, Identifier.of(EverythingMod.MOD_ID,
                    "cobble_item_group"), FabricItemGroup.builder()
                    .icon(() -> new ItemStack(Items.ACACIA_DOOR))
                    .displayName(Text.literal("Mod Groups"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.DEVICE_COMPUTER);
                    }).build());

    public static void onItemGroupsInitialize() {
        EverythingMod.LOGGER.info("Registering mod Item Groups...");
    }
}
