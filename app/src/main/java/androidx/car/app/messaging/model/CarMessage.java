package androidx.car.app.messaging.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(7)
public class CarMessage {
    private final androidx.car.app.model.CarText mBody;
    private final boolean mIsRead;
    private final java.lang.String mMultimediaMimeType;
    private final android.net.Uri mMultimediaUri;
    private final long mReceivedTimeEpochMillis;
    private final android.os.Bundle mSender;

    public androidx.car.app.model.CarText getBody() {
        return this.mBody;
    }

    public java.lang.String getMultimediaMimeType() {
        return this.mMultimediaMimeType;
    }

    public android.net.Uri getMultimediaUri() {
        return this.mMultimediaUri;
    }

    public long getReceivedTimeEpochMillis() {
        return this.mReceivedTimeEpochMillis;
    }

    public boolean isRead() {
        return this.mIsRead;
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(androidx.car.app.messaging.model.PersonsEqualityHelper.getPersonHashCode(getSender())), this.mBody, java.lang.Long.valueOf(this.mReceivedTimeEpochMillis), java.lang.Boolean.valueOf(this.mIsRead));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.messaging.model.CarMessage)) {
            return false;
        }
        androidx.car.app.messaging.model.CarMessage carMessage = (androidx.car.app.messaging.model.CarMessage) obj;
        return androidx.car.app.messaging.model.PersonsEqualityHelper.arePersonsEqual(getSender(), carMessage.getSender()) && java.util.Objects.equals(this.mBody, carMessage.mBody) && this.mReceivedTimeEpochMillis == carMessage.mReceivedTimeEpochMillis && this.mIsRead == carMessage.mIsRead;
    }

    CarMessage(androidx.car.app.messaging.model.CarMessage.Builder builder) {
        this.mSender = builder.mSender == null ? null : androidx.car.app.messaging.model.ConversationItem.validateSender(builder.mSender).toBundle();
        this.mBody = builder.mBody;
        this.mMultimediaMimeType = builder.mMultimediaMimeType;
        this.mMultimediaUri = builder.mMultimediaUri;
        this.mReceivedTimeEpochMillis = builder.mReceivedTimeEpochMillis;
        this.mIsRead = builder.mIsRead;
    }

    private CarMessage() {
        this.mSender = null;
        this.mBody = null;
        this.mMultimediaMimeType = null;
        this.mMultimediaUri = null;
        this.mReceivedTimeEpochMillis = 0L;
        this.mIsRead = false;
    }

    public androidx.core.app.Person getSender() {
        android.os.Bundle bundle = this.mSender;
        if (bundle == null) {
            return null;
        }
        return androidx.core.app.Person.fromBundle(bundle);
    }

    public static final class Builder {
        androidx.car.app.model.CarText mBody;
        boolean mIsRead;
        java.lang.String mMultimediaMimeType;
        android.net.Uri mMultimediaUri;
        long mReceivedTimeEpochMillis;
        androidx.core.app.Person mSender;

        public androidx.car.app.messaging.model.CarMessage.Builder setBody(androidx.car.app.model.CarText carText) {
            this.mBody = carText;
            return this;
        }

        public androidx.car.app.messaging.model.CarMessage.Builder setMultimediaMimeType(java.lang.String str) {
            this.mMultimediaMimeType = str;
            return this;
        }

        public androidx.car.app.messaging.model.CarMessage.Builder setMultimediaUri(android.net.Uri uri) {
            this.mMultimediaUri = uri;
            return this;
        }

        public androidx.car.app.messaging.model.CarMessage.Builder setRead(boolean z) {
            this.mIsRead = z;
            return this;
        }

        public androidx.car.app.messaging.model.CarMessage.Builder setReceivedTimeEpochMillis(long j) {
            this.mReceivedTimeEpochMillis = j;
            return this;
        }

        public androidx.car.app.messaging.model.CarMessage.Builder setSender(androidx.core.app.Person person) {
            this.mSender = person;
            return this;
        }

        public androidx.car.app.messaging.model.CarMessage build() {
            java.lang.String str = this.mMultimediaMimeType;
            if ((this.mMultimediaUri == null) ^ (str == null)) {
                throw new java.lang.IllegalStateException("Incomplete multimedia data detected in CarMessage. Please be sure to provide both MIME type and URI for multimedia messages.");
            }
            if (this.mBody == null && str == null) {
                throw new java.lang.IllegalStateException("Message must have content. Please provide body text, multimedia data (URI + MIME type), or both.");
            }
            return new androidx.car.app.messaging.model.CarMessage(this);
        }
    }
}
