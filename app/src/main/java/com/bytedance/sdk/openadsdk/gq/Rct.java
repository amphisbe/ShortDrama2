package com.bytedance.sdk.openadsdk.gq;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.model.BPf;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.widget.gb.cHk;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.x.g;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Rct {
    private static final int[] ax = {10, 30, 50, 75, 100};
    private id BPf;
    private int Bn;
    private boolean CJb;
    private volatile long ChH;
    private final AtomicBoolean Czi;
    private String Db;
    private Is Dy;
    private long ED;
    private final AtomicBoolean HMo;
    private volatile long HzY;
    private int Is;
    private final AtomicBoolean LQ;
    private boolean Lb;
    private boolean MW;
    private long OR;
    private final AtomicBoolean Ofk;
    private final AtomicInteger QLD;
    private boolean Rct;
    private WeakReference<WebView> UF;
    private long VsY;
    private int Wm;
    private boolean Xia;
    private com.bytedance.sdk.openadsdk.core.widget.gb.cHk YM;
    private boolean ZMn;
    private long bwT;
    private int cHk;
    private volatile long cP;
    private int eo;
    private com.bytedance.sdk.openadsdk.CJb.Ofk fw;
    public cHk.gb gb;
    private int gq;
    private final AtomicBoolean id;
    private com.bytedance.sdk.openadsdk.gq.gq.jK iwK;
    private long ixo;
    private long jK;
    private final AtomicInteger jnv;
    private String jtD;
    private final Context kf;
    private String lK;
    private final bwT lw;
    private final boolean nU;
    private long oD;
    AtomicBoolean pFY;
    private String pn;
    private long pst;
    private long rpe;
    private String sNp;
    private final AtomicBoolean tR;
    private volatile int td;
    private final AtomicInteger vA;
    private final AtomicBoolean we;
    private volatile long xQf;

    public class gb {
        private gb() {
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i = 0;
            try {
                int iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    i = 100;
                } else if (iIntValue >= 0) {
                    i = iIntValue;
                }
            } catch (Throwable unused) {
            }
            Rct.this.vA.set(i);
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }
    }

    public Rct(bwT bwt, WebView webView, Is is, int i) {
        this(bwt, webView);
        this.Dy = is;
        this.Bn = i;
    }

    private int LQ() {
        WeakReference<WebView> weakReference = this.UF;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null) {
                    if (webBackForwardListCopyBackForwardList.getCurrentIndex() == 0) {
                        return 1;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private boolean id() {
        bwT bwt;
        return this.Lb && (bwt = this.lw) != null && bwt.rpe();
    }

    public void Czi() {
        if (this.oD == 0) {
            this.oD = System.currentTimeMillis();
        }
        this.rpe = System.currentTimeMillis();
        if ("landingpage".equals(this.lK) || "landingpage_endcard".equals(this.lK) || "landingpage_split_screen".equals(this.lK) || "landingpage_direct".equals(this.lK) || "aggregate_page".equals(this.lK)) {
            if (this.tR.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("landingStart", this.lw, this.sNp);
            } else {
                com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("landingContinue", this.lw, this.sNp);
            }
        }
        if (CJb.cHk(this.lw) || CJb.pFY(this.lw)) {
            gb(true, SystemClock.elapsedRealtime());
        }
    }

    public void Ofk() {
        if (("landingpage".equals(this.lK) || "landingpage_endcard".equals(this.lK) || "landingpage_split_screen".equals(this.lK) || "landingpage_direct".equals(this.lK) || "aggregate_page".equals(this.lK) || "landingpage_split_ceiling".equals(this.lK)) && this.cHk == 2) {
            if (this.ixo > 0 || !ax()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - Math.max(this.rpe, this.ixo);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.cHk);
                    jSONObject.put("max_scroll_percent", this.vA.get());
                    jSONObject.put("jump_times", this.jnv.getAndSet(0));
                    jSONObject.put("click_times", this.QLD.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                this.LQ.set(true);
                gb("stay_page", jSONObject, Math.min(jCurrentTimeMillis, 600000L));
                com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("landingPause", this.lw, this.sNp);
            }
        }
    }

    public boolean ax() {
        return this.Lb;
    }

    public void gq() {
        if (id()) {
            this.ChH = SystemClock.elapsedRealtime();
            ax.gb(this.lw, this.jtD);
        }
    }

    public void jK() {
        if (id()) {
            this.cP = SystemClock.elapsedRealtime();
            cHk();
        }
    }

    public com.bytedance.sdk.openadsdk.gq.gq.jK pFY() {
        return this.iwK;
    }

    public void ax(boolean z) {
        this.Lb = z;
    }

    public void cHk() {
        if (id() && this.cP > 0 && this.xQf > 0 && !this.HMo.getAndSet(true)) {
            ax.pFY(this.xQf - this.cP, this.lw, this.jtD, (String) null);
        }
    }

    public Rct pFY(boolean z) {
        this.Xia = z;
        return this;
    }

    public Rct(bwT bwt, WebView webView) {
        this(bwt, webView, false);
    }

    private String ax(String str) {
        return "javascript:".concat(String.valueOf(str));
    }

    public bwT gb() {
        return this.lw;
    }

    public void pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.jtD = str;
    }

    public Rct(bwT bwt, WebView webView, boolean z) {
        this.gq = 0;
        this.jK = -1L;
        this.cHk = 1;
        this.Czi = new AtomicBoolean(false);
        this.Ofk = new AtomicBoolean(false);
        this.id = new AtomicBoolean(false);
        this.LQ = new AtomicBoolean(false);
        this.Is = -1;
        this.CJb = false;
        this.eo = 0;
        this.pFY = new AtomicBoolean(false);
        this.lK = "landingpage";
        this.rpe = 0L;
        this.ixo = 0L;
        this.OR = 0L;
        this.pst = 0L;
        this.oD = 0L;
        this.MW = false;
        this.nU = false;
        this.vA = new AtomicInteger(0);
        this.Xia = false;
        this.Lb = false;
        this.HzY = 0L;
        this.jnv = new AtomicInteger(0);
        this.QLD = new AtomicInteger(0);
        this.we = new AtomicBoolean(false);
        this.td = 0;
        this.Bn = -1;
        this.HMo = new AtomicBoolean(false);
        this.tR = new AtomicBoolean(false);
        Context contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        this.kf = contextGb;
        this.lw = bwt;
        if (webView == null) {
            return;
        }
        this.CJb = z;
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.UF = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (bwt != null && bwt.BbD()) {
            com.bytedance.sdk.openadsdk.core.widget.gb.cHk chk = new com.bytedance.sdk.openadsdk.core.widget.gb.cHk(webView2, bwt, contextGb, this.CJb);
            this.YM = chk;
            this.gb = chk.ax();
        }
        if (bwt != null && bwt.HSF() && com.bytedance.sdk.openadsdk.core.settings.Db.Bt().MIe()) {
            this.BPf = new id(bwt, webView, this.CJb);
        }
        if (webView instanceof com.bytedance.sdk.component.id.jK) {
            this.VsY = ((com.bytedance.sdk.component.id.jK) webView2).gb;
        } else {
            this.VsY = System.currentTimeMillis();
        }
        try {
            PangleNetworkBridge.webviewAddJavascriptInterface(webView2, new gb(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.gb("LandingPageLog", "addJavascriptInterface exception", e);
        }
        if (bwt != null && bwt.SSB() != null) {
            this.jK = bwt.SSB().optLong("page_id", -1L);
        }
        this.sNp = String.valueOf(SystemClock.elapsedRealtime());
    }

    public void gb(boolean z) {
        if (z) {
            this.eo = 1;
        }
    }

    public void gq(boolean z) {
        WeakReference<WebView> weakReference = this.UF;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.gb("LandingPageLog", "removeJavascriptInterface exception", e);
            }
        }
        if (this.Ofk.compareAndSet(false, true)) {
            gb(z, "1");
            if (this.Xia) {
                ax.gb(this.lw, this.lK, System.currentTimeMillis() - this.oD, this.Bn, LQ());
            }
        } else if (this.cHk == 2 && !this.LQ.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.cHk);
                jSONObject.put("max_scroll_percent", this.vA.get());
                jSONObject.put("jump_times", this.jnv.getAndSet(0));
                jSONObject.put("click_times", this.QLD.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            gb("stay_page", jSONObject, 0L);
        }
        if ("landingpage".equals(this.lK) || "landingpage_endcard".equals(this.lK) || "landingpage_split_screen".equals(this.lK) || "landingpage_direct".equals(this.lK) || "aggregate_page".equals(this.lK) || "landingpage_split_ceiling".equals(this.lK)) {
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("landingFinish", this.lw, this.sNp);
        }
    }

    public void gb(Is is) {
        this.Dy = is;
    }

    public void pFY(WebView webView, String str, boolean z) {
        id idVar = this.BPf;
        if (idVar == null || !z) {
            return;
        }
        idVar.gb(webView, str);
    }

    public void gb(long j) {
        this.ixo = j;
    }

    public void gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.gb.cHk chk = this.YM;
        if (chk != null) {
            chk.gb(str);
        }
        id idVar = this.BPf;
        if (idVar != null) {
            idVar.ax(str);
        }
        this.lK = str;
    }

    public void pFY(int i) {
        com.bytedance.sdk.openadsdk.core.widget.gb.cHk chk = this.YM;
        if (chk == null || !this.ZMn) {
            return;
        }
        chk.gb(i);
    }

    public void gb(int i) {
        this.Bn = i;
    }

    public void gb(com.bytedance.sdk.openadsdk.gq.gq.jK jKVar) {
        this.iwK = jKVar;
    }

    public void gb(com.bytedance.sdk.openadsdk.CJb.Ofk ofk) {
        this.fw = ofk;
    }

    public void gb(WebView webView, int i) {
        if (webView == null) {
            return;
        }
        if (this.HzY == 0) {
            this.HzY = SystemClock.elapsedRealtime();
        }
        if (this.OR == 0 && i > 0) {
            this.OR = System.currentTimeMillis();
        } else if (this.pst == 0 && i == 100) {
            this.pst = System.currentTimeMillis();
        }
        if (this.gq != ax.length && ("landingpage".equals(this.lK) || "landingpage_endcard".equals(this.lK) || "landingpage_split_screen".equals(this.lK) || "landingpage_direct".equals(this.lK) || "aggregate_page".equals(this.lK))) {
            int i2 = this.gq;
            while (true) {
                int[] iArr = ax;
                if (i2 >= iArr.length || i < iArr[this.gq]) {
                    break;
                }
                int i3 = i2 + 1;
                this.gq = i3;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j = this.jK;
                    if (j != -1) {
                        jSONObject.put("page_id", j);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i2]);
                } catch (Exception unused) {
                }
                gb("progress_load_finish", jSONObject);
                i2 = i3;
            }
        }
        if (i == 100) {
            gb(false, SystemClock.elapsedRealtime());
            gb(webView.getUrl(), "progress", Math.min(this.pst - this.OR, 600000L));
        }
    }

    private void gb(String str, String str2, long j) {
        if (this.id.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int iIndexOf = str.indexOf(38, 200);
                    int i = 300;
                    if (iIndexOf == -1 || iIndexOf > 300) {
                        iIndexOf = str.indexOf(63);
                    }
                    if (iIndexOf != -1 && iIndexOf <= 300) {
                        i = iIndexOf;
                    }
                    str = str.substring(0, i);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            gb("load_finish_progress", jSONObject, j);
        }
    }

    public void gb(WebView webView, String str, Bitmap bitmap, boolean z, int i) {
        this.ZMn = z;
        this.Wm++;
        com.bytedance.sdk.openadsdk.core.widget.gb.cHk chk = this.YM;
        if (chk != null && z) {
            chk.pFY(str);
            this.YM.pFY();
        }
        id idVar = this.BPf;
        if (idVar != null && z) {
            idVar.gb(str, i);
        }
        WeakReference<WebView> weakReference = this.UF;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView2.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() > this.td) {
                    this.jnv.incrementAndGet();
                }
                this.td = webBackForwardListCopyBackForwardList.getCurrentIndex();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.gb("LandingPageLog", "copyBackForwardList exception", e);
            }
        }
        if (this.HzY == 0) {
            this.HzY = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.iwK;
        if (jKVar != null) {
            jKVar.jK();
        }
        if (this.Czi.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i2 = this.Bn;
                if (i2 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
            gb("load_start", jSONObject);
        }
    }

    public void gb(WebView webView, String str, boolean z) {
        gb(false, SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.core.widget.gb.cHk chk = this.YM;
        if (chk != null && z) {
            chk.gb();
        }
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.iwK;
        if (jKVar != null) {
            jKVar.cHk();
        }
        id idVar = this.BPf;
        if (idVar != null && z) {
            idVar.gb(str);
        }
        if (webView != null && !this.MW && this.Xia) {
            this.MW = true;
            com.bytedance.sdk.component.utils.pn.gb(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.Ofk.compareAndSet(false, true)) {
            if (this.cHk != 3) {
                this.cHk = 2;
            }
            this.rpe = System.currentTimeMillis();
            boolean z2 = this.cHk == 2;
            int iLQ = LQ();
            if (z2) {
                long j = this.pst - this.OR;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, this.Is);
                    jSONObject.put("error_msg", this.Db);
                    jSONObject.put("error_url", this.pn);
                    int i = this.Bn;
                    if (i >= 0) {
                        jSONObject.put("preload_status", i);
                    }
                    jSONObject.put("first_page", iLQ);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.lw.zC());
                    jSONObject.put("preload_h5_type", this.lw.pst());
                } catch (Exception unused) {
                }
                gb(z, "0");
                long jMin = Math.min(j, 600000L);
                gb("load_finish", jSONObject, jMin);
                if (id()) {
                    this.xQf = SystemClock.elapsedRealtime();
                    cHk();
                    ax.gb(this.lw, this.jtD, this.xQf - this.ChH);
                }
                gb(str, "load_finish", jMin);
                Is is = this.Dy;
                if (is != null) {
                    is.gb(iLQ);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, this.Is);
                jSONObject2.put("error_msg", this.Db);
                jSONObject2.put("error_url", this.pn);
                jSONObject2.put("first_page", iLQ);
                int i2 = this.Bn;
                if (i2 >= 0) {
                    jSONObject2.put("preload_status", i2);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.lw.zC());
                jSONObject2.put("preload_h5_type", this.lw.pst());
            } catch (Exception unused2) {
            }
            gb(z, "2");
            gb("load_fail", jSONObject2);
            if (id()) {
                ax.gb(this.lw, this.jtD, SystemClock.elapsedRealtime() - this.ChH, this.Is, this.Db, this.pn);
            }
            if (this.Rct) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                gb("load_fail_main", jSONObject2);
            }
        }
    }

    public void gb(WebView webView, int i, String str, String str2, String str3, boolean z) {
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.iwK;
        if (jKVar != null) {
            jKVar.gb((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith("image")) && this.cHk != 2) {
            this.cHk = 3;
        }
        this.Is = i;
        this.Db = str;
        this.pn = str2;
        this.Rct = z;
    }

    public void gb(com.bytedance.sdk.component.id.cHk chk) {
        int iHMo;
        Bitmap bitmapGb;
        bwT bwt;
        if ((!"landingpage".equals(this.lK) && !"landingpage_endcard".equals(this.lK) && !"landingpage_split_screen".equals(this.lK) && !"landingpage_direct".equals(this.lK) && !"aggregate_page".equals(this.lK)) || (iHMo = com.bytedance.sdk.openadsdk.core.ZMn.gq().HMo()) == 0 || new Random().nextInt(100) + 1 > iHMo || chk == null || chk.getWebView() == null || chk.getVisibility() != 0 || (bitmapGb = Lb.gb(chk)) == null || (bwt = this.lw) == null) {
            return;
        }
        Lb.gb(bwt, this.lK, "landing_page_blank", bitmapGb, chk.getUrl(), this.jK);
    }

    private void gb(String str, JSONObject jSONObject) {
        gb(str, jSONObject, -1L);
    }

    private void gb(final String str, final JSONObject jSONObject, final long j) {
        if (!this.Xia || this.lw == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.fw;
        final int iXia = ofk != null ? ofk.Xia() : -1;
        ax.gb(System.currentTimeMillis(), this.lw, this.lK, str, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.Rct.1
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject2 = null;
                if (jSONObject != null) {
                    try {
                        boolean zPFY = ixo.pFY(Rct.this.lw);
                        int i = 0;
                        jSONObject.put("is_playable", zPFY ? 1 : 0);
                        jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(Rct.this.lw) ? 1 : 0);
                        if (zPFY && ("load_finish".equals(str) || "load_fail".equals(str))) {
                            jSONObject.put("playable_has_show", iXia);
                        }
                        if (com.bytedance.sdk.openadsdk.Db.gb.ax(Rct.this.lw)) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("is_lp_pre_render", Rct.this.eo);
                            jSONObject.put("pag_json_data", jSONObject3.toString());
                        }
                        if ("stay_page".equals(str)) {
                            JSONObject jSONObject4 = jSONObject;
                            if (Rct.this.Wm <= 1) {
                                i = 1;
                            }
                            jSONObject4.put("first_page", i);
                        }
                    } catch (JSONException unused) {
                    }
                    try {
                        JSONObject jSONObject5 = new JSONObject();
                        try {
                            jSONObject5.put("ad_extra_data", jSONObject.toString());
                            long j2 = j;
                            if (j2 > 0) {
                                jSONObject5.put("duration", j2);
                            }
                        } catch (JSONException unused2) {
                        }
                        jSONObject2 = jSONObject5;
                    } catch (JSONException unused3) {
                    }
                }
                String unused4 = Rct.this.lK;
                return jSONObject2;
            }
        });
    }

    public void gb(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.widget.gb.cHk chk = this.YM;
        if (chk != null && this.ZMn) {
            chk.gb(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.HzY != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.QLD.incrementAndGet();
                if (this.we.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.lw.zC());
                } catch (JSONException unused) {
                }
                gb(g.K, jSONObject, Math.max(SystemClock.elapsedRealtime() - this.HzY, 0L));
            }
        }
    }

    public void gb(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.widget.gb.cHk chk = this.YM;
        if (chk != null && z) {
            chk.ax(str);
        }
        id idVar = this.BPf;
        if (idVar == null || !z) {
            return;
        }
        idVar.pFY(str);
    }

    private void gb(boolean z, final String str) {
        if (z) {
            final int iLQ = LQ();
            ax.gb(new com.bytedance.sdk.component.Ofk.Ofk("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.gq.Rct.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.Czi cziED = com.bytedance.sdk.openadsdk.core.ZMn.gq().ED();
                        boolean zGb = Rct.this.gb(cziED, str);
                        if (zGb) {
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.Czi.pFY)) {
                                Rct.this.gb(iLQ, str);
                                return;
                            }
                            if (!TextUtils.isEmpty(cziED.ax) && zGb) {
                                String str2 = cziED.ax;
                                com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
                                pfyAx.pFY(str2);
                                HashMap map = new HashMap();
                                map.put("content-type", "application/json; charset=utf-8");
                                pfyAx.gq(map);
                                pfyAx.gb(9);
                                pfyAx.gb("sendPrefLog");
                                pfyAx.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.gq.Rct.2.1
                                    @Override // com.bytedance.sdk.component.Czi.gb.gb
                                    public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                                    }

                                    @Override // com.bytedance.sdk.component.Czi.gb.gb
                                    public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                                        try {
                                            com.bytedance.sdk.openadsdk.core.settings.Czi.pFY = pfy.gq();
                                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                            Rct.this.gb(iLQ, str);
                                        } catch (Exception e) {
                                            com.bytedance.sdk.component.utils.CJb.gb("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                                        }
                                    }
                                });
                            }
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.CJb.ax(th.getMessage(), new Object[0]);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.Czi.pFY)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.Czi.pFY);
            jSONObject.putOpt("cid", gb().yP());
            jSONObject.putOpt(CreativeInfo.c, gb().yP());
            jSONObject.put("log_extra", gb().Ii());
            iwK.gb(sb, "\"/** adInfo **/\"", jSONObject.toString());
            iwK.gb(sb, "\"/** first_page **/\"", String.valueOf(i));
            iwK.gb(sb, "\"/** ix_to_externalurl **/\"", this.jK != -1 ? "1" : "0");
            iwK.gb(sb, "\"/** preload_status **/\"", this.Bn == 2 ? "2" : "0");
            iwK.gb(sb, "\"/** scene_state **/\"", str);
            iwK.gb(sb, "\"/** web_init_time **/\"", String.valueOf(this.VsY));
            iwK.gb(sb, "\"/** channel_name **/\"", "\"" + gb().GUg() + "\"");
            iwK.gb(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            iwK.gb(sb, "\"/** web_url **/\"", "\"" + gb().zC() + "\"");
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            final String strAx = ax(string);
            WeakReference<WebView> weakReference = this.UF;
            final WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(strAx) || webView == null) {
                return;
            }
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.gq.Rct.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.pn.gb(webView, strAx);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax(th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(com.bytedance.sdk.openadsdk.core.settings.Czi czi, String str) {
        str.getClass();
        switch (str) {
            case "0":
                return czi.gq;
            case "1":
                return czi.jK;
            case "2":
                return czi.cHk;
            default:
                return false;
        }
    }

    public void gb(boolean z, long j) {
        if (z) {
            this.ED = j;
        } else {
            this.bwT = j;
        }
        if (this.ED <= 0 || this.bwT <= 0 || !this.ZMn || !this.pFY.compareAndSet(false, true)) {
            return;
        }
        gb(this.lw, this.lK, this.bwT - this.ED, this.eo);
    }

    public static void gb(final bwT bwt, final String str, final long j, final int i) {
        ax.gb(System.currentTimeMillis(), bwt, str, "lp_feeling_duration", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.gq.Rct.4
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_lp_pre_render", i);
                    jSONObject3.put("meta_pre_render", bwt.DND() ? 1 : 0);
                    BPf bPfEo = bwt.eo();
                    if (bPfEo == null) {
                        bPfEo = new BPf();
                    }
                    jSONObject3.put("pre_render_status", bPfEo.ax());
                    jSONObject3.put("pre_render_use_gecko", bPfEo.pFY());
                    jSONObject3.put("pre_render_add_type", bPfEo.gb());
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }
}
