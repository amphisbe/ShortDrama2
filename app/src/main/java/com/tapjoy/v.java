package com.tapjoy;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class v implements Runnable {
    public final WebView a;
    public final boolean b;
    public final boolean c;
    public final /* synthetic */ TJAdUnitJSBridge d;

    public v(TJAdUnitJSBridge tJAdUnitJSBridge, WebView webView, boolean z, boolean z2) {
        this.d = tJAdUnitJSBridge;
        this.a = webView;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!(this.d.b.getContext() instanceof Activity)) {
            TapjoyLog.e("Unable to present offerwall. No Activity context provided.");
            return;
        }
        if (!this.b) {
            this.a.setVisibility(4);
            if (this.a.getParent() instanceof RelativeLayout) {
                ((RelativeLayout) this.a.getParent()).getBackground().setAlpha(0);
                ((RelativeLayout) this.a.getParent()).setBackgroundColor(0);
                return;
            }
            return;
        }
        this.a.setVisibility(0);
        if (this.c) {
            if (this.a.getParent() instanceof RelativeLayout) {
                ((RelativeLayout) this.a.getParent()).getBackground().setAlpha(0);
                ((RelativeLayout) this.a.getParent()).setBackgroundColor(0);
                return;
            }
            return;
        }
        if (this.a.getParent() instanceof RelativeLayout) {
            ((RelativeLayout) this.a.getParent()).getBackground().setAlpha(255);
            ((RelativeLayout) this.a.getParent()).setBackgroundColor(-1);
        }
        this.a.setLayerType(0, null);
    }
}
