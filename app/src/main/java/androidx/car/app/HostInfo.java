package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public final class HostInfo {
    private final java.lang.String mPackageName;
    private final int mUid;

    public java.lang.String getPackageName() {
        return this.mPackageName;
    }

    public int getUid() {
        return this.mUid;
    }

    public HostInfo(java.lang.String str, int i) {
        this.mPackageName = (java.lang.String) java.util.Objects.requireNonNull(str);
        this.mUid = i;
    }

    public java.lang.String toString() {
        return this.mPackageName + ", uid: " + this.mUid;
    }
}
