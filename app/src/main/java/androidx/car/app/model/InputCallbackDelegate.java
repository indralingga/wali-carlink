package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public interface InputCallbackDelegate {
    void sendInputSubmitted(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback);

    void sendInputTextChanged(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback);
}
