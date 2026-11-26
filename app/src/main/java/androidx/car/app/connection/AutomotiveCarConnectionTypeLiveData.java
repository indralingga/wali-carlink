package androidx.car.app.connection;

/* JADX INFO: loaded from: classes.dex */
final class AutomotiveCarConnectionTypeLiveData extends androidx.lifecycle.LiveData<java.lang.Integer> {
    AutomotiveCarConnectionTypeLiveData() {
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        setValue(1);
    }
}
