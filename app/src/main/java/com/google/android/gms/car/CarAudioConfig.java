package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public class CarAudioConfig {
    public final int audioFormat;
    public final int channelConfig;
    public final int sampleRate;

    public CarAudioConfig(int i, int i2, int i3) {
        this.sampleRate = i;
        this.channelConfig = i2;
        this.audioFormat = i3;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.car.CarAudioConfig)) {
            return false;
        }
        com.google.android.gms.car.CarAudioConfig carAudioConfig = (com.google.android.gms.car.CarAudioConfig) obj;
        return this.sampleRate == carAudioConfig.sampleRate && this.channelConfig == carAudioConfig.channelConfig && this.audioFormat == carAudioConfig.audioFormat;
    }

    public int hashCode() {
        return (((this.sampleRate * 31) + this.channelConfig) * 31) + this.audioFormat;
    }

    public java.lang.String toString() {
        java.lang.String name = getClass().getName();
        int i = this.sampleRate;
        int i2 = this.channelConfig;
        return new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 74).append(name).append("[sampleRate=").append(i).append(",channelConfig=").append(i2).append(",audioFormat=").append(this.audioFormat).append("]").toString();
    }
}
