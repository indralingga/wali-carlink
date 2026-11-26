package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarNavScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/j5evo/carlink/car/CarNavScreen$startLocationUpdates$listener$1", "Landroid/location/LocationListener;", "onLocationChanged", "", "loc", "Landroid/location/Location;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarNavScreen$startLocationUpdates$listener$1 implements android.location.LocationListener {
    final /* synthetic */ com.j5evo.carlink.car.CarNavScreen this$0;

    CarNavScreen$startLocationUpdates$listener$1(com.j5evo.carlink.car.CarNavScreen carNavScreen) {
        this.this$0 = carNavScreen;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(final android.location.Location loc) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(loc, "loc");
        android.os.Handler handler = this.this$0.mainHandler;
        final com.j5evo.carlink.car.CarNavScreen carNavScreen = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarNavScreen$startLocationUpdates$listener$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarNavScreen$startLocationUpdates$listener$1.onLocationChanged$lambda$0(carNavScreen, loc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLocationChanged$lambda$0(com.j5evo.carlink.car.CarNavScreen this$0, android.location.Location loc) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(loc, "$loc");
        this$0.speedKmh = kotlin.ranges.RangesKt.coerceAtLeast((int) (loc.getSpeed() * 3.6f), 0);
        this$0.latitude = loc.getLatitude();
        this$0.longitude = loc.getLongitude();
        this$0.updateNearestSpklu();
        if (java.lang.System.currentTimeMillis() - this$0.lastWeatherFetch > 600000) {
            this$0.fetchWeather();
        }
    }
}
