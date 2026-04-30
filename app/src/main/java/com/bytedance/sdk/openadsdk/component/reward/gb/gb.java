package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.id;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb {
    public boolean Ah;
    public int ChH;
    public com.bytedance.sdk.openadsdk.common.Db Cp;
    public final boolean Czi;
    public final com.bytedance.sdk.openadsdk.core.Db.gq.pFY Dy;
    public com.bytedance.sdk.openadsdk.component.reward.pFY.pFY FR;
    public float HMo;
    public final Context HzY;
    public boolean KiD;
    public com.bytedance.sdk.openadsdk.utils.pn Kj;

    @NonNull
    public final Activity Lb;
    private long MIe;
    public final ZMn MW;
    public final cHk OR;
    public final boolean QLD;
    public boolean TXb;
    public final jK UF;
    public int VsY;
    public boolean WM;
    public final gq Wm;
    public final com.bytedance.sdk.openadsdk.component.reward.view.Rct Xia;
    public final boolean ax;

    @NonNull
    public final YM bwT;
    public final int cHk;
    public boolean cP;
    private long eff;
    public com.bytedance.sdk.openadsdk.component.reward.top.ax fOT;
    public com.bytedance.sdk.openadsdk.component.reward.Is gX;
    public final int gb;
    public final boolean gq;
    public final com.bytedance.sdk.openadsdk.component.reward.view.id iwK;
    public final Is ixo;
    public final String jK;
    public final rpe jnv;
    public int jtD;
    public final com.bytedance.sdk.openadsdk.component.reward.view.LQ lK;
    public boolean lm;
    public final Ofk lw;
    public final pn nU;
    public com.bytedance.sdk.openadsdk.Rct.id oD;
    public bwT pFY;
    public final ax pst;
    public final Rct rpe;
    public boolean sNp;
    public boolean tR;
    public boolean td;

    @NonNull
    public final Db vA;
    public boolean wQM;
    public String we;
    public int Ofk = 0;
    public int id = 0;
    public final AtomicBoolean LQ = new AtomicBoolean(false);
    public final AtomicBoolean Is = new AtomicBoolean(false);
    public final AtomicBoolean Rct = new AtomicBoolean(false);
    public final AtomicBoolean Db = new AtomicBoolean(false);
    public final AtomicBoolean pn = new AtomicBoolean(false);
    public final AtomicBoolean kf = new AtomicBoolean(false);
    public final AtomicBoolean YM = new AtomicBoolean(false);
    public final AtomicBoolean ZMn = new AtomicBoolean(false);
    public final AtomicBoolean fw = new AtomicBoolean(false);
    public final AtomicBoolean BPf = new AtomicBoolean(false);
    public final AtomicBoolean CJb = new AtomicBoolean(false);
    public final AtomicBoolean eo = new AtomicBoolean(false);
    public final AtomicBoolean ED = new AtomicBoolean(false);
    public boolean Bn = false;
    public int xQf = 1;
    public long sF = 0;

    @Nullable
    public com.bytedance.sdk.openadsdk.activity.Ofk yF = null;
    public boolean JCb = true;

    public void gb(boolean z) {
        this.sNp = z;
        this.vA.gq(z);
    }

    public long ax() {
        return this.eff + (SystemClock.elapsedRealtime() - this.MIe);
    }

    public boolean gq() {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        return !this.KiD || (ofk = this.yF) == null || !(ofk instanceof com.bytedance.sdk.openadsdk.activity.jK) || ((com.bytedance.sdk.openadsdk.activity.jK) ofk).gb;
    }

    public void pFY() {
        if (this.MIe <= 0) {
            this.MIe = SystemClock.elapsedRealtime();
        }
        this.eff += SystemClock.elapsedRealtime() - this.MIe;
    }

    public gb(@NonNull Activity activity, rpe rpeVar, @NonNull bwT bwt, com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy, int i) {
        boolean z;
        boolean z2;
        String str;
        com.bytedance.sdk.openadsdk.component.reward.view.Rct is;
        this.Lb = activity;
        this.Dy = pfy;
        Context contextGb = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        this.HzY = contextGb;
        this.pFY = bwt;
        this.gb = i;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        this.wQM = z;
        if (i != 0 && i != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.QLD = z2;
        this.jnv = rpeVar;
        boolean z3 = bwt.MIe().getDurationSlotType() == 7;
        this.gq = z3;
        if (z3) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        this.jK = str;
        this.TXb = bwt.jK();
        this.Czi = CJb.LQ(bwt);
        int iItR = bwt.ItR();
        this.cHk = iItR;
        this.td = com.bytedance.sdk.openadsdk.core.ZMn.gq().YM(String.valueOf(iItR));
        this.ax = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().Db(String.valueOf(iItR));
        this.rpe = new Rct(this);
        if (i == 2) {
            is = new com.bytedance.sdk.openadsdk.component.reward.view.Db(this);
        } else if (bwt.jK()) {
            is = new com.bytedance.sdk.openadsdk.component.reward.view.Rct(this);
        } else {
            is = new com.bytedance.sdk.openadsdk.component.reward.view.Is(this);
        }
        this.Xia = is;
        this.iwK = new com.bytedance.sdk.openadsdk.component.reward.view.id(this);
        this.bwT = new YM(this);
        this.Wm = new gq(this);
        this.lw = new Ofk(this, bwt);
        this.lK = new com.bytedance.sdk.openadsdk.component.reward.view.LQ(this);
        this.MW = new ZMn(this);
        this.nU = new pn(this);
        this.vA = new Db(this);
        this.UF = new jK(this);
        this.ixo = new Is(this);
        this.OR = new cHk(this);
        this.pst = new ax(this);
        this.oD = new com.bytedance.sdk.openadsdk.Rct.id(contextGb);
        this.Kj = com.bytedance.sdk.openadsdk.utils.id.gb(activity, new id.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.gb.1
            @Override // com.bytedance.sdk.openadsdk.utils.id.gb
            public View gb() {
                com.bytedance.sdk.openadsdk.component.reward.view.Rct rct = gb.this.Xia;
                if (rct != null) {
                    return rct.LQ();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.id.gb
            public void pFY() {
                Db db = gb.this.vA;
                if (db != null) {
                    db.jK();
                }
            }
        });
    }

    public void gb() {
        this.MIe = SystemClock.elapsedRealtime();
    }
}
