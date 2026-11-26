package com.google.common.cache;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.cache.ElementTypesAreNonnullByDefault
public final class CacheBuilderSpec {
    private static final com.google.common.base.Splitter KEYS_SPLITTER = com.google.common.base.Splitter.on(',').trimResults();
    private static final com.google.common.base.Splitter KEY_VALUE_SPLITTER = com.google.common.base.Splitter.on('=').trimResults();
    private static final com.google.common.collect.ImmutableMap<java.lang.String, com.google.common.cache.CacheBuilderSpec.ValueParser> VALUE_PARSERS = com.google.common.collect.ImmutableMap.builder().put("initialCapacity", new com.google.common.cache.CacheBuilderSpec.InitialCapacityParser()).put("maximumSize", new com.google.common.cache.CacheBuilderSpec.MaximumSizeParser()).put("maximumWeight", new com.google.common.cache.CacheBuilderSpec.MaximumWeightParser()).put("concurrencyLevel", new com.google.common.cache.CacheBuilderSpec.ConcurrencyLevelParser()).put("weakKeys", new com.google.common.cache.CacheBuilderSpec.KeyStrengthParser(com.google.common.cache.LocalCache.Strength.WEAK)).put("softValues", new com.google.common.cache.CacheBuilderSpec.ValueStrengthParser(com.google.common.cache.LocalCache.Strength.SOFT)).put("weakValues", new com.google.common.cache.CacheBuilderSpec.ValueStrengthParser(com.google.common.cache.LocalCache.Strength.WEAK)).put("recordStats", new com.google.common.cache.CacheBuilderSpec.RecordStatsParser()).put("expireAfterAccess", new com.google.common.cache.CacheBuilderSpec.AccessDurationParser()).put("expireAfterWrite", new com.google.common.cache.CacheBuilderSpec.WriteDurationParser()).put("refreshAfterWrite", new com.google.common.cache.CacheBuilderSpec.RefreshDurationParser()).put("refreshInterval", new com.google.common.cache.CacheBuilderSpec.RefreshDurationParser()).buildOrThrow();
    long accessExpirationDuration;

    @javax.annotation.CheckForNull
    java.util.concurrent.TimeUnit accessExpirationTimeUnit;

    @javax.annotation.CheckForNull
    java.lang.Integer concurrencyLevel;

    @javax.annotation.CheckForNull
    java.lang.Integer initialCapacity;

    @javax.annotation.CheckForNull
    com.google.common.cache.LocalCache.Strength keyStrength;

    @javax.annotation.CheckForNull
    java.lang.Long maximumSize;

    @javax.annotation.CheckForNull
    java.lang.Long maximumWeight;

    @javax.annotation.CheckForNull
    java.lang.Boolean recordStats;
    long refreshDuration;

    @javax.annotation.CheckForNull
    java.util.concurrent.TimeUnit refreshTimeUnit;
    private final java.lang.String specification;

    @javax.annotation.CheckForNull
    com.google.common.cache.LocalCache.Strength valueStrength;
    long writeExpirationDuration;

    @javax.annotation.CheckForNull
    java.util.concurrent.TimeUnit writeExpirationTimeUnit;

    private interface ValueParser {
        void parse(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, java.lang.String str, @javax.annotation.CheckForNull java.lang.String str2);
    }

    public java.lang.String toParsableString() {
        return this.specification;
    }

    private CacheBuilderSpec(java.lang.String str) {
        this.specification = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.google.common.cache.CacheBuilderSpec parse(java.lang.String str) {
        com.google.common.cache.CacheBuilderSpec cacheBuilderSpec = new com.google.common.cache.CacheBuilderSpec(str);
        if (!str.isEmpty()) {
            for (java.lang.String str2 : KEYS_SPLITTER.split(str)) {
                com.google.common.collect.ImmutableList immutableListCopyOf = com.google.common.collect.ImmutableList.copyOf(KEY_VALUE_SPLITTER.split(str2));
                com.google.common.base.Preconditions.checkArgument(!immutableListCopyOf.isEmpty(), "blank key-value pair");
                com.google.common.base.Preconditions.checkArgument(immutableListCopyOf.size() <= 2, "key-value pair %s with more than one equals sign", str2);
                java.lang.String str3 = (java.lang.String) immutableListCopyOf.get(0);
                com.google.common.cache.CacheBuilderSpec.ValueParser valueParser = VALUE_PARSERS.get(str3);
                com.google.common.base.Preconditions.checkArgument(valueParser != null, "unknown key %s", str3);
                valueParser.parse(cacheBuilderSpec, str3, immutableListCopyOf.size() == 1 ? null : (java.lang.String) immutableListCopyOf.get(1));
            }
        }
        return cacheBuilderSpec;
    }

    public static com.google.common.cache.CacheBuilderSpec disableCaching() {
        return parse("maximumSize=0");
    }

    com.google.common.cache.CacheBuilder<java.lang.Object, java.lang.Object> toCacheBuilder() {
        com.google.common.cache.CacheBuilder<java.lang.Object, java.lang.Object> cacheBuilderNewBuilder = com.google.common.cache.CacheBuilder.newBuilder();
        java.lang.Integer num = this.initialCapacity;
        if (num != null) {
            cacheBuilderNewBuilder.initialCapacity(num.intValue());
        }
        java.lang.Long l = this.maximumSize;
        if (l != null) {
            cacheBuilderNewBuilder.maximumSize(l.longValue());
        }
        java.lang.Long l2 = this.maximumWeight;
        if (l2 != null) {
            cacheBuilderNewBuilder.maximumWeight(l2.longValue());
        }
        java.lang.Integer num2 = this.concurrencyLevel;
        if (num2 != null) {
            cacheBuilderNewBuilder.concurrencyLevel(num2.intValue());
        }
        if (this.keyStrength != null) {
            if (com.google.common.cache.CacheBuilderSpec.AnonymousClass1.$SwitchMap$com$google$common$cache$LocalCache$Strength[this.keyStrength.ordinal()] == 1) {
                cacheBuilderNewBuilder.weakKeys();
            } else {
                throw new java.lang.AssertionError();
            }
        }
        if (this.valueStrength != null) {
            int i = com.google.common.cache.CacheBuilderSpec.AnonymousClass1.$SwitchMap$com$google$common$cache$LocalCache$Strength[this.valueStrength.ordinal()];
            if (i == 1) {
                cacheBuilderNewBuilder.weakValues();
            } else if (i == 2) {
                cacheBuilderNewBuilder.softValues();
            } else {
                throw new java.lang.AssertionError();
            }
        }
        java.lang.Boolean bool = this.recordStats;
        if (bool != null && bool.booleanValue()) {
            cacheBuilderNewBuilder.recordStats();
        }
        java.util.concurrent.TimeUnit timeUnit = this.writeExpirationTimeUnit;
        if (timeUnit != null) {
            cacheBuilderNewBuilder.expireAfterWrite(this.writeExpirationDuration, timeUnit);
        }
        java.util.concurrent.TimeUnit timeUnit2 = this.accessExpirationTimeUnit;
        if (timeUnit2 != null) {
            cacheBuilderNewBuilder.expireAfterAccess(this.accessExpirationDuration, timeUnit2);
        }
        java.util.concurrent.TimeUnit timeUnit3 = this.refreshTimeUnit;
        if (timeUnit3 != null) {
            cacheBuilderNewBuilder.refreshAfterWrite(this.refreshDuration, timeUnit3);
        }
        return cacheBuilderNewBuilder;
    }

    /* JADX INFO: renamed from: com.google.common.cache.CacheBuilderSpec$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$cache$LocalCache$Strength;

        static {
            int[] iArr = new int[com.google.common.cache.LocalCache.Strength.values().length];
            $SwitchMap$com$google$common$cache$LocalCache$Strength = iArr;
            try {
                iArr[com.google.common.cache.LocalCache.Strength.WEAK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$common$cache$LocalCache$Strength[com.google.common.cache.LocalCache.Strength.SOFT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    public java.lang.String toString() {
        return com.google.common.base.MoreObjects.toStringHelper(this).addValue(toParsableString()).toString();
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(this.initialCapacity, this.maximumSize, this.maximumWeight, this.concurrencyLevel, this.keyStrength, this.valueStrength, this.recordStats, durationInNanos(this.writeExpirationDuration, this.writeExpirationTimeUnit), durationInNanos(this.accessExpirationDuration, this.accessExpirationTimeUnit), durationInNanos(this.refreshDuration, this.refreshTimeUnit));
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.common.cache.CacheBuilderSpec)) {
            return false;
        }
        com.google.common.cache.CacheBuilderSpec cacheBuilderSpec = (com.google.common.cache.CacheBuilderSpec) obj;
        return com.google.common.base.Objects.equal(this.initialCapacity, cacheBuilderSpec.initialCapacity) && com.google.common.base.Objects.equal(this.maximumSize, cacheBuilderSpec.maximumSize) && com.google.common.base.Objects.equal(this.maximumWeight, cacheBuilderSpec.maximumWeight) && com.google.common.base.Objects.equal(this.concurrencyLevel, cacheBuilderSpec.concurrencyLevel) && com.google.common.base.Objects.equal(this.keyStrength, cacheBuilderSpec.keyStrength) && com.google.common.base.Objects.equal(this.valueStrength, cacheBuilderSpec.valueStrength) && com.google.common.base.Objects.equal(this.recordStats, cacheBuilderSpec.recordStats) && com.google.common.base.Objects.equal(durationInNanos(this.writeExpirationDuration, this.writeExpirationTimeUnit), durationInNanos(cacheBuilderSpec.writeExpirationDuration, cacheBuilderSpec.writeExpirationTimeUnit)) && com.google.common.base.Objects.equal(durationInNanos(this.accessExpirationDuration, this.accessExpirationTimeUnit), durationInNanos(cacheBuilderSpec.accessExpirationDuration, cacheBuilderSpec.accessExpirationTimeUnit)) && com.google.common.base.Objects.equal(durationInNanos(this.refreshDuration, this.refreshTimeUnit), durationInNanos(cacheBuilderSpec.refreshDuration, cacheBuilderSpec.refreshTimeUnit));
    }

    @javax.annotation.CheckForNull
    private static java.lang.Long durationInNanos(long j, @javax.annotation.CheckForNull java.util.concurrent.TimeUnit timeUnit) {
        if (timeUnit == null) {
            return null;
        }
        return java.lang.Long.valueOf(timeUnit.toNanos(j));
    }

    static abstract class IntegerParser implements com.google.common.cache.CacheBuilderSpec.ValueParser {
        protected abstract void parseInteger(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, int i);

        IntegerParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.ValueParser
        public void parse(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, java.lang.String str, java.lang.String str2) {
            if (com.google.common.base.Strings.isNullOrEmpty(str2)) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 21).append("value of key ").append(str).append(" omitted").toString());
            }
            try {
                parseInteger(cacheBuilderSpec, java.lang.Integer.parseInt(str2));
            } catch (java.lang.NumberFormatException e) {
                throw new java.lang.IllegalArgumentException(com.google.common.cache.CacheBuilderSpec.format("key %s value set to %s, must be integer", str, str2), e);
            }
        }
    }

    static abstract class LongParser implements com.google.common.cache.CacheBuilderSpec.ValueParser {
        protected abstract void parseLong(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, long j);

        LongParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.ValueParser
        public void parse(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, java.lang.String str, java.lang.String str2) {
            if (com.google.common.base.Strings.isNullOrEmpty(str2)) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 21).append("value of key ").append(str).append(" omitted").toString());
            }
            try {
                parseLong(cacheBuilderSpec, java.lang.Long.parseLong(str2));
            } catch (java.lang.NumberFormatException e) {
                throw new java.lang.IllegalArgumentException(com.google.common.cache.CacheBuilderSpec.format("key %s value set to %s, must be integer", str, str2), e);
            }
        }
    }

    static class InitialCapacityParser extends com.google.common.cache.CacheBuilderSpec.IntegerParser {
        InitialCapacityParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.IntegerParser
        protected void parseInteger(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, int i) {
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.initialCapacity == null, "initial capacity was already set to ", cacheBuilderSpec.initialCapacity);
            cacheBuilderSpec.initialCapacity = java.lang.Integer.valueOf(i);
        }
    }

    static class MaximumSizeParser extends com.google.common.cache.CacheBuilderSpec.LongParser {
        MaximumSizeParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.LongParser
        protected void parseLong(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, long j) {
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.maximumSize == null, "maximum size was already set to ", cacheBuilderSpec.maximumSize);
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.maximumWeight == null, "maximum weight was already set to ", cacheBuilderSpec.maximumWeight);
            cacheBuilderSpec.maximumSize = java.lang.Long.valueOf(j);
        }
    }

    static class MaximumWeightParser extends com.google.common.cache.CacheBuilderSpec.LongParser {
        MaximumWeightParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.LongParser
        protected void parseLong(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, long j) {
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.maximumWeight == null, "maximum weight was already set to ", cacheBuilderSpec.maximumWeight);
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.maximumSize == null, "maximum size was already set to ", cacheBuilderSpec.maximumSize);
            cacheBuilderSpec.maximumWeight = java.lang.Long.valueOf(j);
        }
    }

    static class ConcurrencyLevelParser extends com.google.common.cache.CacheBuilderSpec.IntegerParser {
        ConcurrencyLevelParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.IntegerParser
        protected void parseInteger(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, int i) {
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.concurrencyLevel == null, "concurrency level was already set to ", cacheBuilderSpec.concurrencyLevel);
            cacheBuilderSpec.concurrencyLevel = java.lang.Integer.valueOf(i);
        }
    }

    static class KeyStrengthParser implements com.google.common.cache.CacheBuilderSpec.ValueParser {
        private final com.google.common.cache.LocalCache.Strength strength;

        public KeyStrengthParser(com.google.common.cache.LocalCache.Strength strength) {
            this.strength = strength;
        }

        @Override // com.google.common.cache.CacheBuilderSpec.ValueParser
        public void parse(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, java.lang.String str, @javax.annotation.CheckForNull java.lang.String str2) {
            com.google.common.base.Preconditions.checkArgument(str2 == null, "key %s does not take values", str);
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.keyStrength == null, "%s was already set to %s", str, cacheBuilderSpec.keyStrength);
            cacheBuilderSpec.keyStrength = this.strength;
        }
    }

    static class ValueStrengthParser implements com.google.common.cache.CacheBuilderSpec.ValueParser {
        private final com.google.common.cache.LocalCache.Strength strength;

        public ValueStrengthParser(com.google.common.cache.LocalCache.Strength strength) {
            this.strength = strength;
        }

        @Override // com.google.common.cache.CacheBuilderSpec.ValueParser
        public void parse(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, java.lang.String str, @javax.annotation.CheckForNull java.lang.String str2) {
            com.google.common.base.Preconditions.checkArgument(str2 == null, "key %s does not take values", str);
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.valueStrength == null, "%s was already set to %s", str, cacheBuilderSpec.valueStrength);
            cacheBuilderSpec.valueStrength = this.strength;
        }
    }

    static class RecordStatsParser implements com.google.common.cache.CacheBuilderSpec.ValueParser {
        RecordStatsParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.ValueParser
        public void parse(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, java.lang.String str, @javax.annotation.CheckForNull java.lang.String str2) {
            com.google.common.base.Preconditions.checkArgument(str2 == null, "recordStats does not take values");
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.recordStats == null, "recordStats already set");
            cacheBuilderSpec.recordStats = true;
        }
    }

    static abstract class DurationParser implements com.google.common.cache.CacheBuilderSpec.ValueParser {
        protected abstract void parseDuration(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, long j, java.util.concurrent.TimeUnit timeUnit);

        DurationParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.ValueParser
        public void parse(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, java.lang.String str, @javax.annotation.CheckForNull java.lang.String str2) {
            java.util.concurrent.TimeUnit timeUnit;
            if (com.google.common.base.Strings.isNullOrEmpty(str2)) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 21).append("value of key ").append(str).append(" omitted").toString());
            }
            try {
                char cCharAt = str2.charAt(str2.length() - 1);
                if (cCharAt == 'd') {
                    timeUnit = java.util.concurrent.TimeUnit.DAYS;
                } else if (cCharAt == 'h') {
                    timeUnit = java.util.concurrent.TimeUnit.HOURS;
                } else if (cCharAt == 'm') {
                    timeUnit = java.util.concurrent.TimeUnit.MINUTES;
                } else if (cCharAt == 's') {
                    timeUnit = java.util.concurrent.TimeUnit.SECONDS;
                } else {
                    throw new java.lang.IllegalArgumentException(com.google.common.cache.CacheBuilderSpec.format("key %s invalid unit: was %s, must end with one of [dhms]", str, str2));
                }
                parseDuration(cacheBuilderSpec, java.lang.Long.parseLong(str2.substring(0, str2.length() - 1)), timeUnit);
            } catch (java.lang.NumberFormatException unused) {
                throw new java.lang.IllegalArgumentException(com.google.common.cache.CacheBuilderSpec.format("key %s value set to %s, must be integer", str, str2));
            }
        }
    }

    static class AccessDurationParser extends com.google.common.cache.CacheBuilderSpec.DurationParser {
        AccessDurationParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.DurationParser
        protected void parseDuration(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, long j, java.util.concurrent.TimeUnit timeUnit) {
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.accessExpirationTimeUnit == null, "expireAfterAccess already set");
            cacheBuilderSpec.accessExpirationDuration = j;
            cacheBuilderSpec.accessExpirationTimeUnit = timeUnit;
        }
    }

    static class WriteDurationParser extends com.google.common.cache.CacheBuilderSpec.DurationParser {
        WriteDurationParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.DurationParser
        protected void parseDuration(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, long j, java.util.concurrent.TimeUnit timeUnit) {
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.writeExpirationTimeUnit == null, "expireAfterWrite already set");
            cacheBuilderSpec.writeExpirationDuration = j;
            cacheBuilderSpec.writeExpirationTimeUnit = timeUnit;
        }
    }

    static class RefreshDurationParser extends com.google.common.cache.CacheBuilderSpec.DurationParser {
        RefreshDurationParser() {
        }

        @Override // com.google.common.cache.CacheBuilderSpec.DurationParser
        protected void parseDuration(com.google.common.cache.CacheBuilderSpec cacheBuilderSpec, long j, java.util.concurrent.TimeUnit timeUnit) {
            com.google.common.base.Preconditions.checkArgument(cacheBuilderSpec.refreshTimeUnit == null, "refreshAfterWrite already set");
            cacheBuilderSpec.refreshDuration = j;
            cacheBuilderSpec.refreshTimeUnit = timeUnit;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String format(java.lang.String str, java.lang.Object... objArr) {
        return java.lang.String.format(java.util.Locale.ROOT, str, objArr);
    }
}
