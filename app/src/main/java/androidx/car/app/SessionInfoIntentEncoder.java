package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public class SessionInfoIntentEncoder {
    private static final java.lang.String EXTRA_SESSION_INFO = "androidx.car.app.extra.SESSION_INFO_BUNDLE";
    private static final java.lang.String KEY_DISPLAY_TYPE = "display-type";
    private static final java.lang.String KEY_SESSION_ID = "session-id";

    private SessionInfoIntentEncoder() {
    }

    public static void encode(androidx.car.app.SessionInfo sessionInfo, android.content.Intent intent) {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            androidx.car.app.SessionInfoIntentEncoder.Api29.setIdentifier(intent, sessionInfo.toString());
        } else {
            intent.setData(new android.net.Uri.Builder().path(sessionInfo.toString()).build());
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt(KEY_DISPLAY_TYPE, sessionInfo.getDisplayType());
        bundle.putString(KEY_SESSION_ID, sessionInfo.getSessionId());
        intent.putExtra(EXTRA_SESSION_INFO, bundle);
    }

    public static androidx.car.app.SessionInfo decode(android.content.Intent intent) {
        android.os.Bundle extras = intent.getExtras();
        if (extras == null) {
            throw new java.lang.IllegalArgumentException("Expected the SessionInfo to be encoded in the bind intent extras, but the extras were null.");
        }
        android.os.Bundle bundle = extras.getBundle(EXTRA_SESSION_INFO);
        return new androidx.car.app.SessionInfo(bundle.getInt(KEY_DISPLAY_TYPE), bundle.getString(KEY_SESSION_ID));
    }

    public static boolean containsSessionInfo(android.content.Intent intent) {
        android.os.Bundle extras = intent.getExtras();
        if (extras == null) {
            return false;
        }
        return extras.containsKey(EXTRA_SESSION_INFO);
    }

    private static class Api29 {
        private Api29() {
        }

        static void setIdentifier(android.content.Intent intent, java.lang.String str) {
            intent.setIdentifier(str);
        }
    }
}
