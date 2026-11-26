package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class CarToast {
    private CarToast() {
    }

    public static android.widget.Toast makeText(android.content.Context context, int i, int i2) throws android.content.res.Resources.NotFoundException {
        return makeText(context, context.getResources().getText(i), i2);
    }

    public static android.widget.Toast makeText(android.content.Context context, java.lang.CharSequence charSequence, int i) {
        android.content.Context contextCreatePackageContext;
        if (android.util.Log.isLoggable("CSL.CarToast", 3)) {
            java.lang.String strValueOf = java.lang.String.valueOf(charSequence);
            android.util.Log.d("CSL.CarToast", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 31).append("makeText ").append(strValueOf).append(", duration ").append(i).toString());
        }
        if (context == null) {
            throw new java.lang.IllegalArgumentException("Context cannot be null");
        }
        android.content.Context contextA = new com.google.android.apps.auto.sdk.ad(context).a();
        java.lang.String packageName = contextA.getPackageName();
        if (contextA.getPackageName().equals(context.getPackageName())) {
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 2);
            } catch (android.content.pm.PackageManager.NameNotFoundException e) {
                throw new java.lang.IllegalStateException("Bad package: com.google.android.gms", e);
            }
        } else {
            contextCreatePackageContext = contextA;
        }
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(contextCreatePackageContext);
        frameLayout.setClipChildren(false);
        android.content.res.Resources resources = contextA.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(resources.getIdentifier("car_toast_padding", "dimen", packageName));
        frameLayout.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        ((android.widget.TextView) ((android.view.ViewGroup) android.view.LayoutInflater.from(contextA).inflate(resources.getIdentifier("adu_toast", "layout", packageName), frameLayout)).findViewById(android.R.id.message)).setText(charSequence);
        android.widget.Toast toast = new android.widget.Toast(contextA);
        toast.setView(frameLayout);
        toast.setDuration(i);
        toast.setGravity(87, 0, resources.getDimensionPixelOffset(resources.getIdentifier("toast_y_offset", "dimen", packageName)));
        return toast;
    }
}
