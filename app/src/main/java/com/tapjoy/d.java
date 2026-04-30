package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.FileInputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class d extends WebViewClient {
    public final /* synthetic */ TJAdUnit a;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.h.j);
        p0.startActivity(p1);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/d;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.h.j, webView, str);
        safedk_d_onLoadResource_d2e42abf1da494ac12e0bc2039b391ab(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/d;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(com.safedk.android.utils.h.j, webView, str);
        safedk_d_onPageStarted_229cb2118bbea082beabbff9b97b9336(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/d;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.j, webView, i, str, str2);
        safedk_d_onReceivedError_d144887918ef9532183a1c4276ca917c(webView, i, str, str2);
    }

    public void safedk_d_onLoadResource_d2e42abf1da494ac12e0bc2039b391ab(WebView p0, String p1) {
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/d;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.h.j, webView, str, safedk_d_shouldInterceptRequest_cdb9cc2b397f707ef03c4f0d19a59b4e(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/d;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_d_shouldOverrideUrlLoading_1eb01a65cd38506ea6eba0a00ef33006 = safedk_d_shouldOverrideUrlLoading_1eb01a65cd38506ea6eba0a00ef33006(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.j, webView, webResourceRequest, zSafedk_d_shouldOverrideUrlLoading_1eb01a65cd38506ea6eba0a00ef33006);
        return zSafedk_d_shouldOverrideUrlLoading_1eb01a65cd38506ea6eba0a00ef33006;
    }

    public d(TJAdUnit tJAdUnit) {
        this.a = tJAdUnit;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        TJAdUnitJSBridge tJAdUnitJSBridge;
        TapjoyLog.d("onPageFinished: " + str);
        TJAdUnit tJAdUnit = this.a;
        if (tJAdUnit.j) {
            return;
        }
        TJAdUnitActivity tJAdUnitActivity = tJAdUnit.b;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.setProgressSpinnerVisibility(false);
        }
        TJAdUnit tJAdUnit2 = this.a;
        tJAdUnit2.j = true;
        if (tJAdUnit2.f && (tJAdUnitJSBridge = tJAdUnit2.c) != null) {
            tJAdUnitJSBridge.display();
        }
        TJAdUnitJSBridge tJAdUnitJSBridge2 = this.a.c;
        if (tJAdUnitJSBridge2 != null) {
            tJAdUnitJSBridge2.flushMessageQueue();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        TapjoyLog.e("WebView rendering process exited while instantiating a WebViewClient unexpectedly");
        if (this.a.getSdkBeacon() != null) {
            com.tapjoy.internal.g0 sdkBeacon = this.a.getSdkBeacon();
            if (!TextUtils.isEmpty(sdkBeacon.d)) {
                HashMap map = new HashMap(sdkBeacon.b);
                map.put("error", "terminated");
                new com.tapjoy.internal.f0(sdkBeacon, map).start();
            }
        }
        View view = this.a.d;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.a.d);
            }
            this.a.d = null;
        }
        TJWebView tJWebView = this.a.e;
        if (tJWebView != null) {
            ViewGroup viewGroup2 = (ViewGroup) tJWebView.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.a.e);
            }
            this.a.e.removeAllViews();
            this.a.e.destroy();
            this.a.e = null;
        }
        TJAdUnitJSBridge tJAdUnitJSBridge = this.a.c;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.cleanUpJSBridge();
            this.a.c = null;
        }
        TJAdUnitActivity tJAdUnitActivity = this.a.b;
        if (tJAdUnitActivity == null) {
            return true;
        }
        tJAdUnitActivity.finish();
        return true;
    }

    public void safedk_d_onPageStarted_229cb2118bbea082beabbff9b97b9336(WebView p0, String p1, Bitmap p2) {
        TapjoyLog.d("onPageStarted: " + p1);
        TJAdUnitJSBridge tJAdUnitJSBridge = this.a.c;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.allowRedirect = true;
            tJAdUnitJSBridge.customClose = false;
            tJAdUnitJSBridge.closeRequested = false;
        }
    }

    public void safedk_d_onReceivedError_d144887918ef9532183a1c4276ca917c(WebView p0, int p1, String p2, String p3) {
        TapjoyLog.d("error:" + p2);
        TJAdUnitActivity tJAdUnitActivity = this.a.b;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.showErrorDialog();
        }
        if (this.a.getSdkBeacon() != null) {
            com.tapjoy.internal.g0 sdkBeacon = this.a.getSdkBeacon();
            if (!TextUtils.isEmpty(sdkBeacon.d)) {
                HashMap map = new HashMap(sdkBeacon.b);
                map.put("error", "loadFailure");
                new com.tapjoy.internal.f0(sdkBeacon, map).start();
            }
        }
        super.onReceivedError(p0, p1, p2, p3);
    }

    public WebResourceResponse safedk_d_shouldInterceptRequest_cdb9cc2b397f707ef03c4f0d19a59b4e(WebView p0, String p1) {
        TapjoyCachedAssetData cachedDataForURL;
        WebResourceResponse webResourceResponse;
        if (TapjoyCache.getInstance() != null && (cachedDataForURL = TapjoyCache.getInstance().getCachedDataForURL(p1)) != null) {
            try {
                webResourceResponse = new WebResourceResponse(cachedDataForURL.getMimeType(), "UTF-8", new FileInputStream(cachedDataForURL.getLocalFilePath()));
            } catch (Exception unused) {
                webResourceResponse = null;
            }
            if (webResourceResponse != null) {
                TapjoyLog.d("Reading request for " + p1 + " from cache -- localPath: " + cachedDataForURL.getLocalFilePath());
                return webResourceResponse;
            }
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean safedk_d_shouldOverrideUrlLoading_1eb01a65cd38506ea6eba0a00ef33006(android.webkit.WebView r4, android.webkit.WebResourceRequest r5) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.d.safedk_d_shouldOverrideUrlLoading_1eb01a65cd38506ea6eba0a00ef33006(android.webkit.WebView, android.webkit.WebResourceRequest):boolean");
    }
}
