# Changelog

## 0.1.9
- `environment` is `*` so mods that run on servers too (ChestToShulker, StashRange) can `depends` on it. The entrypoint and the mixins stay client-only; nothing of the library runs on a dedicated server.

## 0.1.8
- `LeivurScreen.drawsTitle()`: screens with their own header can turn the title off.

## 0.1.7
- Added `ConfigBuilder.decimal(...)`: a decimal number box with a range.

## 0.1.6
- Text: list and item picker search boxes said "Search options..."; now "Search...".
- `ListScreen.Builder.emptyText(...)`.

## 0.1.5
- Text: "Cancel select" is "Stop selecting".

## 0.1.4
- `ListScreen.shownItems()`.

## 0.1.3
- `ListScreen`: footer buttons wrap onto several rows (`extrasPerRow`), `sortState` (initial sort + callback), and filters whose choices are re-read on every build (`filter(label, supplier)`).

## 0.1.2
- Added `ConfigBuilder.integer(...)`: a number box with a range (needed by the mod migrations).

## 0.1.1
Bug sweep.
- Fixed: left click did nothing in `ListView`, `Table` and `Tree`, and a left click in `SearchBox` cleared the text. They compared the mouse button with `0`, but left click is `1` in MC 26.x.
- Fixed: dialogs (`ConfirmDialog`, `ChoiceDialog`, `TextPrompt`), `Dropdown` and `ColorPicker` no longer pull the parent back over a screen that their callback opened.
- Fixed: `Widgets.cycle` crashed on an empty value list.
- Fixed: `Selection.keys()` lost insertion order.
- Fixed: `Hsv.formatHex` depended on the default locale.
- Demo: the key category now has a name.

## 0.1.0
First release.
