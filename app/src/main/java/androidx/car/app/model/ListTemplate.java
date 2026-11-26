package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class ListTemplate implements androidx.car.app.model.Template {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final java.util.List<androidx.car.app.model.SectionedItemList> mSectionedLists;
    private final androidx.car.app.model.ItemList mSingleList;
    private final androidx.car.app.model.CarText mTitle;

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    @androidx.car.app.annotations.RequiresCarApi(6)
    public java.util.List<androidx.car.app.model.Action> getActions() {
        return this.mActions;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public androidx.car.app.model.ItemList getSingleList() {
        return this.mSingleList;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "ListTemplate";
    }

    public java.util.List<androidx.car.app.model.SectionedItemList> getSectionedLists() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mSectionedLists);
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mIsLoading), this.mTitle, this.mHeaderAction, this.mSingleList, this.mSectionedLists, this.mActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.ListTemplate)) {
            return false;
        }
        androidx.car.app.model.ListTemplate listTemplate = (androidx.car.app.model.ListTemplate) obj;
        return this.mIsLoading == listTemplate.mIsLoading && java.util.Objects.equals(this.mTitle, listTemplate.mTitle) && java.util.Objects.equals(this.mHeaderAction, listTemplate.mHeaderAction) && java.util.Objects.equals(this.mSingleList, listTemplate.mSingleList) && java.util.Objects.equals(this.mSectionedLists, listTemplate.mSectionedLists) && java.util.Objects.equals(this.mActionStrip, listTemplate.mActionStrip) && java.util.Objects.equals(this.mActions, listTemplate.mActions);
    }

    ListTemplate(androidx.car.app.model.ListTemplate.Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mTitle = builder.mTitle;
        this.mHeaderAction = builder.mHeaderAction;
        this.mSingleList = builder.mSingleList;
        this.mSectionedLists = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mSectionedLists);
        this.mActionStrip = builder.mActionStrip;
        this.mActions = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActions);
    }

    private ListTemplate() {
        this.mIsLoading = false;
        this.mTitle = null;
        this.mHeaderAction = null;
        this.mSingleList = null;
        this.mSectionedLists = java.util.Collections.emptyList();
        this.mActionStrip = null;
        this.mActions = java.util.Collections.emptyList();
    }

    public androidx.car.app.model.ListTemplate.Builder toBuilder() {
        return new androidx.car.app.model.ListTemplate.Builder(this);
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        final java.util.List<androidx.car.app.model.Action> mActions;
        boolean mHasSelectableList;
        androidx.car.app.model.Action mHeaderAction;
        boolean mIsLoading;
        final java.util.List<androidx.car.app.model.SectionedItemList> mSectionedLists;
        androidx.car.app.model.ItemList mSingleList;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.ListTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.ListTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.ListTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.ListTemplate.Builder setSingleList(androidx.car.app.model.ItemList itemList) {
            this.mSingleList = (androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList);
            this.mSectionedLists.clear();
            this.mHasSelectableList = false;
            return this;
        }

        public androidx.car.app.model.ListTemplate.Builder addSectionedList(androidx.car.app.model.SectionedItemList sectionedItemList) {
            if (((androidx.car.app.model.SectionedItemList) java.util.Objects.requireNonNull(sectionedItemList)).getHeader().toString().length() == 0) {
                throw new java.lang.IllegalArgumentException("Header cannot be empty");
            }
            androidx.car.app.model.ItemList itemList = sectionedItemList.getItemList();
            boolean z = itemList.getOnSelectedDelegate() != null;
            if (this.mHasSelectableList || (z && !this.mSectionedLists.isEmpty())) {
                throw new java.lang.IllegalArgumentException("A selectable list cannot be added alongside any other lists");
            }
            this.mHasSelectableList = z;
            if (itemList.getItems().isEmpty()) {
                throw new java.lang.IllegalArgumentException("List cannot be empty");
            }
            if (itemList.getOnItemVisibilityChangedDelegate() != null) {
                throw new java.lang.IllegalArgumentException("OnItemVisibilityChangedListener in the list is disallowed");
            }
            this.mSingleList = null;
            this.mSectionedLists.add(sectionedItemList);
            return this;
        }

        public androidx.car.app.model.ListTemplate.Builder clearSectionedLists() {
            this.mSectionedLists.clear();
            return this;
        }

        public androidx.car.app.model.ListTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(6)
        public androidx.car.app.model.ListTemplate.Builder addAction(androidx.car.app.model.Action action) {
            java.util.ArrayList arrayList = new java.util.ArrayList(this.mActions);
            arrayList.add((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action));
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_FAB.validateOrThrow(arrayList);
            this.mActions.add(action);
            return this;
        }

        public androidx.car.app.model.ListTemplate build() {
            boolean z = (this.mSingleList == null && this.mSectionedLists.isEmpty()) ? false : true;
            if (this.mIsLoading == z) {
                throw new java.lang.IllegalStateException("Template is in a loading state but lists are added, or vice versa");
            }
            if (z) {
                if (!this.mSectionedLists.isEmpty()) {
                    androidx.car.app.model.constraints.RowListConstraints.ROW_LIST_CONSTRAINTS_FULL_LIST.validateOrThrow(this.mSectionedLists);
                } else if (this.mSingleList != null) {
                    androidx.car.app.model.constraints.RowListConstraints.ROW_LIST_CONSTRAINTS_FULL_LIST.validateOrThrow(this.mSingleList);
                }
            }
            if (this.mSectionedLists.isEmpty()) {
                androidx.car.app.model.ItemList itemList = this.mSingleList;
                if (itemList != null) {
                    this.mSingleList = androidx.car.app.model.ListTemplate.truncate(itemList, new androidx.car.app.model.ListTemplate.TruncateCounter(100));
                }
            } else {
                java.util.List<androidx.car.app.model.SectionedItemList> truncatedCopy = androidx.car.app.model.ListTemplate.getTruncatedCopy(this.mSectionedLists);
                this.mSectionedLists.clear();
                this.mSectionedLists.addAll(truncatedCopy);
            }
            return new androidx.car.app.model.ListTemplate(this);
        }

        public Builder() {
            this.mSectionedLists = new java.util.ArrayList();
            this.mActions = new java.util.ArrayList();
        }

        Builder(androidx.car.app.model.ListTemplate listTemplate) {
            this.mIsLoading = listTemplate.isLoading();
            this.mHeaderAction = listTemplate.getHeaderAction();
            this.mTitle = listTemplate.getTitle();
            this.mSingleList = listTemplate.getSingleList();
            this.mSectionedLists = new java.util.ArrayList(listTemplate.getSectionedLists());
            this.mActionStrip = listTemplate.getActionStrip();
            this.mActions = new java.util.ArrayList(listTemplate.getActions());
        }
    }

    private static class TruncateCounter {
        private int mRemainingItems;

        public boolean canFit(int i) {
            return this.mRemainingItems >= i;
        }

        public int decrement() {
            int i = this.mRemainingItems - 1;
            this.mRemainingItems = i;
            return i;
        }

        public int decrement(int i) {
            int i2 = this.mRemainingItems - i;
            this.mRemainingItems = i2;
            return i2;
        }

        public int remainingItems() {
            return this.mRemainingItems;
        }

        TruncateCounter(int i) {
            this.mRemainingItems = i;
        }
    }

    static java.util.List<androidx.car.app.model.SectionedItemList> getTruncatedCopy(java.util.List<androidx.car.app.model.SectionedItemList> list) {
        androidx.car.app.model.ListTemplate.TruncateCounter truncateCounter = new androidx.car.app.model.ListTemplate.TruncateCounter(100);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (androidx.car.app.model.SectionedItemList sectionedItemList : list) {
            arrayList.add(androidx.car.app.model.SectionedItemList.create(truncate(sectionedItemList.getItemList(), truncateCounter), sectionedItemList.getHeader().toCharSequence()));
            if (truncateCounter.remainingItems() <= 0) {
                break;
            }
        }
        return arrayList;
    }

    static androidx.car.app.model.ItemList truncate(androidx.car.app.model.ItemList itemList, androidx.car.app.model.ListTemplate.TruncateCounter truncateCounter) {
        androidx.car.app.model.ItemList.Builder builder = new androidx.car.app.model.ItemList.Builder(itemList);
        builder.clearItems();
        for (androidx.car.app.model.Item item : itemList.getItems()) {
            if (!(item instanceof androidx.car.app.messaging.model.ConversationItem)) {
                if (!truncateCounter.canFit(1)) {
                    break;
                }
                builder.addItem(item);
                truncateCounter.decrement();
            } else {
                androidx.car.app.messaging.model.ConversationItem conversationItem = (androidx.car.app.messaging.model.ConversationItem) item;
                if (!truncateCounter.canFit(2)) {
                    break;
                }
                androidx.car.app.messaging.model.ConversationItem.Builder builder2 = new androidx.car.app.messaging.model.ConversationItem.Builder(conversationItem);
                int iMin = java.lang.Math.min(truncateCounter.decrement(), 10);
                int size = conversationItem.getMessages().size();
                int iMin2 = java.lang.Math.min(size, iMin);
                builder2.setMessages(conversationItem.getMessages().subList(size - iMin2, size));
                builder.addItem(builder2.build());
                truncateCounter.decrement(iMin2);
            }
        }
        return builder.build();
    }
}
