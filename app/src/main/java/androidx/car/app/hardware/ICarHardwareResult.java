package androidx.car.app.hardware;

/* JADX INFO: loaded from: classes.dex */
public interface ICarHardwareResult extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = "androidx$car$app$hardware$ICarHardwareResult".replace(kotlin.text.Typography.dollar, '.');

    public static class Default implements androidx.car.app.hardware.ICarHardwareResult {
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }

        @Override // androidx.car.app.hardware.ICarHardwareResult
        public void onCarHardwareResult(int i, boolean z, androidx.car.app.serialization.Bundleable bundleable, android.os.IBinder iBinder) throws android.os.RemoteException {
        }
    }

    void onCarHardwareResult(int i, boolean z, androidx.car.app.serialization.Bundleable bundleable, android.os.IBinder iBinder) throws android.os.RemoteException;

    public static abstract class Stub extends android.os.Binder implements androidx.car.app.hardware.ICarHardwareResult {
        static final int TRANSACTION_onCarHardwareResult = 2;

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static androidx.car.app.hardware.ICarHardwareResult asInterface(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof androidx.car.app.hardware.ICarHardwareResult)) {
                return (androidx.car.app.hardware.ICarHardwareResult) iInterfaceQueryLocalInterface;
            }
            return new androidx.car.app.hardware.ICarHardwareResult.Stub.Proxy(iBinder);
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
                onCarHardwareResult(parcel.readInt(), parcel.readInt() != 0, (androidx.car.app.serialization.Bundleable) androidx.car.app.hardware.ICarHardwareResult._Parcel.readTypedObject(parcel, androidx.car.app.serialization.Bundleable.CREATOR), parcel.readStrongBinder());
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class Proxy implements androidx.car.app.hardware.ICarHardwareResult {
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

            @Override // androidx.car.app.hardware.ICarHardwareResult
            public void onCarHardwareResult(int i, boolean z, androidx.car.app.serialization.Bundleable bundleable, android.os.IBinder iBinder) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    androidx.car.app.hardware.ICarHardwareResult._Parcel.writeTypedObject(parcelObtain, bundleable, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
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
