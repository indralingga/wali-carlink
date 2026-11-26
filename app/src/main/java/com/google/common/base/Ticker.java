package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
@com.google.common.base.ElementTypesAreNonnullByDefault
public abstract class Ticker {
    private static final com.google.common.base.Ticker SYSTEM_TICKER = new com.google.common.base.Ticker() { // from class: com.google.common.base.Ticker.1
        @Override // com.google.common.base.Ticker
        public long read() {
            return com.google.common.base.Platform.systemNanoTime();
        }
    };

    public static com.google.common.base.Ticker systemTicker() {
        return SYSTEM_TICKER;
    }

    public abstract long read();

    protected Ticker() {
    }
}
