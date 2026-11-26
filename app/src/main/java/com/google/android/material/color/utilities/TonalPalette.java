package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes2.dex */
public final class TonalPalette {
    java.util.Map<java.lang.Integer, java.lang.Integer> cache = new java.util.HashMap();
    double chroma;
    double hue;
    com.google.android.material.color.utilities.Hct keyColor;

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public com.google.android.material.color.utilities.Hct getKeyColor() {
        return this.keyColor;
    }

    public static com.google.android.material.color.utilities.TonalPalette fromInt(int i) {
        return fromHct(com.google.android.material.color.utilities.Hct.fromInt(i));
    }

    public static com.google.android.material.color.utilities.TonalPalette fromHct(com.google.android.material.color.utilities.Hct hct) {
        return new com.google.android.material.color.utilities.TonalPalette(hct.getHue(), hct.getChroma(), hct);
    }

    public static com.google.android.material.color.utilities.TonalPalette fromHueAndChroma(double d, double d2) {
        return new com.google.android.material.color.utilities.TonalPalette(d, d2, createKeyColor(d, d2));
    }

    private TonalPalette(double d, double d2, com.google.android.material.color.utilities.Hct hct) {
        this.hue = d;
        this.chroma = d2;
        this.keyColor = hct;
    }

    private static com.google.android.material.color.utilities.Hct createKeyColor(double d, double d2) {
        com.google.android.material.color.utilities.Hct hctFrom = com.google.android.material.color.utilities.Hct.from(d, d2, 50.0d);
        com.google.android.material.color.utilities.Hct hct = hctFrom;
        double dAbs = java.lang.Math.abs(hctFrom.getChroma() - d2);
        for (double d3 = 1.0d; d3 < 50.0d && java.lang.Math.round(d2) != java.lang.Math.round(hct.getChroma()); d3 += 1.0d) {
            com.google.android.material.color.utilities.Hct hctFrom2 = com.google.android.material.color.utilities.Hct.from(d, d2, 50.0d + d3);
            double dAbs2 = java.lang.Math.abs(hctFrom2.getChroma() - d2);
            if (dAbs2 < dAbs) {
                hct = hctFrom2;
                dAbs = dAbs2;
            }
            com.google.android.material.color.utilities.Hct hctFrom3 = com.google.android.material.color.utilities.Hct.from(d, d2, 50.0d - d3);
            double dAbs3 = java.lang.Math.abs(hctFrom3.getChroma() - d2);
            if (dAbs3 < dAbs) {
                hct = hctFrom3;
                dAbs = dAbs3;
            }
        }
        return hct;
    }

    public int tone(int i) {
        java.lang.Integer numValueOf = this.cache.get(java.lang.Integer.valueOf(i));
        if (numValueOf == null) {
            numValueOf = java.lang.Integer.valueOf(com.google.android.material.color.utilities.Hct.from(this.hue, this.chroma, i).toInt());
            this.cache.put(java.lang.Integer.valueOf(i), numValueOf);
        }
        return numValueOf.intValue();
    }

    public com.google.android.material.color.utilities.Hct getHct(double d) {
        return com.google.android.material.color.utilities.Hct.from(this.hue, this.chroma, d);
    }
}
