package com.j5evo.carlink.vehicle;

/* JADX INFO: compiled from: VehicleTelemetryManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"com/j5evo/carlink/vehicle/VehicleTelemetryManager$carPropertyCallback$1", "Landroid/car/hardware/property/CarPropertyManager$CarPropertyEventCallback;", "onChangeEvent", "", "value", "Landroid/car/hardware/CarPropertyValue;", "onErrorEvent", "propId", "", "zone", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VehicleTelemetryManager$carPropertyCallback$1 implements android.car.hardware.property.CarPropertyManager.CarPropertyEventCallback {
    final /* synthetic */ com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0;

    VehicleTelemetryManager$carPropertyCallback$1(com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager) {
        this.this$0 = vehicleTelemetryManager;
    }

    @Override // android.car.hardware.property.CarPropertyManager.CarPropertyEventCallback
    public void onChangeEvent(final android.car.hardware.CarPropertyValue<?> value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        android.os.Handler handler = this.this$0.mainHandler;
        final com.j5evo.carlink.vehicle.VehicleTelemetryManager vehicleTelemetryManager = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.vehicle.VehicleTelemetryManager$carPropertyCallback$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.vehicle.VehicleTelemetryManager$carPropertyCallback$1.onChangeEvent$lambda$0(vehicleTelemetryManager, value);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onChangeEvent$lambda$0(com.j5evo.carlink.vehicle.VehicleTelemetryManager this$0, android.car.hardware.CarPropertyValue value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "$value");
        this$0.handlePropertyEvent(value);
    }

    @Override // android.car.hardware.property.CarPropertyManager.CarPropertyEventCallback
    public void onErrorEvent(int propId, int zone) {
        android.util.Log.w("VehicleTelemetry", "Car property error on propId=" + propId + ", zone=" + zone);
    }
}
