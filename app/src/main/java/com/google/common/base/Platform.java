package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
final class Platform {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.base.Platform.class.getName());
    private static final com.google.common.base.PatternCompiler patternCompiler = loadPatternCompiler();

    static void checkGwtRpcEnabled() {
    }

    static java.lang.String nullToEmpty(@javax.annotation.CheckForNull java.lang.String str) {
        return str == null ? "" : str;
    }

    private Platform() {
    }

    static long systemNanoTime() {
        return java.lang.System.nanoTime();
    }

    static com.google.common.base.CharMatcher precomputeCharMatcher(com.google.common.base.CharMatcher charMatcher) {
        return charMatcher.precomputedInternal();
    }

    static <T extends java.lang.Enum<T>> com.google.common.base.Optional<T> getEnumIfPresent(java.lang.Class<T> cls, java.lang.String str) {
        java.lang.ref.WeakReference<? extends java.lang.Enum<?>> weakReference = com.google.common.base.Enums.getEnumConstants(cls).get(str);
        return weakReference == null ? com.google.common.base.Optional.absent() : com.google.common.base.Optional.of(cls.cast(weakReference.get()));
    }

    static java.lang.String formatCompact4Digits(double d) {
        return java.lang.String.format(java.util.Locale.ROOT, "%.4g", java.lang.Double.valueOf(d));
    }

    static boolean stringIsNullOrEmpty(@javax.annotation.CheckForNull java.lang.String str) {
        return str == null || str.isEmpty();
    }

    @javax.annotation.CheckForNull
    static java.lang.String emptyToNull(@javax.annotation.CheckForNull java.lang.String str) {
        if (stringIsNullOrEmpty(str)) {
            return null;
        }
        return str;
    }

    static com.google.common.base.CommonPattern compilePattern(java.lang.String str) {
        com.google.common.base.Preconditions.checkNotNull(str);
        return patternCompiler.compile(str);
    }

    static boolean patternCompilerIsPcreLike() {
        return patternCompiler.isPcreLike();
    }

    private static com.google.common.base.PatternCompiler loadPatternCompiler() {
        return new com.google.common.base.Platform.JdkPatternCompiler();
    }

    private static void logPatternCompilerError(java.util.ServiceConfigurationError serviceConfigurationError) {
        logger.log(java.util.logging.Level.WARNING, "Error loading regex compiler, falling back to next option", (java.lang.Throwable) serviceConfigurationError);
    }

    private static final class JdkPatternCompiler implements com.google.common.base.PatternCompiler {
        @Override // com.google.common.base.PatternCompiler
        public boolean isPcreLike() {
            return true;
        }

        private JdkPatternCompiler() {
        }

        @Override // com.google.common.base.PatternCompiler
        public com.google.common.base.CommonPattern compile(java.lang.String str) {
            return new com.google.common.base.JdkPattern(java.util.regex.Pattern.compile(str));
        }
    }
}
