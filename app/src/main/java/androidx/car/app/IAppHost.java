package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public interface IAppHost extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = "androidx$car$app$IAppHost".replace(kotlin.text.Typography.dollar, '.');

    public static class Default implements androidx.car.app.IAppHost {
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }

        @Override // androidx.car.app.IAppHost
        public void dismissAlert(int i) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.IAppHost
        public void invalidate() throws android.os.RemoteException {
        }

        @Override // androidx.car.app.IAppHost
        public androidx.car.app.serialization.Bundleable openMicrophone(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
            return null;
        }

        @Override // androidx.car.app.IAppHost
        public void sendLocation(android.location.Location location) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.IAppHost
        public void setSurfaceCallback(androidx.car.app.ISurfaceCallback iSurfaceCallback) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.IAppHost
        public void showAlert(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.IAppHost
        public void showToast(java.lang.CharSequence charSequence, int i) throws android.os.RemoteException {
        }
    }

    void dismissAlert(int i) throws android.os.RemoteException;

    void invalidate() throws android.os.RemoteException;

    androidx.car.app.serialization.Bundleable openMicrophone(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException;

    void sendLocation(android.location.Location location) throws android.os.RemoteException;

    void setSurfaceCallback(androidx.car.app.ISurfaceCallback iSurfaceCallback) throws android.os.RemoteException;

    void showAlert(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException;

    void showToast(java.lang.CharSequence charSequence, int i) throws android.os.RemoteException;

    public static abstract class Stub extends android.os.Binder implements androidx.car.app.IAppHost {
        static final int TRANSACTION_dismissAlert = 7;
        static final int TRANSACTION_invalidate = 2;
        static final int TRANSACTION_openMicrophone = 8;
        static final int TRANSACTION_sendLocation = 5;
        static final int TRANSACTION_setSurfaceCallback = 4;
        static final int TRANSACTION_showAlert = 6;
        static final int TRANSACTION_showToast = 3;

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static androidx.car.app.IAppHost asInterface(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof androidx.car.app.IAppHost)) {
                return (androidx.car.app.IAppHost) iInterfaceQueryLocalInterface;
            }
            return new androidx.car.app.IAppHost.Stub.Proxy(iBinder);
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
            switch (i) {
                case 2:
                    invalidate();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    showToast((java.lang.CharSequence) androidx.car.app.IAppHost._Parcel.readTypedObject(parcel, android.text.TextUtils.CHAR_SEQUENCE_CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    setSurfaceCallback(androidx.car.app.ISurfaceCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    sendLocation((android.location.Location) androidx.car.app.IAppHost._Parcel.readTypedObject(parcel, android.location.Location.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    showAlert((androidx.car.app.serialization.Bundleable) androidx.car.app.IAppHost._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    dismissAlert(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    androidx.car.app.serialization.Bundleable bundleableOpenMicrophone = openMicrophone((androidx.car.app.serialization.Bundleable) androidx.car.app.IAppHost._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR));
                    parcel2.writeNoException();
                    androidx.car.app.IAppHost._Parcel.writeTypedObject(parcel2, bundleableOpenMicrophone, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements androidx.car.app.IAppHost {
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

            @Override // androidx.car.app.IAppHost
            public void invalidate() throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.IAppHost
            public void showToast(java.lang.CharSequence charSequence, int i) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        android.text.TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.IAppHost
            public void setSurfaceCallback(androidx.car.app.ISurfaceCallback iSurfaceCallback) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSurfaceCallback);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.IAppHost
            public void sendLocation(android.location.Location location) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    androidx.car.app.IAppHost._Parcel.writeTypedObject(parcelObtain, location, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.IAppHost
            public void showAlert(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    androidx.car.app.IAppHost._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.IAppHost
            public void dismissAlert(int i) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.IAppHost
            public androidx.car.app.serialization.Bundleable openMicrophone(androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    androidx.car.app.IAppHost._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (androidx.car.app.serialization.Bundleable) androidx.car.app.IAppHost._Parcel.readTypedObject(parcelObtain2, androidx.car.app.serialization.Bundleable.CREATOR);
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
