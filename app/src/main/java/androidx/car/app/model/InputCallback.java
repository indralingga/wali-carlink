package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public interface InputCallback {
    default void onInputSubmitted(java.lang.String str) {
    }

    default void onInputTextChanged(java.lang.String str) {
    }
}
