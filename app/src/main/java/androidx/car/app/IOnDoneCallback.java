package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public interface IOnDoneCallback extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = "androidx$car$app$IOnDoneCallback".replace(kotlin.text.Typography.dollar, '.');

    public static class Default implements androidx.car.app.IOnDoneCallback {
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }

        @Override // androidx.car.app.IOnDoneCallback
        public void onFailure(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.IOnDoneCallback
        public void onSuccess(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
        }
    }

    void onFailure(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException;

    void onSuccess(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException;

    public static abstract class Stub extends android.os.Binder implements androidx.car.app.IOnDoneCallback {
        static final int TRANSACTION_onFailure = 3;
        static final int TRANSACTION_onSuccess = 2;

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static androidx.car.app.IOnDoneCallback asInterface(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof androidx.car.app.IOnDoneCallback)) {
                return (androidx.car.app.IOnDoneCallback) iInterfaceQueryLocalInterface;
            }
            return new androidx.car.app.IOnDoneCallback.Stub.Proxy(iBinder);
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
                onSuccess((androidx.car.app.serialization.Bundleable) androidx.car.app.IOnDoneCallback._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR));
                parcel2.writeNoException();
            } else if (i == 3) {
                onFailure((androidx.car.app.serialization.Bundleable) androidx.car.app.IOnDoneCallback._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR));
                parcel2.writeNoException();
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements androidx.car.app.IOnDoneCallback {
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

            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    androidx.car.app.IOnDoneCallback._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    androidx.car.app.IOnDoneCallback._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(android.os.Parcel parcel, android.os.Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends android.os.Parcelable> void writeTypedObject(android.os.Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            } else {
                parcel.writeInt(0);
            }
        }
    }
}
