package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.R;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.gq.id;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.Xia;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.pFY.pFY;
import com.bytedance.sdk.openadsdk.core.widget.gb.cHk;
import com.bytedance.sdk.openadsdk.gq.ax;
import com.bytedance.sdk.openadsdk.utils.BPf;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.eo;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ZMn implements com.bytedance.sdk.openadsdk.Rct.Ofk {
    private boolean Ah;
    private boolean CJb;
    private String ChH;
    private boolean Cp;
    private final boolean Db;
    private boolean Dy;
    private boolean ED;
    private boolean HzY;
    private final String Is;
    private boolean Lb;
    private com.bytedance.sdk.openadsdk.common.Db MW;
    protected com.bytedance.sdk.openadsdk.gq.gq.jK Ofk;
    private long QLD;
    private int Rct;
    private boolean VsY;
    private View Wm;
    private com.bytedance.sdk.openadsdk.core.widget.gb.jK Xia;
    private com.bytedance.sdk.component.id.cHk YM;
    private com.bytedance.sdk.component.id.cHk ZMn;
    private View bwT;
    private ILoader cP;
    private boolean eo;
    nU gb;
    protected String gq;
    private boolean iwK;
    com.bytedance.sdk.openadsdk.gq.Rct jK;
    private int kf;
    private float lK;
    private float lw;
    private boolean nU;
    nU pFY;
    private int pn;
    private long rpe;
    private String sF;
    private com.bytedance.sdk.openadsdk.common.gq sNp;
    private cHk.gb tR;
    private int td;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb vA;
    protected boolean ax = true;
    private boolean fw = false;
    private final AtomicBoolean BPf = new AtomicBoolean(true);
    int cHk = 0;
    String Czi = "";
    boolean id = false;
    private SparseArray<ax.gb> ixo = new SparseArray<>();
    private boolean OR = true;
    private float pst = -1.0f;
    private float oD = -1.0f;
    private boolean UF = false;
    private long jnv = -1;
    private volatile int we = 0;
    private int Bn = -1;
    private volatile int xQf = 0;
    private volatile int HMo = 0;
    private long jtD = 0;
    public boolean LQ = false;
    private int TXb = -1;

    public static class ax implements com.bytedance.sdk.openadsdk.Rct.LQ {
        private final com.bytedance.sdk.component.id.cHk gb;

        private ax(com.bytedance.sdk.component.id.cHk chk) {
            this.gb = chk;
        }

        @Override // com.bytedance.sdk.openadsdk.Rct.LQ
        public void gb() {
            com.bytedance.sdk.component.id.cHk chk = this.gb;
            if (chk == null) {
                return;
            }
            chk.kf();
        }

        @Override // com.bytedance.sdk.openadsdk.Rct.LQ
        public void pFY() {
            com.bytedance.sdk.component.id.cHk chk = this.gb;
            if (chk == null) {
                return;
            }
            chk.fw();
        }
    }

    public static class gb extends com.bytedance.sdk.openadsdk.core.pFY.gb implements pFY.gb {
        private final View.OnClickListener ax;
        private final com.bytedance.sdk.openadsdk.component.reward.gb.gb gb;
        private final View pFY;

        @Override // com.bytedance.sdk.openadsdk.core.pFY.gb, com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
        public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
            if (!this.gb.pFY.zDC()) {
                super.gb(view, f, f2, f3, f4, sparseArray, z);
                this.gb.Dy.e_();
            } else {
                this.ax.onClick(view);
                this.pFY.setOnTouchListener(null);
                this.pFY.setOnClickListener(this.ax);
            }
        }

        public gb(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar, View view, View.OnClickListener onClickListener) {
            super(gbVar.Lb, gbVar.pFY, gbVar.jK, gbVar.gq ? 7 : 5);
            this.gb = gbVar;
            this.pFY = view;
            this.ax = onClickListener;
            HashMap map = new HashMap();
            map.put("close_auto_click", Boolean.TRUE);
            map.put("click_scence", 2);
            gb(map);
            gb(gbVar.Wm.ax());
            gb(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
        public void gb(View view, int i) {
            this.pFY.setOnTouchListener(null);
            this.pFY.setOnClickListener(this.ax);
        }
    }

    public interface gq {
        void gb(WebView webView, int i);

        void gb(WebView webView, String str);

        void gb(WebView webView, String str, Bitmap bitmap);
    }

    public static class pFY implements com.bytedance.sdk.openadsdk.Rct.gb {
        private final View gb;

        @Override // com.bytedance.sdk.openadsdk.Rct.gb
        public int gb() {
            View view = this.gb;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? Lb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb()) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.Rct.gb
        public int pFY() {
            View view = this.gb;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? Lb.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb()) : measuredWidth;
        }

        public pFY(View view) {
            this.gb = view;
        }
    }

    public static /* synthetic */ int Db(ZMn zMn) {
        int i = zMn.xQf;
        zMn.xQf = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QLD() {
        this.iwK = true;
        this.Cp = false;
        this.vA.jnv.removeMessages(600);
        this.vA.jnv.removeMessages(700);
        this.vA.jnv.removeMessages(900);
        this.vA.vA.gq(false);
        this.vA.BPf.set(true);
        this.vA.FR.kf();
        bwT bwt = this.vA.pFY;
        bwt.zDC();
        if (bwt.zDC() || !iwK.Ofk(ixo.gb(bwt))) {
            return;
        }
        View viewLQ = this.vA.Xia.LQ();
        View.OnClickListener onClickListener = (View.OnClickListener) viewLQ.getTag(viewLQ.getId());
        if (onClickListener != null) {
            gb gbVar = new gb(this.vA, viewLQ, onClickListener);
            viewLQ.setOnClickListener(gbVar);
            viewLQ.setOnTouchListener(gbVar);
        }
    }

    public static /* synthetic */ int YM(ZMn zMn) {
        int i = zMn.we;
        zMn.we = i + 1;
        return i;
    }

    public static /* synthetic */ int kf(ZMn zMn) {
        int i = zMn.HMo;
        zMn.HMo = i + 1;
        return i;
    }

    private com.bytedance.sdk.openadsdk.gq.gq.jK td() {
        bwT bwt = this.vA.pFY;
        return new com.bytedance.sdk.openadsdk.gq.fw(ixo.Czi(bwt) ? 3 : 2, this.Db ? "rewarded_video" : "fullscreen_interstitial_ad", bwt);
    }

    private void we() {
        this.pFY.gb("showPlayableEndCardOverlay", (JSONObject) null);
        this.vA.jnv.sendEmptyMessageDelayed(600, 1000L);
        this.vA.jnv.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.5
            @Override // java.lang.Runnable
            public void run() {
                ZMn.this.QLD();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.pn pnVar = this.vA.Kj;
        if (pnVar != null) {
            pnVar.gb(0L);
        }
    }

    public boolean BPf() {
        return this.CJb;
    }

    public void CJb() {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.Ofk;
        if (jKVar != null) {
            jKVar.id();
        }
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.jK;
        if (rct != null) {
            rct.Ofk();
        }
    }

    public nU Db() {
        return this.pFY;
    }

    public void Dy() {
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.jK;
        if (rct != null) {
            rct.jK();
        }
    }

    public void ED() {
        com.bytedance.sdk.component.id.cHk chk = this.YM;
        if (chk != null) {
            chk.Db();
        }
        com.bytedance.sdk.component.id.cHk chk2 = this.ZMn;
        if (chk2 != null) {
            chk2.Db();
        }
        if (this.jnv == 0) {
            this.jnv = SystemClock.elapsedRealtime();
        }
        bwT bwt = this.vA.pFY;
        nU nUVar = this.gb;
        if (nUVar != null) {
            nUVar.Is();
            com.bytedance.sdk.component.id.cHk chk3 = this.YM;
            if (chk3 != null) {
                if (chk3.getVisibility() == 0) {
                    this.gb.pFY(true);
                    pFY(this.gb, true);
                    gb(this.gb, false, true);
                    if (ixo.LQ(bwt) && !this.iwK && this.vA.pFY.zDC()) {
                        id();
                    }
                } else {
                    this.gb.pFY(false);
                    pFY(this.gb, false);
                    gb(this.gb, true, false);
                }
            }
        }
        if (this.pFY != null && ixo.Ofk(bwt)) {
            this.pFY.Is();
            com.bytedance.sdk.component.id.cHk chk4 = this.ZMn;
            if (chk4 != null) {
                if (chk4.getVisibility() == 0) {
                    this.pFY.pFY(true);
                    pFY(this.pFY, true);
                    gb(this.pFY, false, true);
                    if (!this.iwK && this.vA.pFY.zDC()) {
                        we();
                    }
                } else {
                    this.pFY.pFY(false);
                    pFY(this.pFY, false);
                    gb(this.pFY, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.jK;
        if (rct != null) {
            rct.Czi();
        }
    }

    public boolean HzY() {
        return this.iwK;
    }

    public com.bytedance.sdk.component.id.cHk Is() {
        return this.ZMn;
    }

    public com.bytedance.sdk.component.id.cHk LQ() {
        return this.YM;
    }

    public boolean Lb() {
        com.bytedance.sdk.component.id.cHk chk = this.YM;
        return chk == null || chk.getWebView() == null;
    }

    public void MW() {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.Ofk;
        if (jKVar != null) {
            jKVar.LQ();
        }
    }

    public void OR() {
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.jK;
        if (rct != null) {
            rct.gb(System.currentTimeMillis());
        }
    }

    public nU Rct() {
        return this.gb;
    }

    public void UF() {
        Lb.gb((View) this.ZMn, 8);
    }

    public String Wm() {
        return this.Czi;
    }

    public boolean Xia() {
        return this.CJb && this.BPf.get();
    }

    public void YM() {
        com.bytedance.sdk.component.id.cHk chk = this.YM;
        if (chk != null) {
            Xia.gb(chk.getWebView());
        }
        com.bytedance.sdk.component.id.cHk chk2 = this.ZMn;
        if (chk2 != null) {
            Xia.gb(chk2.getWebView());
        }
        bwT bwt = this.vA.pFY;
        long j = this.QLD;
        if (j > 0) {
            if (this.jnv > 0) {
                this.QLD = j + (SystemClock.elapsedRealtime() - this.jnv);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", bwT.ax(bwt) ? 7 : 0);
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(this.vA.pFY, this.Is, "second_endcard_duration", jSONObject, this.QLD);
        }
        this.YM = null;
        if (this.Ofk != null && !CJb.gq(bwt) && !CJb.jK(bwt) && !bwT.ax(bwt)) {
            this.Ofk.gb(true);
            this.Ofk.Rct();
        }
        nU nUVar = this.gb;
        if (nUVar != null) {
            nUVar.Rct();
        }
        nU nUVar2 = this.pFY;
        if (nUVar2 != null) {
            nUVar2.Rct();
        }
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.jK;
        if (rct != null) {
            rct.gq(bwt.bWe() || ixo.Czi(bwt));
        }
        DeviceUtils.AudioInfoReceiver.pFY(this);
    }

    public boolean ZMn() {
        String str = this.gq;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public int bwT() {
        return this.cHk;
    }

    public void eo() {
        com.bytedance.sdk.component.id.cHk chk = this.YM;
        if (chk != null) {
            chk.kf();
        }
        com.bytedance.sdk.component.id.cHk chk2 = this.ZMn;
        if (chk2 != null) {
            chk2.kf();
        }
        if (this.jnv > 0) {
            this.QLD += SystemClock.elapsedRealtime() - this.jnv;
            this.jnv = 0L;
        }
        nU nUVar = this.gb;
        if (nUVar != null) {
            nUVar.pFY(false);
            pFY(this.gb, false);
            gb(this.gb, true, false);
        }
        if (this.pFY == null || !ixo.Ofk(this.vA.pFY)) {
            return;
        }
        this.pFY.pFY(false);
        pFY(this.pFY, false);
        gb(this.pFY, true, false);
    }

    public boolean fw() {
        return this.BPf.get();
    }

    public void id() {
        this.gb.gb("showPlayableEndCardOverlay", (JSONObject) null);
        this.vA.jnv.sendEmptyMessageDelayed(600, 1000L);
        this.vA.jnv.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.6
            @Override // java.lang.Runnable
            public void run() {
                ZMn.this.QLD();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.pn pnVar = this.vA.Kj;
        if (pnVar != null) {
            pnVar.gb(0L);
        }
    }

    public boolean iwK() {
        return this.Cp;
    }

    public void ixo() {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.Ofk;
        if (jKVar != null) {
            jKVar.Czi();
        }
    }

    public boolean jnv() {
        return this.LQ;
    }

    public void kf() {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        bwT bwt = this.vA.pFY;
        String strCHk = bwt.cHk();
        if (!TextUtils.isEmpty(strCHk) && (ofk = this.vA.yF) != null && (ofk.Xia() || this.vA.yF.iwK().eo())) {
            this.gq = strCHk;
        } else if (ixo.jK(bwt)) {
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
            if (pfyHZZ != null) {
                this.gq = pfyHZZ.Rct();
            }
        } else {
            this.gq = ixo.Db(bwt);
        }
        String strGb = gb(this.gq, bwt, this.Rct, this.kf, this.pn);
        this.gq = strGb;
        if (TextUtils.isEmpty(strGb)) {
            return;
        }
        this.Lb = this.gq.contains("use_second_endcard=1");
    }

    public boolean lK() {
        return bwT.ax(this.vA.pFY) ? this.Lb && !this.Dy && this.vA.nU.Rct() : this.Lb && !this.Dy && this.BPf.get() && this.CJb;
    }

    public String lw() {
        return this.gq;
    }

    public boolean nU() {
        nU nUVar = this.gb;
        if (nUVar == null) {
            return false;
        }
        return nUVar.id();
    }

    public void oD() {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.Ofk;
        if (jKVar != null) {
            jKVar.ax();
            this.Ofk.gq();
        }
    }

    public com.bytedance.sdk.openadsdk.gq.Rct pn() {
        return this.jK;
    }

    public boolean pst() {
        return this.id;
    }

    public void rpe() {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.Ofk;
        if (jKVar != null) {
            jKVar.Ofk();
        }
    }

    public void vA() {
        Lb.gb((View) this.YM, 0);
        Lb.gb((View) this.ZMn, 8);
    }

    public ZMn(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.vA = gbVar;
        this.Is = gbVar.jK;
        this.Db = gbVar.gq;
    }

    public void Czi() {
        bwT bwt = this.vA.pFY;
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
        if (pfyHZZ == null) {
            return;
        }
        String strRct = pfyHZZ.Rct();
        this.sF = strRct;
        if (TextUtils.isEmpty(strRct)) {
            return;
        }
        this.sF = gb(this.sF, bwt, this.Rct, this.kf, this.pn);
        this.ZMn.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.gb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb(), this.pFY, bwt.yP(), this.jK, bwt.bWe() || ixo.Czi(bwt)) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded(h.u, view, url);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$3;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
                BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str);
                safedk_ZMn$3_onPageStarted_d3fba62550c95c11572b2025211e4790(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$3;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
                BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i, str, str2);
                safedk_ZMn$3_onReceivedError_d2866333dc46f8892cd351fab2a73773(webView, i, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$3;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
                BrandSafetyUtils.onWebViewReceivedError(h.u, webView, webResourceRequest, webResourceError);
                safedk_ZMn$3_onReceivedError_f5ca0557449b279bf8ce616e591508ff(webView, webResourceRequest, webResourceError);
            }

            public void safedk_ZMn$3_onReceivedError_d2866333dc46f8892cd351fab2a73773(WebView p0, int p1, String p2, String p3) {
                if (ZMn.this.gb(p3)) {
                    return;
                }
                ZMn.this.eo = false;
                ZMn zMn = ZMn.this;
                zMn.cHk = p1;
                zMn.Czi = p2;
                if (zMn.Ofk != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", p1);
                        jSONObject.put("msg", p2);
                        ZMn.this.Ofk.gb(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(p0, p1, p2, p3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
                return zShouldOverrideUrlLoading;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    ZMn.this.eo = false;
                    if (webResourceResponse != null) {
                        ZMn.this.cHk = webResourceResponse.getStatusCode();
                        ZMn.this.Czi = "onReceivedHttpError";
                    }
                }
                if (ZMn.this.Ofk != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceResponse != null) {
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        }
                        ZMn.this.Ofk.gb(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (webResourceRequest != null) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = ZMn.this.Ofk;
                if (jKVar != null) {
                    jKVar.cHk();
                }
            }

            public void safedk_ZMn$3_onPageStarted_d3fba62550c95c11572b2025211e4790(WebView p0, String p1, Bitmap p2) {
                super.onPageStarted(p0, p1, p2);
                com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = ZMn.this.Ofk;
                if (jKVar != null) {
                    jKVar.jK();
                }
            }

            public void safedk_ZMn$3_onReceivedError_f5ca0557449b279bf8ce616e591508ff(WebView p0, WebResourceRequest p1, WebResourceError p2) {
                if (p1 == null || p1.getUrl() == null || !ZMn.this.gb(p1.getUrl().toString())) {
                    ZMn.this.eo = false;
                    if (ZMn.this.Ofk != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (p2 != null) {
                                jSONObject.put("code", p2.getErrorCode());
                                jSONObject.put("msg", p2.getDescription());
                            }
                            ZMn.this.Ofk.gb(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (p2 != null) {
                        ZMn.this.cHk = p2.getErrorCode();
                        ZMn.this.Czi = String.valueOf(p2.getDescription());
                    }
                    if (p1 == null) {
                        return;
                    }
                    super.onReceivedError(p0, p1, p2);
                }
            }
        });
        this.ZMn.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.pFY, this.jK) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (ZMn.this.vA.Czi && ZMn.this.vA.Cp != null) {
                    ZMn.this.vA.Cp.gb(webView, i, ZMn.this.tR);
                }
            }
        });
        eo.gb(this.ZMn, this.sF);
        this.eo = true;
    }

    public void Ofk() {
        if (this.YM == null) {
            return;
        }
        this.BPf.set(this.eo);
        if (this.ZMn.getVisibility() == 0 && this.eo) {
            we();
            return;
        }
        this.vA.vA.ax(false);
        this.vA.lw.Czi(Ofk.ax);
        gb(this.gb, true, false);
        pFY(this.gb, false);
        gb(this.gb, false);
        this.YM.YM();
        if (this.eo) {
            this.ZMn.setVisibility(0);
            gb(this.pFY, this.vA.td, true);
            pFY(this.pFY, true);
            gb(this.pFY, true);
            this.vA.jnv.removeMessages(600);
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.vA;
            if (!gbVar.UF.ax(gbVar.FR)) {
                this.vA.FR.Wm();
            }
        } else {
            if (this.vA.lw.gb()) {
                this.vA.lw.gb(5);
            }
            this.vA.UF.gq();
            this.vA.Kj.gb(r0.Ofk);
        }
        this.Cp = true;
    }

    public void cHk() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.vA;
        bwT bwt = gbVar.pFY;
        if (TextUtils.isEmpty(bwT.gb(gbVar.HzY, bwt))) {
            if (bwt != null && !bwt.rpe() && this.cP == null && ZMn()) {
                this.ChH = bwt.GUg();
                this.cP = com.bytedance.sdk.openadsdk.Czi.pFY.gb().pFY();
                int iGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.cP, this.ChH);
                this.td = iGb;
                this.Bn = iGb > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.ChH)) {
                    com.bytedance.sdk.openadsdk.gq.Rct rct = this.jK;
                    if (rct != null) {
                        rct.gb(this.Bn);
                    }
                    ax.gb.gb(this.jtD, bwt, "landingpage_endcard", this.cP, this.ChH);
                }
            }
            if ((TextUtils.isEmpty(this.gq) || !this.gq.contains("play.google.com/store")) && !CJb.cHk(bwt) && !CJb.jK(bwt)) {
                if (this.ax) {
                    boolean z = this.vA.lm;
                    if (this.YM != null && ((z || !TextUtils.isEmpty(this.gq)) && bwT.pFY(bwt))) {
                        if (this.Ah) {
                            return;
                        }
                        String str = this.gq + "&is_pre_render=1";
                        com.bytedance.sdk.openadsdk.gq.Rct rct2 = this.jK;
                        if (rct2 != null) {
                            rct2.gq();
                        }
                        if (ixo.Czi(bwt)) {
                            com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().pFY(bwt);
                        }
                        eo.gb(this.YM, str);
                        this.vA.lw.gb(str);
                        this.Ah = true;
                        return;
                    }
                    if (bwT.ax(bwt)) {
                        this.vA.nU.ax();
                        return;
                    }
                    return;
                }
                return;
            }
            this.id = true;
        }
    }

    public void jK() {
        if (ixo.jK(this.vA.pFY) && this.vA.JCb) {
            return;
        }
        cHk();
    }

    public boolean ax() {
        return this.HzY;
    }

    public boolean gq() {
        return this.Dy;
    }

    public void pFY() {
        com.bytedance.sdk.openadsdk.common.Db db;
        this.bwT = this.vA.Lb.findViewById(R.id.content);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.vA;
        boolean z = gbVar.Czi;
        this.nU = z;
        if (z && (db = this.MW) != null) {
            this.YM = db.gq();
        } else {
            com.bytedance.sdk.component.id.cHk chk = (com.bytedance.sdk.component.id.cHk) gbVar.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.pn);
            this.YM = chk;
            if (chk != null && bwT.pFY(this.vA.pFY)) {
                this.YM.jK();
            } else {
                Lb.gb((View) this.YM, 8);
            }
        }
        com.bytedance.sdk.component.id.cHk chk2 = (com.bytedance.sdk.component.id.cHk) this.vA.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.YM);
        this.ZMn = chk2;
        if (chk2 != null && ixo.Czi(this.vA.pFY) && ixo.Ofk(this.vA.pFY)) {
            this.ZMn.jK();
            this.ZMn.setDisplayZoomControls(false);
        } else {
            Lb.gb((View) this.ZMn, 8);
        }
        com.bytedance.sdk.component.id.cHk chk3 = this.YM;
        if (chk3 != null) {
            chk3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (ZMn.this.YM == null || ZMn.this.YM.getViewTreeObserver() == null) {
                        return;
                    }
                    ZMn.this.YM.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = ZMn.this.YM.getMeasuredWidth();
                    int measuredHeight = ZMn.this.YM.getMeasuredHeight();
                    if (ZMn.this.YM.getVisibility() == 0) {
                        ZMn.this.gb(measuredWidth, measuredHeight);
                    }
                }
            });
        }
        com.bytedance.sdk.component.id.cHk chk4 = this.ZMn;
        if (chk4 != null) {
            chk4.setLandingPage(true);
            this.ZMn.setTag(ixo.Czi(this.vA.pFY) ? this.Is : "landingpage_endcard");
            this.ZMn.setWebViewClient(new cHk.gb());
            this.ZMn.setMaterialMeta(this.vA.pFY.ZLy());
        }
    }

    public void ax(boolean z) {
        pFY(this.gb, z);
    }

    public void gq(boolean z) {
        if (ixo.pFY(this.vA.pFY)) {
            return;
        }
        jK(z);
    }

    public void jK(boolean z) {
        if (this.gb == null || this.vA.Lb.isFinishing()) {
            return;
        }
        this.vA.lw.jK(z);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.gb.gb("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void gb() {
        if (this.ED) {
            return;
        }
        this.ED = true;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.vA;
        this.Rct = gbVar.xQf;
        this.pn = gbVar.jtD;
        this.kf = gbVar.VsY;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        pFY();
        this.jtD = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    public void Czi(boolean z) {
        this.Cp = z;
    }

    public void gb(String str, final com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        gb(str, new gq() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.12
            @Override // com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.gq
            public void gb(WebView webView, String str2) {
                if (ZMn.this.vA.Lb.isFinishing()) {
                    return;
                }
                ZMn.this.vA.lw.pFY(ZMn.this.fw());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.gq
            public void gb(WebView webView, String str2, Bitmap bitmap) {
                if (ZMn.this.UF || !ixo.ZMn(ZMn.this.vA.pFY)) {
                    return;
                }
                ZMn.this.UF = true;
                ZMn.this.vA.lw.gb(ZMn.this.vA.cHk, ZMn.this.vA.pFY, ZMn.this.vA.pFY.BQT());
                if (!ixo.Ofk(ZMn.this.vA.pFY)) {
                    ZMn.this.vA.jnv.sendEmptyMessageDelayed(600, ZMn.this.vA.lw.id() * 1000);
                }
                ZMn.this.vA.lw.LQ();
                ZMn.this.vA.Dy.YM();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.gq
            public void gb(WebView webView, int i) {
                try {
                    if (!ixo.ZMn(ZMn.this.vA.pFY) || !ZMn.this.vA.pFY.OqW() || ZMn.this.vA.Lb.isFinishing()) {
                        if (!ZMn.this.vA.Czi || ZMn.this.vA.Cp == null) {
                            return;
                        }
                        ZMn.this.vA.Cp.gb(webView, i, ZMn.this.tR);
                        return;
                    }
                    ZMn.this.vA.lw.ax(i);
                } catch (Exception unused) {
                }
            }
        });
        if (ixo.ZMn(this.vA.pFY)) {
            gb(this.ZMn);
            this.vA.lw.gb(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.13
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                    ZMn.this.vA.Wm.pFY();
                    com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy2 = pfy;
                    if (pfy2 != null) {
                        pfy2.cHk();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.vA;
        gbVar.lw.ax(gbVar.Ah);
        gb(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.14
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                ZMn.this.vA.Wm.pFY();
                com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy2 = pfy;
                if (pfy2 != null) {
                    pfy2.cHk();
                }
            }
        });
    }

    public void gb(com.bytedance.sdk.openadsdk.Rct.cHk chk, String str, final com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        if (this.YM == null) {
            return;
        }
        HashMap map = new HashMap();
        final bwT bwt = this.vA.pFY;
        if (ixo.Czi(bwt)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 2);
        }
        this.Ofk = td();
        nU nUVar = new nU(this.vA.Lb);
        this.gb = nUVar;
        nUVar.gb(this.vA.Dy);
        String strYsS = bwt.YsS();
        this.gb.pFY(this.YM).gb(bwt).gb(com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(bwt)).ax(bwt.yP()).gq(bwt.Ii()).pFY(bwt.BQT() ? 7 : 5).gb(new pFY(this.YM)).jK(strYsS).gb(this.YM).pFY(ZMn() ? "landingpage_endcard" : str).gb(map).gb(this.Ofk).gb(new com.bytedance.sdk.openadsdk.core.widget.jK() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.16
            @Override // com.bytedance.sdk.openadsdk.core.widget.jK
            public void gb() {
                if (ZMn.this.Xia != null) {
                    ZMn.this.Xia.ax();
                }
                com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy2 = pfy;
                if (pfy2 != null) {
                    pfy2.cHk();
                }
            }
        }).gb(new nU.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.15
            @Override // com.bytedance.sdk.openadsdk.core.nU.gb
            public void gb() {
                ZMn.this.QLD();
            }
        });
        HashMap map2 = new HashMap();
        if (ixo.Ofk(bwt)) {
            map2.put("click_scence", 2);
        }
        nU nUVar2 = new nU(this.vA.Lb);
        this.pFY = nUVar2;
        nUVar2.gb(this.vA.Dy);
        nU nUVarJK = this.pFY.pFY(this.ZMn).gb(bwt).gb(com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(bwt)).ax(bwt.yP()).gq(bwt.Ii()).pFY(bwt.BQT() ? 7 : 5).gb(new pFY(this.ZMn)).gb(this.ZMn).jK(strYsS);
        if (ZMn()) {
            str = "landingpage_endcard";
        }
        nUVarJK.pFY(str).gb(map2).gb(this.Ofk).gb(new com.bytedance.sdk.openadsdk.core.widget.jK() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.18
            @Override // com.bytedance.sdk.openadsdk.core.widget.jK
            public void gb() {
                if (ZMn.this.Xia != null) {
                    ZMn.this.Xia.ax();
                }
            }
        }).gb(new nU.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.17
            @Override // com.bytedance.sdk.openadsdk.core.nU.gb
            public void gb() {
                ZMn.this.QLD();
            }
        });
        this.gb.gb(new ax(this.YM));
        this.pFY.gb(new ax(this.ZMn));
        this.gb.gb(this.vA.Xia.LQ()).gb(this.vA.Ah).gb(chk).gb(this.vA.lw.Is()).gb(new com.bytedance.sdk.openadsdk.Rct.ax() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.19
            @Override // com.bytedance.sdk.openadsdk.Rct.ax
            public void gb(boolean z, int i, String str2) {
                if (z) {
                    ZMn zMn = ZMn.this;
                    zMn.LQ = true;
                    if (zMn.VsY) {
                        ZMn.this.VsY = false;
                        ZMn zMn2 = ZMn.this;
                        zMn2.gb(zMn2.vA.td, true);
                    }
                }
                if (!bwT.gq(bwt) || ixo.Czi(bwt)) {
                    return;
                }
                ZMn.this.gb(z, i, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.Rct.ax
            public void gb() {
                ZMn.this.HzY = true;
                ZMn.this.vA.Xia.LQ().performClick();
            }
        });
        this.gb.jK(this.Lb);
        this.pFY.gb(this.vA.Xia.LQ()).gb(new com.bytedance.sdk.openadsdk.Rct.ax() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.2
            @Override // com.bytedance.sdk.openadsdk.Rct.ax
            public void gb(boolean z, int i, String str2) {
            }

            @Override // com.bytedance.sdk.openadsdk.Rct.ax
            public void gb() {
                ZMn.this.HzY = true;
                ZMn.this.vA.Xia.LQ().performClick();
            }
        });
    }

    public void pFY(boolean z) {
        gb(this.gb, z);
    }

    public void pFY(nU nUVar, boolean z) {
        try {
            this.vA.lw.gq(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            nUVar.gb("viewableChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Rct.Ofk
    public void pFY(int i) {
        int i2 = this.TXb;
        if (i2 <= 0 && i > 0) {
            gq(false);
        } else if (i2 > 0 && i == 0) {
            gq(true);
        }
        this.TXb = i;
    }

    public void cHk(boolean z) {
        this.Dy = true;
        JSONObject jSONObject = new JSONObject();
        bwT bwt = this.vA.pFY;
        try {
            jSONObject.put("endcard_overlay_render_type", bwT.ax(bwt) ? 7 : 0);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, this.Is, "use_second_endcard", jSONObject);
        this.jnv = SystemClock.elapsedRealtime();
        try {
            if (!bwT.ax(bwt)) {
                this.gb.gb("click_endcard_close", (JSONObject) null);
            } else if (z) {
                this.vA.nU.Ofk();
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, this.Is, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        this.vA.Kj.gb(r5.Ofk);
    }

    public void gb(int i, int i2) {
        if (this.gb == null || this.vA.Lb.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.gb.gb("resize", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void gb(boolean z) {
        this.ax = z;
    }

    private static String gb(String str, bwT bwt, int i, int i2, int i3) {
        String str2;
        String str3;
        float fWIH = bwt.wIH();
        if (!TextUtils.isEmpty(str)) {
            if (i == 1) {
                if (str.contains("?")) {
                    str3 = str + "&";
                } else {
                    str3 = str + "?";
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains("?")) {
                str2 = str + "&";
            } else {
                str2 = str + "?";
            }
            str = str2 + "height=" + i2 + "&width=" + i3 + "&aspect_ratio=" + fWIH;
        }
        return !ixo.Czi(bwt) ? com.bytedance.sdk.openadsdk.utils.cHk.gb(str) : str;
    }

    public void gb(int i) {
        Lb.gb((View) this.YM, i);
        com.bytedance.sdk.component.id.cHk chk = this.YM;
        if (chk != null) {
            Lb.gb((View) chk.getWebView(), i);
        }
        bwT bwt = this.vA.pFY;
        if (this.YM != null && (bwt.bWe() || ixo.Czi(bwt))) {
            this.YM.setLandingPage(true);
            this.YM.setTag(ixo.Czi(bwt) ? this.Is : "landingpage_endcard");
            this.YM.setMaterialMeta(bwt.ZLy());
        }
        if (i == 0 && ixo.Ofk(bwt)) {
            Czi();
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.common.Db db) {
        this.MW = db;
    }

    public void gb(float f) {
        Lb.gb(this.YM, f);
    }

    public void gb(nU nUVar, boolean z) {
        if (this.gb == null || this.vA.Lb.isFinishing()) {
            return;
        }
        nUVar.pFY(z);
    }

    private void gb(String str, final gq gqVar) {
        com.bytedance.sdk.component.id.cHk chk;
        final bwT bwt = this.vA.pFY;
        com.bytedance.sdk.component.id.cHk chk2 = this.YM;
        if (chk2 == null || chk2.getWebView() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.Rct rctPFY = new com.bytedance.sdk.openadsdk.gq.Rct(bwt, this.YM.getWebView(), new com.bytedance.sdk.openadsdk.gq.Is() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.7
            @Override // com.bytedance.sdk.openadsdk.gq.Is
            public void gb(int i) {
                if (TextUtils.isEmpty(ZMn.this.ChH)) {
                    return;
                }
                ax.gb.gb(ZMn.this.td, ZMn.this.we, ZMn.this.HMo, ZMn.this.xQf - ZMn.this.HMo, bwt, "landingpage_endcard", i);
            }
        }, this.Bn).pFY(true);
        this.jK = rctPFY;
        this.tR = rctPFY.gb;
        rctPFY.gb(ZMn() ? "landingpage_endcard" : str);
        this.jK.pFY(this.Is);
        this.jK.ax(true);
        int i = Build.VERSION.SDK_INT;
        this.YM.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.8
            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                com.bytedance.sdk.openadsdk.gq.Rct rct = ZMn.this.jK;
                if (rct != null) {
                    rct.pFY(i3);
                }
            }
        });
        Ofk ofk = this.vA.lw;
        if (ofk != null) {
            this.jK.gb(ofk.gq());
        }
        com.bytedance.sdk.openadsdk.common.gq gqVarGb = iwK.gb(bwt, this.YM, this.vA.Lb, this.Is);
        this.sNp = gqVarGb;
        if (gqVarGb != null) {
            gqVarGb.gb(ZMn() ? "landingpage_endcard" : str);
        }
        if (ZMn()) {
            iwK.gb(bwt, this.YM);
        }
        com.bytedance.sdk.openadsdk.core.widget.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.widget.gb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb(), this.gb, bwt.yP(), this.sNp, this.jK, bwt.bWe() || ixo.Czi(bwt)) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.9
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded(h.u, view, url);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$9;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
                BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str2);
                safedk_ZMn$9_onPageStarted_4f9808cb51aef6ae3a231f453bbf3434(webView, str2, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$9;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
                BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i2, str2, str3);
                safedk_ZMn$9_onReceivedError_9131fd83767fffd0dc22a7d419e80990(webView, i2, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$9;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
                BrandSafetyUtils.onWebViewReceivedError(h.u, webView, webResourceRequest, webResourceError);
                safedk_ZMn$9_onReceivedError_4d9eb2c80c0ad679782b9f38c1746567(webView, webResourceRequest, webResourceError);
            }

            public void safedk_ZMn$9_onReceivedError_9131fd83767fffd0dc22a7d419e80990(WebView p0, int p1, String p2, String p3) {
                super.onReceivedError(p0, p1, p2, p3);
            }

            public WebResourceResponse safedk_ZMn$9_shouldInterceptRequest_d356138842c4b23efd6a9a36b41ae7a3(WebView p0, String p1) {
                String str2;
                if (ixo.Czi(bwt)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    WebResourceResponse webResourceResponseGb = com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(bwt.hZZ().Db(), ixo.Db(bwt), p1);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (ZMn.this.Ofk != null) {
                        id.gb gbVarGb = com.bytedance.sdk.component.adexpress.gq.id.gb(p1);
                        int i2 = webResourceResponseGb != null ? 1 : 2;
                        if (gbVarGb == id.gb.HTML) {
                            str2 = p1;
                            ZMn.this.Ofk.gb(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i2);
                        } else {
                            str2 = p1;
                            if (gbVarGb == id.gb.JS) {
                                ZMn.this.Ofk.pFY(str2, jCurrentTimeMillis, jCurrentTimeMillis2, i2);
                            }
                        }
                    } else {
                        str2 = p1;
                    }
                    return webResourceResponseGb != null ? webResourceResponseGb : super.shouldInterceptRequest(p0, str2);
                }
                try {
                    if (TextUtils.isEmpty(ZMn.this.ChH)) {
                        return super.shouldInterceptRequest(p0, p1);
                    }
                    ZMn.Db(ZMn.this);
                    WebResourceResponseModel webResourceResponseModelGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(ZMn.this.cP, ZMn.this.ChH, p1);
                    if (webResourceResponseModelGb != null && webResourceResponseModelGb.getWebResourceResponse() != null) {
                        ZMn.kf(ZMn.this);
                        return webResourceResponseModelGb.getWebResourceResponse();
                    }
                    if (webResourceResponseModelGb != null && webResourceResponseModelGb.getMsg() == 2) {
                        ZMn.YM(ZMn.this);
                    }
                    return super.shouldInterceptRequest(p0, p1);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.gb("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                    return super.shouldInterceptRequest(p0, p1);
                }
            }

            /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$9;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, webView, webResourceRequest, safedk_ZMn$9_shouldInterceptRequest_5e2f8e8739daa3b7ea80fce81ce5d48a(webView, webResourceRequest));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$9;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse(h.u, webView, str2, safedk_ZMn$9_shouldInterceptRequest_d356138842c4b23efd6a9a36b41ae7a3(webView, str2));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
                return zShouldOverrideUrlLoading;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                ZMn.this.vA.lw.gb(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                if (webResourceRequest.getUrl() != null) {
                    webResourceRequest.getUrl().toString();
                }
                if (webResourceRequest.isForMainFrame()) {
                    ZMn.this.BPf.set(false);
                    ZMn.this.Ah = false;
                    ZMn.this.cHk = webResourceResponse.getStatusCode();
                    ZMn.this.Czi = "onReceivedHttpError";
                }
                if (ZMn.this.Ofk != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        ZMn.this.Ofk.gb(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            public void safedk_ZMn$9_onReceivedError_4d9eb2c80c0ad679782b9f38c1746567(WebView p0, WebResourceRequest p1, WebResourceError p2) {
                super.onReceivedError(p0, p1, p2);
                if (p2 != null && p1 != null && p1.getUrl() != null) {
                    Objects.toString(p2.getDescription());
                    p1.getUrl().toString();
                }
                if (p1 == null || p1.getUrl() == null || !ZMn.this.gb(p1.getUrl().toString())) {
                    if (p2 != null && p1 != null && p1.isForMainFrame()) {
                        ZMn.this.vA.lw.gb(p2.getErrorCode(), String.valueOf(p2.getDescription()), String.valueOf(p1.getUrl()));
                    }
                    if (p1 == null || p1.isForMainFrame()) {
                        ZMn.this.BPf.set(false);
                        ZMn.this.Ah = false;
                    }
                    if (ZMn.this.Ofk != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (p2 != null) {
                                jSONObject.put("code", p2.getErrorCode());
                                jSONObject.put("msg", p2.getDescription());
                            }
                            ZMn.this.Ofk.gb(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (p2 != null) {
                        ZMn.this.cHk = p2.getErrorCode();
                        ZMn.this.Czi = String.valueOf(p2.getDescription());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                ZMn.this.Ah = false;
                ZMn.this.CJb = true;
                if (ZMn.this.vA.MW.lK()) {
                    View viewLQ = ZMn.this.vA.Xia.LQ();
                    if (viewLQ instanceof com.bytedance.sdk.openadsdk.core.jK.gq) {
                        ((com.bytedance.sdk.openadsdk.core.jK.gq) viewLQ).setImageResource(com.bytedance.sdk.component.utils.bwT.gq(ZMn.this.vA.HzY, "tt_skip_btn"));
                    }
                }
                DeviceUtils.AudioInfoReceiver.gb(ZMn.this);
                ZMn.this.TXb = DeviceUtils.Czi();
                com.bytedance.sdk.openadsdk.gq.gq.jK jKVar2 = ZMn.this.Ofk;
                if (jKVar2 != null) {
                    jKVar2.cHk();
                }
                ZMn.this.vA.lw.pFY(str2);
                gq gqVar2 = gqVar;
                if (gqVar2 != null) {
                    gqVar2.gb(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            public void safedk_ZMn$9_onPageStarted_4f9808cb51aef6ae3a231f453bbf3434(WebView p0, String p1, Bitmap p2) {
                super.onPageStarted(p0, p1, p2);
                com.bytedance.sdk.openadsdk.gq.gq.jK jKVar2 = ZMn.this.Ofk;
                if (jKVar2 != null) {
                    jKVar2.jK();
                }
                gq gqVar2 = gqVar;
                if (gqVar2 != null) {
                    gqVar2.gb(p0, p1, p2);
                }
            }

            public WebResourceResponse safedk_ZMn$9_shouldInterceptRequest_5e2f8e8739daa3b7ea80fce81ce5d48a(WebView p0, WebResourceRequest p1) {
                try {
                    return shouldInterceptRequest(p0, p1.getUrl().toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.gb("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(p0, p1);
                }
            }
        };
        this.Xia = jKVar;
        this.YM.setWebViewClient(jKVar);
        this.Xia.gb(bwt);
        this.Xia.gb(this.Db ? "rewarded_video" : "fullscreen_interstitial_ad");
        if (bwt.bWe() && (chk = this.YM) != null && chk.getWebView() != null) {
            this.YM.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.10
                private final int ax = com.bytedance.sdk.openadsdk.core.ZMn.pFY();

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/ZMn$10;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                    return safedk_ZMn$10_onTouch_9b9dde0ce0df1a3ed559457f7d46f522(view, motionEvent);
                }

                public boolean safedk_ZMn$10_onTouch_9b9dde0ce0df1a3ed559457f7d46f522(View p0, MotionEvent p1) {
                    int actionMasked;
                    int i2;
                    com.bytedance.sdk.openadsdk.gq.Rct rct = ZMn.this.jK;
                    if (rct != null) {
                        rct.gb(p1);
                    }
                    if (ZMn.this.sNp != null) {
                        ZMn.this.sNp.gb(p1);
                    }
                    try {
                        actionMasked = p1.getActionMasked();
                    } catch (Throwable unused) {
                    }
                    if (actionMasked != 0) {
                        int i3 = 3;
                        if (actionMasked == 1) {
                            i2 = i3;
                        } else if (actionMasked != 2) {
                            i3 = actionMasked != 3 ? -1 : 4;
                            i2 = i3;
                        } else {
                            float rawX = p1.getRawX();
                            float rawY = p1.getRawY();
                            if (Math.abs(rawX - ZMn.this.lw) >= this.ax || Math.abs(rawY - ZMn.this.lK) >= this.ax) {
                                ZMn.this.OR = false;
                            }
                            ZMn.this.pst += Math.abs(p1.getX() - ZMn.this.lw);
                            ZMn.this.oD += Math.abs(p1.getY() - ZMn.this.lK);
                            int i4 = (System.currentTimeMillis() - ZMn.this.rpe <= 200 || (ZMn.this.pst <= 8.0f && ZMn.this.oD <= 8.0f)) ? 2 : 1;
                            if (ZMn.this.nU) {
                                if (rawY - ZMn.this.lK > 8.0f) {
                                    ZMn.this.MW.gb();
                                }
                                if (rawY - ZMn.this.lK < -8.0f) {
                                    ZMn.this.MW.pFY();
                                }
                            }
                            i2 = i4;
                        }
                        return false;
                    }
                    ZMn.this.OR = true;
                    ZMn.this.ixo = new SparseArray();
                    ZMn.this.lw = p1.getRawX();
                    ZMn.this.lK = p1.getRawY();
                    ZMn.this.rpe = System.currentTimeMillis();
                    try {
                        long landingPageClickBegin = ZMn.this.YM.getLandingPageClickBegin();
                        if (landingPageClickBegin > 0 && landingPageClickBegin < ZMn.this.rpe) {
                            ZMn.this.rpe = landingPageClickBegin;
                            ZMn.this.YM.setLandingPageClickBegin(-1L);
                        }
                    } catch (Exception unused2) {
                    }
                    ZMn.this.pst = -1.0f;
                    ZMn.this.oD = -1.0f;
                    i2 = 0;
                    ZMn.this.ixo.put(p1.getActionMasked(), new ax.gb(i2, p1.getSize(), p1.getPressure(), System.currentTimeMillis()));
                    if (p1.getAction() == 1 && p0.getVisibility() == 0 && Float.valueOf(p0.getAlpha()).intValue() == 1 && ((!ZMn.this.fw || CJb.Ofk(bwt)) && ZMn.this.OR)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("down_x", ZMn.this.lw);
                        jSONObject.put("down_y", ZMn.this.lK);
                        jSONObject.put("down_time", ZMn.this.rpe);
                        jSONObject.put("up_x", p1.getRawX());
                        jSONObject.put("up_y", p1.getRawY());
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            long landingPageClickEnd = ZMn.this.YM.getLandingPageClickEnd();
                            if (landingPageClickEnd > 0 && landingPageClickEnd < jCurrentTimeMillis) {
                                try {
                                    ZMn.this.YM.setLandingPageClickEnd(-1L);
                                } catch (Exception unused3) {
                                }
                                jCurrentTimeMillis = landingPageClickEnd;
                            }
                        } catch (Exception unused4) {
                        }
                        jSONObject.put("up_time", jCurrentTimeMillis);
                        int[] iArr = new int[2];
                        if (ZMn.this.nU) {
                            ZMn zMn = ZMn.this;
                            zMn.Wm = zMn.vA.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.Kj);
                        } else {
                            ZMn zMn2 = ZMn.this;
                            zMn2.Wm = zMn2.vA.iwK.findViewById(520093713);
                        }
                        if (ZMn.this.Wm != null) {
                            ZMn.this.Wm.getLocationOnScreen(iArr);
                            jSONObject.put("button_x", iArr[0]);
                            jSONObject.put("button_y", iArr[1]);
                            jSONObject.put("button_width", ZMn.this.Wm.getWidth());
                            jSONObject.put("button_height", ZMn.this.Wm.getHeight());
                        }
                        if (ZMn.this.bwT != null) {
                            int[] iArr2 = new int[2];
                            ZMn.this.bwT.getLocationOnScreen(iArr2);
                            jSONObject.put("ad_x", iArr2[0]);
                            jSONObject.put("ad_y", iArr2[1]);
                            jSONObject.put("width", ZMn.this.bwT.getWidth());
                            jSONObject.put("height", ZMn.this.bwT.getHeight());
                        }
                        jSONObject.put("toolType", p1.getToolType(0));
                        jSONObject.put("deviceId", p1.getDeviceId());
                        jSONObject.put(ShareConstants.FEED_SOURCE_PARAM, p1.getSource());
                        jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.Rct.gb(ZMn.this.ixo, com.bytedance.sdk.openadsdk.core.id.pFY().gb() ? 1 : 2));
                        jSONObject.put("user_behavior_type", ZMn.this.OR ? 1 : 2);
                        jSONObject.put("click_scence", 2);
                        if (ZMn.this.Xia != null) {
                            ZMn.this.Xia.gb(jSONObject);
                        }
                        if (!ZMn.this.fw && !CJb.Czi(bwt)) {
                            if (ZMn.this.Db) {
                                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "rewarded_video", "click", jSONObject);
                            } else {
                                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, "fullscreen_interstitial_ad", "click", jSONObject);
                            }
                            ZMn.this.fw = true;
                        }
                    }
                    return false;
                }
            });
        }
        com.bytedance.sdk.component.id.cHk chk3 = this.YM;
        if (chk3 != null) {
            chk3.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.gb, this.jK, this.sNp) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.ZMn.11
                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                    gq gqVar2 = gqVar;
                    if (gqVar2 != null) {
                        gqVar2.gb(webView, i2);
                    }
                }
            });
        }
        gb(this.YM);
        if (i >= 24) {
            this.YM.setLayerType(1, null);
        }
        this.YM.setBackgroundColor(-1);
        this.YM.setDisplayZoomControls(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.vA.pFY.bWe() && str.endsWith(".mp4");
    }

    public void gb(DownloadListener downloadListener) {
        com.bytedance.sdk.component.id.cHk chk = this.YM;
        if (chk == null || downloadListener == null) {
            return;
        }
        chk.setDownloadListener(downloadListener);
    }

    public void gb(com.bytedance.sdk.component.id.cHk chk) {
        if (chk == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(this.vA.Lb).gb(false).pFY(false).gb(chk.getWebView());
        chk.setUserAgentString(BPf.gb(chk.getWebView(), BuildConfig.VERSION_CODE));
        chk.setMixedContentMode(0);
    }

    public void gb(boolean z, boolean z2) {
        gb(this.gb, z, z2);
    }

    public void gb(nU nUVar, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.vA.yF;
            if (ofk != null) {
                jSONObject.put("multi_ads_show", ofk.iwK().Czi());
            }
            nUVar.gb("endcard_control_event", jSONObject);
            if (z2) {
                if (this.CJb) {
                    return;
                }
                this.VsY = true;
                return;
            }
            this.VsY = false;
        } catch (Exception unused) {
        }
    }

    public void gb(boolean z, int i, String str) {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.Ofk;
        if (jKVar == null) {
            return;
        }
        if (z) {
            jKVar.pFY();
        } else {
            jKVar.gb(i, str);
        }
    }
}
