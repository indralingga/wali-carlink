package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public interface SurfaceCallback {
    @androidx.car.app.annotations.RequiresCarApi(5)
    default void onClick(float f, float f2) {
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    default void onFling(float f, float f2) {
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    default void onScale(float f, float f2, float f3) {
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    default void onScroll(float f, float f2) {
    }

    default void onStableAreaChanged(android.graphics.Rect rect) {
    }

    default void onSurfaceAvailable(androidx.car.app.SurfaceContainer surfaceContainer) {
    }

    default void onSurfaceDestroyed(androidx.car.app.SurfaceContainer surfaceContainer) {
    }

    default void onVisibleAreaChanged(android.graphics.Rect rect) {
    }
}
