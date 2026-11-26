package androidx.car.app.model.constraints;

/* JADX INFO: loaded from: classes.dex */
public final class CarIconConstraints {
    private final int[] mAllowedTypes;
    public static final androidx.car.app.model.constraints.CarIconConstraints UNCONSTRAINED = create(new int[]{1, 2, 4});
    public static final androidx.car.app.model.constraints.CarIconConstraints DEFAULT = create(new int[]{1, 2});

    private static androidx.car.app.model.constraints.CarIconConstraints create(int[] iArr) {
        return new androidx.car.app.model.constraints.CarIconConstraints(iArr);
    }

    public void validateOrThrow(androidx.car.app.model.CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        androidx.core.graphics.drawable.IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            throw new java.lang.IllegalStateException("Custom icon does not have a backing IconCompat");
        }
        checkSupportedIcon(icon);
    }

    public androidx.core.graphics.drawable.IconCompat checkSupportedIcon(androidx.core.graphics.drawable.IconCompat iconCompat) {
        int type = iconCompat.getType();
        for (int i : this.mAllowedTypes) {
            if (type == i) {
                if (type != 4 || "content".equalsIgnoreCase(iconCompat.getUri().getScheme())) {
                    return iconCompat;
                }
                throw new java.lang.IllegalArgumentException("Unsupported URI scheme for: " + iconCompat);
            }
        }
        throw new java.lang.IllegalArgumentException("Custom icon type is not allowed: " + type);
    }

    private CarIconConstraints(int[] iArr) {
        this.mAllowedTypes = iArr;
    }
}
