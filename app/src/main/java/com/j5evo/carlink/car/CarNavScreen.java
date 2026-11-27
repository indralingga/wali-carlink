package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarNavScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f*\u0001 \b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001OB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\rH\u0002J\b\u0010'\u001a\u00020(H\u0002J(\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-H\u0002J8\u00100\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-2\u0006\u0010,\u001a\u00020-2\u0006\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020-H\u0002J8\u00105\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-2\u0006\u0010,\u001a\u00020-2\u0006\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020-H\u0002J(\u00106\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-H\u0002J0\u00107\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-2\u0006\u0010,\u001a\u00020-2\u0006\u00108\u001a\u00020-H\u0002J0\u00109\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u0010:\u001a\u00020-2\u0006\u00103\u001a\u00020-2\u0006\u00101\u001a\u00020-2\u0006\u0010;\u001a\u00020\tH\u0002J\b\u0010<\u001a\u00020(H\u0002J\u0018\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020-H\u0016J\b\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020(2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020(2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010F\u001a\u00020(2\u0006\u0010*\u001a\u00020+H\u0002J8\u0010G\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-2\u0006\u0010,\u001a\u00020-2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u0012H\u0002J8\u0010J\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-2\u0006\u0010,\u001a\u00020-2\u0006\u0010H\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u0012H\u0002J\b\u0010K\u001a\u00020(H\u0002J\b\u0010L\u001a\u00020(H\u0002J\u0010\u0010M\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u0019H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/j5evo/carlink/car/CarNavScreen;", "Landroidx/car/app/Screen;", "Landroidx/car/app/SurfaceCallback;", "carContext", "Landroidx/car/app/CarContext;", "(Landroidx/car/app/CarContext;)V", "currentSurface", "Landroid/view/Surface;", "isRendering", "", "lastWeatherFetch", "", "latitude", "", "longitude", "mainHandler", "Landroid/os/Handler;", "miniPlayerSub", "", "miniPlayerTitle", "nearestSpklu1", "nearestSpklu1Dist", "nearestSpklu2", "nearestSpklu2Dist", "speedKmh", "", "spkluList", "", "Lcom/j5evo/carlink/car/CarNavScreen$SpkluPoint;", "surfaceHeight", "surfaceWidth", "tickerRunnable", "com/j5evo/carlink/car/CarNavScreen$tickerRunnable$1", "Lcom/j5evo/carlink/car/CarNavScreen$tickerRunnable$1;", "weatherDesc", "weatherTemp", "calcDistKm", "lat2", "lon2", "drawDashboard", "", "drawLogo", "c", "Landroid/graphics/Canvas;", "cx", "", "cy", "radius", "drawMiniPlayerBar", "w", "h", "top", "bottom", "drawQuickChips", "drawSpeedometerWidget", "drawSpkluSection", "startY", "drawWeatherWidget", "right", "alignRight", "fetchWeather", "onClick", "x", "y", "onGetTemplate", "Landroidx/car/app/model/Template;", "onSurfaceAvailable", "container", "Landroidx/car/app/SurfaceContainer;", "onSurfaceDestroyed", "renderCanvas", "renderLandscape", "timeStr", "dateStr", "renderPortrait", "startLocationUpdates", "updateNearestSpklu", "weatherCodeToDesc", "code", "SpkluPoint", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarNavScreen extends androidx.car.app.Screen implements androidx.car.app.SurfaceCallback {
    public static final int $stable = 8;
    private android.view.Surface currentSurface;
    private boolean isRendering;
    private long lastWeatherFetch;
    private double latitude;
    private double longitude;
    private final android.os.Handler mainHandler;
    private java.lang.String miniPlayerSub;
    private java.lang.String miniPlayerTitle;
    private java.lang.String nearestSpklu1;
    private java.lang.String nearestSpklu1Dist;
    private java.lang.String nearestSpklu2;
    private java.lang.String nearestSpklu2Dist;
    private int speedKmh;
    private final java.util.List<com.j5evo.carlink.car.CarNavScreen.SpkluPoint> spkluList;
    private int surfaceHeight;
    private int surfaceWidth;
    private final com.j5evo.carlink.car.CarNavScreen$tickerRunnable$1 tickerRunnable;
    private java.lang.String weatherDesc;
    private java.lang.String weatherTemp;

    private final java.lang.String weatherCodeToDesc(int code) {
        if (code == 0) {
            return "Cerah";
        }
        if (code == 1 || code == 2 || code == 3) {
            return "Berawan";
        }
        if (code != 95 && code != 96) {
            switch (code) {
                case 45:
                case 48:
                    return "Berkabut";
                case androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                case androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                case androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                case kotlinx.coroutines.internal.LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 63:
                case androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    return "Hujan";
                case 71:
                case 73:
                case 75:
                    return "Salju";
                case 99:
                    break;
                default:
                    switch (code) {
                        case androidx.car.app.hardware.common.CarZone.CAR_ZONE_COLUMN_DRIVER /* 80 */:
                        case 81:
                        case 82:
                            return "Hujan Lebat";
                        default:
                            return "Cerah";
                    }
            }
        }
        return "Badai";
    }

    @Override // androidx.car.app.SurfaceCallback
    public void onClick(float x, float y) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.j5evo.carlink.car.CarNavScreen$tickerRunnable$1] */
    public CarNavScreen(androidx.car.app.CarContext carContext) throws java.lang.Throwable {
        super(carContext);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carContext, "carContext");
        this.surfaceWidth = 720;
        this.surfaceHeight = 1280;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.latitude = -6.868571d;
        this.longitude = 107.577828d;
        this.weatherTemp = "--°C";
        this.weatherDesc = "Memuat...";
        this.nearestSpklu1 = "";
        this.nearestSpklu1Dist = "";
        this.nearestSpklu2 = "";
        this.nearestSpklu2Dist = "";
        this.miniPlayerTitle = "YouTube Audio & Vide...";
        this.miniPlayerSub = "J5Evo Carlink · Siap Diputar";
        this.spkluList = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new com.j5evo.carlink.car.CarNavScreen.SpkluPoint[]{new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("SPKLU PLN Sukaasih", "PLN", -6.8790549d, 107.5972977d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("SPKLU Surapati Cikutra", "PLN", -6.8992806d, 107.6412038d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Voltron Dago Juanda", "VOLTRON", -6.9022231d, 107.6118761d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Shell Setiabudi Bandung", "SHELL", -6.8631d, 107.5939d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Cihampelas Walk Ciwalk", "CASION", -6.8942d, 107.6047d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("PVJ Mall Sukajadi Bandung", "VOLTRON", -6.8893d, 107.5961d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("PLN UP3 Bandung Pasteur", "PLN", -6.8962d, 107.5855d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Auto2000 Pasteur Bandung", "ASTRA", -6.8928d, 107.5756d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("PLN UID Gambir", "PLN", -6.1764d, 106.8306d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Senayan City", "VOLTRON", -6.2272d, 106.7974d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Shell Antasari Jakarta", "SHELL", -6.2731d, 106.8048d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Rest Area KM 72A Cipularang", "PLN", -6.5592d, 107.4478d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Rest Area KM 57 Tol Japek", "PLN", -6.3768d, 107.2847d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("Trans Studio Mall Bandung", "VOLTRON", -6.9272d, 107.6368d), new com.j5evo.carlink.car.CarNavScreen.SpkluPoint("i-Green Dago Bandung", "i-GREEN", -6.8864d, 107.6144d)});
        this.tickerRunnable = new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarNavScreen$tickerRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                android.view.Surface surface;
                if (this.this$0.isRendering && (surface = this.this$0.currentSurface) != null && surface.isValid()) {
                    this.this$0.drawDashboard();
                    this.this$0.mainHandler.postDelayed(this, 1000L);
                }
            }
        };
        try {
            ((androidx.car.app.AppManager) carContext.getCarService(androidx.car.app.AppManager.class)).setSurfaceCallback(this);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        startLocationUpdates();
        fetchWeather();
        updateNearestSpklu();
        com.j5evo.carlink.license.LicenseManager.syncLicenseWithServer$default(com.j5evo.carlink.license.LicenseManager.INSTANCE, carContext, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarNavScreen.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/j5evo/carlink/car/CarNavScreen$SpkluPoint;", "", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "", "provider", "lat", "", "lon", "(Ljava/lang/String;Ljava/lang/String;DD)V", "getLat", "()D", "getLon", "getName", "()Ljava/lang/String;", "getProvider", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final /* data */ class SpkluPoint {
        private final double lat;
        private final double lon;
        private final java.lang.String name;
        private final java.lang.String provider;

        public static /* synthetic */ com.j5evo.carlink.car.CarNavScreen.SpkluPoint copy$default(com.j5evo.carlink.car.CarNavScreen.SpkluPoint spkluPoint, java.lang.String str, java.lang.String str2, double d, double d2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = spkluPoint.name;
            }
            if ((i & 2) != 0) {
                str2 = spkluPoint.provider;
            }
            java.lang.String str3 = str2;
            if ((i & 4) != 0) {
                d = spkluPoint.lat;
            }
            double d3 = d;
            if ((i & 8) != 0) {
                d2 = spkluPoint.lon;
            }
            return spkluPoint.copy(str, str3, d3, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getProvider() {
            return this.provider;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getLon() {
            return this.lon;
        }

        public final com.j5evo.carlink.car.CarNavScreen.SpkluPoint copy(java.lang.String name, java.lang.String provider, double lat, double lon) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
            return new com.j5evo.carlink.car.CarNavScreen.SpkluPoint(name, provider, lat, lon);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.car.CarNavScreen.SpkluPoint)) {
                return false;
            }
            com.j5evo.carlink.car.CarNavScreen.SpkluPoint spkluPoint = (com.j5evo.carlink.car.CarNavScreen.SpkluPoint) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.name, spkluPoint.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.provider, spkluPoint.provider) && java.lang.Double.compare(this.lat, spkluPoint.lat) == 0 && java.lang.Double.compare(this.lon, spkluPoint.lon) == 0;
        }

        public final double getLat() {
            return this.lat;
        }

        public final double getLon() {
            return this.lon;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.lang.String getProvider() {
            return this.provider;
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.provider.hashCode()) * 31) + java.lang.Double.hashCode(this.lat)) * 31) + java.lang.Double.hashCode(this.lon);
        }

        public java.lang.String toString() {
            return "SpkluPoint(name=" + this.name + ", provider=" + this.provider + ", lat=" + this.lat + ", lon=" + this.lon + ")";
        }

        public SpkluPoint(java.lang.String name, java.lang.String provider, double d, double d2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
            this.name = name;
            this.provider = provider;
            this.lat = d;
            this.lon = d2;
        }
    }

    private final void startLocationUpdates() {
        try {
            java.lang.Object systemService = getCarContext().getSystemService("location");
            android.location.LocationManager locationManager = systemService instanceof android.location.LocationManager ? (android.location.LocationManager) systemService : null;
            com.j5evo.carlink.car.CarNavScreen$startLocationUpdates$listener$1 carNavScreen$startLocationUpdates$listener$1 = new com.j5evo.carlink.car.CarNavScreen$startLocationUpdates$listener$1(this);
            if (locationManager != null) {
                locationManager.requestLocationUpdates("gps", 3000L, 5.0f, carNavScreen$startLocationUpdates$listener$1);
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:6:0x0036  */
    public final void updateNearestSpklu() {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        java.util.List listSortedWith = kotlin.collections.CollectionsKt.sortedWith(this.spkluList, new java.util.Comparator() { // from class: com.j5evo.carlink.car.CarNavScreen$updateNearestSpklu$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                com.j5evo.carlink.car.CarNavScreen.SpkluPoint spkluPoint = (com.j5evo.carlink.car.CarNavScreen.SpkluPoint) t;
                double lat = spkluPoint.getLat() - this.this$0.latitude;
                double lon = spkluPoint.getLon() - this.this$0.longitude;
                java.lang.Double dValueOf = java.lang.Double.valueOf(java.lang.Math.sqrt((lat * lat) + (lon * lon)));
                com.j5evo.carlink.car.CarNavScreen.SpkluPoint spkluPoint2 = (com.j5evo.carlink.car.CarNavScreen.SpkluPoint) t2;
                double lat2 = spkluPoint2.getLat() - this.this$0.latitude;
                double lon2 = spkluPoint2.getLon() - this.this$0.longitude;
                return kotlin.comparisons.ComparisonsKt.compareValues(dValueOf, java.lang.Double.valueOf(java.lang.Math.sqrt((lat2 * lat2) + (lon2 * lon2))));
            }
        });
        com.j5evo.carlink.car.CarNavScreen.SpkluPoint spkluPoint = (com.j5evo.carlink.car.CarNavScreen.SpkluPoint) kotlin.collections.CollectionsKt.getOrNull(listSortedWith, 0);
        com.j5evo.carlink.car.CarNavScreen.SpkluPoint spkluPoint2 = (com.j5evo.carlink.car.CarNavScreen.SpkluPoint) kotlin.collections.CollectionsKt.getOrNull(listSortedWith, 1);
        java.lang.String str4 = "";
        if (spkluPoint != null) {
            str = "⚡ " + spkluPoint.getName();
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        this.nearestSpklu1 = str;
        if (spkluPoint != null) {
            str2 = calcDistKm(spkluPoint.getLat(), spkluPoint.getLon()) + " km · " + spkluPoint.getProvider();
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        this.nearestSpklu1Dist = str2;
        if (spkluPoint2 != null) {
            str3 = "⚡ " + spkluPoint2.getName();
            if (str3 == null) {
                str3 = "";
            }
        } else {
            str3 = "";
        }
        this.nearestSpklu2 = str3;
        if (spkluPoint2 != null) {
            java.lang.String str5 = calcDistKm(spkluPoint2.getLat(), spkluPoint2.getLon()) + " km · " + spkluPoint2.getProvider();
            if (str5 != null) {
                str4 = str5;
            }
        }
        this.nearestSpklu2Dist = str4;
    }

    private final java.lang.String calcDistKm(double lat2, double lon2) {
        double d = lat2 - this.latitude;
        double d2 = lon2 - this.longitude;
        double dSqrt = java.lang.Math.sqrt((d * d) + (d2 * d2)) * 111.0d;
        if (dSqrt >= 10.0d) {
            return java.lang.String.valueOf((int) dSqrt);
        }
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        java.lang.String str = java.lang.String.format("%.1f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Double.valueOf(dSqrt)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchWeather() {
        this.lastWeatherFetch = java.lang.System.currentTimeMillis();
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarNavScreen$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarNavScreen.fetchWeather$lambda$7(this.f$0);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchWeather$lambda$7(final com.j5evo.carlink.car.CarNavScreen this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            org.json.JSONObject jSONObjectOptJSONObject = new org.json.JSONObject(new java.lang.String(kotlin.io.TextStreamsKt.readBytes(new java.net.URL("https://api.open-meteo.com/v1/forecast?latitude=" + this$0.latitude + "&longitude=" + this$0.longitude + "&current_weather=true")), kotlin.text.Charsets.UTF_8)).optJSONObject("current_weather");
            final java.lang.Double dValueOf = jSONObjectOptJSONObject != null ? java.lang.Double.valueOf(jSONObjectOptJSONObject.optDouble("temperature", Double.NaN)) : null;
            final java.lang.String strWeatherCodeToDesc = this$0.weatherCodeToDesc(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("weathercode", -1) : -1);
            this$0.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarNavScreen$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.car.CarNavScreen.fetchWeather$lambda$7$lambda$5(dValueOf, this$0, strWeatherCodeToDesc);
                }
            });
        } catch (java.lang.Exception unused) {
            this$0.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarNavScreen$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.car.CarNavScreen.fetchWeather$lambda$7$lambda$6(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchWeather$lambda$7$lambda$5(java.lang.Double d, com.j5evo.carlink.car.CarNavScreen this$0, java.lang.String desc) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(desc, "$desc");
        if (d != null && !java.lang.Double.isNaN(d.doubleValue())) {
            this$0.weatherTemp = ((int) d.doubleValue()) + "°C";
        }
        this$0.weatherDesc = desc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchWeather$lambda$7$lambda$6(com.j5evo.carlink.car.CarNavScreen this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.weatherDesc = "N/A";
    }

    @Override // androidx.car.app.SurfaceCallback
    public void onSurfaceAvailable(androidx.car.app.SurfaceContainer container) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "container");
        this.currentSurface = container.getSurface();
        this.surfaceWidth = container.getWidth() > 0 ? container.getWidth() : 720;
        this.surfaceHeight = container.getHeight() > 0 ? container.getHeight() : 1280;
        this.isRendering = true;
        updateNearestSpklu();
        this.mainHandler.post(this.tickerRunnable);
    }

    @Override // androidx.car.app.SurfaceCallback
    public void onSurfaceDestroyed(androidx.car.app.SurfaceContainer container) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "container");
        this.isRendering = false;
        this.mainHandler.removeCallbacks(this.tickerRunnable);
        this.currentSurface = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawDashboard() {
        android.view.Surface surface = this.currentSurface;
        if (surface == null || !surface.isValid()) {
            return;
        }
        android.graphics.Canvas canvasLockCanvas = null;
        try {
            try {
                try {
                    canvasLockCanvas = surface.lockCanvas(null);
                    if (canvasLockCanvas != null) {
                        renderCanvas(canvasLockCanvas);
                    }
                    if (canvasLockCanvas != null) {
                        surface.unlockCanvasAndPost(canvasLockCanvas);
                    }
                } catch (java.lang.Throwable th) {
                    if (canvasLockCanvas != null) {
                        try {
                            surface.unlockCanvasAndPost(canvasLockCanvas);
                        } catch (java.lang.Exception e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (java.lang.Exception e2) {
                e2.printStackTrace();
                if (canvasLockCanvas == null) {
                } else {
                    surface.unlockCanvasAndPost(canvasLockCanvas);
                }
            }
        } catch (java.lang.Exception e3) {
            e3.printStackTrace();
        }
    }

    private final void renderCanvas(android.graphics.Canvas c) {
        float f = this.surfaceWidth;
        float f2 = this.surfaceHeight;
        float f3 = f / 2.0f;
        boolean z = f2 > f;
        c.drawColor(android.graphics.Color.parseColor("#080D1A"));
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setShader(new android.graphics.LinearGradient(f3, 0.0f, f3, f2, new int[]{android.graphics.Color.parseColor("#0D1525"), android.graphics.Color.parseColor("#080D1A"), android.graphics.Color.parseColor("#0A1020")}, new float[]{0.0f, 0.5f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        c.drawRect(0.0f, 0.0f, f, f2, paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#0B1622"));
        c.drawRect(0.0f, f2 * 0.25f, f, f2 * 0.78f, paint2);
        java.lang.String str = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(new java.util.Date());
        java.lang.String str2 = new java.text.SimpleDateFormat("EEEE, d MMMM yyyy", new java.util.Locale("id", "ID")).format(new java.util.Date());
        if (z) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            kotlin.jvm.internal.Intrinsics.checkNotNull(str2);
            renderPortrait(c, f, f2, f3, str, str2);
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            kotlin.jvm.internal.Intrinsics.checkNotNull(str2);
            renderLandscape(c, f, f2, f3, str, str2);
        }
    }

    private final void renderPortrait(android.graphics.Canvas c, float w, float h, float cx, java.lang.String timeStr, java.lang.String dateStr) {
        java.lang.String string;
        float f = w * 0.13f;
        float f2 = w * 0.1f;
        drawSpeedometerWidget(c, f, f, f2);
        float f3 = w * 0.04f;
        drawWeatherWidget(c, w - f3, f3, w, true);
        float fCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(f, 85.0f);
        float f4 = 0.26f * h;
        drawLogo(c, cx, f4, fCoerceAtMost);
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(-1);
        paint.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.05f * w, 18.0f, 30.0f));
        paint.setAntiAlias(true);
        paint.setFakeBoldText(true);
        paint.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("J5Evo Carlink", cx, f4 + fCoerceAtMost + (0.072f * w), paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint2.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.2f * w, 72.0f, 130.0f));
        paint2.setAntiAlias(true);
        paint2.setFakeBoldText(true);
        paint2.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText(timeStr, cx, 0.505f * h, paint2);
        android.graphics.Paint paint3 = new android.graphics.Paint();
        paint3.setColor(android.graphics.Color.parseColor("#8094B0"));
        paint3.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.038f * w, 13.0f, 22.0f));
        paint3.setAntiAlias(true);
        paint3.setTextAlign(android.graphics.Paint.Align.CENTER);
        if (dateStr.length() > 0) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            java.lang.String strValueOf = java.lang.String.valueOf(dateStr.charAt(0));
            kotlin.jvm.internal.Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            java.lang.String upperCase = strValueOf.toUpperCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            java.lang.StringBuilder sbAppend = sb.append((java.lang.Object) upperCase);
            java.lang.String strSubstring = dateStr.substring(1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            string = sbAppend.append(strSubstring).toString();
        } else {
            string = dateStr;
        }
        c.drawText(string, cx, 0.565f * h, paint3);
        android.graphics.Paint paint4 = new android.graphics.Paint();
        paint4.setColor(android.graphics.Color.parseColor("#1A3050"));
        paint4.setStrokeWidth(1.0f);
        float f5 = h * 0.595f;
        c.drawLine(f2, f5, w * 0.9f, f5, paint4);
        drawMiniPlayerBar(c, w, h, cx, h * 0.615f, h * 0.705f);
        drawQuickChips(c, w, h, cx, h * 0.725f, h * 0.795f);
        if (this.nearestSpklu1.length() > 0) {
            drawSpkluSection(c, w, h, cx, h * 0.82f);
        }
        android.graphics.Paint paint5 = new android.graphics.Paint();
        paint5.setColor(android.graphics.Color.parseColor("#3A4A5E"));
        paint5.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.028f * w, 10.0f, 15.0f));
        paint5.setAntiAlias(true);
        paint5.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("Copyright © Ghany", cx, 0.965f * h, paint5);
        android.graphics.Paint paint6 = new android.graphics.Paint();
        paint6.setColor(android.graphics.Color.parseColor("#4A6080"));
        paint6.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.03f * w, 10.0f, 15.0f));
        paint6.setAntiAlias(true);
        c.drawText("@almazindonesia", 24.0f, 0.935f * h, paint6);
        c.drawText("carlink.almazindonesia.id", 24.0f, 0.962f * h, paint6);
    }

    private final void renderLandscape(android.graphics.Canvas c, float w, float h, float cx, java.lang.String timeStr, java.lang.String dateStr) {
        java.lang.String string = dateStr;
        float f = w * 0.28f;
        float f2 = w * 0.72f;
        float f3 = 0.18f * h;
        drawSpeedometerWidget(c, f, 0.28f * h, f3);
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.22f * h, 60.0f, 110.0f));
        paint.setAntiAlias(true);
        paint.setFakeBoldText(true);
        paint.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText(timeStr, f, 0.62f * h, paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#8094B0"));
        paint2.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.05f * h, 14.0f, 22.0f));
        paint2.setAntiAlias(true);
        paint2.setTextAlign(android.graphics.Paint.Align.CENTER);
        if (string.length() > 0) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            java.lang.String strValueOf = java.lang.String.valueOf(string.charAt(0));
            kotlin.jvm.internal.Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            java.lang.String upperCase = strValueOf.toUpperCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            java.lang.StringBuilder sbAppend = sb.append((java.lang.Object) upperCase);
            java.lang.String strSubstring = string.substring(1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            string = sbAppend.append(strSubstring).toString();
        }
        c.drawText(string, f, 0.72f * h, paint2);
        float fCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(f3, 80.0f);
        float f4 = 0.38f * h;
        drawLogo(c, cx, f4, fCoerceAtMost);
        android.graphics.Paint paint3 = new android.graphics.Paint();
        paint3.setColor(-1);
        paint3.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.07f * h, 18.0f, 28.0f));
        paint3.setAntiAlias(true);
        paint3.setFakeBoldText(true);
        paint3.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("J5Evo Carlink", cx, f4 + fCoerceAtMost + (0.1f * h), paint3);
        drawWeatherWidget(c, f2 + f3, h * 0.08f, w, true);
        if (this.nearestSpklu1.length() > 0) {
            drawSpkluSection(c, w, h, f2, h * 0.52f);
        }
        drawMiniPlayerBar(c, w, h, cx, h * 0.79f, h * 0.88f);
        drawQuickChips(c, w, h, cx, h * 0.9f, h * 0.97f);
    }

    private final void drawLogo(android.graphics.Canvas c, float cx, float cy, float radius) {
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#0A2A3A"));
        paint.setStyle(android.graphics.Paint.Style.FILL);
        paint.setAntiAlias(true);
        c.drawCircle(cx, cy, 1.08f * radius, paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#0E1F35"));
        paint2.setStyle(android.graphics.Paint.Style.FILL);
        paint2.setAntiAlias(true);
        c.drawCircle(cx, cy, radius, paint2);
        android.graphics.Paint paint3 = new android.graphics.Paint();
        paint3.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeWidth(kotlin.ranges.RangesKt.coerceAtLeast(0.05f * radius, 2.0f));
        paint3.setAntiAlias(true);
        c.drawCircle(cx, cy, radius, paint3);
        android.graphics.Paint paint4 = new android.graphics.Paint();
        paint4.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint4.setTextSize(0.62f * radius);
        paint4.setAntiAlias(true);
        paint4.setFakeBoldText(true);
        paint4.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("J5", cx, cy, paint4);
        android.graphics.Paint paint5 = new android.graphics.Paint();
        paint5.setColor(android.graphics.Color.parseColor("#00B8D4"));
        paint5.setTextSize(0.36f * radius);
        paint5.setAntiAlias(true);
        paint5.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("EVO", cx, cy + (radius * 0.48f), paint5);
    }

    private final void drawSpeedometerWidget(android.graphics.Canvas c, float cx, float cy, float radius) {
        android.graphics.RectF rectF = new android.graphics.RectF(cx - radius, cy - radius, cx + radius, cy + radius);
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#152033"));
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        float f = radius * 0.12f;
        paint.setStrokeWidth(f);
        paint.setAntiAlias(true);
        c.drawArc(rectF, 135.0f, 270.0f, false, paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        paint2.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        c.drawArc(rectF, 135.0f, kotlin.ranges.RangesKt.coerceAtLeast(kotlin.ranges.RangesKt.coerceIn(this.speedKmh / 180.0f, 0.0f, 1.0f) * 270.0f, 5.0f), false, paint2);
        android.graphics.Paint paint3 = new android.graphics.Paint();
        paint3.setColor(-1);
        paint3.setTextSize(0.68f * radius);
        paint3.setAntiAlias(true);
        paint3.setFakeBoldText(true);
        paint3.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText(java.lang.String.valueOf(this.speedKmh), cx, (0.22f * radius) + cy, paint3);
        android.graphics.Paint paint4 = new android.graphics.Paint();
        paint4.setColor(android.graphics.Color.parseColor("#5A6E85"));
        paint4.setTextSize(0.28f * radius);
        paint4.setAntiAlias(true);
        paint4.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("km/h", cx, cy + (radius * 0.55f), paint4);
    }

    private final void drawWeatherWidget(android.graphics.Canvas c, float right, float top, float w, boolean alignRight) {
        android.graphics.Paint.Align align = alignRight ? android.graphics.Paint.Align.RIGHT : android.graphics.Paint.Align.LEFT;
        if (!alignRight) {
            right = w - right;
        }
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#00E5FF"));
        float f = 0.055f * w;
        paint.setTextSize(kotlin.ranges.RangesKt.coerceIn(f, 18.0f, 32.0f));
        paint.setAntiAlias(true);
        paint.setFakeBoldText(true);
        paint.setTextAlign(align);
        float f2 = top + f;
        c.drawText(this.weatherTemp, right, f2, paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#8094B0"));
        paint2.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.032f * w, 11.0f, 18.0f));
        paint2.setAntiAlias(true);
        paint2.setTextAlign(align);
        c.drawText(this.weatherDesc, right, f2 + (w * 0.04f), paint2);
    }

    private final void drawMiniPlayerBar(android.graphics.Canvas c, float w, float h, float cx, float top, float bottom) {
        float f = 0.055f * w;
        float f2 = bottom - top;
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#0E1F35"));
        paint.setStyle(android.graphics.Paint.Style.FILL);
        paint.setAntiAlias(true);
        float f3 = w - f;
        android.graphics.RectF rectF = new android.graphics.RectF(f, top, f3, bottom);
        c.drawRoundRect(rectF, 18.0f, 18.0f, paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#1A3050"));
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint2.setStrokeWidth(1.0f);
        paint2.setAntiAlias(true);
        c.drawRoundRect(rectF, 18.0f, 18.0f, paint2);
        float f4 = f + (0.5f * f2);
        float f5 = (f2 / 2.0f) + top;
        float f6 = 0.3f * f2;
        android.graphics.Paint paint3 = new android.graphics.Paint();
        paint3.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint3.setStyle(android.graphics.Paint.Style.FILL);
        paint3.setAntiAlias(true);
        c.drawCircle(f4, f5, f6, paint3);
        android.graphics.Paint paint4 = new android.graphics.Paint();
        paint4.setColor(android.graphics.Color.parseColor("#080D1A"));
        paint4.setTextSize(1.1f * f6);
        paint4.setAntiAlias(true);
        paint4.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("♪", f4, (0.35f * f6) + f5, paint4);
        float f7 = f4 + f6 + 18.0f;
        android.graphics.Paint paint5 = new android.graphics.Paint();
        paint5.setColor(-1);
        paint5.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.28f * f2, 12.0f, 18.0f));
        paint5.setAntiAlias(true);
        paint5.setFakeBoldText(true);
        c.drawText(this.miniPlayerTitle, f7, (0.42f * f2) + top, paint5);
        android.graphics.Paint paint6 = new android.graphics.Paint();
        paint6.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint6.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.23f * f2, 10.0f, 15.0f));
        paint6.setAntiAlias(true);
        c.drawText(this.miniPlayerSub, f7, bottom - (0.22f * f2), paint6);
        float f8 = f3 - (w * 0.32f);
        float f9 = 0.55f * f2;
        float f10 = top + (f2 * 0.8f);
        long j = 360;
        long jCurrentTimeMillis = (java.lang.System.currentTimeMillis() / ((long) 200)) % j;
        android.graphics.Paint paint7 = new android.graphics.Paint();
        paint7.setColor(android.graphics.Color.parseColor("#00E5FF"));
        paint7.setStyle(android.graphics.Paint.Style.FILL);
        paint7.setAntiAlias(true);
        for (int i = 0; i < 5; i++) {
            android.graphics.Paint paint8 = paint7;
            float f11 = f8 + (i * 14.0f);
            android.graphics.RectF rectF2 = new android.graphics.RectF(f11, f10 - (((((float) java.lang.Math.abs(java.lang.Math.sin(java.lang.Math.toRadians((((long) (i * 60)) + jCurrentTimeMillis) % j)))) * 0.8f) + 0.2f) * f9), f11 + 8.0f, f10);
            paint7 = paint8;
            c.drawRoundRect(rectF2, 4.0f, 4.0f, paint7);
        }
        float f12 = f3 - 16.0f;
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(f2 * 0.32f, 12.0f, 20.0f);
        android.graphics.Paint paint9 = new android.graphics.Paint();
        paint9.setColor(android.graphics.Color.parseColor("#5A6E85"));
        paint9.setTextSize(fCoerceIn);
        paint9.setAntiAlias(true);
        paint9.setTextAlign(android.graphics.Paint.Align.CENTER);
        android.graphics.Paint paint10 = new android.graphics.Paint();
        paint10.setColor(android.graphics.Color.parseColor("#8094B0"));
        paint10.setTextSize(1.2f * fCoerceIn);
        paint10.setAntiAlias(true);
        paint10.setTextAlign(android.graphics.Paint.Align.CENTER);
        float f13 = (0.36f * fCoerceIn) + f5;
        c.drawText("⏮", f12 - (3.0f * fCoerceIn), f13, paint9);
        c.drawText("▶", f12 - (1.4f * fCoerceIn), f5 + (fCoerceIn * 0.4f), paint10);
        c.drawText("⏭", f12, f13, paint9);
    }

    /* JADX INFO: compiled from: CarNavScreen.kt */
    @kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J,\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"com/j5evo/carlink/car/CarNavScreen$drawQuickChips$Chip", "", "icon", "", "label", "colorHex", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getColorHex", "()Ljava/lang/String;", "getIcon", "getLabel", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/j5evo/carlink/car/CarNavScreen$drawQuickChips$Chip;", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Chip {
        private final java.lang.String colorHex;
        private final java.lang.String icon;
        private final java.lang.String label;

        public static /* synthetic */ com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip copy$default(com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip chip, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = chip.icon;
            }
            if ((i & 2) != 0) {
                str2 = chip.label;
            }
            if ((i & 4) != 0) {
                str3 = chip.colorHex;
            }
            return chip.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getColorHex() {
            return this.colorHex;
        }

        public final com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip copy(java.lang.String icon, java.lang.String label, java.lang.String colorHex) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icon, "icon");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(colorHex, "colorHex");
            return new com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip(icon, label, colorHex);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip)) {
                return false;
            }
            com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip chip = (com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.icon, chip.icon) && kotlin.jvm.internal.Intrinsics.areEqual(this.label, chip.label) && kotlin.jvm.internal.Intrinsics.areEqual(this.colorHex, chip.colorHex);
        }

        public final java.lang.String getColorHex() {
            return this.colorHex;
        }

        public final java.lang.String getIcon() {
            return this.icon;
        }

        public final java.lang.String getLabel() {
            return this.label;
        }

        public int hashCode() {
            return (((this.icon.hashCode() * 31) + this.label.hashCode()) * 31) + this.colorHex.hashCode();
        }

        public java.lang.String toString() {
            return "Chip(icon=" + this.icon + ", label=" + this.label + ", colorHex=" + this.colorHex + ")";
        }

        public Chip(java.lang.String icon, java.lang.String label, java.lang.String colorHex) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icon, "icon");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(colorHex, "colorHex");
            this.icon = icon;
            this.label = label;
            this.colorHex = colorHex;
        }
    }

    private final void drawQuickChips(android.graphics.Canvas c, float w, float h, float cx, float top, float bottom) {
        float f = 0.055f * w;
        float f2 = bottom - top;
        float f3 = 12.0f;
        float f4 = 2.0f;
        float f5 = ((w - (f * 2.0f)) - (2 * 12.0f)) / 3;
        int i = 0;
        boolean z = true;
        for (java.lang.Object obj : kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip[]{new com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip("▶", "YouTube", "#FF2D55"), new com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip("▤", "Media", "#00E5FF"), new com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip("◎", "AI Asisten", "#7C3AED")})) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip chip = (com.j5evo.carlink.car.CarNavScreen.drawQuickChips.Chip) obj;
            float f6 = (i * (f5 + f3)) + f;
            float f7 = f6 + f5;
            int color = android.graphics.Color.parseColor(chip.getColorHex());
            float f8 = (f6 + f7) / f4;
            android.graphics.Paint paint = new android.graphics.Paint();
            paint.setColor(android.graphics.Color.parseColor("#0E1F35"));
            paint.setStyle(android.graphics.Paint.Style.FILL);
            paint.setAntiAlias(z);
            c.drawRoundRect(new android.graphics.RectF(f6, top, f7, bottom), 16.0f, 16.0f, paint);
            android.graphics.Paint paint2 = new android.graphics.Paint();
            paint2.setColor(color);
            paint2.setStyle(android.graphics.Paint.Style.STROKE);
            paint2.setStrokeWidth(1.5f);
            paint2.setAntiAlias(true);
            paint2.setAlpha(com.j5evo.carlink.ui.view.Custom2ClusterGaugeView.MAX_SPEED);
            c.drawRoundRect(new android.graphics.RectF(f6, top, f7, bottom), 16.0f, 16.0f, paint2);
            android.graphics.Paint paint3 = new android.graphics.Paint();
            paint3.setColor(color);
            paint3.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.42f * f2, 14.0f, 26.0f));
            paint3.setAntiAlias(true);
            paint3.setTextAlign(android.graphics.Paint.Align.CENTER);
            c.drawText(chip.getIcon(), f8, (top + (f2 / f4)) - (0.03f * f2), paint3);
            android.graphics.Paint paint4 = new android.graphics.Paint();
            paint4.setColor(-1);
            paint4.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.25f * f2, 9.0f, 14.0f));
            paint4.setAntiAlias(true);
            paint4.setTextAlign(android.graphics.Paint.Align.CENTER);
            c.drawText(chip.getLabel(), f8, bottom - (0.1f * f2), paint4);
            z = true;
            i = i2;
            f3 = 12.0f;
            f4 = 2.0f;
        }
    }

    private final void drawSpkluSection(android.graphics.Canvas c, float w, float h, float cx, float startY) {
        float f = 0.055f * w;
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#5A6E85"));
        float f2 = 0.03f * w;
        paint.setTextSize(kotlin.ranges.RangesKt.coerceIn(f2, 10.0f, 16.0f));
        paint.setAntiAlias(true);
        paint.setTextAlign(android.graphics.Paint.Align.CENTER);
        c.drawText("⚡ SPKLU Terdekat", cx, startY, paint);
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(android.graphics.Color.parseColor("#00FFB2"));
        paint2.setTextSize(kotlin.ranges.RangesKt.coerceIn(f2, 10.0f, 16.0f));
        paint2.setAntiAlias(true);
        android.graphics.Paint paint3 = new android.graphics.Paint();
        paint3.setColor(android.graphics.Color.parseColor("#8094B0"));
        paint3.setTextSize(kotlin.ranges.RangesKt.coerceIn(0.026f * w, 9.0f, 14.0f));
        paint3.setAntiAlias(true);
        paint3.setTextAlign(android.graphics.Paint.Align.RIGHT);
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(0.04f * w, 14.0f, 22.0f);
        if (this.nearestSpklu1.length() > 0) {
            float f3 = startY + fCoerceIn;
            c.drawText(this.nearestSpklu1, f, f3, paint2);
            c.drawText(this.nearestSpklu1Dist, w - f, f3, paint3);
        }
        if (this.nearestSpklu2.length() > 0) {
            float f4 = startY + (fCoerceIn * 2.1f);
            c.drawText(this.nearestSpklu2, f, f4, paint2);
            c.drawText(this.nearestSpklu2Dist, w - f, f4, paint3);
        }
    }

    @Override // androidx.car.app.Screen
    public androidx.car.app.model.Template onGetTemplate() {
        androidx.car.app.model.Action actionBuild = new androidx.car.app.model.Action.Builder().setTitle("Buka di HP").setOnClickListener(new androidx.car.app.model.OnClickListener() { // from class: com.j5evo.carlink.car.CarNavScreen$$ExternalSyntheticLambda1
            @Override // androidx.car.app.model.OnClickListener
            public final void onClick() {
                com.j5evo.carlink.car.CarNavScreen.onGetTemplate$lambda$52(this.f$0);
            }
        }).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        androidx.car.app.model.ActionStrip actionStripBuild = new androidx.car.app.model.ActionStrip.Builder().addAction(actionBuild).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(actionStripBuild, "build(...)");
        androidx.car.app.navigation.model.NavigationTemplate navigationTemplateBuild = new androidx.car.app.navigation.model.NavigationTemplate.Builder().setActionStrip(actionStripBuild).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(navigationTemplateBuild, "build(...)");
        return navigationTemplateBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetTemplate$lambda$52(com.j5evo.carlink.car.CarNavScreen this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            android.content.Intent intent = new android.content.Intent(this$0.getCarContext(), (java.lang.Class<?>) com.j5evo.carlink.ui.phone.PhoneMainActivity.class);
            intent.addFlags(805306368);
            this$0.getCarContext().startActivity(intent);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }
}
