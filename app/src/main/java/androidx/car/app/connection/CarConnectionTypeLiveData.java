package androidx.car.app.connection;

/* JADX INFO: loaded from: classes.dex */
final class CarConnectionTypeLiveData extends androidx.lifecycle.LiveData<java.lang.Integer> {
    static final java.lang.String CAR_CONNECTION_AUTHORITY = "androidx.car.app.connection";
    private static final android.net.Uri PROJECTION_HOST_URI = new android.net.Uri.Builder().scheme("content").authority(CAR_CONNECTION_AUTHORITY).build();
    private static final int QUERY_TOKEN = 42;
    private final androidx.car.app.connection.CarConnectionTypeLiveData.CarConnectionBroadcastReceiver mBroadcastReceiver = new androidx.car.app.connection.CarConnectionTypeLiveData.CarConnectionBroadcastReceiver();
    private final android.content.Context mContext;
    private final android.content.AsyncQueryHandler mQueryHandler;

    CarConnectionTypeLiveData(android.content.Context context) {
        this.mContext = context;
        this.mQueryHandler = new androidx.car.app.connection.CarConnectionTypeLiveData.CarConnectionQueryHandler(context.getContentResolver());
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter(androidx.car.app.connection.CarConnection.ACTION_CAR_CONNECTION_UPDATED);
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            androidx.car.app.connection.CarConnectionTypeLiveData.Api33Impl.registerExportedReceiver(this.mContext, this.mBroadcastReceiver, intentFilter);
        } else {
            this.mContext.registerReceiver(this.mBroadcastReceiver, intentFilter);
        }
        queryForState();
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        this.mContext.unregisterReceiver(this.mBroadcastReceiver);
        this.mQueryHandler.cancelOperation(42);
    }

    void queryForState() {
        this.mQueryHandler.startQuery(42, null, PROJECTION_HOST_URI, new java.lang.String[]{androidx.car.app.connection.CarConnection.CAR_CONNECTION_STATE}, null, null, null);
    }

    class CarConnectionQueryHandler extends android.content.AsyncQueryHandler {
        CarConnectionQueryHandler(android.content.ContentResolver contentResolver) {
            super(contentResolver);
        }

        @Override // android.content.AsyncQueryHandler
        protected void onQueryComplete(int i, java.lang.Object obj, android.database.Cursor cursor) {
            if (cursor == null) {
                android.util.Log.w(androidx.car.app.utils.LogTags.TAG_CONNECTION_TO_CAR, "Null response from content provider when checking connection to the car, treating as disconnected");
                androidx.car.app.connection.CarConnectionTypeLiveData.this.postValue(0);
                return;
            }
            int columnIndex = cursor.getColumnIndex(androidx.car.app.connection.CarConnection.CAR_CONNECTION_STATE);
            if (columnIndex < 0) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG_CONNECTION_TO_CAR, "Connection to car response is missing the connection type, treating as disconnected");
                androidx.car.app.connection.CarConnectionTypeLiveData.this.postValue(0);
            } else if (cursor.moveToNext()) {
                androidx.car.app.connection.CarConnectionTypeLiveData.this.postValue(java.lang.Integer.valueOf(cursor.getInt(columnIndex)));
            } else {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG_CONNECTION_TO_CAR, "Connection to car response is empty, treating as disconnected");
                androidx.car.app.connection.CarConnectionTypeLiveData.this.postValue(0);
            }
        }
    }

    class CarConnectionBroadcastReceiver extends android.content.BroadcastReceiver {
        CarConnectionBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            androidx.car.app.connection.CarConnectionTypeLiveData.this.queryForState();
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static void registerExportedReceiver(android.content.Context context, android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter) {
            context.registerReceiver(broadcastReceiver, intentFilter, 2);
        }
    }
}
