package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public interface HostCall<ServiceT, ReturnT> {
    ReturnT dispatch(ServiceT servicet) throws android.os.RemoteException;
}
