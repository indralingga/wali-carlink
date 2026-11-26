package com.google.android.material.internal;

/* JADX INFO: loaded from: classes2.dex */
public class WindowUtils {
    private static final java.lang.String TAG = "WindowUtils";

    private WindowUtils() {
    }

    public static android.graphics.Rect getCurrentWindowBounds(android.content.Context context) {
        android.view.WindowManager windowManager = (android.view.WindowManager) context.getSystemService("window");
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            return com.google.android.material.internal.WindowUtils.Api30Impl.getCurrentWindowBounds(windowManager);
        }
        return com.google.android.material.internal.WindowUtils.Api17Impl.getCurrentWindowBounds(windowManager);
    }

    private static class Api30Impl {
        private Api30Impl() {
        }

        static android.graphics.Rect getCurrentWindowBounds(android.view.WindowManager windowManager) {
            return windowManager.getCurrentWindowMetrics().getBounds();
        }
    }

    private static class Api17Impl {
        private Api17Impl() {
        }

        static android.graphics.Rect getCurrentWindowBounds(android.view.WindowManager windowManager) {
            android.view.Display defaultDisplay = windowManager.getDefaultDisplay();
            android.graphics.Point point = new android.graphics.Point();
            defaultDisplay.getRealSize(point);
            android.graphics.Rect rect = new android.graphics.Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    private static class Api14Impl {
        private Api14Impl() {
        }

        static android.graphics.Rect getCurrentWindowBounds(android.view.WindowManager windowManager) {
            android.view.Display defaultDisplay = windowManager.getDefaultDisplay();
            android.graphics.Point realSizeForDisplay = getRealSizeForDisplay(defaultDisplay);
            android.graphics.Rect rect = new android.graphics.Rect();
            if (realSizeForDisplay.x == 0 || realSizeForDisplay.y == 0) {
                defaultDisplay.getRectSize(rect);
            } else {
                rect.right = realSizeForDisplay.x;
                rect.bottom = realSizeForDisplay.y;
            }
            return rect;
        }

        private static android.graphics.Point getRealSizeForDisplay(android.view.Display display) {
            android.graphics.Point point = new android.graphics.Point();
            try {
                java.lang.reflect.Method declaredMethod = android.view.Display.class.getDeclaredMethod("getRealSize", android.graphics.Point.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(display, point);
            } catch (java.lang.IllegalAccessException e) {
                android.util.Log.w(com.google.android.material.internal.WindowUtils.TAG, e);
            } catch (java.lang.NoSuchMethodException e2) {
                android.util.Log.w(com.google.android.material.internal.WindowUtils.TAG, e2);
            } catch (java.lang.reflect.InvocationTargetException e3) {
                android.util.Log.w(com.google.android.material.internal.WindowUtils.TAG, e3);
            }
            return point;
        }
    }
}
