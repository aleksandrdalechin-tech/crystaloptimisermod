package com.crystaloptimiser;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class CrystalOptimiserClient implements ClientModInitializer {

	// Held (not toggled) - true for as long as V is physically down.
	public static KeyBinding RENDER_KEY;

	@Override
	public void onInitializeClient() {
		RENDER_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.crystaloptimiser.toggle",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_V,
				"category.crystaloptimiser"
		));
	}
}
