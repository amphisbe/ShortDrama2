package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.google.android.gms.ads.AdError;
import java.math.BigDecimal;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb implements Comparable<gb> {
    private com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is Czi;
    private int Is;
    private long LQ;
    private boolean Ofk;
    private final String ax;
    private double cHk;
    private final pFY gb;
    private double gq;
    private boolean id;
    private double jK;
    private PAGMBaseAd pFY;

    public gb(Is is, pFY pfy) {
        this.gq = 0.0d;
        this.Ofk = false;
        this.id = false;
        this.LQ = 0L;
        this.Is = 0;
        this.gb = pfy;
        try {
            this.gq = Double.valueOf(pfy.jK()).doubleValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "price cast error", th);
        }
        this.ax = is.cHk();
    }

    public boolean ax() {
        PAGMBaseAd pAGMBaseAd = this.pFY;
        if (pAGMBaseAd == null || this.id) {
            return false;
        }
        PAGMBaseAd.AdIsReadyStatus adIsReadyStatusIsReadyStatus = pAGMBaseAd.isReadyStatus();
        return adIsReadyStatusIsReadyStatus == PAGMBaseAd.AdIsReadyStatus.ADN_NO_READY_API ? SystemClock.elapsedRealtime() <= this.LQ + ((long) this.gb.ax()) : adIsReadyStatusIsReadyStatus == PAGMBaseAd.AdIsReadyStatus.AD_IS_READY;
    }

    public void gb(PAGMBaseAd pAGMBaseAd) {
        this.LQ = SystemClock.elapsedRealtime();
        this.pFY = pAGMBaseAd;
        if (gb()) {
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.LQ.gb.gb().gb(this.gb.gb());
            double dAx = axVarGb != null ? axVarGb.ax() : 1.0d;
            PAGMBaseAd pAGMBaseAd2 = this.pFY;
            double clientBiddingCpm = pAGMBaseAd2 != null ? pAGMBaseAd2.getClientBiddingCpm() : -1.0d;
            if (clientBiddingCpm > 0.0d) {
                this.gq = clientBiddingCpm * Double.valueOf(this.gb.Ofk()).doubleValue() * dAx;
            } else {
                this.Is = 1;
                this.gq = Double.valueOf(this.gb.kf()).doubleValue() * Double.valueOf(this.gb.Ofk()).doubleValue() * dAx;
            }
        }
    }

    public boolean pFY() {
        return this.gb.gq() == 2;
    }

    private double BPf() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is = this.Czi;
        if (is != null && !TextUtils.isEmpty(is.cHk())) {
            try {
                return Double.valueOf(this.Czi.cHk()).doubleValue();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("WaterFallConfig", "getServerBiddingShowEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    private double fw() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is = this.Czi;
        if (is != null && !TextUtils.isEmpty(is.Czi())) {
            try {
                return Double.valueOf(this.Czi.Czi()).doubleValue();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("WaterFallConfig", "getServerBiddingLoadEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public String Czi() {
        PAGMBaseAd pAGMBaseAd = this.pFY;
        return pAGMBaseAd != null ? pAGMBaseAd.getSubAdnName() : "";
    }

    public double Db() {
        return this.cHk;
    }

    public long Is() {
        return this.LQ;
    }

    public boolean LQ() {
        return this.id;
    }

    public JSONObject Ofk() {
        PAGMBaseAd pAGMBaseAd = this.pFY;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getAdnEventExtra();
        }
        return null;
    }

    public double Rct() {
        return this.gq;
    }

    public String YM() {
        return this.gb.fw() ? AdError.UNDEFINED_DOMAIN : this.gb.gq() == 0 ? "publisher_defined" : (pFY() || gb()) ? "exact" : AdError.UNDEFINED_DOMAIN;
    }

    public String ZMn() {
        PAGMBaseAd pAGMBaseAd = this.pFY;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.getReqId();
        }
        return null;
    }

    public PAGMBaseAd cHk() {
        return this.pFY;
    }

    public String gq() {
        return this.ax;
    }

    public boolean id() {
        PAGMBaseAd pAGMBaseAd = this.pFY;
        if (pAGMBaseAd != null) {
            return pAGMBaseAd.isAdnPreload();
        }
        return false;
    }

    public int jK() {
        return this.Is;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is kf() {
        return this.Czi;
    }

    public void pFY(boolean z) {
        this.Ofk = z;
    }

    public boolean pn() {
        return this.Ofk;
    }

    public String ax(boolean z) {
        if (z) {
            if (!com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().gq() && (pFY() || gb())) {
                return "-3";
            }
            if (pFY()) {
                double d = this.jK;
                if (d < 0.0d) {
                    return "-1";
                }
                return String.valueOf(d);
            }
            return String.valueOf(this.gq);
        }
        if (!com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().cHk() && pFY()) {
            return "-3";
        }
        if (pFY()) {
            double d2 = this.cHk;
            if (d2 < 0.0d) {
                return "-1";
            }
            return String.valueOf(d2);
        }
        return String.valueOf(this.gq);
    }

    public gb(Is is, pFY pfy, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is2) {
        this(is, pfy);
        this.Czi = is2;
        this.cHk = fw();
        double dBPf = BPf();
        this.jK = dBPf;
        if (dBPf < 0.0d) {
            this.gq = 0.0d;
        } else {
            this.gq = dBPf;
        }
    }

    public boolean gb() {
        return this.gb.gq() == 1;
    }

    public void gb(double d) {
        this.gq = d;
        PAGMBaseAd pAGMBaseAd = this.pFY;
        if (pAGMBaseAd != null) {
            pAGMBaseAd.setClientBiddingCpm(d);
        }
    }

    public void gb(boolean z) {
        this.id = z;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(gb gbVar) {
        pFY pfy;
        if (gbVar == null) {
            return 1;
        }
        int iCompareTo = new BigDecimal(gbVar.gq).compareTo(new BigDecimal(this.gq));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        pFY pfy2 = this.gb;
        if (pfy2 == null || (pfy = gbVar.gb) == null) {
            return 1;
        }
        return pfy2.compareTo(pfy);
    }
}
