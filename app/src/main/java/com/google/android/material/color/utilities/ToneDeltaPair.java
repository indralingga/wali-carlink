package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes2.dex */
public final class ToneDeltaPair {
    private final double delta;
    private final com.google.android.material.color.utilities.TonePolarity polarity;
    private final com.google.android.material.color.utilities.DynamicColor roleA;
    private final com.google.android.material.color.utilities.DynamicColor roleB;
    private final boolean stayTogether;

    public double getDelta() {
        return this.delta;
    }

    public com.google.android.material.color.utilities.TonePolarity getPolarity() {
        return this.polarity;
    }

    public com.google.android.material.color.utilities.DynamicColor getRoleA() {
        return this.roleA;
    }

    public com.google.android.material.color.utilities.DynamicColor getRoleB() {
        return this.roleB;
    }

    public boolean getStayTogether() {
        return this.stayTogether;
    }

    public ToneDeltaPair(com.google.android.material.color.utilities.DynamicColor dynamicColor, com.google.android.material.color.utilities.DynamicColor dynamicColor2, double d, com.google.android.material.color.utilities.TonePolarity tonePolarity, boolean z) {
        this.roleA = dynamicColor;
        this.roleB = dynamicColor2;
        this.delta = d;
        this.polarity = tonePolarity;
        this.stayTogether = z;
    }
}
