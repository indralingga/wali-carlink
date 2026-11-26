package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes2.dex */
public final class Cam16 {
    private final double astar;
    private final double bstar;
    private final double chroma;
    private final double hue;
    private final double j;
    private final double jstar;
    private final double m;
    private final double q;
    private final double s;
    private final double[] tempArray = {0.0d, 0.0d, 0.0d};
    static final double[][] XYZ_TO_CAM16RGB = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    static final double[][] CAM16RGB_TO_XYZ = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};

    public double getAstar() {
        return this.astar;
    }

    public double getBstar() {
        return this.bstar;
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public double getJ() {
        return this.j;
    }

    public double getJstar() {
        return this.jstar;
    }

    public double getM() {
        return this.m;
    }

    public double getQ() {
        return this.q;
    }

    public double getS() {
        return this.s;
    }

    double distance(com.google.android.material.color.utilities.Cam16 cam16) {
        double jstar = getJstar() - cam16.getJstar();
        double astar = getAstar() - cam16.getAstar();
        double bstar = getBstar() - cam16.getBstar();
        return java.lang.Math.pow(java.lang.Math.sqrt((jstar * jstar) + (astar * astar) + (bstar * bstar)), 0.63d) * 1.41d;
    }

    private Cam16(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.hue = d;
        this.chroma = d2;
        this.j = d3;
        this.q = d4;
        this.m = d5;
        this.s = d6;
        this.jstar = d7;
        this.astar = d8;
        this.bstar = d9;
    }

    public static com.google.android.material.color.utilities.Cam16 fromInt(int i) {
        return fromIntInViewingConditions(i, com.google.android.material.color.utilities.ViewingConditions.DEFAULT);
    }

    static com.google.android.material.color.utilities.Cam16 fromIntInViewingConditions(int i, com.google.android.material.color.utilities.ViewingConditions viewingConditions) {
        double dLinearized = com.google.android.material.color.utilities.ColorUtils.linearized((16711680 & i) >> 16);
        double dLinearized2 = com.google.android.material.color.utilities.ColorUtils.linearized((65280 & i) >> 8);
        double dLinearized3 = com.google.android.material.color.utilities.ColorUtils.linearized(i & 255);
        return fromXyzInViewingConditions((0.41233895d * dLinearized) + (0.35762064d * dLinearized2) + (0.18051042d * dLinearized3), (0.2126d * dLinearized) + (0.7152d * dLinearized2) + (0.0722d * dLinearized3), (dLinearized * 0.01932141d) + (dLinearized2 * 0.11916382d) + (dLinearized3 * 0.95034478d), viewingConditions);
    }

    static com.google.android.material.color.utilities.Cam16 fromXyzInViewingConditions(double d, double d2, double d3, com.google.android.material.color.utilities.ViewingConditions viewingConditions) {
        double[][] dArr = XYZ_TO_CAM16RGB;
        double[] dArr2 = dArr[0];
        double d4 = (dArr2[0] * d) + (dArr2[1] * d2) + (dArr2[2] * d3);
        double[] dArr3 = dArr[1];
        double d5 = (dArr3[0] * d) + (dArr3[1] * d2) + (dArr3[2] * d3);
        double[] dArr4 = dArr[2];
        double d6 = (dArr4[0] * d) + (dArr4[1] * d2) + (dArr4[2] * d3);
        double d7 = viewingConditions.getRgbD()[0] * d4;
        double d8 = viewingConditions.getRgbD()[1] * d5;
        double d9 = viewingConditions.getRgbD()[2] * d6;
        double dPow = java.lang.Math.pow((viewingConditions.getFl() * java.lang.Math.abs(d7)) / 100.0d, 0.42d);
        double dPow2 = java.lang.Math.pow((viewingConditions.getFl() * java.lang.Math.abs(d8)) / 100.0d, 0.42d);
        double dPow3 = java.lang.Math.pow((viewingConditions.getFl() * java.lang.Math.abs(d9)) / 100.0d, 0.42d);
        double dSignum = ((java.lang.Math.signum(d7) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((java.lang.Math.signum(d8) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((java.lang.Math.signum(d9) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d10 = (((dSignum * 11.0d) + ((-12.0d) * dSignum2)) + dSignum3) / 11.0d;
        double d11 = ((dSignum + dSignum2) - (dSignum3 * 2.0d)) / 9.0d;
        double d12 = dSignum2 * 20.0d;
        double d13 = (((dSignum * 20.0d) + d12) + (21.0d * dSignum3)) / 20.0d;
        double d14 = (((dSignum * 40.0d) + d12) + dSignum3) / 20.0d;
        double degrees = java.lang.Math.toDegrees(java.lang.Math.atan2(d11, d10));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d15 = degrees;
        double radians = java.lang.Math.toRadians(d15);
        double dPow4 = java.lang.Math.pow((d14 * viewingConditions.getNbb()) / viewingConditions.getAw(), viewingConditions.getC() * viewingConditions.getZ()) * 100.0d;
        double d16 = dPow4 / 100.0d;
        double c = (4.0d / viewingConditions.getC()) * java.lang.Math.sqrt(d16) * (viewingConditions.getAw() + 4.0d) * viewingConditions.getFlRoot();
        double dPow5 = java.lang.Math.pow(1.64d - java.lang.Math.pow(0.29d, viewingConditions.getN()), 0.73d) * java.lang.Math.pow(((((((java.lang.Math.cos(java.lang.Math.toRadians(d15 < 20.14d ? d15 + 360.0d : d15) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.getNc()) * viewingConditions.getNcb()) * java.lang.Math.hypot(d10, d11)) / (d13 + 0.305d), 0.9d);
        double dSqrt = java.lang.Math.sqrt(d16) * dPow5;
        double flRoot = dSqrt * viewingConditions.getFlRoot();
        double dLog1p = java.lang.Math.log1p(flRoot * 0.0228d) * 43.859649122807014d;
        return new com.google.android.material.color.utilities.Cam16(d15, dSqrt, dPow4, c, flRoot, java.lang.Math.sqrt((dPow5 * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0d)) * 50.0d, (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d), dLog1p * java.lang.Math.cos(radians), dLog1p * java.lang.Math.sin(radians));
    }

    static com.google.android.material.color.utilities.Cam16 fromJch(double d, double d2, double d3) {
        return fromJchInViewingConditions(d, d2, d3, com.google.android.material.color.utilities.ViewingConditions.DEFAULT);
    }

    private static com.google.android.material.color.utilities.Cam16 fromJchInViewingConditions(double d, double d2, double d3, com.google.android.material.color.utilities.ViewingConditions viewingConditions) {
        double d4 = d / 100.0d;
        double c = (4.0d / viewingConditions.getC()) * java.lang.Math.sqrt(d4) * (viewingConditions.getAw() + 4.0d) * viewingConditions.getFlRoot();
        double flRoot = d2 * viewingConditions.getFlRoot();
        double dSqrt = java.lang.Math.sqrt(((d2 / java.lang.Math.sqrt(d4)) * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0d)) * 50.0d;
        double radians = java.lang.Math.toRadians(d3);
        double d5 = (1.7000000000000002d * d) / ((0.007d * d) + 1.0d);
        double dLog1p = 43.859649122807014d * java.lang.Math.log1p(flRoot * 0.0228d);
        return new com.google.android.material.color.utilities.Cam16(d3, d2, d, c, flRoot, dSqrt, d5, java.lang.Math.cos(radians) * dLog1p, java.lang.Math.sin(radians) * dLog1p);
    }

    public static com.google.android.material.color.utilities.Cam16 fromUcs(double d, double d2, double d3) {
        return fromUcsInViewingConditions(d, d2, d3, com.google.android.material.color.utilities.ViewingConditions.DEFAULT);
    }

    public static com.google.android.material.color.utilities.Cam16 fromUcsInViewingConditions(double d, double d2, double d3, com.google.android.material.color.utilities.ViewingConditions viewingConditions) {
        double dExpm1 = (java.lang.Math.expm1(java.lang.Math.hypot(d2, d3) * 0.0228d) / 0.0228d) / viewingConditions.getFlRoot();
        double dAtan2 = java.lang.Math.atan2(d3, d2) * 57.29577951308232d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        return fromJchInViewingConditions(d / (1.0d - ((d - 100.0d) * 0.007d)), dExpm1, dAtan2, viewingConditions);
    }

    public int toInt() {
        return viewed(com.google.android.material.color.utilities.ViewingConditions.DEFAULT);
    }

    int viewed(com.google.android.material.color.utilities.ViewingConditions viewingConditions) {
        double[] dArrXyzInViewingConditions = xyzInViewingConditions(viewingConditions, this.tempArray);
        return com.google.android.material.color.utilities.ColorUtils.argbFromXyz(dArrXyzInViewingConditions[0], dArrXyzInViewingConditions[1], dArrXyzInViewingConditions[2]);
    }

    double[] xyzInViewingConditions(com.google.android.material.color.utilities.ViewingConditions viewingConditions, double[] dArr) {
        double dPow = java.lang.Math.pow(((getChroma() == 0.0d || getJ() == 0.0d) ? 0.0d : getChroma() / java.lang.Math.sqrt(getJ() / 100.0d)) / java.lang.Math.pow(1.64d - java.lang.Math.pow(0.29d, viewingConditions.getN()), 0.73d), 1.1111111111111112d);
        double radians = java.lang.Math.toRadians(getHue());
        double dCos = (java.lang.Math.cos(2.0d + radians) + 3.8d) * 0.25d;
        double aw = viewingConditions.getAw() * java.lang.Math.pow(getJ() / 100.0d, (1.0d / viewingConditions.getC()) / viewingConditions.getZ());
        double nc = dCos * 3846.153846153846d * viewingConditions.getNc() * viewingConditions.getNcb();
        double nbb = aw / viewingConditions.getNbb();
        double dSin = java.lang.Math.sin(radians);
        double dCos2 = java.lang.Math.cos(radians);
        double d = (((0.305d + nbb) * 23.0d) * dPow) / (((nc * 23.0d) + ((11.0d * dPow) * dCos2)) + ((dPow * 108.0d) * dSin));
        double d2 = dCos2 * d;
        double d3 = d * dSin;
        double d4 = nbb * 460.0d;
        double d5 = (((451.0d * d2) + d4) + (288.0d * d3)) / 1403.0d;
        double d6 = ((d4 - (891.0d * d2)) - (261.0d * d3)) / 1403.0d;
        double d7 = ((d4 - (d2 * 220.0d)) - (d3 * 6300.0d)) / 1403.0d;
        double dSignum = java.lang.Math.signum(d5) * (100.0d / viewingConditions.getFl()) * java.lang.Math.pow(java.lang.Math.max(0.0d, (java.lang.Math.abs(d5) * 27.13d) / (400.0d - java.lang.Math.abs(d5))), 2.380952380952381d);
        double dSignum2 = java.lang.Math.signum(d6) * (100.0d / viewingConditions.getFl()) * java.lang.Math.pow(java.lang.Math.max(0.0d, (java.lang.Math.abs(d6) * 27.13d) / (400.0d - java.lang.Math.abs(d6))), 2.380952380952381d);
        double dSignum3 = java.lang.Math.signum(d7) * (100.0d / viewingConditions.getFl()) * java.lang.Math.pow(java.lang.Math.max(0.0d, (java.lang.Math.abs(d7) * 27.13d) / (400.0d - java.lang.Math.abs(d7))), 2.380952380952381d);
        double d8 = dSignum / viewingConditions.getRgbD()[0];
        double d9 = dSignum2 / viewingConditions.getRgbD()[1];
        double d10 = dSignum3 / viewingConditions.getRgbD()[2];
        double[][] dArr2 = CAM16RGB_TO_XYZ;
        double[] dArr3 = dArr2[0];
        double d11 = (dArr3[0] * d8) + (dArr3[1] * d9) + (dArr3[2] * d10);
        double[] dArr4 = dArr2[1];
        double d12 = (dArr4[0] * d8) + (dArr4[1] * d9) + (dArr4[2] * d10);
        double[] dArr5 = dArr2[2];
        double d13 = (d8 * dArr5[0]) + (d9 * dArr5[1]) + (d10 * dArr5[2]);
        if (dArr == null) {
            return new double[]{d11, d12, d13};
        }
        dArr[0] = d11;
        dArr[1] = d12;
        dArr[2] = d13;
        return dArr;
    }
}
