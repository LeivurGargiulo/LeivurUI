# Themes

A `Theme` is a `Palette` (colors) plus spacing metrics (`buttonHeight`, `gap`, `margin`, `rowHeight`,
`maxContentWidth`, `minContentWidth`). Components read `ThemeRegistry.current()` every frame, so switching is instant.
Two themes ship: `dark` (the OpenWaypoints look, default) and `light`.

## Switching

```java
ThemeRegistry.select("light");   // false if the id is unknown
ThemeRegistry.cycle();           // next registered theme
ThemeRegistry.current();
```

## Making a theme

```java
// 1. Just a different accent
Theme green = Theme.DARK.withPalette("green", Palette.DARK.withAccent(0xFF4CAF50));

// 2. A full custom palette
Palette p = new Palette(
        /* text */ 0xFFEDEDED, /* textMuted */ 0xFFAAAAAA, /* textDim */ 0xFF777777, /* title */ 0xFFFFFFFF,
        /* panel */ 0xFF1A1A22, /* panelAlt */ 0xFF24242E, /* popupFill */ 0xF0101018, /* popupBorder */ 0xFF5A5A70,
        /* backdrop */ 0xA0000000, /* rowHover */ 0xFF30303C, /* rowSelected */ 0xFF3A4A70,
        /* accent */ 0xFF5599FF, /* positive */ 0xFF55CC66, /* negative */ 0xFFE05050, /* warning */ 0xFFE0B040);
Theme mine = Theme.DARK.withPalette("mine", p).withMaxContentWidth(360);

ThemeRegistry.register(mine);
ThemeRegistry.select("mine");
```
Register from your client init. Colors are ARGB ints. `Colors` has `withAlpha`, `mix`, `lighten`, `darken` to derive
shades.

## Guidelines

- Keep `text` against `panel` at a contrast ratio of 4.5 or better; the accent should read on both `panel` and `panelAlt`.
- Do not carry meaning in color alone (the library adds symbols to toasts and tooltips for that reason).
- Do not hardcode colors in your screens: take them from `ThemeRegistry.current().palette()`.
