package android.support.car.navigation;

/* JADX INFO: loaded from: classes.dex */
public class CarNavigationInstrumentCluster {
    public static final int CLUSTER_TYPE_CUSTOM_IMAGES_SUPPORTED = 1;
    public static final int CLUSTER_TYPE_IMAGE_CODES_ONLY = 2;
    private final android.os.Bundle mExtra;
    private final int mImageColorDepthBits;
    private final int mImageHeight;
    private final int mImageWidth;
    private int mMinIntervalMillis;
    private final int mType;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ClusterType {
    }

    CarNavigationInstrumentCluster(int i, int i2, int i3, int i4, int i5) {
        this(i, i2, i3, i4, i5, null);
    }

    CarNavigationInstrumentCluster(int i, int i2, int i3, int i4, int i5, android.os.Bundle bundle) {
        this.mMinIntervalMillis = i;
        this.mType = i2;
        this.mImageWidth = i3;
        this.mImageHeight = i4;
        this.mImageColorDepthBits = i5;
        this.mExtra = bundle == null ? new android.os.Bundle() : new android.os.Bundle(bundle);
    }

    public CarNavigationInstrumentCluster(android.support.car.navigation.CarNavigationInstrumentCluster carNavigationInstrumentCluster) {
        this(carNavigationInstrumentCluster.mMinIntervalMillis, carNavigationInstrumentCluster.mType, carNavigationInstrumentCluster.mImageWidth, carNavigationInstrumentCluster.mImageHeight, carNavigationInstrumentCluster.mImageColorDepthBits);
    }

    public static android.support.car.navigation.CarNavigationInstrumentCluster createCluster(int i) {
        return new android.support.car.navigation.CarNavigationInstrumentCluster(i, 2, 0, 0, 0);
    }

    public static android.support.car.navigation.CarNavigationInstrumentCluster createCustomImageCluster(int i, int i2, int i3, int i4) {
        return new android.support.car.navigation.CarNavigationInstrumentCluster(i, 1, i2, i3, i4);
    }

    public android.os.Bundle getExtra() {
        return this.mExtra;
    }

    public int getImageColorDepthBits() {
        return this.mImageColorDepthBits;
    }

    public int getImageHeight() {
        return this.mImageHeight;
    }

    public int getImageWidth() {
        return this.mImageWidth;
    }

    public int getMinIntervalMillis() {
        return this.mMinIntervalMillis;
    }

    public int getType() {
        return this.mType;
    }

    public boolean supportsCustomImages() {
        return this.mType == 1;
    }

    public java.lang.String toString() {
        return "CarNavigationInstrumentCluster{ minIntervalMillis: " + this.mMinIntervalMillis + ", type: " + this.mType + ", imageWidth: " + this.mImageWidth + ", imageHeight: " + this.mImageHeight + ", imageColourDepthBits: " + this.mImageColorDepthBits + ", extra: " + this.mExtra + " }";
    }
}
