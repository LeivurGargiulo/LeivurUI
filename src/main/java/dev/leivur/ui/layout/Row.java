package dev.leivur.ui.layout;

import java.util.ArrayList;
import java.util.List;

/** Horizontal splits of an area. Leftover pixels from rounding go to the last cell so the row always fills the width. */
public final class Row {
    private Row() {
    }

    /** {@code n} equal cells separated by {@code gap}. */
    public static List<Rect> split(Rect area, int n, int gap) {
        int[] weights = new int[n];
        java.util.Arrays.fill(weights, 1);
        return weighted(area, gap, weights);
    }

    /** Cells proportional to {@code weights} (each must be positive). */
    public static List<Rect> weighted(Rect area, int gap, int... weights) {
        int n = weights.length;
        List<Rect> out = new ArrayList<>(n);
        if (n == 0) return out;
        int total = 0;
        for (int w : weights) {
            if (w <= 0) throw new IllegalArgumentException("weights must be positive");
            total += w;
        }
        int usable = Math.max(0, area.w() - gap * (n - 1));
        int x = area.x();
        int used = 0;
        for (int i = 0; i < n; i++) {
            int w = i == n - 1 ? usable - used : usable * weights[i] / total;
            out.add(new Rect(x, area.y(), w, area.h()));
            used += w;
            x += w + gap;
        }
        return out;
    }
}
