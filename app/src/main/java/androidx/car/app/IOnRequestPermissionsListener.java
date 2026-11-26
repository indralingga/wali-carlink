package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public interface IOnRequestPermissionsListener extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = "androidx$car$app$IOnRequestPermissionsListener".replace(kotlin.text.Typography.dollar, '.');

    public static class Default implements androidx.car.app.IOnRequestPermissionsListener {
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }

        @Override // androidx.car.app.IOnRequestPermissionsListener
        public void onRequestPermissionsResult(java.lang.String[] strArr, java.lang.String[] strArr2) throws android.os.RemoteException {
        }
    }

    void onRequestPermissionsResult(java.lang.String[] strArr, java.lang.String[] strArr2) throws android.os.RemoteException;

    public static abstract class Stub extends android.os.Binder implements androidx.car.app.IOnRequestPermissionsListener {
        static final int TRANSACTION_onRequestPermissionsResult = 2;

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static androidx.car.app.IOnRequestPermissionsListener asInterface(android.os.IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            android.os.IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof androidx.car.app.IOnRequestPermissionsListener)) {
                return (androidx.car.app.IOnRequestPermissionsListener) iInterfaceQueryLocalInterface;
            }
            return new androidx.car.app.IOnRequestPermissionsListener.Stub.Proxy(iBinder);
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
                onRequestPermissionsResult(parcel.createStringArray(), parcel.createStringArray());
                parcel2.writeNoException();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class Proxy implements androidx.car.app.IOnRequestPermissionsListener {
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

            @Override // androidx.car.app.IOnRequestPermissionsListener
            public void onRequestPermissionsResult(java.lang.String[] strArr, java.lang.String[] strArr2) throws android.os.RemoteException {
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(DESCRIPTOR);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeStringArray(strArr2);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
