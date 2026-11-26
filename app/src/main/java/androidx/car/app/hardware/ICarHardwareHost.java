package androidx.car.app.hardware;

/* JADX INFO: loaded from: classes.dex */
public interface ICarHardwareHost extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = "androidx$car$app$hardware$ICarHardwareHost".replace(kotlin.text.Typography.dollar, '.');

    public static class Default implements androidx.car.app.hardware.ICarHardwareHost {
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }

        @Override // androidx.car.app.hardware.ICarHardwareHost
        public void getCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.hardware.ICarHardwareHost
        public void subscribeCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException {
        }

        @Override // androidx.car.app.hardware.ICarHardwareHost
        public void unsubscribeCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
        }
    }

    void getCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException;

    void subscribeCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException;

    void unsubscribeCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException;

    public static abstract class Stub extends android.os.Binder implements androidx.car.app.hardware.ICarHardwareHost {
        static final int TRANSACTION_getCarHardwareResult = 2;
        static final int TRANSACTION_subscribeCarHardwareResult = 3;
        static final int TRANSACTION_unsubscribeCarHardwareResult = 4;

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static androidx.car.app.hardware.ICarHardwareHost asInterface(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof androidx.car.app.hardware.ICarHardwareHost)) {
                return (androidx.car.app.hardware.ICarHardwareHost) iInterfaceQueryLocalInterface;
            }
            return new androidx.car.app.hardware.ICarHardwareHost.Stub.Proxy(iBinder);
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
                getCarHardwareResult(parcel.readInt(), (androidx.car.app.serialization.Bundleable) androidx.car.app.hardware.ICarHardwareHost._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR), androidx.car.app.hardware.ICarHardwareResult.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i == 3) {
                subscribeCarHardwareResult(parcel.readInt(), (androidx.car.app.serialization.Bundleable) androidx.car.app.hardware.ICarHardwareHost._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR), androidx.car.app.hardware.ICarHardwareResult.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i == 4) {
                unsubscribeCarHardwareResult(parcel.readInt(), (androidx.car.app.serialization.Bundleable) androidx.car.app.hardware.ICarHardwareHost._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR));
                parcel2.writeNoException();
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements androidx.car.app.hardware.ICarHardwareHost {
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

            @Override // androidx.car.app.hardware.ICarHardwareHost
            public void getCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    androidx.car.app.hardware.ICarHardwareHost._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    parcelObtain.writeStrongInterface(iCarHardwareResult);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.hardware.ICarHardwareHost
            public void subscribeCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    androidx.car.app.hardware.ICarHardwareHost._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    parcelObtain.writeStrongInterface(iCarHardwareResult);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.car.app.hardware.ICarHardwareHost
            public void unsubscribeCarHardwareResult(int i, androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    androidx.car.app.hardware.ICarHardwareHost._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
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
