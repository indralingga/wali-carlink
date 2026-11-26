package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class SearchController {
    private final com.google.android.apps.auto.sdk.q a;
    private com.google.android.apps.auto.sdk.SearchController.a b;

    static final class a extends com.google.android.apps.auto.sdk.p {
        private com.google.android.apps.auto.sdk.SearchCallback a;

        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(com.google.android.apps.auto.sdk.SearchCallback searchCallback) {
            this.a = searchCallback;
        }

        @Override // com.google.android.apps.auto.sdk.o
        public final void a() {
            com.google.android.apps.auto.sdk.SearchCallback searchCallback = this.a;
            if (searchCallback != null) {
                searchCallback.onSearchStart();
            }
        }

        @Override // com.google.android.apps.auto.sdk.o
        public final void a(com.google.android.apps.auto.sdk.SearchItem searchItem) {
            com.google.android.apps.auto.sdk.SearchCallback searchCallback = this.a;
            if (searchCallback != null) {
                searchCallback.onSearchItemSelected(searchItem);
            }
        }

        @Override // com.google.android.apps.auto.sdk.o
        public final void a(java.lang.String str) {
            com.google.android.apps.auto.sdk.SearchCallback searchCallback = this.a;
            if (searchCallback != null) {
                searchCallback.onSearchTextChanged(str);
            }
        }

        @Override // com.google.android.apps.auto.sdk.o
        public final void b() {
            com.google.android.apps.auto.sdk.SearchCallback searchCallback = this.a;
            if (searchCallback != null) {
                searchCallback.onSearchStop();
            }
        }

        @Override // com.google.android.apps.auto.sdk.o
        public final boolean b(java.lang.String str) {
            com.google.android.apps.auto.sdk.SearchCallback searchCallback = this.a;
            if (searchCallback != null) {
                return searchCallback.onSearchSubmitted(str);
            }
            return false;
        }
    }

    SearchController(com.google.android.apps.auto.sdk.q qVar) {
        this.a = qVar;
    }

    public void hideSearchBox() {
        android.util.Log.d("CSL.SearchController", "hideSearchBox");
        if (this.b == null) {
            throw new java.lang.IllegalStateException("No SearchCallback is set");
        }
        try {
            this.a.b();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.SearchController", "Error disabling search box", e);
        }
    }

    public void setSearchCallback(com.google.android.apps.auto.sdk.SearchCallback searchCallback) {
        java.lang.String strValueOf = java.lang.String.valueOf(searchCallback);
        android.util.Log.d("CSL.SearchController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18).append("setSearchCallback ").append(strValueOf).toString());
        if (this.b == null) {
            com.google.android.apps.auto.sdk.SearchController.a aVar = new com.google.android.apps.auto.sdk.SearchController.a((byte) 0);
            this.b = aVar;
            try {
                this.a.a(aVar);
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.SearchController", "Error setting SearchCallback", e);
            }
        }
        this.b.a(searchCallback);
    }

    public void setSearchHint(java.lang.CharSequence charSequence) {
        java.lang.String strValueOf = java.lang.String.valueOf(charSequence);
        android.util.Log.d("CSL.SearchController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 14).append("setSearchHint ").append(strValueOf).toString());
        try {
            this.a.a(charSequence);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.SearchController", "Error setting search hint", e);
        }
    }

    public void setSearchItems(java.util.List<com.google.android.apps.auto.sdk.SearchItem> list) {
        java.lang.String strValueOf = java.lang.String.valueOf(list);
        android.util.Log.d("CSL.SearchController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 15).append("setSearchItems ").append(strValueOf).toString());
        if (list == null) {
            throw new java.lang.IllegalArgumentException("SearchItems cannot be null.");
        }
        try {
            this.a.a(list);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.SearchController", "Error setting search items", e);
        }
    }

    public void showSearchBox() {
        android.util.Log.d("CSL.SearchController", "showSearchBox");
        if (this.b == null) {
            throw new java.lang.IllegalStateException("No SearchCallback is set");
        }
        try {
            this.a.a();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.SearchController", "Error enabling search box", e);
        }
    }

    public void startSearch(java.lang.String str) {
        android.util.Log.d("CSL.SearchController", "startSearch");
        if (this.b == null) {
            throw new java.lang.IllegalStateException("No SearchCallback is set");
        }
        try {
            this.a.a(str);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.SearchController", "Error start search", e);
        }
    }

    public void stopSearch() {
        android.util.Log.d("CSL.SearchController", "stopSearch");
        if (this.b == null) {
            throw new java.lang.IllegalStateException("No SearchCallback is set");
        }
        try {
            this.a.c();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.SearchController", "Error stopping search", e);
        }
    }
}
