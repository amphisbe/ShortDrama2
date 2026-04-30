package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class zzcim extends zzcil {
    @Override // com.google.android.gms.internal.ads.zzcil, com.google.android.gms.internal.ads.zzchj, android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        super.onPageStarted(view, url, favicon);
        BrandSafetyUtils.onWebViewPageStarted(h.h, view, url);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzcim;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(h.h, webView, webResourceRequest, safedk_zzcim_shouldInterceptRequest_1f761fd5a72b256b3904f5531c2c1235(webView, webResourceRequest));
    }

    @Nullable
    public WebResourceResponse safedk_zzcim_shouldInterceptRequest_1f761fd5a72b256b3904f5531c2c1235(WebView p0, WebResourceRequest p1) {
        if (p1 == null || p1.getUrl() == null) {
            return null;
        }
        return zzaa(p0, p1.getUrl().toString(), p1.getRequestHeaders());
    }

    public zzcim(zzcgy zzcgyVar, zzbdt zzbdtVar, boolean z, @Nullable zzegj zzegjVar) {
        super(zzcgyVar, zzbdtVar, z, zzegjVar);
    }
}
