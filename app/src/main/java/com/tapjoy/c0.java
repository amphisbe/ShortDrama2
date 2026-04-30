package com.tapjoy;

import android.content.Context;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class c0 extends TJJSBridgeDelegate {
    public final /* synthetic */ TJOfferwallDiscoverView a;

    public final void a(TJTaskHandler tJTaskHandler) {
        try {
            TJWebView tJWebView = this.a.a;
            if (tJWebView == null || tJWebView.getSettings() == null) {
                tJTaskHandler.onComplete(Float.valueOf(1.0f));
            } else {
                tJTaskHandler.onComplete(Float.valueOf(this.a.a.getSettings().getTextZoom() / 100.0f));
            }
        } catch (Exception e) {
            TapjoyLog.d("Error getting text zoom: " + e.getMessage());
            tJTaskHandler.onComplete(Float.valueOf(1.0f));
        }
    }

    public c0(TJOfferwallDiscoverView tJOfferwallDiscoverView) {
        this.a = tJOfferwallDiscoverView;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Context getContext() {
        return this.a.a.getContext();
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Object getData(String str, Class cls) {
        return str.equalsIgnoreCase("html") ? this.a.d.b : super.getData(str, cls);
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Map getOrientation() {
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        String str = displayMetrics.widthPixels > displayMetrics.heightPixels ? TJAdUnitConstants.String.LANDSCAPE : TJAdUnitConstants.String.PORTRAIT;
        HashMap map = new HashMap();
        map.put("orientation", str);
        map.put("width", Integer.valueOf(this.a.getWidth()));
        map.put("height", Integer.valueOf(this.a.getHeight()));
        return map;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void getTextZoom(final TJTaskHandler tJTaskHandler) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.LLL
            @Override // java.lang.Runnable
            public final void run() {
                this.f15343ill.a(tJTaskHandler);
            }
        });
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final WebView getWebView() {
        return this.a.a;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void setTextZoom(final float f) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.LlIl丨
            @Override // java.lang.Runnable
            public final void run() {
                this.f15346ill.a(f);
            }
        });
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean fireContentError(final TJError tJError) {
        super.fireContentError(tJError);
        if (this.a.c != null) {
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.l丨liiI1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15382ill.a(tJError);
                }
            });
            return true;
        }
        return true;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean fireContentReady() {
        super.fireContentReady();
        if (this.a.c != null) {
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.IIi丨丨I
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15333ill.a();
                }
            });
            return true;
        }
        return true;
    }

    public final void a(float f) {
        TJWebView tJWebView = this.a.a;
        if (tJWebView == null || tJWebView.getSettings() == null) {
            return;
        }
        this.a.a.getSettings().setTextZoom((int) (f * 100.0f));
    }

    public final /* synthetic */ void a() {
        this.a.c.contentReady();
    }

    public final /* synthetic */ void a(TJError tJError) {
        this.a.c.contentError(tJError);
    }
}
