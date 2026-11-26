package androidx.constraintlayout.motion.utils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewOscillator extends androidx.constraintlayout.core.motion.utils.KeyCycleOscillator {
    private static final java.lang.String TAG = "ViewOscillator";

    public abstract void setProperty(android.view.View view, float t);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static androidx.constraintlayout.motion.utils.ViewOscillator makeSpline(java.lang.String str) {
        if (str.startsWith("CUSTOM")) {
            return new androidx.constraintlayout.motion.utils.ViewOscillator.CustomSet();
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    b = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b = 1;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b = 2;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b = 3;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b = 4;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b = 5;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 6;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 7;
                }
                break;
            case -797520672:
                if (str.equals(androidx.constraintlayout.motion.widget.Key.WAVE_VARIES_BY)) {
                    b = 8;
                }
                break;
            case -40300674:
                if (str.equals(androidx.constraintlayout.motion.widget.Key.ROTATION)) {
                    b = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b = 10;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b = com.google.common.base.Ascii.VT;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = com.google.common.base.Ascii.FF;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b = com.google.common.base.Ascii.CR;
                }
                break;
        }
        switch (b) {
            case 0:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.RotationXset();
            case 1:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.RotationYset();
            case 2:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.TranslationXset();
            case 3:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.TranslationYset();
            case 4:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.TranslationZset();
            case 5:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.ProgressSet();
            case 6:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.ScaleXset();
            case 7:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.ScaleYset();
            case 8:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.AlphaSet();
            case 9:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.RotationSet();
            case 10:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.ElevationSet();
            case 11:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.PathRotateSet();
            case 12:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.AlphaSet();
            case 13:
                return new androidx.constraintlayout.motion.utils.ViewOscillator.AlphaSet();
            default:
                return null;
        }
    }

    static class ElevationSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setElevation(get(t));
        }
    }

    static class AlphaSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setAlpha(get(t));
        }
    }

    static class RotationSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setRotation(get(t));
        }
    }

    static class RotationXset extends androidx.constraintlayout.motion.utils.ViewOscillator {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setRotationX(get(t));
        }
    }

    static class RotationYset extends androidx.constraintlayout.motion.utils.ViewOscillator {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setRotationY(get(t));
        }
    }

    public static class PathRotateSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
        }

        public void setPathRotate(android.view.View view, float t, double dx, double dy) {
            view.setRotation(get(t) + ((float) java.lang.Math.toDegrees(java.lang.Math.atan2(dy, dx))));
        }
    }

    static class ScaleXset extends androidx.constraintlayout.motion.utils.ViewOscillator {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setScaleX(get(t));
        }
    }

    static class ScaleYset extends androidx.constraintlayout.motion.utils.ViewOscillator {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setScaleY(get(t));
        }
    }

    static class TranslationXset extends androidx.constraintlayout.motion.utils.ViewOscillator {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setTranslationX(get(t));
        }
    }

    static class TranslationYset extends androidx.constraintlayout.motion.utils.ViewOscillator {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setTranslationY(get(t));
        }
    }

    static class TranslationZset extends androidx.constraintlayout.motion.utils.ViewOscillator {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            view.setTranslationZ(get(t));
        }
    }

    static class CustomSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
        protected androidx.constraintlayout.widget.ConstraintAttribute mCustom;
        float[] value = new float[1];

        CustomSet() {
        }

        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        protected void setCustom(java.lang.Object custom) {
            this.mCustom = (androidx.constraintlayout.widget.ConstraintAttribute) custom;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            this.value[0] = get(t);
            androidx.constraintlayout.motion.utils.CustomSupport.setInterpolatedValue(this.mCustom, view, this.value);
        }
    }

    static class ProgressSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
        boolean mNoMethod = false;

        ProgressSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public void setProperty(android.view.View view, float t) {
            java.lang.reflect.Method method;
            if (view instanceof androidx.constraintlayout.motion.widget.MotionLayout) {
                ((androidx.constraintlayout.motion.widget.MotionLayout) view).setProgress(get(t));
                return;
            }
            if (this.mNoMethod) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", java.lang.Float.TYPE);
            } catch (java.lang.NoSuchMethodException unused) {
                this.mNoMethod = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, java.lang.Float.valueOf(get(t)));
                } catch (java.lang.IllegalAccessException e) {
                    android.util.Log.e(androidx.constraintlayout.motion.utils.ViewOscillator.TAG, "unable to setProgress", e);
                } catch (java.lang.reflect.InvocationTargetException e2) {
                    android.util.Log.e(androidx.constraintlayout.motion.utils.ViewOscillator.TAG, "unable to setProgress", e2);
                }
            }
        }
    }
}
