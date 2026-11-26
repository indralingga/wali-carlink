package androidx.car.app.messaging.model;

/* JADX INFO: loaded from: classes.dex */
class PersonsEqualityHelper {
    PersonsEqualityHelper() {
    }

    public static int getPersonHashCode(androidx.core.app.Person person) {
        if (person == null) {
            return 0;
        }
        java.lang.String key = person.getKey();
        if (key != null) {
            return key.hashCode();
        }
        return java.util.Objects.hash(person.getName(), person.getUri(), java.lang.Boolean.valueOf(person.isBot()), java.lang.Boolean.valueOf(person.isImportant()));
    }

    public static boolean arePersonsEqual(androidx.core.app.Person person, androidx.core.app.Person person2) {
        if (person == null && person2 == null) {
            return true;
        }
        if (person == null || person2 == null) {
            return false;
        }
        java.lang.String key = person.getKey();
        java.lang.String key2 = person2.getKey();
        if (key == null && key2 == null) {
            return java.util.Objects.equals(java.util.Objects.toString(person.getName()), java.util.Objects.toString(person2.getName())) && java.util.Objects.equals(person.getUri(), person2.getUri()) && java.util.Objects.equals(java.lang.Boolean.valueOf(person.isBot()), java.lang.Boolean.valueOf(person2.isBot())) && java.util.Objects.equals(java.lang.Boolean.valueOf(person.isImportant()), java.lang.Boolean.valueOf(person2.isImportant()));
        }
        return java.util.Objects.equals(key, key2);
    }
}
