package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public final class HandshakeInfo {
    private final int mHostCarAppApiLevel;
    private final java.lang.String mHostPackageName;

    public int getHostCarAppApiLevel() {
        return this.mHostCarAppApiLevel;
    }

    public HandshakeInfo(java.lang.String str, int i) {
        this.mHostPackageName = str;
        this.mHostCarAppApiLevel = i;
    }

    private HandshakeInfo() {
        this.mHostPackageName = null;
        this.mHostCarAppApiLevel = 0;
    }

    public java.lang.String getHostPackageName() {
        return (java.lang.String) java.util.Objects.requireNonNull(this.mHostPackageName);
    }
}
