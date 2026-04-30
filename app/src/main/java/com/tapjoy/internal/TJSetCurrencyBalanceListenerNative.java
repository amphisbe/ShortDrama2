package com.tapjoy.internal;

import com.tapjoy.TJSetCurrencyBalanceListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class TJSetCurrencyBalanceListenerNative implements TJSetCurrencyBalanceListener {
    public final long a;

    private static native void onSetCurrencyBalanceFailureNative(long j, int i, String str);

    private static native void onSetCurrencyBalanceSuccessNative(long j);

    public static Object create(long j) {
        return new TJSetCurrencyBalanceListenerNative(j);
    }

    @Override // com.tapjoy.TJSetCurrencyBalanceListener
    public final void onSetCurrencyBalanceFailure(int i, String str) {
        onSetCurrencyBalanceFailureNative(this.a, i, str);
    }

    @Override // com.tapjoy.TJSetCurrencyBalanceListener
    public final void onSetCurrencyBalanceSuccess() {
        onSetCurrencyBalanceSuccessNative(this.a);
    }

    public TJSetCurrencyBalanceListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
