package androidx.car.app.utils;

/* JADX INFO: loaded from: classes.dex */
public final class StringUtils {
    private static final int MAX_SHORT_STRING_LENGTH = 16;

    public static java.lang.String shortenString(java.lang.String str) {
        return str.length() <= 16 ? str : str.substring(0, 8) + "~" + str.substring(str.length() - 8);
    }

    private StringUtils() {
    }
}
