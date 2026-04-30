package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gb;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.gms.ads.AdError;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax implements Comparable<ax> {
    private volatile boolean Czi;
    private boolean Ofk;
    private String ax;
    private gb.C0292gb cHk;
    private Is gb;
    private boolean gq;
    private gb jK;
    private pFY pFY;

    public ax(@NonNull Is is, @NonNull pFY pfy, PAGMBaseAd pAGMBaseAd) {
        this.gq = true;
        this.gb = is;
        this.ax = is.Ofk();
        this.pFY = pfy;
        gb gbVar = new gb(this.gb, pfy);
        this.jK = gbVar;
        gbVar.gb(pAGMBaseAd);
    }

    public boolean ax() {
        return this.pFY.gq() == 2;
    }

    public String cHk() {
        return this.ax;
    }

    public void gb(boolean z) {
        this.gq = z;
    }

    public Is gq() {
        return this.gb;
    }

    public pFY jK() {
        return this.pFY;
    }

    public gb pFY() {
        return this.jK;
    }

    public double BPf() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return 0.0d;
        }
        return gbVar.Db();
    }

    public boolean CJb() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return false;
        }
        return gbVar.ax();
    }

    public PAGMBaseAd Czi() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return null;
        }
        return gbVar.cHk();
    }

    public int Db() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return 0;
        }
        return gbVar.jK();
    }

    public void ED() {
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this, this.gb, SystemClock.elapsedRealtime() - fw(), LQ());
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is Is() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return null;
        }
        return gbVar.kf();
    }

    public boolean LQ() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return true;
        }
        return gbVar.LQ();
    }

    public double Ofk() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return 0.0d;
        }
        return gbVar.Rct();
    }

    public String Rct() {
        gb gbVar = this.jK;
        return gbVar == null ? "" : gbVar.ZMn();
    }

    public boolean Wm() {
        return this.Ofk;
    }

    public boolean YM() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return false;
        }
        return gbVar.id();
    }

    public String ZMn() {
        gb gbVar = this.jK;
        return gbVar == null ? AdError.UNDEFINED_DOMAIN : gbVar.YM();
    }

    public void ax(boolean z) {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return;
        }
        gbVar.gb(z);
    }

    public boolean bwT() {
        return this.Czi;
    }

    public void cHk(boolean z) {
        this.Ofk = z;
    }

    public gb.C0292gb eo() {
        return this.cHk;
    }

    public boolean equals(@Nullable Object obj) {
        gb gbVar;
        if (!(obj instanceof ax)) {
            return false;
        }
        ax axVar = (ax) obj;
        gb gbVar2 = this.jK;
        return (gbVar2 == null || (gbVar = axVar.jK) == null) ? super.equals(obj) : gbVar2.equals(gbVar);
    }

    public long fw() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return 0L;
        }
        return gbVar.Is();
    }

    public boolean gb() {
        return this.gq;
    }

    public String gq(boolean z) {
        gb gbVar = this.jK;
        return gbVar == null ? "0" : gbVar.ax(z);
    }

    public boolean id() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return false;
        }
        return gbVar.pn();
    }

    public void jK(boolean z) {
        this.Czi = z;
    }

    public JSONObject kf() {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return null;
        }
        return gbVar.Ofk();
    }

    public void pFY(boolean z) {
        gb gbVar = this.jK;
        if (gbVar == null) {
            return;
        }
        gbVar.pFY(z);
    }

    public String pn() {
        gb gbVar = this.jK;
        return gbVar == null ? "" : gbVar.Czi();
    }

    public void gb(gb gbVar) {
        this.jK.gb(gbVar.cHk());
    }

    public void gb(Map<String, Object> map) {
        if (map != null) {
            try {
                this.ax = (String) map.get(PAGMConst.KEY_SCENARIO);
            } catch (Throwable unused) {
            }
        }
    }

    public void gb(gb.C0292gb c0292gb) {
        this.cHk = c0292gb;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(ax axVar) {
        if (axVar == null) {
            return 1;
        }
        return this.jK.compareTo(axVar.jK);
    }

    public ax(@NonNull Is is, @NonNull pFY pfy, gb gbVar) {
        this.gq = true;
        this.gb = is;
        this.ax = is.Ofk();
        this.pFY = pfy;
        this.jK = gbVar;
    }

    public ax(@NonNull Is is, @NonNull pFY pfy, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is2) {
        this.gq = true;
        this.gb = is;
        this.ax = is.Ofk();
        this.pFY = pfy;
        this.jK = new gb(is, pfy, is2);
        this.gq = false;
    }
}
