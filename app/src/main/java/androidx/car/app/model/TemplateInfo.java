package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class TemplateInfo {
    private final java.lang.Class<? extends androidx.car.app.model.Template> mTemplateClass;
    private final java.lang.String mTemplateId;

    public TemplateInfo(java.lang.Class<? extends androidx.car.app.model.Template> cls, java.lang.String str) {
        this.mTemplateClass = cls;
        this.mTemplateId = str;
    }

    public java.lang.Class<? extends androidx.car.app.model.Template> getTemplateClass() {
        return (java.lang.Class) java.util.Objects.requireNonNull(this.mTemplateClass);
    }

    public java.lang.String getTemplateId() {
        return (java.lang.String) java.util.Objects.requireNonNull(this.mTemplateId);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mTemplateClass, this.mTemplateId);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.TemplateInfo)) {
            return false;
        }
        androidx.car.app.model.TemplateInfo templateInfo = (androidx.car.app.model.TemplateInfo) obj;
        return java.util.Objects.equals(this.mTemplateClass, templateInfo.mTemplateClass) && java.util.Objects.equals(this.mTemplateId, templateInfo.mTemplateId);
    }

    private TemplateInfo() {
        this.mTemplateClass = null;
        this.mTemplateId = null;
    }
}
