package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public interface OnDoneCallback {
    default void onFailure(androidx.car.app.serialization.Bundleable bundleable) {
    }

    default void onSuccess(androidx.car.app.serialization.Bundleable bundleable) {
    }
}
