package androidx.car.app.model.constraints;

/* JADX INFO: loaded from: classes.dex */
public final class ActionsConstraints {
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_BODY;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_BODY_WITH_PRIMARY_ACTION;
    private static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_CONSERVATIVE;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_CONVERSATION_ITEM;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_FAB;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_HEADER;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_MAP;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_MULTI_HEADER;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_NAVIGATION;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_ROW;
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_SIMPLE;

    @androidx.car.app.annotations.RequiresCarApi(6)
    public static final androidx.car.app.model.constraints.ActionsConstraints ACTIONS_CONSTRAINTS_TABS;
    private final java.util.Set<java.lang.Integer> mAllowedActionTypes;
    private final java.util.Set<java.lang.Integer> mDisallowedActionTypes;
    private final int mMaxActions;
    private final int mMaxCustomTitles;
    private final int mMaxPrimaryActions;
    private final boolean mOnClickListenerAllowed;
    private final boolean mRequireActionBackgroundColor;
    private final boolean mRequireActionIcons;
    private final java.util.Set<java.lang.Integer> mRequiredActionTypes;
    private final boolean mRestrictBackgroundColorToPrimaryAction;
    private final androidx.car.app.model.constraints.CarTextConstraints mTitleTextConstraints;

    public boolean areActionIconsRequired() {
        return this.mRequireActionIcons;
    }

    public java.util.Set<java.lang.Integer> getAllowedActionTypes() {
        return this.mAllowedActionTypes;
    }

    public java.util.Set<java.lang.Integer> getDisallowedActionTypes() {
        return this.mDisallowedActionTypes;
    }

    public int getMaxActions() {
        return this.mMaxActions;
    }

    public int getMaxCustomTitles() {
        return this.mMaxCustomTitles;
    }

    public int getMaxPrimaryActions() {
        return this.mMaxPrimaryActions;
    }

    public java.util.Set<java.lang.Integer> getRequiredActionTypes() {
        return this.mRequiredActionTypes;
    }

    public androidx.car.app.model.constraints.CarTextConstraints getTitleTextConstraints() {
        return this.mTitleTextConstraints;
    }

    public boolean isActionBackgroundColorRequired() {
        return this.mRequireActionBackgroundColor;
    }

    public boolean isOnClickListenerAllowed() {
        return this.mOnClickListenerAllowed;
    }

    public boolean restrictBackgroundColorToPrimaryAction() {
        return this.mRestrictBackgroundColorToPrimaryAction;
    }

    static {
        androidx.car.app.model.constraints.ActionsConstraints actionsConstraintsBuild = new androidx.car.app.model.constraints.ActionsConstraints.Builder().setMaxActions(1).setRequireActionIcons(true).setOnClickListenerAllowed(false).build();
        ACTIONS_CONSTRAINTS_HEADER = actionsConstraintsBuild;
        ACTIONS_CONSTRAINTS_MULTI_HEADER = new androidx.car.app.model.constraints.ActionsConstraints.Builder().setMaxActions(2).setRequireActionIcons(true).setOnClickListenerAllowed(true).build();
        androidx.car.app.model.constraints.ActionsConstraints actionsConstraintsBuild2 = new androidx.car.app.model.constraints.ActionsConstraints.Builder().setTitleTextConstraints(androidx.car.app.model.constraints.CarTextConstraints.CONSERVATIVE).setMaxActions(2).build();
        ACTIONS_CONSTRAINTS_CONSERVATIVE = actionsConstraintsBuild2;
        ACTIONS_CONSTRAINTS_BODY = new androidx.car.app.model.constraints.ActionsConstraints.Builder(actionsConstraintsBuild2).setTitleTextConstraints(androidx.car.app.model.constraints.CarTextConstraints.COLOR_ONLY).setMaxCustomTitles(2).setOnClickListenerAllowed(true).build();
        ACTIONS_CONSTRAINTS_BODY_WITH_PRIMARY_ACTION = new androidx.car.app.model.constraints.ActionsConstraints.Builder(actionsConstraintsBuild2).setTitleTextConstraints(androidx.car.app.model.constraints.CarTextConstraints.COLOR_ONLY).setMaxCustomTitles(2).setMaxPrimaryActions(1).setOnClickListenerAllowed(true).build();
        ACTIONS_CONSTRAINTS_SIMPLE = new androidx.car.app.model.constraints.ActionsConstraints.Builder(actionsConstraintsBuild2).setMaxCustomTitles(1).setTitleTextConstraints(androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY).setOnClickListenerAllowed(true).setRestrictBackgroundColorToPrimaryAction(true).build();
        ACTIONS_CONSTRAINTS_NAVIGATION = new androidx.car.app.model.constraints.ActionsConstraints.Builder(actionsConstraintsBuild2).setMaxActions(4).setMaxCustomTitles(4).setMaxPrimaryActions(1).setTitleTextConstraints(androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON).setOnClickListenerAllowed(true).setRestrictBackgroundColorToPrimaryAction(true).build();
        ACTIONS_CONSTRAINTS_MAP = new androidx.car.app.model.constraints.ActionsConstraints.Builder(actionsConstraintsBuild2).setMaxActions(4).setMaxPrimaryActions(1).setOnClickListenerAllowed(true).setRestrictBackgroundColorToPrimaryAction(true).build();
        ACTIONS_CONSTRAINTS_ROW = new androidx.car.app.model.constraints.ActionsConstraints.Builder().setMaxActions(1).setMaxCustomTitles(1).addAllowedActionType(1).setRequireActionIcons(true).setOnClickListenerAllowed(true).build();
        ACTIONS_CONSTRAINTS_CONVERSATION_ITEM = new androidx.car.app.model.constraints.ActionsConstraints.Builder().setMaxActions(1).setMaxCustomTitles(1).addAllowedActionType(1).setRequireActionIcons(true).setOnClickListenerAllowed(true).build();
        ACTIONS_CONSTRAINTS_FAB = new androidx.car.app.model.constraints.ActionsConstraints.Builder().setMaxActions(2).addAllowedActionType(1).addAllowedActionType(androidx.car.app.model.Action.TYPE_COMPOSE_MESSAGE).setRequireActionIcons(true).setRequireActionBackgroundColor(true).setOnClickListenerAllowed(true).build();
        ACTIONS_CONSTRAINTS_TABS = new androidx.car.app.model.constraints.ActionsConstraints.Builder(actionsConstraintsBuild).addRequiredActionType(androidx.car.app.model.Action.TYPE_APP_ICON).build();
    }

    ActionsConstraints(androidx.car.app.model.constraints.ActionsConstraints.Builder builder) {
        int i = builder.mMaxActions;
        this.mMaxActions = i;
        this.mMaxPrimaryActions = builder.mMaxPrimaryActions;
        this.mMaxCustomTitles = builder.mMaxCustomTitles;
        this.mTitleTextConstraints = builder.mTitleTextConstraints;
        this.mRequireActionIcons = builder.mRequireActionIcons;
        this.mRequireActionBackgroundColor = builder.mRequireActionBackgroundColor;
        this.mOnClickListenerAllowed = builder.mOnClickListenerAllowed;
        this.mRestrictBackgroundColorToPrimaryAction = builder.mRestrictBackgroundColorToPrimaryAction;
        java.util.HashSet hashSet = new java.util.HashSet(builder.mRequiredActionTypes);
        this.mRequiredActionTypes = hashSet;
        java.util.HashSet hashSet2 = new java.util.HashSet(builder.mAllowedActionTypes);
        this.mAllowedActionTypes = hashSet2;
        java.util.HashSet hashSet3 = new java.util.HashSet(builder.mDisallowedActionTypes);
        hashSet3.retainAll(hashSet);
        if (!hashSet3.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Disallowed action types cannot also be in the required set");
        }
        if (!builder.mDisallowedActionTypes.isEmpty() && !hashSet2.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Both disallowed and allowed action type set cannot be defined.");
        }
        this.mDisallowedActionTypes = new java.util.HashSet(builder.mDisallowedActionTypes);
        if (hashSet.size() > i) {
            throw new java.lang.IllegalArgumentException("Required action types exceeded max allowed actions");
        }
    }

    public void validateOrThrow(java.util.List<androidx.car.app.model.Action> list) {
        java.util.Set hashSet;
        int i = this.mMaxActions;
        int i2 = this.mMaxPrimaryActions;
        int i3 = this.mMaxCustomTitles;
        if (this.mRequiredActionTypes.isEmpty()) {
            hashSet = java.util.Collections.emptySet();
        } else {
            hashSet = new java.util.HashSet(this.mRequiredActionTypes);
        }
        for (androidx.car.app.model.Action action : list) {
            if (!this.mDisallowedActionTypes.isEmpty() && this.mDisallowedActionTypes.contains(java.lang.Integer.valueOf(action.getType()))) {
                throw new java.lang.IllegalArgumentException(androidx.car.app.model.Action.typeToString(action.getType()) + " is disallowed");
            }
            if (!this.mAllowedActionTypes.isEmpty() && !this.mAllowedActionTypes.contains(java.lang.Integer.valueOf(action.getType()))) {
                throw new java.lang.IllegalArgumentException(androidx.car.app.model.Action.typeToString(action.getType()) + " is not allowed");
            }
            hashSet.remove(java.lang.Integer.valueOf(action.getType()));
            androidx.car.app.model.CarText title = action.getTitle();
            if (title != null && !title.isEmpty()) {
                i3--;
                if (i3 < 0) {
                    throw new java.lang.IllegalArgumentException("Action list exceeded max number of " + this.mMaxCustomTitles + " actions with custom titles");
                }
                this.mTitleTextConstraints.validateOrThrow(title);
            }
            i--;
            if (i < 0) {
                throw new java.lang.IllegalArgumentException("Action list exceeded max number of " + this.mMaxActions + " actions");
            }
            if ((action.getFlags() & 1) != 0 && (i2 = i2 - 1) < 0) {
                throw new java.lang.IllegalArgumentException("Action list exceeded max number of " + this.mMaxPrimaryActions + " primary actions");
            }
            if (this.mRequireActionIcons && action.getIcon() == null && !action.isStandard()) {
                throw new java.lang.IllegalArgumentException("Non-standard actions without an icon are disallowed");
            }
            if (this.mRequireActionBackgroundColor && ((action.getBackgroundColor() == null || androidx.car.app.model.CarColor.DEFAULT.equals(action.getBackgroundColor())) && !action.isStandard())) {
                throw new java.lang.IllegalArgumentException("Non-standard actions without a background color are disallowed");
            }
            if (!this.mRequireActionBackgroundColor && !androidx.car.app.model.CarColor.DEFAULT.equals(action.getBackgroundColor()) && this.mRestrictBackgroundColorToPrimaryAction && (action.getFlags() & 1) == 0) {
                throw new java.lang.IllegalArgumentException("Background color can only be set for primary actions");
            }
            if (!this.mOnClickListenerAllowed && action.getOnClickDelegate() != null && !action.isStandard()) {
                throw new java.lang.IllegalArgumentException("Setting a click listener for a custom action is disallowed");
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            sb.append(androidx.car.app.model.Action.typeToString(((java.lang.Integer) it.next()).intValue())).append(",");
        }
        throw new java.lang.IllegalArgumentException("Missing required action types: " + ((java.lang.Object) sb));
    }

    public static final class Builder {
        final java.util.Set<java.lang.Integer> mAllowedActionTypes;
        final java.util.Set<java.lang.Integer> mDisallowedActionTypes;
        int mMaxActions;
        int mMaxCustomTitles;
        int mMaxPrimaryActions;
        boolean mOnClickListenerAllowed;
        boolean mRequireActionBackgroundColor;
        boolean mRequireActionIcons;
        final java.util.Set<java.lang.Integer> mRequiredActionTypes;
        boolean mRestrictBackgroundColorToPrimaryAction;
        androidx.car.app.model.constraints.CarTextConstraints mTitleTextConstraints;

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setMaxActions(int i) {
            this.mMaxActions = i;
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setMaxCustomTitles(int i) {
            this.mMaxCustomTitles = i;
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setMaxPrimaryActions(int i) {
            this.mMaxPrimaryActions = i;
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setOnClickListenerAllowed(boolean z) {
            this.mOnClickListenerAllowed = z;
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setRequireActionBackgroundColor(boolean z) {
            this.mRequireActionBackgroundColor = z;
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setRequireActionIcons(boolean z) {
            this.mRequireActionIcons = z;
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setRestrictBackgroundColorToPrimaryAction(boolean z) {
            this.mRestrictBackgroundColorToPrimaryAction = z;
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder setTitleTextConstraints(androidx.car.app.model.constraints.CarTextConstraints carTextConstraints) {
            this.mTitleTextConstraints = carTextConstraints;
            return this;
        }

        public Builder() {
            this.mRequiredActionTypes = new java.util.HashSet();
            this.mDisallowedActionTypes = new java.util.HashSet();
            this.mAllowedActionTypes = new java.util.HashSet();
            this.mMaxActions = Integer.MAX_VALUE;
            this.mMaxPrimaryActions = 0;
            this.mRestrictBackgroundColorToPrimaryAction = false;
            this.mTitleTextConstraints = androidx.car.app.model.constraints.CarTextConstraints.UNCONSTRAINED;
        }

        public Builder(androidx.car.app.model.constraints.ActionsConstraints actionsConstraints) {
            java.util.HashSet hashSet = new java.util.HashSet();
            this.mRequiredActionTypes = hashSet;
            java.util.HashSet hashSet2 = new java.util.HashSet();
            this.mDisallowedActionTypes = hashSet2;
            java.util.HashSet hashSet3 = new java.util.HashSet();
            this.mAllowedActionTypes = hashSet3;
            this.mMaxActions = Integer.MAX_VALUE;
            this.mMaxPrimaryActions = 0;
            this.mRestrictBackgroundColorToPrimaryAction = false;
            this.mTitleTextConstraints = androidx.car.app.model.constraints.CarTextConstraints.UNCONSTRAINED;
            java.util.Objects.requireNonNull(actionsConstraints);
            this.mMaxActions = actionsConstraints.getMaxActions();
            this.mMaxPrimaryActions = actionsConstraints.getMaxPrimaryActions();
            this.mMaxCustomTitles = actionsConstraints.getMaxCustomTitles();
            this.mTitleTextConstraints = actionsConstraints.getTitleTextConstraints();
            hashSet.addAll(actionsConstraints.getRequiredActionTypes());
            hashSet2.addAll(actionsConstraints.getDisallowedActionTypes());
            hashSet3.addAll(actionsConstraints.getAllowedActionTypes());
            this.mRequireActionIcons = actionsConstraints.areActionIconsRequired();
            this.mRequireActionBackgroundColor = actionsConstraints.isActionBackgroundColorRequired();
            this.mOnClickListenerAllowed = actionsConstraints.isOnClickListenerAllowed();
            this.mRestrictBackgroundColorToPrimaryAction = actionsConstraints.restrictBackgroundColorToPrimaryAction();
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder addRequiredActionType(int i) {
            this.mRequiredActionTypes.add(java.lang.Integer.valueOf(i));
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder addDisallowedActionType(int i) {
            this.mDisallowedActionTypes.add(java.lang.Integer.valueOf(i));
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints.Builder addAllowedActionType(int i) {
            this.mAllowedActionTypes.add(java.lang.Integer.valueOf(i));
            return this;
        }

        public androidx.car.app.model.constraints.ActionsConstraints build() {
            return new androidx.car.app.model.constraints.ActionsConstraints(this);
        }
    }
}
