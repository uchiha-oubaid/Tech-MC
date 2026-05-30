package com.lo.emod.block.entity;

import com.lo.emod.EverythingMod;
import com.lo.emod.block.ModBlocks;
import com.lo.emod.block.entity.custom.DeviceComputerBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static final BlockEntityType<DeviceComputerBlockEntity> DEVICE_COMPUTER_BE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(EverythingMod.MOD_ID, "device_computer_pe"),
                    BlockEntityType.Builder.create(DeviceComputerBlockEntity::new, ModBlocks.DEVICE_COMPUTER).build(null));

    public static void onBlockEntityInitialize() {
        EverythingMod.LOGGER.info("Registering mod block entities...");
    }
}
