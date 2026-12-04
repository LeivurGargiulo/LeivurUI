# LeivurUI

A shared GUI/UX library for Leivur's Minecraft mods (Fabric, Minecraft 26.3). Client-side only.

**Report issues to:** https://github.com/LeivurGargiulo/LeivurUI/issues

Thin layer over the vanilla widgets: a theme, layout helpers, reusable widgets, config screens, list/manager screens, dialogs and container overlays, all built from the GUI patterns repeated across the mods.

## Status
Phase 5 done (ContainerOverlay, SlotGrid, shared container-screen accessor). Toasts, tooltips and accessibility land next. See [docs/PLAN.md](docs/PLAN.md).

## Layout
- `src/` is the library mod (`leivurui`).
- `demo/` is a dev-only mod (`leivurui-demo`) with a component gallery. Press `G` in game to open it.

## Build
```
./gradlew build test
```
Requires Java 25.

## License
MIT
