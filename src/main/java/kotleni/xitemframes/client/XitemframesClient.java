package kotleni.xitemframes.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class XitemframesClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseEntityCallback.EVENT.register(new UseEntityCallback() {
            @Override
            public ActionResult interact(PlayerEntity playerEntity, World world, Hand hand, Entity entity, @Nullable EntityHitResult entityHitResult) {
                if(world.isClient() && entity instanceof ItemFrameEntity && !playerEntity.isSneaking()) {
                    BlockPos blockPos = ((ItemFrameEntity) entity).getAttachedBlockPos();
                    Direction blockFace = entity.getHorizontalFacing().getOpposite();

                    BlockHitResult blockHitResult = new BlockHitResult(
                            entityHitResult.getPos().add(blockFace.getDoubleVector()),
                            blockFace,
                            blockPos.add(blockFace.getVector()),
                            false
                    );

                    ClientPlayerInteractionManager interactionManager = MinecraftClient.getInstance().interactionManager;
                    if(interactionManager != null) {
                        interactionManager.interactBlock(MinecraftClient.getInstance().player, hand, blockHitResult);
                    }

                    playerEntity.swingHand(hand);
                    return ActionResult.CONSUME;
                }
                return ActionResult.PASS;
            }
        });
    }
}
