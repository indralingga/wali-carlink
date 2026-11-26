package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes2.dex */
public final class Hct {
    private int argb;
    private double chroma;
    private double hue;
    private double tone;

    public double getChroma() {
        return this.chroma;
    }

    public double getHue() {
        return this.hue;
    }

    public double getTone() {
        return this.tone;
    }

    public int toInt() {
        return this.argb;
    }

    public static com.google.android.material.color.utilities.Hct from(double d, double d2, double d3) {
        return new com.google.android.material.color.utilities.Hct(com.google.android.material.color.utilities.HctSolver.solveToInt(d, d2, d3));
    }

    public static com.google.android.material.color.utilities.Hct fromInt(int i) {
        return new com.google.android.material.color.utilities.Hct(i);
    }

    private Hct(int i) {
        setInternalState(i);
    }

    public void setHue(double d) {
        setInternalState(com.google.android.material.color.utilities.HctSolver.solveToInt(d, this.chroma, this.tone));
    }

    public void setChroma(double d) {
        setInternalState(com.google.android.material.color.utilities.HctSolver.solveToInt(this.hue, d, this.tone));
    }

    public void setTone(double d) {
        setInternalState(com.google.android.material.color.utilities.HctSolver.solveToInt(this.hue, this.chroma, d));
    }

    public com.google.android.material.color.utilities.Hct inViewingConditions(com.google.android.material.color.utilities.ViewingConditions viewingConditions) {
        double[] dArrXyzInViewingConditions = com.google.android.material.color.utilities.Cam16.fromInt(toInt()).xyzInViewingConditions(viewingConditions, null);
        com.google.android.material.color.utilities.Cam16 cam16FromXyzInViewingConditions = com.google.android.material.color.utilities.Cam16.fromXyzInViewingConditions(dArrXyzInViewingConditions[0], dArrXyzInViewingConditions[1], dArrXyzInViewingConditions[2], com.google.android.material.color.utilities.ViewingConditions.DEFAULT);
        return from(cam16FromXyzInViewingConditions.getHue(), cam16FromXyzInViewingConditions.getChroma(), com.google.android.material.color.utilities.ColorUtils.lstarFromY(dArrXyzInViewingConditions[1]));
    }

    private void setInternalState(int i) {
        this.argb = i;
        com.google.android.material.color.utilities.Cam16 cam16FromInt = com.google.android.material.color.utilities.Cam16.fromInt(i);
        this.hue = cam16FromInt.getHue();
        this.chroma = cam16FromInt.getChroma();
        this.tone = com.google.android.material.color.utilities.ColorUtils.lstarFromArgb(i);
    }
}
