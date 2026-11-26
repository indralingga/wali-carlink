package androidx.car.app.utils;

/* JADX INFO: loaded from: classes.dex */
public final class CommonUtils {
    public static boolean isAutomotiveOS(android.content.Context context) {
        return ((android.content.Context) java.util.Objects.requireNonNull(context)).getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    private CommonUtils() {
    }
}
