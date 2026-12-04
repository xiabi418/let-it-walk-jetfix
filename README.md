# Jet Foot Mobile Fix (`jetfix`)

A **standalone NeoForge 1.21.1 addon** for the mod **Let it Walk!** (`let_it_walk`).
It does **not** modify the original jar — two Mixins intercept the mod at runtime.

## What it does

| Target | Original behaviour | After this mod |
|---|---|---|
| `dev.letitwalk.client.JetFlame.render` | Custom translucent flame mesh + Veil deferred point light | Cancelled; spawns vanilla `FLAME` + `SMOKE` torch particles at the nozzle |
| `dev.letitwalk.client.JetGlow.keep` | Registers a Veil `PointLightData` (radius 12), enables G-buffers, forces the voxel shadow texture | Cancelled (full no-op) |

The Veil deferred-lighting path was the main FPS killer on mobile (PojavLauncher).
Torch particles are the same cheap particles a vanilla torch emits.

## Install

1. Keep the **original** `let_it_walk-0.1.5.jar` in `mods/`.
2. Put `jetfix-1.0.0.jar` in `mods/`.
3. Requirements: NeoForge 1.21.1, Let it Walk!, Sable (Veil is optional — the fix is
   harmless whether Veil is installed or not).

Works alongside the pre-patched `let_it_walk-0.1.5-fixed.jar` too (the mixin simply
takes over), but the intended combo is **original jar + this addon**.

## Build

```bash
./build.sh            # uses JDK 21 (set JDK=/path/to/jdk if needed)
# -> build/jetfix-1.0.0.jar
```

The build compiles against tiny compile-only stubs in `stubs/` (never packaged)
and the Mixin annotation library in `libs/`. Runtime classes come from Minecraft
and the original mod. NeoForge 1.21.1 runs on Mojang mappings, so the mixins use
`net.minecraft.*` names directly and `remap = false` for the `dev.letitwalk.*` targets.

## Source layout

```
src/main/java/xiabi/jetfix/JetFixMod.java              # @Mod("jetfix") dummy entrypoint
src/main/java/xiabi/jetfix/mixin/JetFlameMixin.java    # replaces flame with particles
src/main/java/xiabi/jetfix/mixin/JetGlowMixin.java     # kills Veil point light
src/main/resources/META-INF/neoforge.mods.toml
src/main/resources/mixins.jetfix.json
stubs/                                               # compile-only MC stubs
build.sh
```
