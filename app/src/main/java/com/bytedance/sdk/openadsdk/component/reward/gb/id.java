package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.CJb.Czi;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.google.logging.type.LogSeverity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id implements Handler.Callback {
    private static final Czi.gb LQ = new Czi.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.1
    };
    private com.bytedance.sdk.openadsdk.core.widget.LQ BPf;

    @NonNull
    private final bwT Db;
    private com.bytedance.sdk.openadsdk.CJb.Ofk ED;
    private volatile boolean Is;
    private boolean Ofk;
    private final Activity Rct;
    private volatile boolean Wm;
    private ZMn ZMn;
    private boolean bwT;
    private HomeWatcherReceiver eo;
    private boolean id;
    private final gb kf;
    private boolean lK;
    private boolean lw;
    private final String pn;
    protected final AtomicBoolean gb = new AtomicBoolean(false);
    private final Handler YM = new Handler(this);
    boolean pFY = false;
    boolean ax = false;
    long gq = 0;
    int jK = 0;
    int cHk = 0;
    int Czi = 0;
    private int fw = 1;
    private boolean CJb = true;
    private final com.bytedance.sdk.openadsdk.Rct.jK rpe = new com.bytedance.sdk.openadsdk.Rct.jK() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.8
        @Override // com.bytedance.sdk.openadsdk.Rct.jK
        public void gb() {
            if (!id.this.kf.Lb.isFinishing() && id.this.kf.pFY.OqW() && ixo.kf(id.this.kf.pFY)) {
                id.this.YM.removeMessages(LogSeverity.EMERGENCY_VALUE);
                id.this.YM.sendMessage(id.gb(1, 0));
            }
        }
    };

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        com.bytedance.sdk.openadsdk.core.widget.LQ lq;
        ZMn zMn;
        int i = message.what;
        if (i == 900) {
            if (!this.Is || !ixo.ZMn(this.kf.pFY)) {
                return true;
            }
            int i2 = message.arg1;
            if (i2 > 0) {
                this.kf.vA.gq(true);
                int iPFY = this.kf.lw.pFY(i2);
                if (iPFY == i2) {
                    this.kf.vA.gb(String.valueOf(i2), null);
                } else if (iPFY > 0) {
                    this.kf.vA.gb(String.valueOf(i2), String.format(com.bytedance.sdk.component.utils.bwT.gb(this.kf.Lb.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(iPFY)));
                } else if (!ixo.Ofk(this.Db) || kf()) {
                    this.kf.BPf.set(true);
                    this.kf.FR.kf();
                } else {
                    this.kf.vA.gb(String.valueOf(i2), com.bytedance.sdk.component.utils.bwT.gb(this.kf.Lb.getApplicationContext(), "tt_reward_screen_skip_tx"));
                    this.kf.vA.jK(true);
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                messageObtain.arg1 = i2 - 1;
                this.YM.sendMessageDelayed(messageObtain, 1000L);
                gq(i2);
            } else {
                if (!ixo.Ofk(this.Db) || (ixo.ED(this.Db) && this.kf.lw.Czi())) {
                    this.kf.vA.gq(false);
                    this.kf.BPf.set(true);
                    this.kf.FR.kf();
                } else {
                    this.kf.vA.ax();
                    this.kf.vA.jK(true);
                }
                if (!this.id) {
                    this.lw = true;
                }
            }
            this.kf.Dy.BPf();
        } else {
            if (i != 800 || ((lq = this.BPf) != null && (!lq.isShown() || this.BPf.gq()))) {
                return true;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i3 = message.arg2;
                if (i3 != 0) {
                    jSONObject.put("remove_loading_page_reason", i3);
                }
                String strRct = ixo.Rct(this.Db);
                gb gbVar = this.kf;
                if (gbVar != null && (zMn = gbVar.MW) != null) {
                    String strLw = zMn.lw();
                    if (!TextUtils.isEmpty(strLw)) {
                        strRct = strLw;
                    }
                }
                jSONObject.put("playable_url", strRct);
                com.bytedance.sdk.openadsdk.core.widget.LQ lq2 = this.BPf;
                displayDuration = lq2 != null ? lq2.getDisplayDuration() : 0L;
                jSONObject.put("duration", displayDuration);
            } catch (JSONException e) {
                CJb.gb("TTAD.RFPM", "handleMessage json error", e);
            }
            long j = displayDuration;
            gb gbVar2 = this.kf;
            com.bytedance.sdk.openadsdk.gq.ax.gb(gbVar2.pFY, gbVar2.jK, "remove_loading_page", jSONObject, j);
            this.YM.removeMessages(LogSeverity.EMERGENCY_VALUE);
            if (!this.Rct.isFinishing()) {
                this.kf.lw.jK();
            }
        }
        return true;
    }

    private boolean ED() {
        if (this.BPf == null) {
            return false;
        }
        if (this.Db.OqW() && ixo.ZMn(this.Db)) {
            this.BPf.pFY(this.Db, this.fw);
            return true;
        }
        this.BPf.ax();
        return false;
    }

    private void eo() {
        if (this.Ofk) {
            this.BPf = (com.bytedance.sdk.openadsdk.core.widget.LQ) this.kf.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.ZBj);
        }
    }

    public void Czi() {
        if (this.Ofk && !this.BPf.isShown()) {
            com.bytedance.sdk.openadsdk.core.widget.LQ lq = this.BPf;
            if (lq != null) {
                lq.pFY(this.Db, this.fw);
                this.BPf.setProgress(this.kf.MW.LQ() != null ? this.kf.MW.LQ().getProgress() : 0);
            }
            com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
            if (ofk != null) {
                ofk.pst();
            }
        }
    }

    public void Db() {
        if (this.Ofk) {
            this.YM.removeMessages(900);
            this.YM.removeMessages(600);
        }
    }

    public void Is() {
        if (this.Ofk && this.ED != null && Lb.gq(this.kf.MW.LQ())) {
            this.ED.ax(true);
        }
    }

    public int LQ() {
        return this.jK;
    }

    public boolean Ofk() {
        return this.Is;
    }

    public void Rct() {
        if (this.Ofk) {
            com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
            if (ofk != null) {
                ofk.ax(false);
            }
            this.YM.removeMessages(900);
        }
    }

    public boolean YM() {
        return this.lw;
    }

    public boolean ZMn() {
        com.bytedance.sdk.openadsdk.core.widget.LQ lq = this.BPf;
        return lq != null && lq.isShown();
    }

    public void ax() {
        if (this.Ofk && !this.lK) {
            this.lK = true;
            ax(false);
            gb(this.Rct.getApplicationContext());
            com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
            if (ofk != null) {
                ofk.UF();
            }
            this.YM.removeCallbacksAndMessages(null);
        }
    }

    public void cHk() {
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk;
        com.bytedance.sdk.openadsdk.utils.pn pnVar;
        if (this.Ofk) {
            if (!ixo.Ofk(this.Db) && this.BPf.isShown() && (pnVar = this.kf.Kj) != null) {
                pnVar.gb(id() * 1000);
            }
            if (ixo.fw(this.Db) && this.BPf.isShown()) {
                gb gbVar = this.kf;
                gbVar.UF.pFY(gbVar.FR);
            }
            com.bytedance.sdk.openadsdk.core.widget.LQ lq = this.BPf;
            if (lq != null) {
                lq.ax();
            }
            if (this.gb.getAndSet(true)) {
                return;
            }
            if (this.kf.MW.Xia() && (ofk = this.ED) != null) {
                ofk.gb(1);
            }
            if (ixo.Czi(this.Db) && ixo.ED(this.Db)) {
                ZMn zMn = this.kf.MW;
                if (zMn == null || zMn.Xia()) {
                    gb gbVar2 = this.kf;
                    gbVar2.UF.gb(gbVar2.FR);
                    return;
                }
                int i = !this.kf.MW.fw() ? 2 : 3;
                com.bytedance.sdk.openadsdk.CJb.Ofk ofk2 = this.ED;
                if (ofk2 != null) {
                    ofk2.gb(i);
                }
                if (ixo.ZMn(this.kf.pFY)) {
                    gb gbVar3 = this.kf;
                    int i2 = gbVar3.cHk;
                    bwT bwt = gbVar3.pFY;
                    gb(i2, bwt, bwt.BQT());
                    jK();
                    this.kf.Dy.YM();
                }
                this.kf.UF.gb(false);
                this.kf.MW.UF();
                this.Wm = true;
                this.kf.vA.ax(false);
                this.kf.lw.jK(true);
                this.kf.td = true;
                if (ixo.fw(this.Db)) {
                    this.YM.removeMessages(900);
                    this.kf.vA.gq(false);
                    rpe rpeVar = this.kf.jnv;
                    if (rpeVar != null) {
                        rpeVar.removeMessages(1);
                        this.kf.jnv.sendEmptyMessageDelayed(600, 1000L);
                    }
                }
                com.bytedance.sdk.openadsdk.CJb.Ofk ofk3 = this.ED;
                if (ofk3 != null) {
                    ofk3.ax(true);
                }
            }
        }
    }

    public com.bytedance.sdk.openadsdk.CJb.Ofk fw() {
        return this.ED;
    }

    public void gq() {
        if (this.Ofk) {
            try {
                HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
                this.eo = homeWatcherReceiver;
                homeWatcherReceiver.gb(new HomeWatcherReceiver.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.7
                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.gb
                    public void gb() {
                        id.this.ax = true;
                    }

                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.gb
                    public void pFY() {
                        id.this.ax = true;
                    }
                });
                this.Rct.getApplicationContext().registerReceiver(this.eo, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable unused) {
            }
        }
    }

    public int id() {
        return this.cHk;
    }

    public void jK() {
        if (this.Ofk && this.gq <= 0) {
            this.gq = System.currentTimeMillis();
            Handler handler = this.YM;
            handler.sendMessage(handler.obtainMessage(900, id(), 0));
            ax(true);
        }
    }

    public boolean kf() {
        return this.Wm;
    }

    public void pFY() {
        if (this.Ofk && !this.gb.getAndSet(true)) {
            this.ZMn.vA();
            if (ixo.Ofk(this.Db)) {
                this.ZMn.Czi();
            }
        }
    }

    public com.bytedance.sdk.openadsdk.Rct.jK pn() {
        return this.rpe;
    }

    public id(gb gbVar) {
        this.Ofk = true;
        this.kf = gbVar;
        this.Rct = gbVar.Lb;
        this.pn = gbVar.jK;
        bwT bwt = gbVar.pFY;
        this.Db = bwt;
        this.Ofk = ixo.Czi(bwt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static com.bytedance.sdk.openadsdk.CJb.gq CJb() {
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

    private String bwT() {
        String strGb;
        String str;
        String strBwT = com.bytedance.sdk.openadsdk.core.ZMn.gq().bwT();
        if (!TextUtils.isEmpty(strBwT) && this.Db.pqc() != null) {
            String strPFY = this.Db.pqc().pFY();
            double dGq = this.Db.pqc().gq();
            int iJK = this.Db.pqc().jK();
            if (this.Db.SMs() != null && !TextUtils.isEmpty(this.Db.SMs().gb())) {
                strGb = this.Db.SMs().gb();
            } else {
                strGb = "";
            }
            String strYP = this.Db.yP();
            String strAx = this.Db.pqc().ax();
            String strGb2 = this.Db.pqc().gb();
            String strPFY2 = this.Db.pqc().pFY();
            String strAqy = this.Db.Aqy();
            StringBuilder sb = new StringBuilder();
            sb.append("appname=");
            sb.append(URLEncoder.encode(strPFY));
            sb.append("&stars=");
            sb.append(dGq);
            sb.append("&comments=");
            sb.append(iJK);
            sb.append("&icon=");
            sb.append(URLEncoder.encode(strGb));
            sb.append("&downloading=true&id=");
            sb.append(URLEncoder.encode(strYP));
            sb.append("&packageName=");
            sb.append(URLEncoder.encode(strAx));
            sb.append("&downloadUrl=");
            sb.append(URLEncoder.encode(strGb2));
            sb.append("&name=");
            sb.append(URLEncoder.encode(strPFY2));
            sb.append("&orientation=");
            if (this.fw == 1) {
                str = TJAdUnitConstants.String.PORTRAIT;
            } else {
                str = TJAdUnitConstants.String.LANDSCAPE;
            }
            sb.append(str);
            sb.append("&apptitle=");
            sb.append(URLEncoder.encode(strAqy));
            return strBwT + "?" + ((Object) sb);
        }
        return strBwT;
    }

    public static Message gb(int i, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = LogSeverity.EMERGENCY_VALUE;
        messageObtain.arg1 = i;
        if (i == 3) {
            messageObtain.arg2 = i2;
        }
        return messageObtain;
    }

    public void gb(int i) {
        if (this.Ofk) {
            if (i == 5) {
                this.id = true;
                if (ixo.ED(this.Db)) {
                    this.YM.removeMessages(900);
                    this.kf.jnv.sendEmptyMessage(600);
                }
            }
            this.YM.sendMessage(gb(i, 0));
        }
    }

    public void gq(int i) {
        this.jK = i - 1;
    }

    public void jK(int i) {
        this.jK = i;
    }

    public void pFY(boolean z) {
        if (this.Ofk) {
            if (z) {
                try {
                    if (!TextUtils.isEmpty(this.ZMn.lw()) && this.ZMn.bwT() != 0) {
                        com.bytedance.sdk.openadsdk.kf.ax.gb().gb(this.ZMn.lw(), this.ZMn.bwT(), this.ZMn.Wm());
                    }
                } catch (Throwable unused) {
                }
            }
            if (z) {
                try {
                    if (TextUtils.isEmpty(this.ZMn.lw())) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.kf.ax.gb().pFY(this.ZMn.lw());
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void gq(boolean z) {
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk;
        if (this.Ofk && (ofk = this.ED) != null) {
            ofk.ax(z);
        }
    }

    public void jK(boolean z) {
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk;
        if (this.Ofk && (ofk = this.ED) != null) {
            ofk.gb(z);
        }
    }

    public void ax(boolean z) {
        if (this.Ofk) {
            this.Is = z;
            if (z) {
                return;
            }
            this.YM.removeMessages(900);
        }
    }

    public void pFY(int i) {
        com.bytedance.sdk.openadsdk.core.widget.LQ lq;
        if (this.Ofk && (lq = this.BPf) != null) {
            lq.setProgress(i);
        }
    }

    public int ax(int i) {
        return this.Czi - (this.cHk - i);
    }

    public void gb() {
        if (this.Ofk && !this.bwT) {
            this.bwT = true;
            gb gbVar = this.kf;
            this.ZMn = gbVar.MW;
            this.fw = gbVar.xQf;
            eo();
            if (ED() && ixo.ZMn(this.Db) && ixo.kf(this.Db)) {
                Handler handler = this.YM;
                handler.sendMessageDelayed(handler.obtainMessage(LogSeverity.EMERGENCY_VALUE, 2, ixo.gb(2)), ixo.BPf(this.Db) * 1000);
            }
        }
    }

    public void ax(String str) {
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
        if (ofk == null || !this.Ofk) {
            return;
        }
        ofk.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(this.Db));
        this.ED.Ofk(str);
    }

    public void pFY(String str) {
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
        if (ofk != null) {
            if (!this.Ofk) {
                return;
            }
            ofk.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(this.Db));
            this.ED.id(str);
        }
        if (kf()) {
            this.kf.MW.jK(true);
            this.kf.oD.gb(true);
            this.kf.td = true;
        }
    }

    public void gb(final com.bytedance.sdk.openadsdk.Rct.cHk chk, boolean z) {
        com.bytedance.sdk.openadsdk.kf.pFY pfy;
        com.bytedance.sdk.component.gb.ZMn zMnPFY;
        com.bytedance.sdk.openadsdk.CJb.Ofk ofkJK;
        if (this.Ofk && ixo.Czi(this.Db) && this.kf.QLD) {
            if (com.bytedance.sdk.openadsdk.core.id.pFY().fw()) {
                com.bytedance.sdk.openadsdk.CJb.Czi.gb(LQ);
            }
            com.bytedance.sdk.openadsdk.CJb.gb gbVar = new com.bytedance.sdk.openadsdk.CJb.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.2
                @Override // com.bytedance.sdk.openadsdk.CJb.gb
                public void gb(int i, String str) {
                    super.gb(i, str);
                    if (id.this.BPf == null || !id.this.BPf.isShown()) {
                        return;
                    }
                    id.this.YM.sendMessage(id.gb(3, ixo.gb(i)));
                }

                @Override // com.bytedance.sdk.openadsdk.CJb.gb
                public void pFY() {
                    id.this.kf.MW.Rct().ax(true);
                    com.bytedance.sdk.openadsdk.Rct.cHk chk2 = chk;
                    if (chk2 != null) {
                        chk2.gb();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.CJb.gb
                public com.bytedance.sdk.openadsdk.CJb.gq gb() {
                    return id.CJb();
                }

                @Override // com.bytedance.sdk.openadsdk.CJb.gb
                public void gb(JSONObject jSONObject) {
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(id.this.Db, id.this.pn, "playable_track", jSONObject);
                }
            };
            com.bytedance.sdk.openadsdk.CJb.ax axVar = new com.bytedance.sdk.openadsdk.CJb.ax() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.3
                @Override // com.bytedance.sdk.openadsdk.CJb.ax
                public void gb(String str, JSONObject jSONObject) {
                    id.this.kf.MW.Rct().gb(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", this.Db.yP());
                jSONObject.put("log_extra", this.Db.Ii());
                ofkJK = com.bytedance.sdk.openadsdk.CJb.Ofk.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), this.kf.MW.LQ().getWebView(), axVar, gbVar).Czi(this.kf.MW.lw()).jK(com.bytedance.sdk.openadsdk.common.pFY.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb())).gb(com.bytedance.sdk.openadsdk.common.pFY.gb()).ax(jSONObject).gb("sdkEdition", com.bytedance.sdk.openadsdk.common.pFY.ax()).pFY(com.bytedance.sdk.openadsdk.common.pFY.jK()).gq(com.bytedance.sdk.openadsdk.common.pFY.gq()).gq(false).gb(z).gb(ixo.BPf(this.Db)).pFY(ixo.BPf(this.Db)).jK(ixo.ZMn(this.Db));
                this.ED = ofkJK;
            } catch (Exception unused) {
                if (this.ED == null) {
                    pfy = new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.4
                        @Override // com.bytedance.sdk.openadsdk.kf.pFY
                        public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("PlayablePlugin_init").pFY(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.ED == null) {
                    com.bytedance.sdk.openadsdk.kf.ax.gb("PlayablePlugin_init", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.4
                        @Override // com.bytedance.sdk.openadsdk.kf.pFY
                        public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("PlayablePlugin_init").pFY(jSONObject2.toString());
                        }
                    });
                }
                throw th;
            }
            if (ofkJK == null) {
                pfy = new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.4
                    @Override // com.bytedance.sdk.openadsdk.kf.pFY
                    public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("PlayablePlugin_is_null", true);
                        return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("PlayablePlugin_init").pFY(jSONObject2.toString());
                    }
                };
                com.bytedance.sdk.openadsdk.kf.ax.gb("PlayablePlugin_init", false, pfy);
            }
            if (this.ED != null && !TextUtils.isEmpty(ixo.Is(this.Db))) {
                this.ED.ax(ixo.Is(this.Db));
            }
            com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
            if (ofk != null) {
                Set<String> setIs = ofk.Is();
                final WeakReference weakReference = new WeakReference(this.ED);
                for (String str : setIs) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (zMnPFY = this.kf.MW.Rct().pFY()) != null) {
                        zMnPFY.gb(str, new com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.5
                            @Override // com.bytedance.sdk.component.gb.jK
                            public JSONObject gb(@NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.gb.cHk chk2) {
                                try {
                                    com.bytedance.sdk.openadsdk.CJb.Ofk ofk2 = (com.bytedance.sdk.openadsdk.CJb.Ofk) weakReference.get();
                                    if (ofk2 == null) {
                                        return null;
                                    }
                                    return ofk2.gq(gb(), jSONObject2);
                                } catch (Throwable unused2) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public void cHk(boolean z) {
        if (this.Ofk && z && !this.kf.lw.Czi()) {
            com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
            if (ofk != null) {
                ofk.gb(1);
            }
            boolean zZMn = ixo.ZMn(this.Db);
            if ((zZMn || ixo.ED(this.Db)) && this.Db.OqW() && !ixo.kf(this.Db)) {
                Handler handler = this.YM;
                handler.sendMessageDelayed(handler.obtainMessage(LogSeverity.EMERGENCY_VALUE, 0, 0), 1000L);
            }
            if (zZMn) {
                this.kf.lw.Ofk();
                this.kf.MW.pFY(true);
                this.kf.MW.ax(true);
                com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), this.kf.pFY, this.pn, "py_loading_success");
            }
        }
    }

    public void gb(DownloadListener downloadListener) {
        com.bytedance.sdk.component.id.cHk chkIs;
        if (this.Ofk && (chkIs = this.ZMn.Is()) != null) {
            String strBwT = bwT();
            if (TextUtils.isEmpty(strBwT)) {
                return;
            }
            chkIs.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.gb.jK(this.Rct, this.ZMn.Db(), this.Db.yP(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.id.6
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
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/id$6;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
                    BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i, str, str2);
                    safedk_id$6_onReceivedError_6fcdc151e59ee631203c5fc067556b4d(webView, i, str, str2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/id$6;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
                    BrandSafetyUtils.onWebViewReceivedError(h.u, webView, webResourceRequest, webResourceError);
                    safedk_id$6_onReceivedError_c1c75fd011f247a45ec288b774ae5e5b(webView, webResourceRequest, webResourceError);
                }

                public void safedk_id$6_onReceivedError_c1c75fd011f247a45ec288b774ae5e5b(WebView p0, WebResourceRequest p1, WebResourceError p2) {
                    super.onReceivedError(p0, p1, p2);
                    id.this.CJb = false;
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
                public void onPageFinished(WebView webView, String str) {
                    if (id.this.CJb) {
                        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), id.this.Db, id.this.pn, "loading_h5_success");
                    }
                    super.onPageFinished(webView, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    id.this.CJb = false;
                }

                public void safedk_id$6_onReceivedError_6fcdc151e59ee631203c5fc067556b4d(WebView p0, int p1, String p2, String p3) {
                    super.onReceivedError(p0, p1, p2, p3);
                    id.this.CJb = false;
                }
            });
            chkIs.a_(strBwT);
            chkIs.setDisplayZoomControls(false);
            chkIs.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.ZMn.Db(), this.ZMn.pn()));
            chkIs.setDownloadListener(downloadListener);
        }
    }

    public void gb(boolean z) {
        if (this.Ofk && z) {
            this.ZMn.LQ().setDomStorageEnabled(true);
        }
    }

    private void gb(Context context) {
        if (this.Ofk) {
            try {
                this.eo.gb(null);
                context.getApplicationContext().unregisterReceiver(this.eo);
            } catch (Throwable unused) {
            }
        }
    }

    public void gb(String str) {
        if (this.Ofk && this.ax) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", System.currentTimeMillis() - this.gq);
            } catch (JSONException e) {
                CJb.gb("TTAD.RFPM", "sendPlayableEvent error", e);
            }
            com.bytedance.sdk.openadsdk.gq.ax.pFY(this.Db, this.pn, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.ax = false;
            }
        }
    }

    public void gb(JSONObject jSONObject) {
        if (this.Ofk && jSONObject != null) {
            try {
                jSONObject.put("duration", System.currentTimeMillis() - this.gq);
            } catch (JSONException e) {
                CJb.gb("TTAD.RFPM", "endShow json error", e);
            }
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.jK jKVar) {
        com.bytedance.sdk.openadsdk.core.widget.LQ lq;
        if (!this.Ofk || (lq = this.BPf) == null || lq.getDownloadButton() == null) {
            return;
        }
        if (ixo.ZMn(this.Db) || ixo.ED(this.Db)) {
            this.BPf.getDownloadButton().setOnClickListener(jKVar);
            this.BPf.getDownloadButton().setOnTouchListener(jKVar);
        }
    }

    public void gb(int i, bwT bwt, boolean z) {
        if (this.Ofk && bwt != null) {
            this.cHk = bwt.cTe();
            this.Czi = com.bytedance.sdk.openadsdk.core.ZMn.gq().gb(String.valueOf(i), z);
        }
    }

    public void gb(int i, String str, String str2) {
        if (this.Ofk) {
            try {
                com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
                if (ofk != null) {
                    ofk.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(this.Db));
                    this.ED.gb(i, str, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void gb(boolean z, String str, int i) {
        if (this.Ofk) {
            try {
                com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.ED;
                if (ofk != null) {
                    ofk.cHk(com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(this.Db));
                    this.ED.gb(z, str, i);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void gb(long j) {
        if (this.Ofk) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = LQ();
            this.YM.sendMessageDelayed(messageObtain, j);
        }
    }
}
