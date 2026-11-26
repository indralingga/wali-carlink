package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes2.dex */
public class Blend {
    private Blend() {
    }

    public static int harmonize(int i, int i2) {
        com.google.android.material.color.utilities.Hct hctFromInt = com.google.android.material.color.utilities.Hct.fromInt(i);
        com.google.android.material.color.utilities.Hct hctFromInt2 = com.google.android.material.color.utilities.Hct.fromInt(i2);
        return com.google.android.material.color.utilities.Hct.from(com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(hctFromInt.getHue() + (java.lang.Math.min(com.google.android.material.color.utilities.MathUtils.differenceDegrees(hctFromInt.getHue(), hctFromInt2.getHue()) * 0.5d, 15.0d) * com.google.android.material.color.utilities.MathUtils.rotationDirection(hctFromInt.getHue(), hctFromInt2.getHue()))), hctFromInt.getChroma(), hctFromInt.getTone()).toInt();
    }

    public static int hctHue(int i, int i2, double d) {
        return com.google.android.material.color.utilities.Hct.from(com.google.android.material.color.utilities.Cam16.fromInt(cam16Ucs(i, i2, d)).getHue(), com.google.android.material.color.utilities.Cam16.fromInt(i).getChroma(), com.google.android.material.color.utilities.ColorUtils.lstarFromArgb(i)).toInt();
    }

    public static int cam16Ucs(int i, int i2, double d) {
        com.google.android.material.color.utilities.Cam16 cam16FromInt = com.google.android.material.color.utilities.Cam16.fromInt(i);
        com.google.android.material.color.utilities.Cam16 cam16FromInt2 = com.google.android.material.color.utilities.Cam16.fromInt(i2);
        double jstar = cam16FromInt.getJstar();
        double astar = cam16FromInt.getAstar();
        double bstar = cam16FromInt.getBstar();
        return com.google.android.material.color.utilities.Cam16.fromUcs(jstar + ((cam16FromInt2.getJstar() - jstar) * d), astar + ((cam16FromInt2.getAstar() - astar) * d), bstar + ((cam16FromInt2.getBstar() - bstar) * d)).toInt();
    }
}
