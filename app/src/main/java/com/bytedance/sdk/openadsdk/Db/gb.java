package com.bytedance.sdk.openadsdk.Db;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.openadsdk.Czi.pFY;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.BPf;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.gb.ax;
import com.bytedance.sdk.openadsdk.core.widget.gb.jK;
import com.bytedance.sdk.openadsdk.gq.Rct;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.eo;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.thinkup.core.common.om.n;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    private static int ax = 2;
    private static volatile gb gb = null;
    private static long gq = 3600000;
    private LinkedHashMap<Integer, SoftReference<cHk>> jK;
    private final Handler pFY;

    public static boolean ax(bwT bwt) {
        return CJb.cHk(bwt) || CJb.pFY(bwt) || CJb.ax(bwt);
    }

    public gb() {
        ax = com.bytedance.sdk.openadsdk.eo.gb.gb("pre_render_count", 2);
        long jGb = com.bytedance.sdk.openadsdk.eo.gb.gb("pre_render_duration", 3600000);
        gq = jGb;
        if (ax <= 0) {
            ax = 2;
        }
        if (jGb <= 0) {
            gq = n.m;
        }
        this.jK = new LinkedHashMap<>();
        this.pFY = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.Db.gb.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                SoftReference softReference;
                int i = message.what;
                if (gb.this.jK == null || (softReference = (SoftReference) gb.this.jK.get(Integer.valueOf(i))) == null) {
                    return false;
                }
                cHk chk = (cHk) softReference.get();
                gb.this.gb(i, 2, new bwT(), chk == null ? "" : chk.getTag());
                return false;
            }
        });
    }

    public cHk pFY(bwT bwt) {
        if (bwt == null || TextUtils.isEmpty(bwt.zC())) {
            return null;
        }
        String strZC = bwt.zC();
        if (TextUtils.isEmpty(strZC)) {
            return null;
        }
        int iHashCode = strZC.hashCode();
        SoftReference<cHk> softReference = this.jK.get(Integer.valueOf(iHashCode));
        if (softReference == null || softReference.get() == null) {
            return null;
        }
        cHk chk = softReference.get();
        gb(bwt, chk.getTag(), Double.valueOf((System.currentTimeMillis() / 1000) - bwt.GNs()).floatValue(), "web_use_pre_render");
        gb(iHashCode, 3, bwt, chk.getTag());
        return chk;
    }

    public static gb gb() {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public void gb(final bwT bwt) {
        final String str;
        if (bwt == null || !ax(bwt)) {
            return;
        }
        BPf bPfEo = bwt.eo();
        if (bPfEo == null) {
            bPfEo = new BPf();
        }
        bwt.DND();
        if (bwt.DND()) {
            String strZC = bwt.zC();
            if (TextUtils.isEmpty(strZC)) {
                return;
            }
            final int iHashCode = strZC.hashCode();
            if (CJb.pFY(bwt)) {
                str = "landingpage_split_screen";
            } else if (CJb.gq(bwt)) {
                str = "landingpage_direct";
            } else if (CJb.ax(bwt)) {
                str = "landingpage_split_ceiling";
            } else {
                str = "";
            }
            LinkedHashMap<Integer, SoftReference<cHk>> linkedHashMap = this.jK;
            if (linkedHashMap == null || !linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                HashMap map = new HashMap();
                map.put(bwt.GUg(), bwt);
                if (bPfEo.pFY() == 2) {
                    pFY.gb().gb((Map<String, bwT>) map, new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.Db.gb.2
                        @Override // com.bytedance.sdk.openadsdk.Czi.pFY.gb
                        public void gb() {
                            gb.this.gb(iHashCode, bwt, str, true);
                        }
                    }, true);
                    return;
                }
                if (bPfEo.pFY() == 1) {
                    pFY.gb().gb((Map<String, bwT>) map, (pFY.gb) null, true);
                    gb(iHashCode, bwt, str, true);
                } else if (bPfEo.pFY() == 0) {
                    gb(iHashCode, bwt, str, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final int i, final bwT bwt, final String str, final boolean z) {
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Db.gb.3
            private jK gb(@NonNull final cHk chk, Rct rct) {
                jK jKVar = new jK(ZMn.gb(), null, bwt.yP(), rct, true) { // from class: com.bytedance.sdk.openadsdk.Db.gb.3.3
                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public void onLoadResource(WebView view, String url) {
                        super.onLoadResource(view, url);
                        CreativeInfoManager.onResourceLoaded(h.u, view, url);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/Db/gb$3$3;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
                        BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str2);
                        safedk_gb$3$3_onPageStarted_dade10da78724debf5afa724f359e9a1(webView, str2, bitmap);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/Db/gb$3$3;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
                        BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i2, str2, str3);
                        safedk_gb$3$3_onReceivedError_dce231e74571d9408e608fe278f9901e(webView, i2, str2, str3);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/Db/gb$3$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                        return CreativeInfoManager.onWebViewResponse(h.u, webView, str2, safedk_gb$3$3_shouldInterceptRequest_e50d1084b05ef82cf693c00bf20f636a(webView, str2));
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/Db/gb$3$3;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
                        boolean zSafedk_gb$3$3_shouldOverrideUrlLoading_eb76d36fc25c6b5aa442d42100b340e0 = safedk_gb$3$3_shouldOverrideUrlLoading_eb76d36fc25c6b5aa442d42100b340e0(webView, str2);
                        BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, webView, str2, zSafedk_gb$3$3_shouldOverrideUrlLoading_eb76d36fc25c6b5aa442d42100b340e0);
                        return zSafedk_gb$3$3_shouldOverrideUrlLoading_eb76d36fc25c6b5aa442d42100b340e0;
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                    public void onPageFinished(WebView webView, String str2) {
                        cHk chk2 = chk;
                        if (chk2 != null) {
                            chk2.setPreFinish(true);
                        }
                        super.onPageFinished(webView, str2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (sslErrorHandler != null) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            gb.this.gb(i, 4, bwt, str);
                        }
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }

                    public void safedk_gb$3$3_onPageStarted_dade10da78724debf5afa724f359e9a1(WebView p0, String p1, Bitmap p2) {
                        cHk chk2 = chk;
                        if (chk2 != null) {
                            chk2.setPreStart(true);
                        }
                        super.onPageStarted(p0, p1, p2);
                    }

                    public WebResourceResponse safedk_gb$3$3_shouldInterceptRequest_e50d1084b05ef82cf693c00bf20f636a(WebView p0, String p1) {
                        try {
                            if (!z) {
                                return super.shouldInterceptRequest(p0, p1);
                            }
                            cHk chk2 = chk;
                            if (chk2 != null) {
                                chk2.gb++;
                            }
                            WebResourceResponseModel webResourceResponseModelGb = pFY.gb().gb(pFY.gb().pFY(), bwt.GUg(), p1);
                            if (webResourceResponseModelGb != null && webResourceResponseModelGb.getWebResourceResponse() != null) {
                                cHk chk3 = chk;
                                if (chk3 != null) {
                                    chk3.pFY++;
                                }
                                return webResourceResponseModelGb.getWebResourceResponse();
                            }
                            if (chk != null && webResourceResponseModelGb != null && webResourceResponseModelGb.getMsg() == 2) {
                                chk.ax++;
                            }
                            return super.shouldInterceptRequest(p0, p1);
                        } catch (Throwable unused) {
                            return super.shouldInterceptRequest(p0, p1);
                        }
                    }

                    public void safedk_gb$3$3_onReceivedError_dce231e74571d9408e608fe278f9901e(WebView p0, int p1, String p2, String p3) {
                        boolean z2;
                        String strGq = jK.gq(p3);
                        boolean z3 = false;
                        if (strGq != null && strGq.startsWith("image")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (strGq != null && strGq.startsWith(com.safedk.android.utils.n.d)) {
                            z3 = true;
                        }
                        if (!z2 && !z3 && !chk.ax()) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            gb.this.gb(i, 4, bwt, str);
                        }
                        super.onReceivedError(p0, p1, p2, p3);
                    }

                    public boolean safedk_gb$3$3_shouldOverrideUrlLoading_eb76d36fc25c6b5aa442d42100b340e0(WebView p0, String p1) {
                        return super.shouldOverrideUrlLoading(p0, p1);
                    }
                };
                jKVar.gb(bwt);
                jKVar.gb(str);
                return jKVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00d2  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 385
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.Db.gb.AnonymousClass3.run():void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, int i2, bwT bwt, String str) {
        LinkedHashMap<Integer, SoftReference<cHk>> linkedHashMap = this.jK;
        if (linkedHashMap != null && linkedHashMap.containsKey(Integer.valueOf(i))) {
            this.jK.remove(Integer.valueOf(i));
        }
        Handler handler = this.pFY;
        if (handler != null) {
            handler.removeMessages(i);
        }
        gb(bwt, str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(cHk chk, String str) {
        if (chk == null) {
            return;
        }
        ax.gb(ZMn.gb()).gb(false).pFY(false).gb(chk.getWebView());
        chk.setMixedContentMode(0);
        eo.gb(chk, str);
    }

    public static void gb(bwT bwt, String str, final float f, String str2) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.Db.gb.4
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", f);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void gb(bwT bwt, final String str, final int i) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, str, "web_delete_pre_render", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.Db.gb.5
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("reason", i);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                jSONObject2.toString();
                return jSONObject;
            }
        });
    }
}
