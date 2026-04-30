package com.bytedance.sdk.openadsdk.core.id;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.bytedance.sdk.openadsdk.utils.vA;
import com.smartdigimkt.b0.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Wm extends com.bytedance.sdk.component.adexpress.jK.gb {
    private volatile int BPf;
    private LQ CJb;
    com.bytedance.sdk.openadsdk.utils.gb Czi;
    private String Db;
    private final Runnable ED;
    private JSONObject Is;
    private com.bytedance.sdk.openadsdk.core.model.bwT LQ;
    private Context Ofk;
    private com.bytedance.sdk.openadsdk.gq.gq.jK Rct;
    private nU YM;
    private com.bytedance.sdk.component.adexpress.pFY.Czi ZMn;
    private final com.bytedance.sdk.component.Ofk.Ofk eo;
    private bwT.gb fw;
    private String id;
    private final Map<String, com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk> kf;
    private com.bytedance.sdk.openadsdk.gq.Rct pn;

    /* JADX INFO: Access modifiers changed from: private */
    public void ZMn() {
        if (this.gq.getWebView() == null || !UF.cHk()) {
            this.BPf = 1;
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.Wm.3
                @Override // java.lang.Runnable
                public void run() {
                    Wm.this.fw();
                }
            });
        } else {
            fw();
        }
        if (!pn.pFY(this.LQ) || this.pFY) {
            return;
        }
        pn.gb(this.LQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fw() {
        com.bytedance.sdk.component.id.cHk chk = this.gq;
        if (chk == null || chk.getWebView() == null || this.BPf == 2) {
            return;
        }
        this.Db = gb(this.LQ);
        this.gq.setDisplayZoomControls(false);
        gb(vA.gb(this.Db));
        Db();
        nU nUVar = new nU(this.Ofk);
        this.YM = nUVar;
        nUVar.gq(true);
        pn();
        this.BPf = 2;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public void Czi() {
        nU nUVar = this.YM;
        if (nUVar == null) {
            return;
        }
        nUVar.gb("expressWebviewRecycle", (JSONObject) null);
    }

    public void Db() {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.LQ;
        if (bwt == null || bwt.PeT() == null) {
            return;
        }
        this.fw = this.LQ.PeT();
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public void Ofk() {
        super.Ofk();
        if (this.YM == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.YM.gb("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void Rct() {
        nU nUVar;
        com.bytedance.sdk.component.id.cHk chk = this.gq;
        if (chk == null || chk.getWebView() == null || (nUVar = this.YM) == null) {
            return;
        }
        nUVar.pFY(this.gq).gb(this.LQ).ax(this.LQ.yP()).gq(this.LQ.Ii()).pFY(iwK.gb(this.id)).jK(this.LQ.YsS()).gb(this).gb(this.Is).gb(this.gq).gb(this.Rct);
    }

    public nU YM() {
        return this.YM;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb, com.bytedance.sdk.component.adexpress.pFY.gq
    public int ax() {
        return this.LQ.KiD();
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public void cHk() {
        if (gb() == null) {
            return;
        }
        try {
            gb().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public void gq() {
        if (this.cHk.get()) {
            return;
        }
        super.gq();
        nU nUVar = this.YM;
        if (nUVar != null) {
            nUVar.ax();
            this.YM.Rct();
            this.YM = null;
        }
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.pn;
        if (rct != null) {
            rct.gq(false);
        }
        com.bytedance.sdk.openadsdk.core.pn.ax().removeCallbacks(this.ED);
        this.kf.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public void id() {
        super.id();
        com.bytedance.sdk.openadsdk.utils.gb gbVarJK = com.bytedance.sdk.openadsdk.core.kf.gb().jK();
        this.Czi = gbVarJK;
        gbVarJK.gb(this);
    }

    public LQ kf() {
        return this.CJb;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.gb
    public void onThemeChanged(int i) {
        if (this.YM == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (JSONException unused) {
        }
        this.YM.gb("themeChange", jSONObject);
    }

    public void pFY(int i) {
        if (this.YM == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("zoom_type", i);
            this.YM.gb("expressAdViewWillZoom", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.WebViewRender", e.getMessage());
        }
    }

    public void pn() {
        com.bytedance.sdk.component.id.cHk chk = this.gq;
        if (chk == null || chk.getWebView() == null) {
            return;
        }
        this.gq.setBackgroundColor(0);
        this.gq.setBackgroundResource(R.color.transparent);
        gb(this.gq);
        if (gb() != null) {
            this.pn = new com.bytedance.sdk.openadsdk.gq.Rct(this.LQ, gb().getWebView()).pFY(false);
        }
        this.pn.gb(this.Rct);
        LQ lq = new LQ(this.Ofk, this.YM, this.LQ, this.pn, Is());
        this.CJb = lq;
        this.gq.setWebViewClient(lq);
        this.gq.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.YM, this.pn));
        com.bytedance.sdk.component.adexpress.jK.jK.gb().gb(this.gq, this.YM);
    }

    public Wm(Context context, com.bytedance.sdk.component.adexpress.pFY.Db db, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.gq.gq.jK jKVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        super(context, db, themeStatusBroadcastReceiver);
        this.kf = Collections.synchronizedMap(new HashMap());
        this.BPf = 0;
        this.eo = new com.bytedance.sdk.component.Ofk.Ofk("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.id.Wm.1
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.jK.gb) Wm.this).cHk.get()) {
                    return;
                }
                Wm wm = Wm.this;
                wm.Is = wm.Is().ax();
                Wm wm2 = Wm.this;
                wm2.gb(wm2.Is);
                if (Wm.this.BPf == 0) {
                    Wm.this.ZMn();
                }
                com.bytedance.sdk.openadsdk.core.pn.ax().post(Wm.this.ED);
            }
        };
        this.ED = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.Wm.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.jK.gb) Wm.this).cHk.get() || Wm.this.ZMn == null) {
                    return;
                }
                Wm.this.Rct();
                Wm wm = Wm.this;
                Wm.super.gb(wm.ZMn);
            }
        };
        if (this.gq == null) {
            return;
        }
        this.Ofk = context;
        this.id = db.gq();
        this.LQ = bwt;
        this.Rct = jKVar;
        themeStatusBroadcastReceiver.gb(this);
        ZMn();
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public void LQ() {
        super.LQ();
        com.bytedance.sdk.openadsdk.utils.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.pFY(this);
        }
    }

    public static String gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        return com.bytedance.sdk.component.adexpress.gb.pFY.pFY.gq((bwt == null || !bwt.yw()) ? null : a.k);
    }

    private void pFY(boolean z) {
        if (this.YM == null || this.gq == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            this.YM.gb("expressAdShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb, com.bytedance.sdk.component.adexpress.pFY.gq
    public void gb(com.bytedance.sdk.component.adexpress.pFY.Czi czi) {
        this.ZMn = czi;
        UF.pFY(this.eo);
    }

    private void gb(com.bytedance.sdk.component.id.cHk chk) {
        if (chk == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(this.Ofk).gb(false).gb(chk.getWebView());
            chk.setVerticalScrollBarEnabled(false);
            chk.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(chk);
            chk.pn();
            chk.setUserAgentString(com.bytedance.sdk.openadsdk.utils.BPf.gb(chk.getWebView(), BuildConfig.VERSION_CODE));
            chk.setMixedContentMode(0);
            chk.setJavaScriptEnabled(true);
            chk.setJavaScriptCanOpenWindowsAutomatically(true);
            chk.setDomStorageEnabled(true);
            chk.setDatabaseEnabled(true);
            chk.setAllowFileAccess(false);
            chk.setSupportZoom(true);
            chk.setBuiltInZoomControls(true);
            chk.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            chk.setUseWideViewPort(true);
            chk.setCacheMode(-1);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.WebViewRender", e.toString());
        }
    }

    public static boolean pFY(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public com.bytedance.sdk.component.id.cHk gb() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb
    public void gb(int i) {
        if (i == this.jK) {
            return;
        }
        this.jK = i;
        pFY(i == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.jK.gb, com.bytedance.sdk.component.adexpress.pFY.Is
    public void gb(com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        super.gb(pnVar);
        if (this.ax) {
            com.bytedance.sdk.component.utils.id.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.Wm.4
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.jK.gb) Wm.this).gq.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        nU nUVar = this.YM;
        if (nUVar != null) {
            nUVar.gb(pfy);
        }
    }
}
