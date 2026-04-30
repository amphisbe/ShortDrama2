package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class i0 extends WebViewClient {
    public final /* synthetic */ TJSplitWebView a;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.h.j);
        p0.startActivity(p1);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.h.j, view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/i0;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(com.safedk.android.utils.h.j, webView, str);
        safedk_i0_onPageStarted_10a39f042daf461f5ec72d81fcd4a466(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/i0;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(com.safedk.android.utils.h.j, webView, i, str, str2);
        safedk_i0_onReceivedError_c594fe5c3decd5a035ff013862e2fe38(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/i0;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.h.j, webView, str, safedk_i0_shouldInterceptRequest_8af7da362ffcd9b0d6951a0dcdafffc2(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/i0;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_i0_shouldOverrideUrlLoading_45358bd62447f98f8279d030f9d7ddb0 = safedk_i0_shouldOverrideUrlLoading_45358bd62447f98f8279d030f9d7ddb0(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoading(com.safedk.android.utils.h.j, webView, webResourceRequest, zSafedk_i0_shouldOverrideUrlLoading_45358bd62447f98f8279d030f9d7ddb0);
        return zSafedk_i0_shouldOverrideUrlLoading_45358bd62447f98f8279d030f9d7ddb0;
    }

    public i0(TJSplitWebView tJSplitWebView) {
        this.a = tJSplitWebView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        TJWebView tJWebView = this.a.a;
        if (tJWebView != null) {
            ViewGroup viewGroup = (ViewGroup) tJWebView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.a.a);
                viewGroup.removeAllViews();
            }
            this.a.a.destroy();
            this.a.a = null;
        }
        TJAdUnitJSBridge tJAdUnitJSBridge = this.a.j;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.cleanUpJSBridge();
            this.a.j = null;
        }
        TapjoyLog.w("WebView rendering process exited while instantiating a WebViewClient unexpectedly");
        return true;
    }

    public void safedk_i0_onPageStarted_10a39f042daf461f5ec72d81fcd4a466(WebView p0, String p1, Bitmap p2) {
        if (this.a.l.booleanValue()) {
            if (this.a.q.getText().toString().isEmpty()) {
                this.a.q.setText(TapjoyUrlFormatter.getDomain(p1));
            }
            this.a.p.setVisibility(0);
        }
        TapjoyLog.d("onPageStarted: " + p1);
    }

    public void safedk_i0_onReceivedError_c594fe5c3decd5a035ff013862e2fe38(WebView p0, int p1, String p2, String p3) {
        TapjoyLog.d("onReceivedError: " + p3 + " firstUrl:" + this.a.d);
        TJSplitWebView tJSplitWebView = this.a;
        if (tJSplitWebView.u) {
            tJSplitWebView.showErrorDialog();
        } else if (p3.equals(tJSplitWebView.d)) {
            this.a.j.dismissSplitView(null, null);
        }
    }

    public WebResourceResponse safedk_i0_shouldInterceptRequest_8af7da362ffcd9b0d6951a0dcdafffc2(WebView p0, String p1) {
        TJSplitWebView tJSplitWebView = this.a;
        String str = tJSplitWebView.f;
        Uri uri = tJSplitWebView.g;
        if (str != null && uri != null && p1 != null && p1.startsWith(str)) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.a.k, new Intent("android.intent.action.VIEW", uri));
            this.a.j.dismissSplitView(null, null);
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    public boolean safedk_i0_shouldOverrideUrlLoading_45358bd62447f98f8279d030f9d7ddb0(WebView p0, WebResourceRequest p1) {
        HashSet hashSet;
        TapjoyLog.d("shouldOverrideUrlLoading: " + p1.getUrl().toString());
        Uri uri = Uri.parse(p1.getUrl().toString());
        if (uri != null) {
            String host = uri.getHost();
            String scheme = uri.getScheme();
            if (scheme != null && host != null && ((scheme.equals("http") || scheme.equals("https")) && ((hashSet = this.a.h) == null || !hashSet.contains(host)))) {
                this.a.e = p1.getUrl().toString();
                return false;
            }
        }
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.a.k, new Intent("android.intent.action.VIEW", uri));
            if (this.a.l.booleanValue()) {
                return true;
            }
            this.a.j.dismissSplitView(null, null);
            return true;
        } catch (Exception e) {
            TapjoyLog.e(e.getMessage());
            return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.a.l.booleanValue()) {
            ProgressBar progressBar = this.a.p;
            if (progressBar != null) {
                progressBar.setProgress(0);
                this.a.p.setVisibility(8);
            }
            this.a.isFirstOrLastPage();
        }
    }
}
