package androidx.car.app.messaging.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(7)
public interface ConversationCallbackDelegate {
    void sendMarkAsRead(androidx.car.app.OnDoneCallback onDoneCallback);

    void sendTextReply(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback);
}
