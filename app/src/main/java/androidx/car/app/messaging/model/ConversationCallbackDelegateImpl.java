package androidx.car.app.messaging.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(7)
class ConversationCallbackDelegateImpl implements androidx.car.app.messaging.model.ConversationCallbackDelegate {
    private final androidx.car.app.messaging.model.IConversationCallback mConversationCallbackBinder;

    ConversationCallbackDelegateImpl(androidx.car.app.messaging.model.ConversationCallback conversationCallback) {
        this.mConversationCallbackBinder = new androidx.car.app.messaging.model.ConversationCallbackDelegateImpl.ConversationCallbackStub(conversationCallback);
    }

    private ConversationCallbackDelegateImpl() {
        this.mConversationCallbackBinder = null;
    }

    @Override // androidx.car.app.messaging.model.ConversationCallbackDelegate
    public void sendMarkAsRead(androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.messaging.model.IConversationCallback) java.util.Objects.requireNonNull(this.mConversationCallbackBinder)).onMarkAsRead(androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // androidx.car.app.messaging.model.ConversationCallbackDelegate
    public void sendTextReply(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.messaging.model.IConversationCallback) java.util.Objects.requireNonNull(this.mConversationCallbackBinder)).onTextReply(androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback), str);
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class ConversationCallbackStub extends androidx.car.app.messaging.model.IConversationCallback.Stub {
        private final androidx.car.app.messaging.model.ConversationCallback mConversationCallback;

        ConversationCallbackStub(androidx.car.app.messaging.model.ConversationCallback conversationCallback) {
            this.mConversationCallback = conversationCallback;
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onMarkAsRead(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onMarkAsRead", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.messaging.model.ConversationCallbackDelegateImpl$ConversationCallbackStub$$ExternalSyntheticLambda1
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m44xf996ad9e();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onMarkAsRead$0$androidx-car-app-messaging-model-ConversationCallbackDelegateImpl$ConversationCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m44xf996ad9e() throws androidx.car.app.serialization.BundlerException {
            this.mConversationCallback.onMarkAsRead();
            return null;
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onTextReply(androidx.car.app.IOnDoneCallback iOnDoneCallback, final java.lang.String str) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onReply", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.messaging.model.ConversationCallbackDelegateImpl$ConversationCallbackStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m45xc3f6a0cd(str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onTextReply$1$androidx-car-app-messaging-model-ConversationCallbackDelegateImpl$ConversationCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m45xc3f6a0cd(java.lang.String str) throws androidx.car.app.serialization.BundlerException {
            this.mConversationCallback.onTextReply(str);
            return null;
        }
    }
}
