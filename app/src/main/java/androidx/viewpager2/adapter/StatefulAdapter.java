package androidx.viewpager2.adapter;

/* JADX INFO: loaded from: classes2.dex */
public interface StatefulAdapter {
    void restoreState(android.os.Parcelable parcelable);

    android.os.Parcelable saveState();
}
