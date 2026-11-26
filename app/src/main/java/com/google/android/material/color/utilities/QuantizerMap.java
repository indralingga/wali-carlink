package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes2.dex */
public final class QuantizerMap implements com.google.android.material.color.utilities.Quantizer {
    java.util.Map<java.lang.Integer, java.lang.Integer> colorToCount;

    public java.util.Map<java.lang.Integer, java.lang.Integer> getColorToCount() {
        return this.colorToCount;
    }

    @Override // com.google.android.material.color.utilities.Quantizer
    public com.google.android.material.color.utilities.QuantizerResult quantize(int[] iArr, int i) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (int i2 : iArr) {
            java.lang.Integer num = (java.lang.Integer) linkedHashMap.get(java.lang.Integer.valueOf(i2));
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            linkedHashMap.put(java.lang.Integer.valueOf(i2), java.lang.Integer.valueOf(iIntValue));
        }
        this.colorToCount = linkedHashMap;
        return new com.google.android.material.color.utilities.QuantizerResult(linkedHashMap);
    }
}
