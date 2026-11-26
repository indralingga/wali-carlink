package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public interface AlertCallbackDelegate {
    void sendCancel(int i, androidx.car.app.OnDoneCallback onDoneCallback);

    void sendDismiss(androidx.car.app.OnDoneCallback onDoneCallback);
}
