package com.bytedance.sdk.openadsdk.mediation.ax;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.cHk;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax implements Comparable<ax> {
    private String Ah;
    private String BPf;
    private String CJb;
    private boolean Czi;
    private int Dy;
    private String ED;
    private String HMo;
    private int HzY;
    private double Is;
    private double LQ;
    private int MW;
    private boolean OR;
    private String Ofk;
    private String QLD;
    private View TXb;
    private String UF;
    private volatile boolean VsY;
    private String YM;
    private int ZMn;
    private int bwT;
    private int cHk;
    private String cP;
    private String eo;
    private int fw;
    protected cHk gb;
    private double gq;
    private String id;
    private double iwK;
    private boolean ixo;
    private double jK;
    private int jnv;
    private boolean jtD;
    private String nU;
    private boolean oD;
    private boolean pst;
    private String sNp;
    private long tR;
    private int td;
    private PAGMBaseAd vA;
    private String we;
    private String xQf;
    private List<String> ax = new ArrayList();
    private int Rct = 1;
    private int Db = 1;
    private int pn = 1;
    private int kf = 1;
    private volatile boolean Wm = false;
    private volatile boolean lw = false;
    private volatile boolean lK = false;
    private volatile boolean rpe = false;
    private final AtomicBoolean Xia = new AtomicBoolean(false);
    private int Lb = 0;
    private String Bn = "1";
    private double ChH = 1.0d;
    private Map<String, Object> sF = new HashMap();
    private Map<String, Object> Cp = new HashMap();
    private final long pFY = SystemClock.elapsedRealtime();

    public boolean Ah() {
        return false;
    }

    public String Czi() {
        return this.ED;
    }

    public String Db() {
        return this.Ah;
    }

    public void FR() {
        this.gb = null;
    }

    public int Is() {
        return this.fw;
    }

    public boolean LQ() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.isAdnPreload();
        }
        return false;
    }

    public String Ofk() {
        return this.BPf;
    }

    public int Rct() {
        return this.ZMn;
    }

    public boolean TXb() {
        return false;
    }

    public View VsY() {
        return null;
    }

    public final long YM() {
        return this.tR;
    }

    public Map<String, Object> ZMn() {
        return this.Cp;
    }

    public boolean ax() {
        if (this.lw) {
            return true;
        }
        this.lw = true;
        return false;
    }

    public String cHk() {
        return this.eo;
    }

    public String fw() {
        return this.Bn;
    }

    public PAGMBaseAd gb() {
        return this.vA;
    }

    public boolean gq() {
        if (this.lK) {
            return true;
        }
        this.lK = true;
        return false;
    }

    public String id() {
        return this.CJb;
    }

    public int jK() {
        return this.bwT;
    }

    public boolean kf() {
        return this.VsY;
    }

    public boolean pFY() {
        if (this.Wm) {
            return true;
        }
        this.Wm = true;
        return false;
    }

    public String pn() {
        return this.sNp;
    }

    public String BPf() {
        return this.xQf;
    }

    public String Bn() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        return pAGMBaseAd != null ? ((PAGMNativeAd) pAGMBaseAd).getIconUrl() : "";
    }

    public String CJb() {
        return this.HMo;
    }

    public String ChH() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        return pAGMBaseAd != null ? ((PAGMNativeAd) pAGMBaseAd).getActionText() : "";
    }

    public void Cp() {
        try {
            PAGMBaseAd pAGMBaseAd = this.vA;
            if (pAGMBaseAd != null) {
                ((PAGMNativeAd) pAGMBaseAd).unregisterView();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK(PAGMUserInfoForSegment.TAG, "unregisterView", th.getMessage());
        }
    }

    public int Czi(String str) {
        return TextUtils.equals(str, this.YM) ? this.kf : this.Db;
    }

    public void Db(String str) {
        this.cP = str;
    }

    public boolean Dy() {
        return this.jnv == 3;
    }

    public boolean ED() {
        return this.Czi;
    }

    public String HMo() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        return pAGMBaseAd != null ? ((PAGMNativeAd) pAGMBaseAd).getAdDescription() : "";
    }

    public boolean HzY() {
        return this.jnv == 0;
    }

    public void Is(String str) {
        this.xQf = str;
    }

    public double JCb() {
        return this.iwK;
    }

    public View KiD() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        if (pAGMBaseAd != null) {
            return ((PAGMNativeAd) pAGMBaseAd).getMediaView();
        }
        return null;
    }

    public Map<String, Object> Kj() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        return pAGMBaseAd != null ? pAGMBaseAd.getMediaExtraInfo() : new HashMap();
    }

    public boolean Lb() {
        return this.jnv == 1;
    }

    public int MIe() {
        return this.Lb;
    }

    public double MW() {
        return this.Is;
    }

    public String OR() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        return pAGMBaseAd != null ? pAGMBaseAd.getSubAdnName() : "";
    }

    public void Ofk(String str) {
        this.Ah = str;
    }

    public int QLD() {
        return this.jnv;
    }

    public void Rct(String str) {
        this.HMo = str;
    }

    public boolean UF() {
        return this.jnv == 2;
    }

    public boolean WM() {
        return this.OR;
    }

    public int Wm() {
        return this.td;
    }

    public boolean Xia() {
        int i = this.jnv;
        return i == 0 || i == 100 || (i == 1 && !this.pst);
    }

    public final boolean YM(String str) {
        PAGMBaseAd.AdIsReadyStatus adIsReadyStatusJtD = jtD();
        return adIsReadyStatusJtD == PAGMBaseAd.AdIsReadyStatus.ADN_NO_READY_API ? !com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(str, this) : adIsReadyStatusJtD == PAGMBaseAd.AdIsReadyStatus.AD_IS_READY;
    }

    public void ZMn(String str) {
        this.nU = str;
    }

    public int bwT() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        return (pAGMBaseAd == null || !((PAGMNativeAd) pAGMBaseAd).isVideo()) ? 1 : 5;
    }

    public int cHk(String str) {
        return TextUtils.equals(str, this.YM) ? this.pn : this.Rct;
    }

    public int cP() {
        return this.cHk;
    }

    public String eo() {
        return this.cP;
    }

    public String fOT() {
        return String.valueOf(this.MW);
    }

    public void fw(String str) {
        this.UF = str;
    }

    public String gX() {
        return this.UF;
    }

    public void gb(int i) {
        this.bwT = i;
    }

    public void id(String str) {
        this.Bn = str;
    }

    public boolean iwK() {
        return this.jnv == 1 && !this.pst && this.oD;
    }

    public void jK(String str) {
        this.YM = str;
    }

    public boolean jnv() {
        return this.jnv == 100;
    }

    public PAGMBaseAd.AdIsReadyStatus jtD() {
        try {
            PAGMBaseAd pAGMBaseAd = this.vA;
            if (pAGMBaseAd != null) {
                return pAGMBaseAd.isReadyStatus();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK(PAGMUserInfoForSegment.TAG, "isReadyStatus", th.getMessage());
        }
        return PAGMBaseAd.AdIsReadyStatus.ADN_NO_READY_API;
    }

    public void kf(String str) {
        this.we = str;
    }

    public String lK() {
        return this.Ofk;
    }

    public String lm() {
        if (this.oD) {
            return AdError.UNDEFINED_DOMAIN;
        }
        int i = this.jnv;
        return i == 0 ? "publisher_defined" : (i == 1 || i == 2) ? "exact" : AdError.UNDEFINED_DOMAIN;
    }

    public String lw() {
        return this.we;
    }

    public double oD() {
        return this.LQ;
    }

    public void pn(String str) {
        this.QLD = str;
    }

    public JSONObject pst() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getAdnEventExtra();
        }
        return null;
    }

    public String rpe() {
        return this.id;
    }

    public boolean sF() {
        return this.jtD;
    }

    public String sNp() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getReqId();
        }
        return null;
    }

    public View tR() {
        PAGMBaseAd pAGMBaseAd;
        if (this.TXb == null && (pAGMBaseAd = this.vA) != null) {
            this.TXb = ((PAGMNativeAd) pAGMBaseAd).getAdLogoView();
        }
        View view = this.TXb;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.TXb);
            }
        }
        return this.TXb;
    }

    public int td() {
        return this.HzY;
    }

    public boolean wQM() {
        return this.ixo;
    }

    public int we() {
        return this.Dy;
    }

    public String xQf() {
        PAGMBaseAd pAGMBaseAd = this.vA;
        return pAGMBaseAd != null ? ((PAGMNativeAd) pAGMBaseAd).getTitle() : "";
    }

    public String yF() {
        return this.nU;
    }

    public ax(PAGMBaseAd pAGMBaseAd) {
        this.vA = pAGMBaseAd;
    }

    public void Db(int i) {
        this.MW = i;
    }

    public void Is(int i) {
        this.Dy = i;
    }

    public void LQ(String str) {
        try {
            double d = Double.parseDouble(str);
            this.ChH = d;
            if (d <= 0.0d) {
                this.ChH = 1.0d;
            }
        } catch (Throwable unused) {
            this.ChH = 1.0d;
        }
    }

    public void Ofk(int i) {
        this.td = i;
    }

    public void Rct(int i) {
        this.HzY = i;
    }

    public void ax(String str) {
        this.BPf = str;
    }

    public void gb(String str) {
        this.eo = str;
    }

    public void gq(String str) {
        this.CJb = str;
    }

    public void id(int i) {
        this.cHk = i;
    }

    public double ixo() {
        if (UF()) {
            if (oD() < 0.0d) {
                return 0.0d;
            }
            return oD();
        }
        if (Lb()) {
            PAGMBaseAd pAGMBaseAd = this.vA;
            if (pAGMBaseAd != null) {
                this.jK = pAGMBaseAd.getClientBiddingCpm();
            }
            double d = this.jK;
            if (d > 0.0d) {
                return d * Double.valueOf(this.Bn).doubleValue() * this.ChH;
            }
            this.Lb = 1;
            return this.iwK * Double.valueOf(this.Bn).doubleValue() * this.ChH;
        }
        if (Dy()) {
            return this.gq * Double.valueOf(this.Bn).doubleValue() * this.ChH;
        }
        return this.gq;
    }

    public void jK(int i) {
        this.kf = i;
    }

    public String nU() {
        if (UF()) {
            if (oD() < 0.0d) {
                return "-1";
            }
            return String.valueOf(oD());
        }
        return String.valueOf(ixo());
    }

    public void pFY(String str) {
        this.ED = str;
    }

    public String vA() {
        if (UF()) {
            if (MW() < 0.0d) {
                return "-1";
            }
            return String.valueOf(MW());
        }
        return String.valueOf(ixo());
    }

    public void ax(int i) {
        this.ZMn = i;
    }

    public void gb(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.sF.put(str, obj);
    }

    public void gq(int i) {
        this.pn = i;
    }

    public void jK(boolean z) {
        this.pst = z;
    }

    public void pFY(int i) {
        this.fw = i;
    }

    public void Czi(int i) {
        this.Db = i;
    }

    public void ax(double d) {
        this.Is = d;
    }

    public void cHk(int i) {
        this.Rct = i;
    }

    public void gq(boolean z) {
        this.OR = z;
    }

    public void pFY(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.Cp.put(str, obj);
    }

    public void LQ(int i) {
        this.jnv = i;
    }

    public void ax(boolean z) {
        this.ixo = z;
    }

    public void cHk(boolean z) {
        this.oD = z;
    }

    public void gb(boolean z) {
        this.VsY = z;
    }

    public void gq(double d) {
        this.iwK = d;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, boolean z, boolean z2, boolean z3) {
        if (this.Xia.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this, axVar, SystemClock.elapsedRealtime() - this.pFY, z, z2, z3);
    }

    public void pFY(double d) {
        this.LQ = d;
    }

    public void pFY(boolean z) {
        this.jtD = z;
    }

    public final void gb(long j) {
        if (this.tR == 0) {
            this.tR = j;
        }
    }

    public void gb(double d) {
        this.gq = d;
    }

    public void gb(@NonNull PAGMViewBinder pAGMViewBinder, @NonNull List<View> list) {
        try {
            PAGMBaseAd pAGMBaseAd = this.vA;
            if (pAGMBaseAd != null) {
                ((PAGMNativeAd) pAGMBaseAd).registerViewForInteraction(pAGMViewBinder, list);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK(PAGMUserInfoForSegment.TAG, "registerViewForInteraction", th.getMessage());
        }
    }

    public void gb(@NonNull Context context, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, PAGMViewBinder pAGMViewBinder) {
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
        gb(pAGMViewBinder, list);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(ax axVar) {
        if (axVar == null || this.HzY > axVar.td()) {
            return 1;
        }
        if (this.HzY < axVar.td()) {
            return -1;
        }
        if (this.Dy > axVar.we()) {
            return 1;
        }
        return this.Dy < axVar.we() ? -1 : 0;
    }
}
