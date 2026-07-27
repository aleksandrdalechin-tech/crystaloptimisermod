# Crystal Optimiser

A tiny Fabric client mod for Minecraft 1.21.1.

**Hold V** (rebindable in Esc → Options → Controls → Key Binds, under the
"Crystal Optimiser" category at the bottom of the list) and every item lying
on the ground renders as a spinning Totem of Undying instead of its real
model. Release the key and everything looks normal again. Mobs, players, and
anything not an on-ground item are untouched.

## Requirements

- Minecraft 1.21.1
- Fabric Loader 0.16.9+
- Fabric API (matching 1.21.1)
- Java 21

## Building

Via GitHub Actions: push this folder to a GitHub repo, the included workflow
in `.github/workflows/build.yml` builds it automatically — grab the jar from
the "Artifacts" section of the finished Actions run.

Locally: `./gradlew build`, jar appears in `build/libs/`.

## Notes

- Change the key: edit `GLFW.GLFW_KEY_V` in `CrystalOptimiserClient.java`.
- Change the model: swap `Items.TOTEM_OF_UNDYING` in
  `EntityRenderDispatcherMixin.java`.
- If you play on a server with a modlist policy, check their rules before
  joining with any client mod, renamed or not — server admins can usually
  still see exactly which mods are installed regardless of display name.
