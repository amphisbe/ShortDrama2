package com.bytedance.sdk.component.id;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.id.gb;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi extends WebViewClient {
    private final List<String> ax;
    private final WebViewClient gb;
    private final gb.InterfaceC0223gb pFY;

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(h.u, view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/id/Czi;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str);
        safedk_Czi_onPageStarted_221e1ceea1973614c536315b0923a664(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/id/Czi;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i, str, str2);
        safedk_Czi_onReceivedError_4a37a956e9bbaf7b329155b3d0e68f43(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/id/Czi;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(h.u, webView, webResourceRequest, webResourceError);
        safedk_Czi_onReceivedError_4fff3487eed74b0d67dc77892ed4af0e(webView, webResourceRequest, webResourceError);
    }

    public void safedk_Czi_onReceivedError_4fff3487eed74b0d67dc77892ed4af0e(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        this.gb.onReceivedError(p0, p1, p2);
    }

    public WebResourceResponse safedk_Czi_shouldInterceptRequest_a3f19762fc141d85f71cf6d69b12b334(WebView p0, String p1) {
        return this.gb.shouldInterceptRequest(p0, p1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/id/Czi;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, webView, webResourceRequest, safedk_Czi_shouldInterceptRequest_118a1bf3784f3542011e5a7862c97dab(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/id/Czi;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(h.u, webView, str, safedk_Czi_shouldInterceptRequest_a3f19762fc141d85f71cf6d69b12b334(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/id/Czi;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_Czi_shouldOverrideUrlLoading_fbd30b50948b167eb87e842173808058 = safedk_Czi_shouldOverrideUrlLoading_fbd30b50948b167eb87e842173808058(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, webView, str, zSafedk_Czi_shouldOverrideUrlLoading_fbd30b50948b167eb87e842173808058);
        return zSafedk_Czi_shouldOverrideUrlLoading_fbd30b50948b167eb87e842173808058;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.gb.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.gb.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.gb.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return Build.VERSION.SDK_INT >= 26 ? this.gb.onRenderProcessGone(webView, renderProcessGoneDetail) : super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void safedk_Czi_onPageStarted_221e1ceea1973614c536315b0923a664(WebView p0, String p1, Bitmap p2) {
        gb.InterfaceC0223gb interfaceC0223gb = this.pFY;
        if (interfaceC0223gb != null) {
            interfaceC0223gb.gb(gb(p0));
        }
        this.gb.onPageStarted(p0, p1, p2);
    }

    public void safedk_Czi_onReceivedError_4a37a956e9bbaf7b329155b3d0e68f43(WebView p0, int p1, String p2, String p3) {
        this.gb.onReceivedError(p0, p1, p2, p3);
    }

    public WebResourceResponse safedk_Czi_shouldInterceptRequest_118a1bf3784f3542011e5a7862c97dab(WebView p0, WebResourceRequest p1) {
        gb.InterfaceC0223gb interfaceC0223gb;
        if (pFY.gb(this.ax, p1.getUrl().toString()) && (interfaceC0223gb = this.pFY) != null) {
            interfaceC0223gb.gb();
        }
        return this.gb.shouldInterceptRequest(p0, p1);
    }

    public boolean safedk_Czi_shouldOverrideUrlLoading_fbd30b50948b167eb87e842173808058(WebView p0, String p1) {
        gb.InterfaceC0223gb interfaceC0223gb = this.pFY;
        if (interfaceC0223gb != null) {
            interfaceC0223gb.gb();
        }
        return this.gb.shouldOverrideUrlLoading(p0, p1);
    }

    public Czi(gb.InterfaceC0223gb interfaceC0223gb, WebViewClient webViewClient, List<String> list) {
        this.pFY = interfaceC0223gb;
        this.gb = webViewClient;
        this.ax = list;
    }

    private int gb(WebView webView) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                return webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
