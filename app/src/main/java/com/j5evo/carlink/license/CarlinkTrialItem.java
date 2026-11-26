package com.j5evo.carlink.license;

/* JADX INFO: compiled from: LicenseManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/j5evo/carlink/license/CarlinkTrialItem;", "", "deviceId", "", "remainingSeconds", "", "isExpired", "", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, androidx.autofill.HintConstants.AUTOFILL_HINT_PHONE, "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "()Z", "getName", "getPhone", "getRemainingSeconds", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CarlinkTrialItem {
    public static final int $stable = 0;
    private final java.lang.String deviceId;
    private final boolean isExpired;
    private final java.lang.String name;
    private final java.lang.String phone;
    private final int remainingSeconds;

    public static /* synthetic */ com.j5evo.carlink.license.CarlinkTrialItem copy$default(com.j5evo.carlink.license.CarlinkTrialItem carlinkTrialItem, java.lang.String str, int i, boolean z, java.lang.String str2, java.lang.String str3, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = carlinkTrialItem.deviceId;
        }
        if ((i2 & 2) != 0) {
            i = carlinkTrialItem.remainingSeconds;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            z = carlinkTrialItem.isExpired;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            str2 = carlinkTrialItem.name;
        }
        java.lang.String str4 = str2;
        if ((i2 & 16) != 0) {
            str3 = carlinkTrialItem.phone;
        }
        return carlinkTrialItem.copy(str, i3, z2, str4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRemainingSeconds() {
        return this.remainingSeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsExpired() {
        return this.isExpired;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.String getPhone() {
        return this.phone;
    }

    public final com.j5evo.carlink.license.CarlinkTrialItem copy(java.lang.String deviceId, int remainingSeconds, boolean isExpired, java.lang.String name, java.lang.String phone) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phone, "phone");
        return new com.j5evo.carlink.license.CarlinkTrialItem(deviceId, remainingSeconds, isExpired, name, phone);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.j5evo.carlink.license.CarlinkTrialItem)) {
            return false;
        }
        com.j5evo.carlink.license.CarlinkTrialItem carlinkTrialItem = (com.j5evo.carlink.license.CarlinkTrialItem) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.deviceId, carlinkTrialItem.deviceId) && this.remainingSeconds == carlinkTrialItem.remainingSeconds && this.isExpired == carlinkTrialItem.isExpired && kotlin.jvm.internal.Intrinsics.areEqual(this.name, carlinkTrialItem.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.phone, carlinkTrialItem.phone);
    }

    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final java.lang.String getPhone() {
        return this.phone;
    }

    public final int getRemainingSeconds() {
        return this.remainingSeconds;
    }

    public int hashCode() {
        return (((((((this.deviceId.hashCode() * 31) + java.lang.Integer.hashCode(this.remainingSeconds)) * 31) + java.lang.Boolean.hashCode(this.isExpired)) * 31) + this.name.hashCode()) * 31) + this.phone.hashCode();
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public java.lang.String toString() {
        return "CarlinkTrialItem(deviceId=" + this.deviceId + ", remainingSeconds=" + this.remainingSeconds + ", isExpired=" + this.isExpired + ", name=" + this.name + ", phone=" + this.phone + ")";
    }

    public CarlinkTrialItem(java.lang.String deviceId, int i, boolean z, java.lang.String name, java.lang.String phone) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phone, "phone");
        this.deviceId = deviceId;
        this.remainingSeconds = i;
        this.isExpired = z;
        this.name = name;
        this.phone = phone;
    }
}
