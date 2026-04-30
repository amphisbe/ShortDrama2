package com.bytedance.sdk.openadsdk.core.widget.gb;

import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.utils.BPf;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import com.smartdigimkt.b0.a;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY implements gb {
    private final AtomicInteger ax;
    nU gb;
    private final MessageQueue gq;
    private final boolean jK;
    private com.bytedance.sdk.component.id.cHk pFY;

    private void gb(com.bytedance.sdk.component.id.cHk chk) {
        if (chk == null || chk.getWebView() == null) {
            return;
        }
        try {
            ax.gb(ZMn.gb()).gb(false).gb(chk.getWebView());
            chk.setVerticalScrollBarEnabled(false);
            chk.setHorizontalScrollBarEnabled(false);
            ax.gb(chk);
            chk.pn();
            chk.setUserAgentString(BPf.gb(chk.getWebView(), BuildConfig.VERSION_CODE));
            chk.setMixedContentMode(0);
            chk.setJavaScriptEnabled(true);
            chk.setJavaScriptCanOpenWindowsAutomatically(true);
            chk.setDomStorageEnabled(true);
            chk.setDatabaseEnabled(true);
            chk.setCacheMode(-1);
            chk.setAllowFileAccess(false);
            chk.setSupportZoom(true);
            chk.setBuiltInZoomControls(true);
            chk.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            chk.setUseWideViewPort(true);
        } catch (Throwable th) {
            CJb.ax("WebViewPool", th.toString());
        }
    }

    public void pFY() {
        if (this.ax.get() <= 0) {
            return;
        }
        Objects.toString(this.ax);
        String strGq = com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gq(null);
        if (this.jK) {
            String strGq2 = com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gq(a.k);
            if (strGq != null && strGq.equals(strGq2)) {
                return;
            } else {
                strGq = strGq2;
            }
        }
        if (TextUtils.isEmpty(strGq)) {
            return;
        }
        try {
            com.bytedance.sdk.component.id.cHk chk = new com.bytedance.sdk.component.id.cHk(new MutableContextWrapper(ZMn.gb()));
            this.pFY = chk;
            if (chk.getWebView() == null) {
                return;
            }
            this.pFY.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.pFY.1
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded(h.u, view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                    BrandSafetyUtils.onWebViewPageStarted(h.u, view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                    super.onReceivedError(view, errorCode, description, failingUrl);
                    BrandSafetyUtils.onWebViewReceivedError(h.u, view, errorCode, description, failingUrl);
                }

                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                    return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                    BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
                    return zShouldOverrideUrlLoading;
                }
            });
            gb(this.pFY);
            Uri uriBuild = Uri.parse(strGq).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            nU nUVar = new nU(this.pFY.getContext());
            this.gb = nUVar;
            nUVar.pFY(this.pFY).gb(this).gb(this.pFY);
            com.bytedance.sdk.component.adexpress.jK.jK.gb().gb(this.pFY, this.gb);
            this.pFY.a_(uriBuild.toString());
        } catch (Exception unused) {
        }
    }

    public pFY(int i, boolean z, MessageQueue messageQueue) {
        this.ax = new AtomicInteger(i);
        this.jK = z;
        this.gq = messageQueue;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gb
    public void gb() {
        MessageQueue messageQueue;
        if (this.jK) {
            com.bytedance.sdk.component.adexpress.jK.jK.gb().pFY(this.pFY);
        } else {
            com.bytedance.sdk.component.adexpress.jK.jK.gb().ax(this.pFY);
        }
        try {
            this.ax.get();
            this.ax.decrementAndGet();
            if (this.ax.get() <= 0 || (messageQueue = this.gq) == null) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.pFY.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new pFY(pFY.this.ax.get(), pFY.this.jK, pFY.this.gq).pFY();
                    return false;
                }
            });
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
