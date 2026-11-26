package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes2.dex */
public final class TemperatureCache {
    private final com.google.android.material.color.utilities.Hct input;
    private com.google.android.material.color.utilities.Hct precomputedComplement;
    private java.util.List<com.google.android.material.color.utilities.Hct> precomputedHctsByHue;
    private java.util.List<com.google.android.material.color.utilities.Hct> precomputedHctsByTemp;
    private java.util.Map<com.google.android.material.color.utilities.Hct, java.lang.Double> precomputedTempsByHct;

    private static boolean isBetween(double d, double d2, double d3) {
        if (d2 < d3) {
            return d2 <= d && d <= d3;
        }
        return d2 <= d || d <= d3;
    }

    private TemperatureCache() {
        throw new java.lang.UnsupportedOperationException();
    }

    public TemperatureCache(com.google.android.material.color.utilities.Hct hct) {
        this.input = hct;
    }

    public com.google.android.material.color.utilities.Hct getComplement() {
        com.google.android.material.color.utilities.Hct hct = this.precomputedComplement;
        if (hct != null) {
            return hct;
        }
        double hue = getColdest().getHue();
        double dDoubleValue = getTempsByHct().get(getColdest()).doubleValue();
        double hue2 = getWarmest().getHue();
        double dDoubleValue2 = getTempsByHct().get(getWarmest()).doubleValue() - dDoubleValue;
        boolean zIsBetween = isBetween(this.input.getHue(), hue, hue2);
        double d = zIsBetween ? hue2 : hue;
        if (!zIsBetween) {
            hue = hue2;
        }
        com.google.android.material.color.utilities.Hct hct2 = getHctsByHue().get((int) java.lang.Math.round(this.input.getHue()));
        double relativeTemperature = 1.0d - getRelativeTemperature(this.input);
        double d2 = 1000.0d;
        for (double d3 = 0.0d; d3 <= 360.0d; d3 += 1.0d) {
            double dSanitizeDegreesDouble = com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(d + (1.0d * d3));
            if (isBetween(dSanitizeDegreesDouble, d, hue)) {
                com.google.android.material.color.utilities.Hct hct3 = getHctsByHue().get((int) java.lang.Math.round(dSanitizeDegreesDouble));
                double dAbs = java.lang.Math.abs(relativeTemperature - ((getTempsByHct().get(hct3).doubleValue() - dDoubleValue) / dDoubleValue2));
                if (dAbs < d2) {
                    hct2 = hct3;
                    d2 = dAbs;
                }
            }
        }
        this.precomputedComplement = hct2;
        return hct2;
    }

    public java.util.List<com.google.android.material.color.utilities.Hct> getAnalogousColors() {
        return getAnalogousColors(5, 12);
    }

    public java.util.List<com.google.android.material.color.utilities.Hct> getAnalogousColors(int i, int i2) {
        int iRound = (int) java.lang.Math.round(this.input.getHue());
        com.google.android.material.color.utilities.Hct hct = getHctsByHue().get(iRound);
        double relativeTemperature = getRelativeTemperature(hct);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(hct);
        double dAbs = 0.0d;
        double dAbs2 = 0.0d;
        int i3 = 0;
        while (i3 < 360) {
            double relativeTemperature2 = getRelativeTemperature(getHctsByHue().get(com.google.android.material.color.utilities.MathUtils.sanitizeDegreesInt(iRound + i3)));
            dAbs2 += java.lang.Math.abs(relativeTemperature2 - relativeTemperature);
            i3++;
            relativeTemperature = relativeTemperature2;
        }
        double d = dAbs2 / ((double) i2);
        double relativeTemperature3 = getRelativeTemperature(hct);
        int i4 = 1;
        while (arrayList.size() < i2) {
            com.google.android.material.color.utilities.Hct hct2 = getHctsByHue().get(com.google.android.material.color.utilities.MathUtils.sanitizeDegreesInt(iRound + i4));
            double relativeTemperature4 = getRelativeTemperature(hct2);
            dAbs += java.lang.Math.abs(relativeTemperature4 - relativeTemperature3);
            boolean z = dAbs >= ((double) arrayList.size()) * d;
            int i5 = 1;
            while (z && arrayList.size() < i2) {
                arrayList.add(hct2);
                z = dAbs >= ((double) (arrayList.size() + i5)) * d;
                i5++;
            }
            i4++;
            if (i4 > 360) {
                while (arrayList.size() < i2) {
                    arrayList.add(hct2);
                }
                break;
            }
            relativeTemperature3 = relativeTemperature4;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        arrayList2.add(this.input);
        int iFloor = (int) java.lang.Math.floor((((double) i) - 1.0d) / 2.0d);
        for (int i6 = 1; i6 < iFloor + 1; i6++) {
            int size = 0 - i6;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, (com.google.android.material.color.utilities.Hct) arrayList.get(size));
        }
        int i7 = i - iFloor;
        for (int i8 = 1; i8 < i7; i8++) {
            int size2 = i8;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add((com.google.android.material.color.utilities.Hct) arrayList.get(size2));
        }
        return arrayList2;
    }

    public double getRelativeTemperature(com.google.android.material.color.utilities.Hct hct) {
        double dDoubleValue = getTempsByHct().get(getWarmest()).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        double dDoubleValue2 = getTempsByHct().get(hct).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public static double rawTemperature(com.google.android.material.color.utilities.Hct hct) {
        double[] dArrLabFromArgb = com.google.android.material.color.utilities.ColorUtils.labFromArgb(hct.toInt());
        return ((java.lang.Math.pow(java.lang.Math.hypot(dArrLabFromArgb[1], dArrLabFromArgb[2]), 1.07d) * 0.02d) * java.lang.Math.cos(java.lang.Math.toRadians(com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(com.google.android.material.color.utilities.MathUtils.sanitizeDegreesDouble(java.lang.Math.toDegrees(java.lang.Math.atan2(dArrLabFromArgb[2], dArrLabFromArgb[1]))) - 50.0d)))) - 0.5d;
    }

    private com.google.android.material.color.utilities.Hct getColdest() {
        return getHctsByTemp().get(0);
    }

    private java.util.List<com.google.android.material.color.utilities.Hct> getHctsByHue() {
        java.util.List<com.google.android.material.color.utilities.Hct> list = this.precomputedHctsByHue;
        if (list != null) {
            return list;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            arrayList.add(com.google.android.material.color.utilities.Hct.from(d, this.input.getChroma(), this.input.getTone()));
        }
        java.util.List<com.google.android.material.color.utilities.Hct> listUnmodifiableList = java.util.Collections.unmodifiableList(arrayList);
        this.precomputedHctsByHue = listUnmodifiableList;
        return listUnmodifiableList;
    }

    private java.util.List<com.google.android.material.color.utilities.Hct> getHctsByTemp() {
        java.util.List<com.google.android.material.color.utilities.Hct> list = this.precomputedHctsByTemp;
        if (list != null) {
            return list;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(getHctsByHue());
        arrayList.add(this.input);
        java.util.Collections.sort(arrayList, java.util.Comparator.comparing(new java.util.function.Function() { // from class: com.google.android.material.color.utilities.TemperatureCache$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return this.f$0.m6140xb7a75f35((com.google.android.material.color.utilities.Hct) obj);
            }
        }, new java.util.Comparator() { // from class: com.google.android.material.color.utilities.TemperatureCache$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return ((java.lang.Double) obj).compareTo((java.lang.Double) obj2);
            }
        }));
        this.precomputedHctsByTemp = arrayList;
        return arrayList;
    }

    /* JADX INFO: renamed from: lambda$getHctsByTemp$0$com-google-android-material-color-utilities-TemperatureCache, reason: not valid java name */
    /* synthetic */ java.lang.Double m6140xb7a75f35(com.google.android.material.color.utilities.Hct hct) {
        return getTempsByHct().get(hct);
    }

    private java.util.Map<com.google.android.material.color.utilities.Hct, java.lang.Double> getTempsByHct() {
        java.util.Map<com.google.android.material.color.utilities.Hct, java.lang.Double> map = this.precomputedTempsByHct;
        if (map != null) {
            return map;
        }
        java.util.ArrayList<com.google.android.material.color.utilities.Hct> arrayList = new java.util.ArrayList(getHctsByHue());
        arrayList.add(this.input);
        java.util.HashMap map2 = new java.util.HashMap();
        for (com.google.android.material.color.utilities.Hct hct : arrayList) {
            map2.put(hct, java.lang.Double.valueOf(rawTemperature(hct)));
        }
        this.precomputedTempsByHct = map2;
        return map2;
    }

    private com.google.android.material.color.utilities.Hct getWarmest() {
        return getHctsByTemp().get(getHctsByTemp().size() - 1);
    }
}
