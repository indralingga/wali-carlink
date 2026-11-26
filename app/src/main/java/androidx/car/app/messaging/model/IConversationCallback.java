package androidx.car.app.messaging.model;

/* JADX INFO: loaded from: classes.dex */
public interface IConversationCallback extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = "androidx$car$app$messaging$model$IConversationCallback".replace(kotlin.text.Typography.dollar, '.');

    public static class Default implements androidx.car.app.messaging.model.IConversationCallback {
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onMarkAsRead(androidx.car.app.IOnDoneCallback iOnDoneCallback) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onTextReply(androidx.car.app.IOnDoneCallback iOnDoneCallback, java.lang.String str) throws android.os.RemoteException {
        }
    }

    void onMarkAsRead(androidx.car.app.IOnDoneCallback iOnDoneCallback) throws android.os.RemoteException;

    void onTextReply(androidx.car.app.IOnDoneCallback iOnDoneCallback, java.lang.String str) throws android.os.RemoteException;

    public static abstract class Stub extends android.os.Binder implements androidx.car.app.messaging.model.IConversationCallback {
        static final int TRANSACTION_onMarkAsRead = 2;
        static final int TRANSACTION_onTextReply = 3;

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static androidx.car.app.messaging.model.IConversationCallback asInterface(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof androidx.car.app.messaging.model.IConversationCallback)) {
                return (androidx.car.app.messaging.model.IConversationCallback) iInterfaceQueryLocalInterface;
            }
            return new androidx.car.app.messaging.model.IConversationCallback.Stub.Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
            java.lang.String str = DESCRIPTOR;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i == 2) {
                onMarkAsRead(androidx.car.app.IOnDoneCallback.Stub.asInterface(parcel.readStrongBinder()));
            } else if (i == 3) {
                onTextReply(androidx.car.app.IOnDoneCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements androidx.car.app.messaging.model.IConversationCallback {
            private android.os.IBinder mRemote;

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            Proxy(android.os.IBinder iBinder) {
                this.mRemote = iBinder;
            }

            public java.lang.String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override // androidx.car.app.messaging.model.IConversationCallback
            public void onMarkAsRead(androidx.car.app.IOnDoneCallback iOnDoneCallback) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOnDoneCallback);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.messaging.model.IConversationCallback
            public void onTextReply(androidx.car.app.IOnDoneCallback iOnDoneCallback, java.lang.String str) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOnDoneCallback);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
