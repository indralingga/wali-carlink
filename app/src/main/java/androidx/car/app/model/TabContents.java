package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(6)
public class TabContents implements androidx.car.app.model.Content {
    public static final java.lang.String CONTENT_ID = "TAB_CONTENTS_CONTENT_ID";
    private final androidx.car.app.model.Template mTemplate;

    @Override // androidx.car.app.model.Content
    public java.lang.String getContentId() {
        return CONTENT_ID;
    }

    public androidx.car.app.model.Template getTemplate() {
        return (androidx.car.app.model.Template) java.util.Objects.requireNonNull(this.mTemplate);
    }

    public java.lang.String toString() {
        return "[template: " + this.mTemplate + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mTemplate);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.TabContents) {
            return java.util.Objects.equals(this.mTemplate, ((androidx.car.app.model.TabContents) obj).mTemplate);
        }
        return false;
    }

    TabContents(androidx.car.app.model.TabContents.Builder builder) {
        this.mTemplate = builder.mTemplate;
    }

    private TabContents() {
        this.mTemplate = null;
    }

    public static final class Builder {
        androidx.car.app.model.Template mTemplate;

        public androidx.car.app.model.TabContents build() {
            return new androidx.car.app.model.TabContents(this);
        }

        public Builder(androidx.car.app.model.Template template) {
            androidx.car.app.model.constraints.TabContentsConstraints.API_7.validateOrThrow((androidx.car.app.model.Template) java.util.Objects.requireNonNull(template));
            this.mTemplate = template;
        }
    }
}
