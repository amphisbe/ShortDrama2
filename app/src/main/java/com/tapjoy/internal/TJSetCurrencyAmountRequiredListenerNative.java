package com.tapjoy.internal;

import com.tapjoy.TJSetCurrencyAmountRequiredListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@a0
public class TJSetCurrencyAmountRequiredListenerNative implements TJSetCurrencyAmountRequiredListener {
    public final long a;

    @a0
    private static native void onSetCurrencyAmountRequiredFailureNative(long j, int i, String str);

    @a0
    private static native void onSetCurrencyAmountRequiredSuccessNative(long j);

    @a0
    public static Object create(long j) {
        return new TJSetCurrencyAmountRequiredListenerNative(j);
    }

    @Override // com.tapjoy.TJSetCurrencyAmountRequiredListener
    public final void onSetCurrencyAmountRequiredFailure(int i, String str) {
        onSetCurrencyAmountRequiredFailureNative(this.a, i, str);
    }

    @Override // com.tapjoy.TJSetCurrencyAmountRequiredListener
    public final void onSetCurrencyAmountRequiredSuccess() {
        onSetCurrencyAmountRequiredSuccessNative(this.a);
    }

    public TJSetCurrencyAmountRequiredListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
