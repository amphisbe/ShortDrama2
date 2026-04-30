package com.tapjoy.internal;

import com.tapjoy.TJSpendCurrencyListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@a0
public class TJSpendCurrencyListenerNative implements TJSpendCurrencyListener {
    public final long a;

    @a0
    private static native void onSpendCurrencyResponseFailureNative(long j, String str);

    @a0
    private static native void onSpendCurrencyResponseNative(long j, String str, int i);

    @a0
    public static Object create(long j) {
        return new TJSpendCurrencyListenerNative(j);
    }

    @Override // com.tapjoy.TJSpendCurrencyListener
    public final void onSpendCurrencyResponse(String str, int i) {
        onSpendCurrencyResponseNative(this.a, str, i);
    }

    @Override // com.tapjoy.TJSpendCurrencyListener
    public final void onSpendCurrencyResponseFailure(String str) {
        onSpendCurrencyResponseFailureNative(this.a, str);
    }

    public TJSpendCurrencyListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
