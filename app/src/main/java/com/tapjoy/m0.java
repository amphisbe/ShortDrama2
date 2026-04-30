package com.tapjoy;

import com.tapjoy.TJWebViewActivity;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class m0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate b;

    public m0(TJWebViewActivity.BridgeDelegate bridgeDelegate, boolean z) {
        this.b = bridgeDelegate;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            TJWebViewActivity.this.c.setVisibility(0);
        } else {
            TJWebViewActivity.this.c.setVisibility(4);
        }
    }
}
