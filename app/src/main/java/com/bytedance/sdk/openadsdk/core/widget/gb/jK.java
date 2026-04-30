package com.bytedance.sdk.openadsdk.core.widget.gb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.component.utils.pFY;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.gq.Rct;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.bytedance.sdk.openadsdk.utils.BPf;
import com.bytedance.sdk.openadsdk.utils.ED;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class jK extends cHk.gb {
    private static final HashSet<String> eo;
    private JSONObject BPf;
    private bwT CJb;
    protected Rct Czi;
    private com.bytedance.sdk.openadsdk.common.gq Db;
    private Map<String, Object> Is;
    protected boolean LQ;
    protected boolean Ofk;
    private boolean Rct;
    private boolean YM;
    private TTCeilingLandingPageActivity.gb ZMn;
    private com.bytedance.sdk.openadsdk.core.model.Rct ax;
    protected final String cHk;
    private com.bytedance.sdk.openadsdk.core.Db.gq.pFY fw;
    private final boolean gb;
    protected final nU gq;
    protected boolean id;
    protected final Context jK;
    private final Stack<String> kf;
    private String pFY;
    private String pn;

    public jK(Context context, nU nUVar, String str, com.bytedance.sdk.openadsdk.common.gq gqVar, Rct rct, boolean z, boolean z2, TTCeilingLandingPageActivity.gb gbVar) {
        this(context, nUVar, str, gqVar, rct, z);
        this.YM = z2;
        this.ZMn = gbVar;
    }

    public static String gq(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !eo.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(strSubstring);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    public void ax() {
        if (TextUtils.isEmpty(this.pFY) || !CJb.Czi(this.CJb) || this.Rct) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.Rct rct = this.ax;
        if (rct != null) {
            com.bytedance.sdk.openadsdk.gq.ax.gb("click", this.CJb, rct, this.pFY, true, this.Is, 1);
            this.Rct = true;
            return;
        }
        JSONObject jSONObject = this.BPf;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(this.CJb, this.pFY, "click", jSONObject);
            this.Rct = true;
        }
    }

    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/gb/jK;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded(h.u, webView, str);
        safedk_jK_onLoadResource_c78e938a8756dbe2441c83f3e1b886ec(webView, str);
    }

    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/gb/jK;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
        BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str);
        safedk_jK_onPageStarted_e55031a58d4928828e2445046349918a(webView, str, bitmap);
    }

    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/gb/jK;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
        BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i, str, str2);
        safedk_jK_onReceivedError_fea1b965e31908817c0a0ecf6cc03713(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/gb/jK;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
        BrandSafetyUtils.onWebViewReceivedError(h.u, webView, webResourceRequest, webResourceError);
        safedk_jK_onReceivedError_d5a6a96b903d21ccca9430d521ea2296(webView, webResourceRequest, webResourceError);
    }

    public Rct pFY() {
        return this.Czi;
    }

    public void safedk_jK_onReceivedError_fea1b965e31908817c0a0ecf6cc03713(WebView p0, int p1, String p2, String p3) {
        super.onReceivedError(p0, p1, p2, p3);
    }

    @RequiresApi(api = 21)
    public WebResourceResponse safedk_jK_shouldInterceptRequest_e08a19bdc67b61eea706e938073410ce(WebView p0, WebResourceRequest p1) {
        return super.shouldInterceptRequest(p0, p1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/gb/jK;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, webView, webResourceRequest, safedk_jK_shouldInterceptRequest_e08a19bdc67b61eea706e938073410ce(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/gb/jK;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse(h.u, webView, str, safedk_jK_shouldInterceptRequest_ee05b4ba165782c17efd36d30bd91cae(webView, str));
    }

    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/gb/jK;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_jK_shouldOverrideUrlLoading_52bbc566439180bce254b494df37b2f4 = safedk_jK_shouldOverrideUrlLoading_52bbc566439180bce254b494df37b2f4(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, webView, str, zSafedk_jK_shouldOverrideUrlLoading_52bbc566439180bce254b494df37b2f4);
        return zSafedk_jK_shouldOverrideUrlLoading_52bbc566439180bce254b494df37b2f4;
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        eo = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    private boolean jK(String str) {
        if (CJb.Ofk(this.CJb)) {
            return TextUtils.equals(this.CJb.WTE(), str);
        }
        return false;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.Rct rct) {
        this.ax = rct;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Rct rct = this.Czi;
        if (rct != null) {
            rct.gb(webView, str, this.gb);
        }
        com.bytedance.sdk.openadsdk.common.gq gqVar = this.Db;
        if (gqVar != null) {
            gqVar.pFY(webView, str, this.gb);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.Czi != null) {
            int primaryError = 0;
            String strConcat = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    strConcat = "SslError: ".concat(String.valueOf(sslError));
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str = url;
            this.Czi.gb(webView, primaryError, strConcat, str, gq(str), true);
        }
    }

    public boolean pFY(String str) {
        String strAx;
        String strGb;
        if (this.jK == null) {
            return false;
        }
        bwT bwt = this.CJb;
        if (bwt == null || bwt.pqc() == null) {
            strAx = "";
            strGb = "";
        } else {
            strAx = this.CJb.pqc().ax();
            strGb = this.CJb.pqc().gb();
        }
        if (!com.bytedance.sdk.openadsdk.BPf.gb.gb.ax.gb()) {
            return com.bytedance.sdk.openadsdk.BPf.gb.gb.gb.gb(str, this.jK, this.pFY, this.CJb, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.BPf.gb.gb.gb.gb(this.CJb, strAx, this.jK, this.pFY, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.BPf.gb.gb.gq.gb(this.jK, strGb, strAx, this.pFY, this.CJb);
        }
        Context context = this.jK;
        bwT bwt2 = this.CJb;
        return com.bytedance.sdk.openadsdk.BPf.gb.gb.ax.gb(context, str, bwt2, iwK.pFY(bwt2), null, true) || com.bytedance.sdk.openadsdk.BPf.gb.gb.jK.gb(this.CJb, strAx, this.jK, this.pFY, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.BPf.gb.gb.jK.gb(this.jK, strGb, strAx, this.pFY, this.CJb);
    }

    public void safedk_jK_onReceivedError_d5a6a96b903d21ccca9430d521ea2296(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        super.onReceivedError(p0, p1, p2);
        if (this.Czi == null || p2 == null) {
            return;
        }
        Uri url = p1.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = p1.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.Czi.gb(p0, p2.getErrorCode(), String.valueOf(p2.getDescription()), string, str, p1.isForMainFrame());
    }

    public WebResourceResponse safedk_jK_shouldInterceptRequest_ee05b4ba165782c17efd36d30bd91cae(WebView p0, String p1) {
        Rct rct = this.Czi;
        if (rct != null) {
            rct.pFY(p0, p1, this.gb);
        }
        com.bytedance.sdk.openadsdk.common.gq gqVar = this.Db;
        if (gqVar != null) {
            gqVar.gb(p0, p1);
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    public boolean safedk_jK_shouldOverrideUrlLoading_52bbc566439180bce254b494df37b2f4(WebView p0, final String p1) {
        jK jKVar;
        String str;
        Uri uri;
        final String lowerCase;
        Intent uri2;
        Rct rct = this.Czi;
        if (rct != null) {
            rct.gb(p1, this.gb);
        }
        com.bytedance.sdk.openadsdk.common.gq gqVar = this.Db;
        if (gqVar != null) {
            gqVar.gb(p0, p1, this.gb);
        }
        if (gb(p0, p1)) {
            return true;
        }
        bwT bwt = this.CJb;
        if (bwt != null && bwt.Db() == 1 && ((com.bytedance.sdk.openadsdk.BPf.gb.gb.jK.gb(p1, this.CJb) || com.bytedance.sdk.openadsdk.BPf.gb.gb.jK.gb(this.CJb, p1)) && com.bytedance.sdk.openadsdk.BPf.gb.gb.jK.pFY(this.CJb, this.jK, true))) {
            return true;
        }
        try {
            uri = Uri.parse(p1);
            lowerCase = uri.getScheme().toLowerCase();
        } catch (Throwable unused) {
            jKVar = this;
            str = p1;
        }
        if ("bytedance".equals(lowerCase)) {
            BPf.gb(uri, this.gq);
            return true;
        }
        if (ax(p1)) {
            return true;
        }
        if (fw.gb(p1)) {
            str = p1;
            return super.shouldOverrideUrlLoading(p0, str);
        }
        if (CJb.Ofk(this.CJb)) {
            gb(lowerCase, p1);
            return true;
        }
        try {
            if (p1.startsWith("intent:")) {
                uri2 = Intent.parseUri(p1, 1);
            } else if (p1.startsWith("android-app:")) {
                uri2 = Intent.parseUri(p1, 2);
            } else {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                uri2 = intent;
            }
            uri2.addFlags(268435456);
            com.bytedance.sdk.component.utils.pFY.gb(this.jK, uri2, new pFY.InterfaceC0231pFY() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.jK.1
                @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
                public void gb() {
                    jK.this.gb(lowerCase, true, 0, "", p1);
                }

                @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
                public void gb(Throwable th) {
                    jK.this.gb(lowerCase, false, 2, th.getMessage(), p1);
                }
            });
            jKVar = this;
            str = p1;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb("WebChromeClient", "parseUri", th);
            jKVar = this;
            str = p1;
            try {
                jKVar.gb(lowerCase, false, 1, th.getMessage(), str);
            } catch (Throwable unused2) {
            }
        }
        com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy = jKVar.fw;
        if (pfy != null) {
            pfy.YM();
        }
        return true;
        nU nUVar = jKVar.gq;
        if (nUVar != null && nUVar.jK()) {
            return true;
        }
        return super.shouldOverrideUrlLoading(p0, str);
    }

    public void gb(Map<String, Object> map) {
        this.Is = map;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String string;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.Czi != null && webResourceResponse != null) {
            Uri url = webResourceRequest.getUrl();
            String str = "";
            if (url == null) {
                string = "";
            } else {
                string = url.toString();
            }
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders.containsKey("accept")) {
                str = requestHeaders.get("accept");
            }
            boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
            this.Czi.gb(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str, zIsForMainFrame);
        }
    }

    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.jK.jK.gb().pFY();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void safedk_jK_onLoadResource_c78e938a8756dbe2441c83f3e1b886ec(WebView p0, String p1) {
        super.onLoadResource(p0, p1);
    }

    public void safedk_jK_onPageStarted_e55031a58d4928828e2445046349918a(WebView p0, String p1, Bitmap p2) {
        int iGb;
        WebView webView;
        String str;
        bwT bwt;
        super.onPageStarted(p0, p1, p2);
        bwT bwt2 = this.CJb;
        if (bwt2 != null && bwt2.HSF() && com.bytedance.sdk.openadsdk.eo.gb.gb("opt_web_index", false)) {
            iGb = iwK.gb(p0);
        } else {
            iGb = -1;
        }
        int i = iGb;
        Rct rct = this.Czi;
        if (rct != null) {
            webView = p0;
            str = p1;
            rct.gb(webView, str, p2, this.gb, i);
        } else {
            webView = p0;
            str = p1;
        }
        com.bytedance.sdk.openadsdk.common.gq gqVar = this.Db;
        if (gqVar != null) {
            gqVar.ax(webView, str, this.gb);
        }
        if (this.gb && (bwt = this.CJb) != null && bwt.HSF() && this.CJb.CJb().gb() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.pn)) {
                if (this.kf.contains(str)) {
                    while (!str.equals(this.kf.peek())) {
                        this.kf.pop();
                    }
                } else {
                    this.kf.push(str);
                }
            }
            this.pn = str;
        }
        if (this.id && !this.LQ) {
            this.LQ = true;
            ax.gb(this.jK).gb(true).pFY(webView.getSettings().getBuiltInZoomControls()).gb(webView);
        }
    }

    public jK(Context context, nU nUVar, String str, com.bytedance.sdk.openadsdk.common.gq gqVar, Rct rct, boolean z) {
        this(context, nUVar, str, rct, z);
        this.Db = gqVar;
    }

    public void gb(JSONObject jSONObject) {
        this.BPf = jSONObject;
    }

    public void gb(String str) {
        this.pFY = str;
    }

    public jK(Context context, nU nUVar, String str, Rct rct, boolean z) {
        this.Ofk = true;
        this.id = true;
        this.LQ = false;
        this.jK = context;
        this.gq = nUVar;
        this.cHk = str;
        this.Czi = rct;
        this.gb = z;
        this.kf = new Stack<>();
    }

    public void gb(bwT bwt) {
        this.CJb = bwt;
    }

    private void gb(String str, String str2) {
        if ((jK(str) || "market".equals(str)) && ((this.ax != null || this.BPf != null) && pFY(str2))) {
            ax();
        }
        this.ax = null;
        this.BPf = null;
    }

    public boolean ax(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if ("play.google.com".equals(uri.getHost())) {
                if (CJb.Ofk(this.CJb) && this.BPf == null && this.ax == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.jK instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(uri);
                intent.setPackage("com.android.vending");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.jK, intent);
                ax();
                this.BPf = null;
                this.ax = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private boolean gb(WebView webView, String str) {
        if (!iwK.gq(this.CJb) || this.CJb.CJb() == null || webView == null) {
            return false;
        }
        int iGb = this.CJb.CJb().gb();
        int size = this.kf.size();
        if (this.YM) {
            size++;
        }
        if (size + 1 != iGb) {
            return false;
        }
        ED.gb(this.jK, str, this.CJb, pFY.gb.gq);
        TTCeilingLandingPageActivity.gb gbVar = this.ZMn;
        if (gbVar != null) {
            gbVar.gb();
        }
        return true;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        this.fw = pfy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final String str, final boolean z, final int i, final String str2, final String str3) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), this.CJb, this.pFY, "lp_not_http_open", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.core.widget.gb.jK.2
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("schema", str);
                    jSONObject3.put("jump_url", str3);
                    jSONObject3.put("success", z);
                    jSONObject3.put(NativeProtocol.BRIDGE_ARG_ERROR_TYPE, i);
                    jSONObject3.put("error_reason", str2);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.gb("WebChromeClient", "onLpNotHttpLpOpen", th);
                    return jSONObject;
                }
            }
        });
    }
}
