package androidx.car.app.versioning;

/* JADX INFO: loaded from: classes.dex */
public final class CarAppApiLevels {
    private static final java.lang.String CAR_API_LEVEL_FILE = "car-app-api.level";
    public static final int LEVEL_1 = 1;
    public static final int LEVEL_2 = 2;
    public static final int LEVEL_3 = 3;
    public static final int LEVEL_4 = 4;
    public static final int LEVEL_5 = 5;
    public static final int LEVEL_6 = 6;
    public static final int LEVEL_7 = 7;
    public static final int UNKNOWN = 0;

    public static int getOldest() {
        return 1;
    }

    public static boolean isValid(int i) {
        return i >= getOldest() && i <= getLatest();
    }

    public static int getLatest() {
        java.io.InputStream resourceAsStream = ((java.lang.ClassLoader) java.util.Objects.requireNonNull(androidx.car.app.versioning.CarAppApiLevels.class.getClassLoader())).getResourceAsStream(CAR_API_LEVEL_FILE);
        if (resourceAsStream == null) {
            throw new java.lang.IllegalStateException(java.lang.String.format("Car API level file %s not found", CAR_API_LEVEL_FILE));
        }
        try {
            java.lang.String line = new java.io.BufferedReader(new java.io.InputStreamReader(resourceAsStream)).readLine();
            int i = java.lang.Integer.parseInt(line);
            if (i < 1 || i > 7) {
                throw new java.lang.IllegalStateException("Unrecognized Car API level: " + line);
            }
            return i;
        } catch (java.io.IOException unused) {
            throw new java.lang.IllegalStateException("Unable to read Car API level file");
        }
    }

    private CarAppApiLevels() {
    }
}
