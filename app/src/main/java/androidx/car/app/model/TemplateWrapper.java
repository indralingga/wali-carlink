package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class TemplateWrapper {
    private int mCurrentTaskStep;
    private java.lang.String mId;
    private boolean mIsRefresh;
    private androidx.car.app.model.Template mTemplate;
    private java.util.List<androidx.car.app.model.TemplateInfo> mTemplateInfoForScreenStack;

    public int getCurrentTaskStep() {
        return this.mCurrentTaskStep;
    }

    public boolean isRefresh() {
        return this.mIsRefresh;
    }

    public void setCurrentTaskStep(int i) {
        this.mCurrentTaskStep = i;
    }

    public void setId(java.lang.String str) {
        this.mId = str;
    }

    public void setRefresh(boolean z) {
        this.mIsRefresh = z;
    }

    public void setTemplate(androidx.car.app.model.Template template) {
        this.mTemplate = template;
    }

    public void setTemplateInfosForScreenStack(java.util.List<androidx.car.app.model.TemplateInfo> list) {
        this.mTemplateInfoForScreenStack = list;
    }

    public static androidx.car.app.model.TemplateWrapper wrap(androidx.car.app.model.Template template) {
        return wrap(template, createRandomId());
    }

    public static androidx.car.app.model.TemplateWrapper wrap(androidx.car.app.model.Template template, java.lang.String str) {
        return new androidx.car.app.model.TemplateWrapper((androidx.car.app.model.Template) java.util.Objects.requireNonNull(template), (java.lang.String) java.util.Objects.requireNonNull(str));
    }

    public androidx.car.app.model.Template getTemplate() {
        return (androidx.car.app.model.Template) java.util.Objects.requireNonNull(this.mTemplate);
    }

    public java.lang.String getId() {
        return (java.lang.String) java.util.Objects.requireNonNull(this.mId);
    }

    public java.util.List<androidx.car.app.model.TemplateInfo> getTemplateInfosForScreenStack() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mTemplateInfoForScreenStack);
    }

    public static androidx.car.app.model.TemplateWrapper copyOf(androidx.car.app.model.TemplateWrapper templateWrapper) {
        androidx.car.app.model.TemplateWrapper templateWrapperWrap = wrap(templateWrapper.getTemplate(), templateWrapper.getId());
        templateWrapperWrap.setRefresh(templateWrapper.isRefresh());
        templateWrapperWrap.setCurrentTaskStep(templateWrapper.getCurrentTaskStep());
        java.util.List<androidx.car.app.model.TemplateInfo> templateInfosForScreenStack = templateWrapper.getTemplateInfosForScreenStack();
        if (templateInfosForScreenStack != null) {
            templateWrapperWrap.setTemplateInfosForScreenStack(templateInfosForScreenStack);
        }
        return templateWrapperWrap;
    }

    public java.lang.String toString() {
        return "[template: " + this.mTemplate + ", ID: " + this.mId + "]";
    }

    private TemplateWrapper(androidx.car.app.model.Template template, java.lang.String str) {
        this.mTemplateInfoForScreenStack = new java.util.ArrayList();
        this.mTemplate = template;
        this.mId = str;
    }

    private TemplateWrapper() {
        this.mTemplateInfoForScreenStack = new java.util.ArrayList();
        this.mTemplate = null;
        this.mId = "";
    }

    private static java.lang.String createRandomId() {
        return java.util.UUID.randomUUID().toString();
    }
}
