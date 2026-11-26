package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public interface SearchCallbackDelegate {
    void sendSearchSubmitted(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback);

    void sendSearchTextChanged(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback);
}
