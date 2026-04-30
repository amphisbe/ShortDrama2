package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@a0
public class TJConnectListenerNative extends TJConnectListener {
    public final long a;

    @a0
    private static native void onConnectFailureNative(long j, int i, String str);

    @a0
    private static native void onConnectSuccessNative(long j);

    @a0
    private static native void onConnectWarningNative(long j, int i, String str);

    @a0
    public static Object create(long j) {
        return new TJConnectListenerNative(j);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i, String str) {
        onConnectFailureNative(this.a, i, str);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        onConnectSuccessNative(this.a);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectWarning(int i, String str) {
        onConnectWarningNative(this.a, i, str);
    }

    public TJConnectListenerNative(long j) {
        if (j != 0) {
            this.a = j;
            return;
        }
        throw new IllegalArgumentException();
    }
}
