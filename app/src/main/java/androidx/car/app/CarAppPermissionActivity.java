package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public class CarAppPermissionActivity extends androidx.activity.ComponentActivity {
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        maybeSetCustomBackground();
        processInternal(getIntent());
    }

    private void maybeSetCustomBackground() {
        try {
            android.content.pm.ApplicationInfo applicationInfo = getPackageManager().getApplicationInfo(getPackageName(), 128);
            int i = applicationInfo.metaData != null ? applicationInfo.metaData.getInt("androidx.car.app.theme") : 0;
            android.content.Context contextCreateConfigurationContext = createConfigurationContext(getResources().getConfiguration());
            if (i != 0) {
                contextCreateConfigurationContext.setTheme(i);
            }
            int identifier = contextCreateConfigurationContext.getResources().getIdentifier("carPermissionActivityLayout", "attr", getPackageName());
            if (identifier == 0) {
                return;
            }
            int resourceId = contextCreateConfigurationContext.getTheme().obtainStyledAttributes(new int[]{identifier}).getResourceId(0, 0);
            if (resourceId == 0) {
                return;
            }
            setContentView(resourceId);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
    }

    private void processInternal(android.content.Intent intent) {
        if (intent != null && "androidx.car.app.action.REQUEST_PERMISSIONS".equals(intent.getAction())) {
            requestPermissions(intent);
        } else {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Unexpected intent action for CarAppPermissionActivity: " + (intent == null ? "null Intent" : intent.getAction()));
            finish();
        }
    }

    private void requestPermissions(android.content.Intent intent) {
        android.os.Bundle extras = intent.getExtras();
        final androidx.car.app.IOnRequestPermissionsListener iOnRequestPermissionsListenerAsInterface = androidx.car.app.IOnRequestPermissionsListener.Stub.asInterface(extras.getBinder("androidx.car.app.action.EXTRA_ON_REQUEST_PERMISSIONS_RESULT_LISTENER_KEY"));
        java.lang.String[] stringArray = extras.getStringArray("androidx.car.app.action.EXTRA_PERMISSIONS_KEY");
        if (iOnRequestPermissionsListenerAsInterface == null || stringArray == null) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Intent to request permissions is missing the callback binder");
            finish();
        } else {
            registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions(), new androidx.activity.result.ActivityResultCallback() { // from class: androidx.car.app.CarAppPermissionActivity$$ExternalSyntheticLambda0
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(java.lang.Object obj) {
                    this.f$0.m19xe0c2baee(iOnRequestPermissionsListenerAsInterface, (java.util.Map) obj);
                }
            }).launch(stringArray);
        }
    }

    /* JADX INFO: renamed from: lambda$requestPermissions$0$androidx-car-app-CarAppPermissionActivity, reason: not valid java name */
    /* synthetic */ void m19xe0c2baee(androidx.car.app.IOnRequestPermissionsListener iOnRequestPermissionsListener, java.util.Map map) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (java.util.Map.Entry entry : map.entrySet()) {
            java.lang.Boolean bool = (java.lang.Boolean) entry.getValue();
            if (bool != null && bool.booleanValue()) {
                arrayList.add((java.lang.String) entry.getKey());
            } else {
                arrayList2.add((java.lang.String) entry.getKey());
            }
        }
        try {
            iOnRequestPermissionsListener.onRequestPermissionsResult((java.lang.String[]) arrayList.toArray(new java.lang.String[0]), (java.lang.String[]) arrayList2.toArray(new java.lang.String[0]));
        } catch (android.os.RemoteException e) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "CarAppService dead when accepting/rejecting permissions", e);
        }
        finish();
    }
}
