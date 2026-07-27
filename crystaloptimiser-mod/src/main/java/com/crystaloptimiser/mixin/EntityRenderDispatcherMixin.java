package com.crystaloptimiser.mixin;

import com.crystaloptimiser.CrystalOptimiserClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.item.ItemDisplayContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Intercepts entity rendering. When the Totem Vision key is held, any
 * ItemEntity (an item lying on the ground) is drawn as a spinning
 * Totem of Undying instead of its real item model. Everything else
 * (mobs, players, etc.) renders normally.
 */
@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

	private static final ItemStack TOTEM_STACK = new ItemStack(Items.TOTEM_OF_UNDYING);

	@Inject(
			method = "render(Lnet/minecraft/entity/Entity;DDDFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
			at = @At("HEAD"),
			cancellable = true
	)
	private <E extends Entity> void crystaloptimiser$replaceGroundItems(
			E entity,
			double x, double y, double z,
			float tickProgress,
			MatrixStack matrices,
			VertexConsumerProvider vertexConsumers,
			int light,
			CallbackInfo ci
	) {
		if (!(entity instanceof ItemEntity) || CrystalOptimiserClient.RENDER_KEY == null
				|| !CrystalOptimiserClient.RENDER_KEY.isPressed()) {
			return;
		}

		matrices.push();
		matrices.translate(x, y + 0.25, z);

		// Slow spin so it still reads as a "dropped item" rather than a static prop.
		float rotationDegrees = (entity.age + tickProgress) * 3.0F;
		matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotationDegrees));

		MinecraftClient client = MinecraftClient.getInstance();
		client.getItemRenderer().renderItem(
				TOTEM_STACK,
				ItemDisplayContext.GROUND,
				light,
				OverlayTexture.DEFAULT_UV,
				matrices,
				vertexConsumers,
				entity.getWorld(),
				entity.getId()
		);

		matrices.pop();
		ci.cancel();
	}
}
