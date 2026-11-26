package androidx.car.app.managers;

/* JADX INFO: loaded from: classes.dex */
public interface ResultManager extends androidx.car.app.managers.Manager {
    android.content.ComponentName getCallingComponent();

    void setCarAppResult(int i, android.content.Intent intent);

    static androidx.car.app.managers.ResultManager create(androidx.car.app.CarContext carContext) throws java.lang.IllegalStateException {
        try {
            android.content.pm.ServiceInfo serviceInfo = androidx.car.app.CarAppMetadataHolderService.getServiceInfo(carContext);
            java.lang.String string = serviceInfo.metaData != null ? serviceInfo.metaData.getString("androidx.car.app.CarAppMetadataHolderService.RESULT_MANAGER") : null;
            if (string == null) {
                throw new java.lang.ClassNotFoundException("ResultManager metadata could not be found");
            }
            return (androidx.car.app.managers.ResultManager) java.lang.Class.forName(string).getConstructor(new java.lang.Class[0]).newInstance(new java.lang.Object[0]);
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.ReflectiveOperationException unused) {
            throw new java.lang.IllegalStateException("ResultManager not configured. Did you forget to add a dependency on the app-automotive artifact?");
        }
    }
}
