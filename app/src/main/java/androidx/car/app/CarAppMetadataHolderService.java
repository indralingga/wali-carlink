package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public class CarAppMetadataHolderService extends android.app.Service {
    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        throw new java.lang.UnsupportedOperationException();
    }

    private CarAppMetadataHolderService() {
    }

    public static android.content.pm.ServiceInfo getServiceInfo(android.content.Context context) throws android.content.pm.PackageManager.NameNotFoundException {
        return context.getPackageManager().getServiceInfo(new android.content.ComponentName(context, (java.lang.Class<?>) androidx.car.app.CarAppMetadataHolderService.class), androidx.car.app.CarAppMetadataHolderService.Api24Impl.getDisabledComponentFlag() | 128);
    }

    private static class Api24Impl {
        static int getDisabledComponentFlag() {
            return 512;
        }

        private Api24Impl() {
        }
    }
}
