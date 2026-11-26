package androidx.car.app.model.constraints;

/* JADX INFO: loaded from: classes.dex */
public final class CarTextConstraints {
    private final java.util.HashSet<java.lang.Class<? extends androidx.car.app.model.CarSpan>> mAllowedTypes;
    public static final androidx.car.app.model.constraints.CarTextConstraints CONSERVATIVE = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Collections.emptyList());
    public static final androidx.car.app.model.constraints.CarTextConstraints UNCONSTRAINED = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Arrays.asList(androidx.car.app.model.CarIconSpan.class, androidx.car.app.model.ClickableSpan.class, androidx.car.app.model.DistanceSpan.class, androidx.car.app.model.DurationSpan.class, androidx.car.app.model.ForegroundCarColorSpan.class));
    public static final androidx.car.app.model.constraints.CarTextConstraints CLICKABLE_TEXT_ONLY = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Arrays.asList(androidx.car.app.model.ClickableSpan.class, androidx.car.app.model.DistanceSpan.class, androidx.car.app.model.DurationSpan.class));
    public static final androidx.car.app.model.constraints.CarTextConstraints COLOR_ONLY = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Arrays.asList(androidx.car.app.model.ForegroundCarColorSpan.class));
    public static final androidx.car.app.model.constraints.CarTextConstraints TEXT_ONLY = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Arrays.asList(androidx.car.app.model.DistanceSpan.class, androidx.car.app.model.DurationSpan.class));
    public static final androidx.car.app.model.constraints.CarTextConstraints TEXT_AND_ICON = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Arrays.asList(androidx.car.app.model.DistanceSpan.class, androidx.car.app.model.DurationSpan.class, androidx.car.app.model.CarIconSpan.class));
    public static final androidx.car.app.model.constraints.CarTextConstraints TEXT_WITH_COLORS = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Arrays.asList(androidx.car.app.model.DistanceSpan.class, androidx.car.app.model.DurationSpan.class, androidx.car.app.model.ForegroundCarColorSpan.class));
    public static final androidx.car.app.model.constraints.CarTextConstraints TEXT_WITH_COLORS_AND_ICON = new androidx.car.app.model.constraints.CarTextConstraints(java.util.Arrays.asList(androidx.car.app.model.DistanceSpan.class, androidx.car.app.model.DurationSpan.class, androidx.car.app.model.ForegroundCarColorSpan.class, androidx.car.app.model.CarIconSpan.class));

    public void validateOrThrow(androidx.car.app.model.CarText carText) {
        checkSupportedSpans(carText.getSpans());
        java.util.Iterator<java.util.List<androidx.car.app.model.CarText.SpanWrapper>> it = carText.getSpansForVariants().iterator();
        while (it.hasNext()) {
            checkSupportedSpans(it.next());
        }
    }

    private void checkSupportedSpans(java.util.List<androidx.car.app.model.CarText.SpanWrapper> list) {
        java.util.Iterator<androidx.car.app.model.CarText.SpanWrapper> it = list.iterator();
        while (it.hasNext()) {
            java.lang.Class<?> cls = it.next().getCarSpan().getClass();
            if (!this.mAllowedTypes.contains(cls)) {
                throw new java.lang.IllegalArgumentException("CarSpan type is not allowed: " + cls.getSimpleName());
            }
        }
    }

    private CarTextConstraints(java.util.List<java.lang.Class<? extends androidx.car.app.model.CarSpan>> list) {
        this.mAllowedTypes = new java.util.HashSet<>(list);
    }
}
