package androidx.car.app.constraints;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public class ConstraintManager implements androidx.car.app.managers.Manager {
    public static final int CONTENT_LIMIT_TYPE_GRID = 1;
    public static final int CONTENT_LIMIT_TYPE_LIST = 0;
    public static final int CONTENT_LIMIT_TYPE_PANE = 4;
    public static final int CONTENT_LIMIT_TYPE_PLACE_LIST = 2;
    public static final int CONTENT_LIMIT_TYPE_ROUTE_LIST = 3;
    private final androidx.car.app.CarContext mCarContext;
    private final androidx.car.app.HostDispatcher mHostDispatcher;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ContentLimitType {
    }

    public int getContentLimit(final int i) {
        java.lang.Integer num;
        try {
            num = (java.lang.Integer) this.mHostDispatcher.dispatchForResult(androidx.car.app.CarContext.CONSTRAINT_SERVICE, "getContentLimit", new androidx.car.app.HostCall() { // from class: androidx.car.app.constraints.ConstraintManager$$ExternalSyntheticLambda1
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return java.lang.Integer.valueOf(((androidx.car.app.constraints.IConstraintHost) obj).getContentLimit(i));
                }
            });
        } catch (android.os.RemoteException e) {
            android.util.Log.w(androidx.car.app.utils.LogTags.TAG, "Failed to retrieve list limit from the host, using defaults", e);
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return this.mCarContext.getResources().getInteger(getResourceIdForContentType(i));
    }

    @androidx.car.app.annotations.RequiresCarApi(6)
    public boolean isAppDrivenRefreshEnabled() {
        try {
            return java.lang.Boolean.TRUE.equals((java.lang.Boolean) this.mHostDispatcher.dispatchForResult(androidx.car.app.CarContext.CONSTRAINT_SERVICE, "isAppDrivenRefreshEnabled", new androidx.car.app.HostCall() { // from class: androidx.car.app.constraints.ConstraintManager$$ExternalSyntheticLambda0
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(((androidx.car.app.constraints.IConstraintHost) obj).isAppDrivenRefreshEnabled());
                }
            }));
        } catch (android.os.RemoteException e) {
            android.util.Log.w(androidx.car.app.utils.LogTags.TAG, "Failed to retrieve if the host supports appDriven Refresh, using defaults", e);
            return false;
        }
    }

    private int getResourceIdForContentType(int i) {
        if (i == 1) {
            return androidx.car.app.R.integer.content_limit_grid;
        }
        if (i == 2) {
            return androidx.car.app.R.integer.content_limit_place_list;
        }
        if (i == 3) {
            return androidx.car.app.R.integer.content_limit_route_list;
        }
        if (i == 4) {
            return androidx.car.app.R.integer.content_limit_pane;
        }
        return androidx.car.app.R.integer.content_limit_list;
    }

    public static androidx.car.app.constraints.ConstraintManager create(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher) {
        return new androidx.car.app.constraints.ConstraintManager((androidx.car.app.CarContext) java.util.Objects.requireNonNull(carContext), (androidx.car.app.HostDispatcher) java.util.Objects.requireNonNull(hostDispatcher));
    }

    private ConstraintManager(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher) {
        this.mCarContext = carContext;
        this.mHostDispatcher = hostDispatcher;
    }
}
