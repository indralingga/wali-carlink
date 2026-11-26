package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class ModelUtils {
    public static void validateAllNonBrowsableRowsHaveDistance(java.util.List<androidx.car.app.model.Item> list) {
        int i = 0;
        int i2 = 0;
        for (androidx.car.app.model.Item item : list) {
            if (!(item instanceof androidx.car.app.model.Row)) {
                throw new java.lang.IllegalArgumentException("Item in the list is not a Row");
            }
            androidx.car.app.model.Row row = (androidx.car.app.model.Row) item;
            if (!row.isBrowsable()) {
                i++;
            }
            if (checkRowHasSpanType(row, androidx.car.app.model.DistanceSpan.class)) {
                i2++;
            }
        }
        if (i > i2) {
            throw new java.lang.IllegalArgumentException("All non-browsable rows must have a distance span attached to either its title or texts");
        }
    }

    public static void validateAllRowsHaveDistanceOrDuration(java.util.List<androidx.car.app.model.Item> list) {
        for (androidx.car.app.model.Item item : list) {
            if (!(item instanceof androidx.car.app.model.Row)) {
                throw new java.lang.IllegalArgumentException("Item in the list is not a Row");
            }
            androidx.car.app.model.Row row = (androidx.car.app.model.Row) item;
            if (!checkRowHasSpanType(row, androidx.car.app.model.DistanceSpan.class) && !checkRowHasSpanType(row, androidx.car.app.model.DurationSpan.class)) {
                throw new java.lang.IllegalArgumentException("All rows must have either a distance or duration span attached to either its title or texts");
            }
        }
    }

    public static void validateAllRowsHaveOnlySmallImages(java.util.List<androidx.car.app.model.Item> list) {
        for (androidx.car.app.model.Item item : list) {
            if (!(item instanceof androidx.car.app.model.Row)) {
                throw new java.lang.IllegalArgumentException("Item in the list is not a Row");
            }
            androidx.car.app.model.Row row = (androidx.car.app.model.Row) item;
            if (row.getImage() != null && row.getRowImageType() == 2) {
                throw new java.lang.IllegalArgumentException("Rows must only use small-sized images");
            }
        }
    }

    public static void validateNoRowsHaveBothMarkersAndImages(java.util.List<androidx.car.app.model.Item> list) {
        for (androidx.car.app.model.Item item : list) {
            if (!(item instanceof androidx.car.app.model.Row)) {
                throw new java.lang.IllegalArgumentException("Item in the list is not a Row");
            }
            androidx.car.app.model.Row row = (androidx.car.app.model.Row) item;
            androidx.car.app.model.Metadata metadata = row.getMetadata();
            if (metadata != null) {
                boolean z = row.getImage() != null;
                androidx.car.app.model.Place place = metadata.getPlace();
                boolean z2 = (place == null || place.getMarker() == null) ? false : true;
                if (z && z2) {
                    throw new java.lang.IllegalArgumentException("Rows can't have both a marker and an image");
                }
            }
        }
    }

    private static boolean checkRowHasSpanType(androidx.car.app.model.Row row, java.lang.Class<? extends android.text.style.CharacterStyle> cls) {
        if (checkCarTextHasSpanType((androidx.car.app.model.CarText) java.util.Objects.requireNonNull(row.getTitle()), cls)) {
            return true;
        }
        java.util.List<androidx.car.app.model.CarText> texts = row.getTexts();
        for (int i = 0; i < texts.size(); i++) {
            if (checkCarTextHasSpanType(texts.get(i), cls)) {
                return true;
            }
        }
        return false;
    }

    private static boolean checkCarTextHasSpanType(androidx.car.app.model.CarText carText, java.lang.Class<? extends android.text.style.CharacterStyle> cls) {
        if (carText.isEmpty()) {
            return false;
        }
        android.text.Spanned spanned = (android.text.Spanned) carText.toCharSequence();
        for (java.lang.Object obj : spanned.getSpans(0, spanned.length(), java.lang.Object.class)) {
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (cls.isInstance(obj) && spanStart >= 0 && spanStart != spanEnd && spanStart < spanned.length()) {
                return true;
            }
        }
        return false;
    }

    private ModelUtils() {
    }
}
