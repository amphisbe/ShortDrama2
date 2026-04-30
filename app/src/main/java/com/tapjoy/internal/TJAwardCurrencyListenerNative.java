package com.tapjoy.internal;

import com.tapjoy.TJAwardCurrencyListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@a0
public class TJAwardCurrencyListenerNative implements TJAwardCurrencyListener {
    public final long a;

    @a0
    private static native void onAwardCurrencyResponseFailureNative(long j, String str);

    @a0
    private static native void onAwardCurrencyResponseNative(long j, String str, int i);

    @a0
    public static Object create(long j) {
        return new TJAwardCurrencyListenerNative(j);
    }

    @Override // com.tapjoy.TJAwardCurrencyListener
    public final void onAwardCurrencyResponse(String str, int i) {
        onAwardCurrencyResponseNative(this.a, str, i);
    }

    @Override // com.tapjoy.TJAwardCurrencyListener
    public final void onAwardCurrencyResponseFailure(String str) {
        onAwardCurrencyResponseFailureNative(this.a, str);
    }

    public TJAwardCurrencyListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
