package androidx.core.os;

/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurationCompat {
    private ConfigurationCompat() {
    }

    public static androidx.core.os.LocaleListCompat getLocales(android.content.res.Configuration configuration) {
        return androidx.core.os.LocaleListCompat.wrap(androidx.core.os.ConfigurationCompat.Api24Impl.getLocales(configuration));
    }

    public static void setLocales(android.content.res.Configuration configuration, androidx.core.os.LocaleListCompat localeListCompat) {
        androidx.core.os.ConfigurationCompat.Api24Impl.setLocales(configuration, localeListCompat);
    }

    static class Api17Impl {
        private Api17Impl() {
        }

        static void setLocale(android.content.res.Configuration configuration, androidx.core.os.LocaleListCompat localeListCompat) {
            if (localeListCompat.isEmpty()) {
                return;
            }
            configuration.setLocale(localeListCompat.get(0));
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static android.os.LocaleList getLocales(android.content.res.Configuration configuration) {
            return configuration.getLocales();
        }

        static void setLocales(android.content.res.Configuration configuration, androidx.core.os.LocaleListCompat localeListCompat) {
            configuration.setLocales((android.os.LocaleList) localeListCompat.unwrap());
        }
    }
}
