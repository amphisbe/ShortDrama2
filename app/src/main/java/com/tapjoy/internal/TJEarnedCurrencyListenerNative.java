package com.tapjoy.internal;

import com.tapjoy.TJEarnedCurrencyListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@a0
public class TJEarnedCurrencyListenerNative implements TJEarnedCurrencyListener {
    public final long a;

    @a0
    private static native void onEarnedCurrencyNative(long j, String str, int i);

    @a0
    public static Object create(long j) {
        return new TJEarnedCurrencyListenerNative(j);
    }

    @Override // com.tapjoy.TJEarnedCurrencyListener
    public final void onEarnedCurrency(String str, int i) {
        onEarnedCurrencyNative(this.a, str, i);
    }

    public TJEarnedCurrencyListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
