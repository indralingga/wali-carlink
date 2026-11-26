package androidx.car.app.model.constraints;

/* JADX INFO: loaded from: classes.dex */
public final class CarColorConstraints {
    private final java.util.HashSet<java.lang.Integer> mAllowedTypes = new java.util.HashSet<>();
    public static final androidx.car.app.model.constraints.CarColorConstraints UNCONSTRAINED = create(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public static final androidx.car.app.model.constraints.CarColorConstraints STANDARD_ONLY = create(new int[]{1, 2, 3, 4, 5, 6, 7});

    private static androidx.car.app.model.constraints.CarColorConstraints create(int[] iArr) {
        return new androidx.car.app.model.constraints.CarColorConstraints(iArr);
    }

    public void validateOrThrow(androidx.car.app.model.CarColor carColor) {
        if (!this.mAllowedTypes.contains(java.lang.Integer.valueOf(carColor.getType()))) {
            throw new java.lang.IllegalArgumentException("Car color type is not allowed: " + carColor);
        }
    }

    private CarColorConstraints(int[] iArr) {
        for (int i : iArr) {
            this.mAllowedTypes.add(java.lang.Integer.valueOf(i));
        }
    }
}
