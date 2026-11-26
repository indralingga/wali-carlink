package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
final class f extends androidx.fragment.app.FragmentHostCallback<com.google.android.gms.car.e> {
    private /* synthetic */ com.google.android.gms.car.e a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.google.android.gms.car.e eVar, android.content.Context context) {
        super(context, eVar.a, 0);
        this.a = eVar;
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final void onDump(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        this.a.a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
    public final android.view.View onFindViewById(int i) {
        return this.a.findViewById(i);
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final /* synthetic */ com.google.android.gms.car.e onGetHost() {
        return this.a;
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final android.view.LayoutInflater onGetLayoutInflater() {
        return this.a.getLayoutInflater().cloneInContext(this.a.getBaseContext());
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final int onGetWindowAnimations() {
        android.view.Window windowC = this.a.c();
        if (windowC == null) {
            return 0;
        }
        return windowC.getAttributes().windowAnimations;
    }

    @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
    public final boolean onHasView() {
        android.view.Window windowC = this.a.c();
        return (windowC == null || windowC.peekDecorView() == null) ? false : true;
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final boolean onHasWindowAnimations() {
        return this.a.c() != null;
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final boolean onShouldSaveFragmentState(androidx.fragment.app.Fragment fragment) {
        return !this.a.b();
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final void onStartActivityFromFragment(androidx.fragment.app.Fragment fragment, android.content.Intent intent, int i) {
        if (i != -1) {
            throw new java.lang.IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    @Override // androidx.fragment.app.FragmentHostCallback
    public final void onSupportInvalidateOptionsMenu() {
        throw new java.lang.UnsupportedOperationException();
    }
}
