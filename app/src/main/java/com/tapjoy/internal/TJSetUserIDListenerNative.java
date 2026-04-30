package com.tapjoy.internal;

import com.tapjoy.TJSetUserIDListener;
import p102iLLII.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@a0
public class TJSetUserIDListenerNative implements TJSetUserIDListener {
    public final long a;

    @a0
    private static native void onSetUserIDFailureNative(long j, int i, String str);

    @a0
    private static native void onSetUserIDSuccessNative(long j);

    @Override // com.tapjoy.TJSetUserIDListener
    public /* synthetic */ void onSetUserIDFailure(String str) {
        lIlii.ILil(this, str);
    }

    @a0
    public static Object create(long j) {
        return new TJSetUserIDListenerNative(j);
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDFailure(int i, String str) {
        onSetUserIDFailureNative(this.a, i, str);
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDSuccess() {
        onSetUserIDSuccessNative(this.a);
    }

    public TJSetUserIDListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
