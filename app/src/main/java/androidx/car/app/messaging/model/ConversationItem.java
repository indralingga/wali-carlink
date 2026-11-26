package androidx.car.app.messaging.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(7)
public class ConversationItem implements androidx.car.app.model.Item {
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.messaging.model.ConversationCallbackDelegate mConversationCallbackDelegate;
    private final androidx.car.app.model.CarIcon mIcon;
    private final java.lang.String mId;
    private final boolean mIsGroupConversation;
    private final java.util.List<androidx.car.app.messaging.model.CarMessage> mMessages;
    private final androidx.core.app.Person mSelf;
    private final androidx.car.app.model.CarText mTitle;

    public java.util.List<androidx.car.app.model.Action> getActions() {
        return this.mActions;
    }

    public androidx.car.app.messaging.model.ConversationCallbackDelegate getConversationCallbackDelegate() {
        return this.mConversationCallbackDelegate;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return this.mIcon;
    }

    public java.lang.String getId() {
        return this.mId;
    }

    public java.util.List<androidx.car.app.messaging.model.CarMessage> getMessages() {
        return this.mMessages;
    }

    public androidx.core.app.Person getSelf() {
        return this.mSelf;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(androidx.car.app.messaging.model.PersonsEqualityHelper.getPersonHashCode(getSelf())), this.mId, this.mTitle, this.mIcon, java.lang.Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.messaging.model.ConversationItem)) {
            return false;
        }
        androidx.car.app.messaging.model.ConversationItem conversationItem = (androidx.car.app.messaging.model.ConversationItem) obj;
        return java.util.Objects.equals(this.mId, conversationItem.mId) && java.util.Objects.equals(this.mTitle, conversationItem.mTitle) && java.util.Objects.equals(this.mIcon, conversationItem.mIcon) && androidx.car.app.messaging.model.PersonsEqualityHelper.arePersonsEqual(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && java.util.Objects.equals(this.mMessages, conversationItem.mMessages) && java.util.Objects.equals(this.mActions, conversationItem.mActions);
    }

    ConversationItem(androidx.car.app.messaging.model.ConversationItem.Builder builder) {
        this.mId = (java.lang.String) java.util.Objects.requireNonNull(builder.mId);
        this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(builder.mTitle);
        this.mSelf = validateSender(builder.mSelf);
        this.mIcon = builder.mIcon;
        this.mIsGroupConversation = builder.mIsGroupConversation;
        java.util.List<androidx.car.app.messaging.model.CarMessage> list = (java.util.List) java.util.Objects.requireNonNull(androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mMessages));
        this.mMessages = list;
        androidx.core.util.Preconditions.checkState(!list.isEmpty(), "Message list cannot be empty.");
        this.mConversationCallbackDelegate = (androidx.car.app.messaging.model.ConversationCallbackDelegate) java.util.Objects.requireNonNull(builder.mConversationCallbackDelegate);
        this.mActions = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActions);
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new androidx.car.app.model.CarText.Builder("").build();
        this.mSelf = new androidx.core.app.Person.Builder().setName("").build();
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new java.util.ArrayList();
        this.mConversationCallbackDelegate = new androidx.car.app.messaging.model.ConversationCallbackDelegateImpl(new androidx.car.app.messaging.model.ConversationCallback() { // from class: androidx.car.app.messaging.model.ConversationItem.1
            @Override // androidx.car.app.messaging.model.ConversationCallback
            public void onMarkAsRead() {
            }

            @Override // androidx.car.app.messaging.model.ConversationCallback
            public void onTextReply(java.lang.String str) {
            }
        });
        this.mActions = java.util.Collections.emptyList();
    }

    static androidx.core.app.Person validateSender(androidx.core.app.Person person) {
        java.util.Objects.requireNonNull(person);
        java.util.Objects.requireNonNull(person.getName());
        java.util.Objects.requireNonNull(person.getKey());
        return person;
    }

    public static final class Builder {
        final java.util.List<androidx.car.app.model.Action> mActions;
        androidx.car.app.messaging.model.ConversationCallbackDelegate mConversationCallbackDelegate;
        androidx.car.app.model.CarIcon mIcon;
        java.lang.String mId;
        boolean mIsGroupConversation;
        java.util.List<androidx.car.app.messaging.model.CarMessage> mMessages;
        androidx.core.app.Person mSelf;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.messaging.model.ConversationItem.Builder setGroupConversation(boolean z) {
            this.mIsGroupConversation = z;
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem.Builder setIcon(androidx.car.app.model.CarIcon carIcon) {
            this.mIcon = carIcon;
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem.Builder setId(java.lang.String str) {
            this.mId = str;
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem.Builder setMessages(java.util.List<androidx.car.app.messaging.model.CarMessage> list) {
            this.mMessages = list;
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem.Builder setSelf(androidx.core.app.Person person) {
            this.mSelf = person;
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem.Builder setTitle(androidx.car.app.model.CarText carText) {
            this.mTitle = carText;
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem.Builder setConversationCallback(androidx.car.app.messaging.model.ConversationCallback conversationCallback) {
            this.mConversationCallbackDelegate = new androidx.car.app.messaging.model.ConversationCallbackDelegateImpl((androidx.car.app.messaging.model.ConversationCallback) java.util.Objects.requireNonNull(conversationCallback));
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem.Builder addAction(androidx.car.app.model.Action action) {
            java.util.ArrayList arrayList = new java.util.ArrayList(this.mActions);
            arrayList.add((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action));
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_CONVERSATION_ITEM.validateOrThrow(arrayList);
            this.mActions.add(action);
            return this;
        }

        public androidx.car.app.messaging.model.ConversationItem build() {
            return new androidx.car.app.messaging.model.ConversationItem(this);
        }

        public Builder() {
            this.mActions = new java.util.ArrayList();
        }

        public Builder(androidx.car.app.messaging.model.ConversationItem conversationItem) {
            this.mId = conversationItem.getId();
            this.mTitle = conversationItem.getTitle();
            this.mSelf = conversationItem.getSelf();
            this.mIcon = conversationItem.getIcon();
            this.mIsGroupConversation = conversationItem.isGroupConversation();
            this.mConversationCallbackDelegate = conversationItem.getConversationCallbackDelegate();
            this.mMessages = conversationItem.getMessages();
            this.mActions = new java.util.ArrayList(conversationItem.getActions());
        }
    }
}
