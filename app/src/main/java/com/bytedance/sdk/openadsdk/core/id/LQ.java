package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.adexpress.gq.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.oD;
import com.bytedance.sdk.openadsdk.core.nU;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.smartdigimkt.b0.a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LQ extends com.bytedance.sdk.openadsdk.core.widget.gb.jK {
    private boolean Is;
    private com.bytedance.sdk.component.adexpress.pFY.Db ax;
    public ArrayList<Integer> gb;
    private final com.bytedance.sdk.openadsdk.core.model.bwT pFY;

    private WebResourceResponse gq(String str, id.gb gbVar) {
        InputStream inputStreamPFY;
        if (TextUtils.isEmpty(str) || (inputStreamPFY = pn.pFY(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(gbVar.gb(), "UTF-8", inputStreamPFY);
        gb(webResourceResponse);
        return webResourceResponse;
    }

    private WebResourceResponse jK() {
        InputStream inputStreamOpenRawResource;
        int iLQ = com.bytedance.sdk.openadsdk.core.id.pFY().LQ();
        if (iLQ == 0) {
            return null;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.ZMn.gb().getResources();
        if (resources != null) {
            try {
                inputStreamOpenRawResource = resources.openRawResource(iLQ);
            } catch (Resources.NotFoundException e) {
                com.bytedance.sdk.component.utils.CJb.ax("ExpressClient", e.toString());
                inputStreamOpenRawResource = null;
            }
        } else {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return new WebResourceResponse(id.gb.IMAGE.gb(), "UTF-8", inputStreamOpenRawResource);
        }
        return null;
    }

    public int gb() {
        for (Integer num : this.gb) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(gq()) ? -1 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(h.u, view, url);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.Ofk = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/LQ;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str);
        safedk_LQ_onPageStarted_5f3f1dd61cd8e224fdb3fa054294c10f(webView, str, bitmap);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        super.onReceivedError(view, errorCode, description, failingUrl);
        BrandSafetyUtils.onWebViewReceivedError(h.u, view, errorCode, description, failingUrl);
    }

    public void safedk_LQ_onPageStarted_5f3f1dd61cd8e224fdb3fa054294c10f(WebView p0, String p1, Bitmap p2) {
        this.id = false;
        super.onPageStarted(p0, p1, p2);
        com.bytedance.sdk.component.adexpress.pFY.Db db = this.ax;
        if (db != null && db.bwT() && this.Is) {
            this.ax.ax();
            String p12 = "javascript:window.SDK_INJECT_DATA=" + this.ax.ax();
            com.bytedance.sdk.component.utils.pn.gb(p0, p12);
        }
    }

    public WebResourceResponse safedk_LQ_shouldInterceptRequest_1a9bf128f12951b78126f3b859059034(WebView p0, WebResourceRequest p1) {
        try {
            return shouldInterceptRequest(p0, p1.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(p0, p1);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/LQ;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, webView, webResourceRequest, safedk_LQ_shouldInterceptRequest_1a9bf128f12951b78126f3b859059034(webView, webResourceRequest));
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/LQ;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(h.u, webView, str, safedk_LQ_shouldInterceptRequest_ca23cb7e99761d1b6b408654ca07a26d(webView, str));
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
        BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
        return zShouldOverrideUrlLoading;
    }

    private com.bytedance.sdk.component.adexpress.gb.pFY.gb ax(String str, id.gb gbVar) {
        oD.gb gbVarCHk;
        JSONArray jSONArrayAx;
        oD oDVarXw = this.pFY.xw();
        if (oDVarXw == null || (gbVarCHk = oDVarXw.cHk()) == null || (jSONArrayAx = gbVarCHk.ax()) == null || jSONArrayAx.length() <= 0) {
            return null;
        }
        return gb(jSONArrayAx, str, gbVar);
    }

    private com.bytedance.sdk.component.adexpress.gb.pFY.gb pFY(String str, id.gb gbVar) {
        oD.gb gbVarCHk;
        JSONArray jSONArrayPFY;
        oD oDVarXw = this.pFY.xw();
        if (oDVarXw == null || (gbVarCHk = oDVarXw.cHk()) == null || (jSONArrayPFY = gbVarCHk.pFY()) == null || jSONArrayPFY.length() <= 0) {
            return null;
        }
        return gb(jSONArrayPFY, str, gbVar);
    }

    public LQ(Context context, nU nUVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt, com.bytedance.sdk.openadsdk.gq.Rct rct, com.bytedance.sdk.component.adexpress.pFY.Db db) {
        super(context, nUVar, bwt.yP(), rct, false);
        this.Is = false;
        this.gb = new ArrayList<>();
        this.pFY = bwt;
        this.ax = db;
        this.Is = com.bytedance.sdk.openadsdk.eo.gb.gb("inject_data_normal_open", 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.webkit.WebResourceResponse safedk_LQ_shouldInterceptRequest_ca23cb7e99761d1b6b408654ca07a26d(android.webkit.WebView r9, java.lang.String r10) {
        /*
            r8 = this;
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            com.bytedance.sdk.component.adexpress.gb.pFY.gb r0 = r8.gb(r9, r10)     // Catch: java.lang.Throwable -> L19
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1d
            android.webkit.WebResourceResponse r1 = r0.gb()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1d
            r1 = 1
        L15:
            r6 = r10
            r7 = r1
            r1 = r8
            goto L1f
        L19:
            r0 = move-exception
            r1 = r8
            r6 = r10
            goto L4b
        L1d:
            r1 = 2
            goto L15
        L1f:
            r1.gb(r2, r4, r6, r7)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L3e
            int r10 = r0.pFY()     // Catch: java.lang.Throwable -> L3c
            r2 = 5
            if (r10 == r2) goto L3e
            r0.pFY()     // Catch: java.lang.Throwable -> L3c
            java.util.ArrayList<java.lang.Integer> r10 = r1.gb     // Catch: java.lang.Throwable -> L3c
            int r2 = r0.pFY()     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L3c
            r10.add(r2)     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r0 = move-exception
            goto L4b
        L3e:
            if (r0 == 0) goto L52
            android.webkit.WebResourceResponse r10 = r0.gb()     // Catch: java.lang.Throwable -> L3c
            if (r10 == 0) goto L52
            android.webkit.WebResourceResponse r9 = r0.gb()     // Catch: java.lang.Throwable -> L3c
            return r9
        L4b:
            java.lang.String r10 = "ExpressClient"
            java.lang.String r2 = "shouldInterceptRequest error2"
            com.bytedance.sdk.component.utils.CJb.gb(r10, r2, r0)
        L52:
            android.webkit.WebResourceResponse r9 = super.shouldInterceptRequest(r9, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.id.LQ.safedk_LQ_shouldInterceptRequest_ca23cb7e99761d1b6b408654ca07a26d(android.webkit.WebView, java.lang.String):android.webkit.WebResourceResponse");
    }

    private String gq() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.pFY;
        if (bwt == null) {
            return null;
        }
        if (bwt.PeT() != null) {
            return this.pFY.PeT().Is();
        }
        if (this.pFY.xw() != null) {
            return a.k;
        }
        return null;
    }

    private WebResourceResponse jK(String str) {
        InputStream inputStreamGb;
        if (TextUtils.isEmpty(str) || (inputStreamGb = com.bytedance.sdk.openadsdk.core.gq.gb.gb().gb(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", "UTF-8", inputStreamGb);
        gb(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.gb.pFY.gb gb(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.fw fwVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equals("local://pag_open_icon_id") && !str.equals(com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb)) {
            bwT.gb gbVarPeT = this.pFY.PeT();
            if (gbVarPeT != null && !TextUtils.isEmpty(str) && str.equals(gbVarPeT.pFY())) {
                com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVar = new com.bytedance.sdk.component.adexpress.gb.pFY.gb();
                gbVar.gb(5);
                WebResourceResponse webResourceResponseJK = jK(str);
                gbVar.gb(webResourceResponseJK);
                com.bytedance.sdk.openadsdk.core.gq.gb.gb().gb(webResourceResponseJK != null);
                return gbVar;
            }
            id.gb gbVarGb = com.bytedance.sdk.component.adexpress.gq.id.gb(str);
            if (pn.pFY(this.pFY)) {
                com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVarGb2 = gb(str, gbVarGb);
                if (gbVarGb2 != null) {
                    return gbVarGb2;
                }
                com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVarPFY = pFY(str, gbVarGb);
                if (gbVarPFY != null) {
                    "interceptTemplate: Hit fetch file cache url=".concat(str);
                    return gbVarPFY;
                }
                com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVarAx = ax(str, gbVarGb);
                if (gbVarAx != null) {
                    return gbVarAx;
                }
            }
            if (gbVarGb != id.gb.IMAGE) {
                Iterator<com.bytedance.sdk.openadsdk.core.model.fw> it = this.pFY.lbW().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.bytedance.sdk.openadsdk.core.model.fw next = it.next();
                    if (!TextUtils.isEmpty(next.gb()) && !TextUtils.isEmpty(str)) {
                        String strGb = next.gb();
                        if (strGb.startsWith("https")) {
                            strGb = strGb.replaceFirst("https", "http");
                        }
                        if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strGb)) {
                            fwVar = next;
                            break;
                        }
                    }
                }
            }
            if (gbVarGb != id.gb.IMAGE && fwVar == null) {
                return com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gb(str, gbVarGb, "", gq());
            }
            com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVar2 = new com.bytedance.sdk.component.adexpress.gb.pFY.gb();
            gbVar2.gb(5);
            gbVar2.gb(gb(str, com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(this.pFY, str)));
            return gbVar2;
        }
        com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVar3 = new com.bytedance.sdk.component.adexpress.gb.pFY.gb();
        gbVar3.gb(5);
        gbVar3.gb(jK());
        return gbVar3;
    }

    private com.bytedance.sdk.component.adexpress.gb.pFY.gb gb(String str, id.gb gbVar) {
        oD.gb gbVarCHk;
        JSONArray jSONArrayGb;
        oD oDVarXw = this.pFY.xw();
        if (oDVarXw != null && (gbVarCHk = oDVarXw.cHk()) != null && (jSONArrayGb = gbVarCHk.gb()) != null && jSONArrayGb.length() > 0) {
            for (int i = 0; i < jSONArrayGb.length(); i++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.Is.ax.gb(jSONArrayGb.optString(i), com.bytedance.sdk.openadsdk.core.settings.Db.Bt().Kj()), str) && gbVar == id.gb.IMAGE) {
                    com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVar2 = new com.bytedance.sdk.component.adexpress.gb.pFY.gb();
                    gbVar2.gb(5);
                    gbVar2.gb(gb(str, com.bytedance.sdk.component.utils.jK.gb(str)));
                    return gbVar2;
                }
            }
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.gb.pFY.gb gb(JSONArray jSONArray, String str, id.gb gbVar) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.Is.ax.gb(jSONArray.optString(i), com.bytedance.sdk.openadsdk.core.settings.Db.Bt().Kj()), str)) {
                    com.bytedance.sdk.component.adexpress.gb.pFY.gb gbVar2 = new com.bytedance.sdk.component.adexpress.gb.pFY.gb();
                    gbVar2.gb(5);
                    gbVar2.gb(gq(str, gbVar));
                    return gbVar2;
                }
            }
        }
        return null;
    }

    private WebResourceResponse gb(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamGb = com.bytedance.sdk.openadsdk.id.gq.gb(str, str2);
            if (inputStreamGb == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(id.gb.IMAGE.gb(), a.R1, inputStreamGb);
            try {
                gb(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        com.bytedance.sdk.component.utils.CJb.gb("ExpressClient", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }

    private void gb(long j, long j2, String str, int i) {
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.Czi;
        if (rct == null || rct.pFY() == null) {
            return;
        }
        id.gb gbVarGb = com.bytedance.sdk.component.adexpress.gq.id.gb(str);
        if (gbVarGb == id.gb.HTML) {
            this.Czi.pFY().gb(str, j, j2, i);
        } else if (gbVarGb == id.gb.JS) {
            this.Czi.pFY().pFY(str, j, j2, i);
        }
    }

    private void gb(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
        webResourceResponse.setResponseHeaders(map);
    }
}
