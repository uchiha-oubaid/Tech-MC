package com.lo.emod.block.custom;

import com.lo.emod.block.entity.custom.DeviceComputerBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class DeviceComputerBlock extends BlockWithEntity implements BlockEntityProvider {
    public static final MapCodec<DeviceComputerBlock> CODEC =
            DeviceComputerBlock.createCodec(DeviceComputerBlock::new);

    public DeviceComputerBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new DeviceComputerBlockEntity(pos, state);
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL; // it's visible
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {

        // I'm dump I thought stack was the blockEntity stack not the player :D

        if (world.getBlockEntity(pos) instanceof DeviceComputerBlockEntity deviceComputerBlockEntity) {
            if (!stack.isEmpty() && deviceComputerBlockEntity.isEmpty()) {
                deviceComputerBlockEntity.setStack(0, stack.copyWithCount(1));
                stack.decrement(1);
                deviceComputerBlockEntity.markDirty();
                world.updateListeners(pos, state, state, 0);
            }else if (stack.isEmpty() && !deviceComputerBlockEntity.isEmpty() && player.isSneaking()){
                ItemStack beStack = deviceComputerBlockEntity.getStack(0);
                player.setStackInHand(Hand.MAIN_HAND, beStack);
                deviceComputerBlockEntity.clear();
                deviceComputerBlockEntity.markDirty();
                world.updateListeners(pos, state, state, 0);
            }
        }
        return ItemActionResult.SUCCESS;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        boolean raining = world.isRaining();
        world.getLevelProperties().setRaining(!raining); // for testing
        return ActionResult.SUCCESS;
    }
}
