package com.bytedance.sdk.openadsdk.CJb.gb;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.CJb.Czi;
import com.bytedance.sdk.openadsdk.CJb.Ofk;
import com.bytedance.sdk.openadsdk.Rct.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.widget.LQ;
import com.bytedance.sdk.openadsdk.core.widget.gb.jK;
import com.bytedance.sdk.openadsdk.core.widget.id;
import com.bytedance.sdk.openadsdk.gq.fw;
import com.bytedance.sdk.openadsdk.utils.BPf;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    private InterfaceC0234gb BPf;
    private boolean CJb;
    private nU Czi;
    private volatile boolean Db;

    @Nullable
    private cHk Is;
    private Ofk LQ;
    private String Ofk;
    private boolean Rct;
    private AtomicBoolean YM;
    private id ZMn;
    private final bwT ax;

    @Nullable
    private LQ cHk;
    private com.bytedance.sdk.openadsdk.core.pFY.gb fw;
    protected com.bytedance.sdk.component.id.cHk gb;
    private final int gq;
    private final String id;
    private final FrameLayout jK;
    private AtomicBoolean kf;
    private final Context pFY;
    private volatile boolean pn;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.CJb.gb.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0234gb {
        void gb();
    }

    public gb(Context context, bwT bwt, int i, boolean z, FrameLayout frameLayout) {
        this(context, bwt, i, z, frameLayout, false);
    }

    public gb(Context context, bwT bwt, int i, boolean z, FrameLayout frameLayout, boolean z2) {
        this.Rct = true;
        this.kf = new AtomicBoolean(false);
        this.YM = new AtomicBoolean(false);
        this.pFY = context;
        this.ax = bwt;
        this.gq = i;
        String strAx = iwK.ax(bwt.MIe().getDurationSlotType());
        this.Ofk = strAx;
        int iGb = iwK.gb(strAx);
        this.CJb = z2;
        if (z2) {
            this.Ofk = iwK.pFY(iGb);
        }
        this.id = ixo.Db(bwt);
        this.jK = frameLayout;
        gb(frameLayout);
        gb(iGb);
        ax(z);
        Czi();
    }

    private void Czi() {
        this.gb.setWebViewClient(new jK(ZMn.gb(), this.Czi, this.ax.yP(), null, true) { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gb.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded(h.u, view, url);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                BrandSafetyUtils.onWebViewPageStarted(h.u, view, url);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/CJb/gb/gb$5;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
                BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i, str, str2);
                safedk_gb$5_onReceivedError_22ef61447e4f789ebba06926b7180f2a(webView, i, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            @RequiresApi(api = 23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/CJb/gb/gb$5;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
                BrandSafetyUtils.onWebViewReceivedError(h.u, webView, webResourceRequest, webResourceError);
                safedk_gb$5_onReceivedError_06c4443f3b6be5e5182ccaf51c89796d(webView, webResourceRequest, webResourceError);
            }

            public void safedk_gb$5_onReceivedError_22ef61447e4f789ebba06926b7180f2a(WebView p0, int p1, String p2, String p3) {
                super.onReceivedError(p0, p1, p2, p3);
                gb.this.Rct = false;
                if (gb.this.LQ != null) {
                    gb.this.LQ.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(gb.this.ax));
                    gb.this.LQ.gb(p1, p2, p3);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/CJb/gb/gb$5;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse(h.u, webView, str, safedk_gb$5_shouldInterceptRequest_1e77ead136ccbba70d7797e9f42af34e(webView, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
                return zShouldOverrideUrlLoading;
            }

            public WebResourceResponse safedk_gb$5_shouldInterceptRequest_1e77ead136ccbba70d7797e9f42af34e(WebView p0, String p1) {
                try {
                    if (gb.this.ax.hZZ() != null && !TextUtils.isEmpty(gb.this.ax.hZZ().Db())) {
                        if (gb.this.LQ != null) {
                            gb.this.LQ.LQ(p1);
                        }
                        String strDb = ixo.Db(gb.this.ax);
                        WebResourceResponse webResourceResponseGb = com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(gb.this.ax.hZZ().Db(), strDb, p1);
                        if (webResourceResponseGb == null) {
                            return super.shouldInterceptRequest(p0, p1);
                        }
                        if (gb.this.LQ != null) {
                            gb.this.LQ.Is(p1);
                        }
                        return webResourceResponseGb;
                    }
                    return super.shouldInterceptRequest(p0, p1);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(p0, p1);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (gb.this.LQ != null) {
                    gb.this.LQ.id(str);
                }
                if (gb.this.Rct) {
                    gb.this.gb(0, 0);
                    com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), gb.this.ax, gb.this.Ofk, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    gb.this.Rct = false;
                    if (gb.this.LQ != null) {
                        gb.this.LQ.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(gb.this.ax));
                        gb.this.LQ.gb(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @RequiresApi(api = 23)
            public void safedk_gb$5_onReceivedError_06c4443f3b6be5e5182ccaf51c89796d(WebView p0, WebResourceRequest p1, WebResourceError p2) {
                super.onReceivedError(p0, p1, p2);
                if (p1.isForMainFrame()) {
                    gb.this.Rct = false;
                    if (gb.this.LQ == null || p2 == null) {
                        return;
                    }
                    gb.this.LQ.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(gb.this.ax));
                    gb.this.LQ.gb(p2.getErrorCode(), String.valueOf(p2.getDescription()), String.valueOf(p1.getUrl()));
                }
            }
        });
        this.gb.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.Czi) { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gb.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (gb.this.cHk != null && gb.this.cHk.getVisibility() == 0) {
                    gb.this.cHk.setProgress(i);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(this.pFY).gb(false).pFY(false).gb(this.gb.getWebView());
        com.bytedance.sdk.component.id.cHk chk = this.gb;
        chk.setUserAgentString(BPf.gb(chk.getWebView(), BuildConfig.VERSION_CODE));
        this.gb.setMixedContentMode(0);
    }

    private void ax(boolean z) {
        com.bytedance.sdk.component.gb.ZMn zMnPFY;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.ax.yP());
            jSONObject.put("log_extra", this.ax.Ii());
        } catch (Throwable unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.id.pFY().fw()) {
            Czi.gb(new Czi.gb() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gb.1
            });
        }
        Ofk ofkGb = Ofk.gb(ZMn.gb(), this.gb.getWebView(), new com.bytedance.sdk.openadsdk.CJb.ax() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gb.2
            @Override // com.bytedance.sdk.openadsdk.CJb.ax
            public void gb(String str, JSONObject jSONObject2) {
                if (gb.this.Czi != null) {
                    gb.this.Czi.gb(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.CJb.gb() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gb.3
            @Override // com.bytedance.sdk.openadsdk.CJb.gb
            public com.bytedance.sdk.openadsdk.CJb.gq gb() {
                String strCHk = com.bytedance.sdk.openadsdk.common.pFY.cHk();
                strCHk.getClass();
                switch (strCHk) {
                    case "2g":
                        return com.bytedance.sdk.openadsdk.CJb.gq.TYPE_2G;
                    case "3g":
                        return com.bytedance.sdk.openadsdk.CJb.gq.TYPE_3G;
                    case "4g":
                        return com.bytedance.sdk.openadsdk.CJb.gq.TYPE_4G;
                    case "5g":
                        return com.bytedance.sdk.openadsdk.CJb.gq.TYPE_5G;
                    case "wifi":
                        return com.bytedance.sdk.openadsdk.CJb.gq.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.CJb.gq.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CJb.gb
            public void ax() {
                if (gb.this.Czi.pn() != null) {
                    gb.this.Czi.pn().gb(true);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CJb.gb
            public void pFY() {
                gb.this.Czi.ax(true);
                if (gb.this.Is != null) {
                    gb.this.Is.gb();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CJb.gb
            public void gb(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_new_playable", 1);
                    if (gb.this.ax.xLV()) {
                        jSONObject3.put("is_pre_render", 1);
                    }
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                } catch (JSONException e) {
                    CJb.ax("PlayableManager", e.getMessage());
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(gb.this.ax, gb.this.Ofk, "playable_track", jSONObject2);
            }

            @Override // com.bytedance.sdk.openadsdk.CJb.gb
            public void gb(int i, String str) {
                gb.this.Rct = false;
                if (i == 2 || i == 3 || i == 4) {
                    gb.this.gb(2, i);
                } else if (i == 5) {
                    gb.this.gb(3, i);
                } else {
                    gb.this.gb(1, 0);
                }
            }
        });
        this.LQ = ofkGb;
        ofkGb.Czi(this.id).jK(com.bytedance.sdk.openadsdk.common.pFY.gb(ZMn.gb())).pFY(com.bytedance.sdk.openadsdk.common.pFY.jK()).gb(com.bytedance.sdk.openadsdk.common.pFY.gb()).gq(com.bytedance.sdk.openadsdk.common.pFY.gq()).ax(jSONObject).ax(ixo.Is(this.ax)).gq(true).gb(z).ax(false).gb(ixo.BPf(this.ax)).pFY(ixo.BPf(this.ax)).gb("sdkEdition", com.bytedance.sdk.openadsdk.common.pFY.ax()).jK(ixo.cHk(this.ax)).cHk(this.Ofk);
        this.LQ.gb(com.bytedance.sdk.openadsdk.CJb.jK.pFY(this.pFY));
        Set<String> setIs = this.LQ.Is();
        final WeakReference weakReference = new WeakReference(this.LQ);
        for (String str : setIs) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (zMnPFY = this.Czi.pFY()) != null) {
                zMnPFY.gb(str, new com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gb.4
                    @Override // com.bytedance.sdk.component.gb.jK
                    public JSONObject gb(@NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.gb.cHk chk) {
                        try {
                            Ofk ofk = (Ofk) weakReference.get();
                            if (ofk == null) {
                                return null;
                            }
                            return ofk.gq(gb(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    public boolean cHk() {
        nU nUVar = this.Czi;
        if (nUVar != null) {
            return nUVar.cHk();
        }
        return false;
    }

    public void gq() {
        Ofk ofk = this.LQ;
        if (ofk != null) {
            ofk.UF();
        }
        com.bytedance.sdk.component.id.cHk chk = this.gb;
        if (chk != null) {
            chk.YM();
        }
        nU nUVar = this.Czi;
        if (nUVar != null) {
            nUVar.Rct();
        }
        this.gb = null;
    }

    public boolean jK() {
        return this.Db;
    }

    public void pFY() {
        if (!this.kf.get() || this.LQ == null) {
            return;
        }
        CJb.gb("PlayableManager", "onResume() called");
        this.LQ.ax(true);
    }

    private void gb(FrameLayout frameLayout) {
        com.bytedance.sdk.component.id.cHk chk = new com.bytedance.sdk.component.id.cHk(this.pFY);
        this.gb = chk;
        chk.jK();
        this.gb.setLayerType(2, null);
        this.gb.setVisibility(4);
        this.gb.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.gb.setEnabled(true);
        this.gb.setTag(this.Ofk);
        this.gb.setMaterialMeta(this.ax.ZLy());
        this.gb.setLandingPage(true);
        frameLayout.addView(this.gb, new FrameLayout.LayoutParams(-1, -1));
        id idVar = new id(this.pFY);
        this.ZMn = idVar;
        idVar.gb(this.ax, this.Ofk, this.fw, this.CJb);
        frameLayout.addView(this.ZMn, new FrameLayout.LayoutParams(-1, -1));
        if (this.ax.OqW()) {
            LQ lq = new LQ(this.pFY);
            this.cHk = lq;
            lq.pFY();
            frameLayout.addView(this.cHk, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void pFY(boolean z) {
        Ofk ofk = this.LQ;
        if (ofk != null) {
            ofk.jK(z);
        }
    }

    private void gb(int i) {
        HashMap map = new HashMap();
        map.put("click_scence", 3);
        this.Czi = new nU(this.pFY);
        this.Czi.pFY(this.gb).gb(this.ax).gb(com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(this.ax)).ax(this.ax.yP()).gq(this.ax.Ii()).pFY(i).jK(this.ax.YsS()).gb(this.gb).pFY(this.Ofk).gb(map).gb(new fw(3, this.Ofk, this.ax));
    }

    public void ax() {
        if (!this.kf.get() || this.LQ == null) {
            return;
        }
        CJb.gb("PlayableManager", "onPause() called");
        this.LQ.ax(false);
    }

    public void gb(boolean z, cHk chk) {
        this.Is = chk;
        this.LQ.pFY(z);
        com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().pFY(this.ax);
        this.gb.a_(this.id);
        Ofk ofk = this.LQ;
        if (ofk != null) {
            ofk.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(this.ax));
            this.LQ.Ofk(this.id);
        }
    }

    public void gb() {
        boolean z;
        LQ lq;
        if (this.kf.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.jK;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        CJb.gb("PlayableManager", "showPlayable() called with: hasLoading = [false], loadingViewIsHide = [" + this.pn + "]");
        if (!this.pn && (lq = this.cHk) != null) {
            lq.pFY(this.ax, this.gq);
            Ofk ofk = this.LQ;
            if (ofk != null) {
                ofk.pst();
            }
            z = true;
        } else {
            this.LQ.ax(true);
            nU nUVar = this.Czi;
            if (nUVar != null && nUVar.pn() != null) {
                this.Czi.pn().Czi();
            }
            z = false;
        }
        if (this.LQ != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("webview_state", this.LQ.Lb());
                jSONObject2.put("has_loading", z);
                jSONObject2.put("is_new_playable", 1);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                jSONObject.put("playable_event", "start_show_plb");
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.gq.ax.pFY(this.ax, this.Ofk, "playable_track", jSONObject);
            this.LQ.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(this.ax));
        }
        this.gb.setVisibility(0);
    }

    public void gb(final int i, final int i2) {
        Ofk ofk;
        InterfaceC0234gb interfaceC0234gb;
        if (this.pn) {
            return;
        }
        this.pn = true;
        CJb.gb("PlayableManager", "onHidePlayableLoading() called with: hideReason = [" + i + "], errorDetail = [" + i2 + "]");
        if (i == 2) {
            this.Db = true;
            this.LQ.gb(3);
        } else if (i == 1) {
            this.Db = true;
            this.LQ.gb(2);
        } else if (i == 3) {
            this.Db = true;
            this.LQ.gb(4);
        } else if (i == 0) {
            this.LQ.gb(1);
        }
        if (this.Db && (interfaceC0234gb = this.BPf) != null) {
            interfaceC0234gb.gb();
        }
        if (this.kf.get() && (ofk = this.LQ) != null) {
            ofk.ax(true);
        }
        nU nUVar = this.Czi;
        if (nUVar != null && nUVar.pn() != null) {
            this.Czi.pn().Czi();
        }
        LQ lq = this.cHk;
        if (lq != null) {
            lq.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gb.7
                @Override // java.lang.Runnable
                public void run() {
                    if (gb.this.Db) {
                        gb.this.ZMn.setVisibility(0);
                        gb.this.gb(true);
                    }
                    gb.this.cHk.ax();
                    if (gb.this.kf.get()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("remove_loading_page_type", i);
                            jSONObject2.put("remove_loading_page_reason", i2);
                            jSONObject2.put("playable_url", gb.this.id);
                            jSONObject2.put("duration", gb.this.cHk.getDisplayDuration());
                            jSONObject2.put("is_new_playable", 1);
                            jSONObject.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("playable_event", "remove_loading_page");
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.gq.ax.pFY(gb.this.ax, gb.this.Ofk, "playable_track", jSONObject);
                    }
                }
            });
        }
    }

    public void gb(boolean z) {
        Ofk ofk = this.LQ;
        if (ofk != null) {
            ofk.gb(z);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        this.fw = gbVar;
        LQ lq = this.cHk;
        if (lq != null && lq.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.jK.Ofk downloadButton = this.cHk.getDownloadButton();
            downloadButton.setOnClickListener(gbVar);
            downloadButton.setOnTouchListener(gbVar);
        }
        id idVar = this.ZMn;
        if (idVar != null) {
            idVar.setClickListener(gbVar);
        }
    }

    public void gb(InterfaceC0234gb interfaceC0234gb) {
        this.BPf = interfaceC0234gb;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        nU nUVar = this.Czi;
        if (nUVar != null) {
            nUVar.gb(pfy);
        }
    }
}
