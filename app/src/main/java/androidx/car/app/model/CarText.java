package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class CarText {
    private final java.util.List<androidx.car.app.model.CarText.SpanWrapper> mSpans;
    private final java.util.List<java.util.List<androidx.car.app.model.CarText.SpanWrapper>> mSpansForVariants;
    private final java.lang.String mText;
    private final java.util.List<java.lang.String> mTextVariants;

    public java.util.List<androidx.car.app.model.CarText.SpanWrapper> getSpans() {
        return this.mSpans;
    }

    public java.util.List<java.util.List<androidx.car.app.model.CarText.SpanWrapper>> getSpansForVariants() {
        return this.mSpansForVariants;
    }

    public java.lang.String toString() {
        return this.mText;
    }

    public static boolean isNullOrEmpty(androidx.car.app.model.CarText carText) {
        return carText == null || carText.isEmpty();
    }

    public static androidx.car.app.model.CarText create(java.lang.CharSequence charSequence) {
        return new androidx.car.app.model.CarText((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
    }

    public boolean isEmpty() {
        return this.mText.isEmpty();
    }

    public java.lang.CharSequence toCharSequence() {
        return getCharSequence(this.mText, this.mSpans);
    }

    public java.util.List<java.lang.CharSequence> getVariants() {
        if (this.mTextVariants.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i = 0; i < this.mTextVariants.size(); i++) {
            arrayList.add(getCharSequence(this.mTextVariants.get(i), this.mSpansForVariants.get(i)));
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public static java.lang.String toShortString(androidx.car.app.model.CarText carText) {
        if (carText == null) {
            return null;
        }
        return androidx.car.app.utils.StringUtils.shortenString(carText.toString());
    }

    private CarText() {
        this.mText = "";
        this.mSpans = java.util.Collections.emptyList();
        this.mTextVariants = java.util.Collections.emptyList();
        this.mSpansForVariants = java.util.Collections.emptyList();
    }

    CarText(java.lang.CharSequence charSequence) {
        this.mText = charSequence.toString();
        this.mSpans = getSpans(charSequence);
        this.mTextVariants = java.util.Collections.emptyList();
        this.mSpansForVariants = java.util.Collections.emptyList();
    }

    CarText(androidx.car.app.model.CarText.Builder builder) {
        this.mText = builder.mText.toString();
        this.mSpans = getSpans(builder.mText);
        java.util.List<java.lang.CharSequence> list = builder.mTextVariants;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (int i = 0; i < list.size(); i++) {
            java.lang.CharSequence charSequence = list.get(i);
            arrayList.add(charSequence.toString());
            arrayList2.add(getSpans(charSequence));
        }
        this.mTextVariants = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(arrayList);
        this.mSpansForVariants = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(arrayList2);
    }

    private static java.util.List<androidx.car.app.model.CarText.SpanWrapper> getSpans(java.lang.CharSequence charSequence) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (charSequence instanceof android.text.Spanned) {
            android.text.Spanned spanned = (android.text.Spanned) charSequence;
            for (java.lang.Object obj : spanned.getSpans(0, charSequence.length(), java.lang.Object.class)) {
                if (obj instanceof androidx.car.app.model.CarSpan) {
                    arrayList.add(new androidx.car.app.model.CarText.SpanWrapper(spanned, (androidx.car.app.model.CarSpan) obj));
                }
            }
        }
        return androidx.car.app.utils.CollectionUtils.unmodifiableCopy(arrayList);
    }

    private static java.lang.CharSequence getCharSequence(java.lang.String str, java.util.List<androidx.car.app.model.CarText.SpanWrapper> list) {
        android.text.SpannableString spannableString = new android.text.SpannableString(str);
        for (androidx.car.app.model.CarText.SpanWrapper spanWrapper : androidx.car.app.utils.CollectionUtils.emptyIfNull(list)) {
            spannableString.setSpan(spanWrapper.getCarSpan(), spanWrapper.getStart(), spanWrapper.getEnd(), spanWrapper.getFlags());
        }
        return spannableString;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.CarText)) {
            return false;
        }
        androidx.car.app.model.CarText carText = (androidx.car.app.model.CarText) obj;
        return java.util.Objects.equals(this.mText, carText.mText) && java.util.Objects.equals(this.mSpans, carText.mSpans) && java.util.Objects.equals(this.mTextVariants, carText.mTextVariants) && java.util.Objects.equals(this.mSpansForVariants, carText.mSpansForVariants);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mText, this.mSpans, this.mTextVariants, this.mSpansForVariants);
    }

    public static class SpanWrapper {
        private final androidx.car.app.model.CarSpan mCarSpan;
        private final int mEnd;
        private final int mFlags;
        private final int mStart;

        public androidx.car.app.model.CarSpan getCarSpan() {
            return this.mCarSpan;
        }

        public int getEnd() {
            return this.mEnd;
        }

        public int getFlags() {
            return this.mFlags;
        }

        public int getStart() {
            return this.mStart;
        }

        SpanWrapper(android.text.Spanned spanned, androidx.car.app.model.CarSpan carSpan) {
            this.mStart = spanned.getSpanStart(carSpan);
            this.mEnd = spanned.getSpanEnd(carSpan);
            this.mFlags = spanned.getSpanFlags(carSpan);
            this.mCarSpan = carSpan;
        }

        SpanWrapper() {
            this.mStart = 0;
            this.mEnd = 0;
            this.mFlags = 0;
            this.mCarSpan = new androidx.car.app.model.CarSpan();
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof androidx.car.app.model.CarText.SpanWrapper)) {
                return false;
            }
            androidx.car.app.model.CarText.SpanWrapper spanWrapper = (androidx.car.app.model.CarText.SpanWrapper) obj;
            return this.mStart == spanWrapper.mStart && this.mEnd == spanWrapper.mEnd && this.mFlags == spanWrapper.mFlags && java.util.Objects.equals(this.mCarSpan, spanWrapper.mCarSpan);
        }

        public int hashCode() {
            return java.util.Objects.hash(java.lang.Integer.valueOf(this.mStart), java.lang.Integer.valueOf(this.mEnd), java.lang.Integer.valueOf(this.mFlags), this.mCarSpan);
        }

        public java.lang.String toString() {
            return "[" + this.mCarSpan + ": " + this.mStart + ", " + this.mEnd + ", flags: " + this.mFlags + "]";
        }
    }

    public static final class Builder {
        java.lang.CharSequence mText;
        java.util.List<java.lang.CharSequence> mTextVariants = new java.util.ArrayList();

        public Builder(java.lang.CharSequence charSequence) {
            this.mText = (java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence);
        }

        @androidx.car.app.annotations.RequiresCarApi(2)
        public androidx.car.app.model.CarText.Builder addVariant(java.lang.CharSequence charSequence) {
            this.mTextVariants.add((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.model.CarText build() {
            return new androidx.car.app.model.CarText(this);
        }
    }
}
