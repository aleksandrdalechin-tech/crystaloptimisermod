package com.crystaloptimiser;

import net.fabricmc.api.ModInitializer;

public class CrystalOptimiserMod implements ModInitializer {
	public static final String MOD_ID = "crystaloptimiser";

	@Override
	public void onInitialize() {
		// This mod is purely a client-side visual effect, so there's
		// nothing to do on the logical server / common side.
	}
}
