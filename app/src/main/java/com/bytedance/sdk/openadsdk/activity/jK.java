package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.activity.pFY;
import com.bytedance.sdk.openadsdk.component.reward.gb.Is;
import com.bytedance.sdk.openadsdk.component.reward.view.LQ;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.widget.pFY;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class jK extends Ofk implements rpe.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY {
    private static String Czi;
    private static String Ofk;
    private static String cHk;
    private static String eo;
    private static String jK;
    private Bundle ED;
    private int OR;
    private pFY.jK Wm;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.pFY.pFY ax;
    private int bwT;
    public boolean gb;
    protected com.bytedance.sdk.openadsdk.component.reward.gb.gb gq;
    private JSONObject ixo;
    private boolean lK;
    private boolean lw;
    private boolean oD;
    protected final rpe pFY;
    private boolean pst;
    private long rpe;

    public jK(pFY pfy, bwT bwt, int i, int i2, boolean z, boolean z2, boolean z3) {
        super(pfy, bwt, i, i2, z2);
        this.pFY = new rpe(Looper.getMainLooper(), this);
        boolean z4 = false;
        this.bwT = 0;
        this.oD = true;
        this.ZMn = z;
        this.pn = pfy.pFY();
        if (z && ixo.ax(bwt)) {
            z4 = true;
        }
        this.pst = z4;
        this.gb = z3;
        gb(bwt, this.ED);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void f_() {
        gq(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gq(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final View kf() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void pn() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void vA() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean HMo() {
        if ((!this.pn && !this.ZMn) || Xia()) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), this.id, this.gq.jK, "skip", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.jK.3
                @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                public JSONObject gb() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", jK.this.rpe);
                        jSONObject.put("percent", jK.this.OR);
                        if (jK.this.ixo != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("scene_type", jK.this.gq.gb);
                            jK.this.ixo.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("ad_extra_data", jK.this.ixo);
                        }
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused) {
        }
        this.LQ.gb(this, true, false, false, 4);
        return true;
    }

    private void MW() {
        if (this.lK) {
            return;
        }
        this.lK = true;
        if (!this.gb) {
            this.gq.fOT = this.LQ.BPf();
        }
        this.gq.iwK.gb(this.ax);
        this.ax.gb(this, this.pFY);
        this.ax.Is();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void VsY() {
        pFY.jK jKVar = new pFY.jK(7, this.gq);
        jKVar.gq = this.gq.td;
        this.LQ.pFY(this, jKVar);
    }

    private void cP() {
        final View viewLQ = this.gq.Xia.LQ();
        if (viewLQ != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.jK.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/jK$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_jK$1_onClick_d374d42d37b3eac78d4778ce02705529(view);
                }

                public void safedk_jK$1_onClick_d374d42d37b3eac78d4778ce02705529(View p0) {
                    if (jK.this.gq.MW.lK()) {
                        boolean zDb = jK.this.gq.nU.Db();
                        jK.this.gq.MW.cHk(zDb);
                        jK.this.gq.Xia.cHk(8);
                        View view = viewLQ;
                        if (view instanceof com.bytedance.sdk.openadsdk.core.jK.gq) {
                            ((com.bytedance.sdk.openadsdk.core.jK.gq) view).setImageResource(com.bytedance.sdk.component.utils.bwT.gq(jK.this.gq.HzY, "tt_close_btn"));
                        }
                        jK.this.gq.jnv.sendEmptyMessageDelayed(600, 5000L);
                        if (!bwT.ax(jK.this.gq.pFY)) {
                            return;
                        }
                        if (bwT.ax(jK.this.gq.pFY) && zDb) {
                            return;
                        }
                    }
                    jK.this.gq.MW.rpe();
                    jK.this.gq.nU.Is();
                    jK.this.gq.ixo.cHk();
                    if (ixo.gq(jK.this.gq.pFY) && jK.this.gb(true, true, (Runnable) null)) {
                        return;
                    }
                    jK.this.Dy();
                }
            };
            viewLQ.setOnClickListener(onClickListener);
            viewLQ.setTag(viewLQ.getId(), onClickListener);
        }
        this.gq.vA.gb(new com.bytedance.sdk.openadsdk.component.reward.top.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.jK.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view) {
                jK jKVar = jK.this;
                if (jKVar.gb(ixo.ax(jKVar.gq.pFY), false, (Runnable) null) || jK.this.HMo()) {
                    return;
                }
                if (ixo.jK(jK.this.gq.pFY)) {
                    if (ixo.LQ(jK.this.gq.pFY)) {
                        jK.this.gq.lw.ZMn();
                        return;
                    }
                    View view2 = viewLQ;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        jK.this.Dy();
                        return;
                    }
                }
                if (ixo.Ofk(jK.this.gq.pFY)) {
                    if (jK.this.gq.lw.gb()) {
                        jK.this.gq.lw.gb(5);
                        return;
                    } else {
                        jK.this.gq.MW.Ofk();
                        return;
                    }
                }
                if (!ixo.ZMn(jK.this.gq.pFY) && (!CJb.gb(jK.this.gq.pFY) || jK.this.gq.YM.get())) {
                    jK.this.Dy();
                    return;
                }
                if (!ixo.Ofk(jK.this.gq.pFY) && jK.this.gq.lw.gb()) {
                    jK.this.gq.lw.gb(4);
                }
                jK.this.Dy();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void ax(View view) {
                View view2 = viewLQ;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gq(View view) {
                jK.this.xQf();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void pFY(View view) {
                jK.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view, String str) {
                jK.this.gb(str);
            }
        });
    }

    private boolean jtD() {
        if (this.gq.LQ.get() && this.gq.Czi) {
            return false;
        }
        if (this.id.jK()) {
            return this.gq.LQ.get();
        }
        return true;
    }

    private void nU() {
        if (this.lw) {
            return;
        }
        this.lw = true;
        if (ixo.Czi(this.gq.pFY) || com.bytedance.sdk.openadsdk.eo.gb.gb("ivrv_new_arch_endcard_view_add_at_first", 0) == 1) {
            if (this.pn) {
                this.LQ.gb(gb(), Xia());
            } else {
                this.LQ.gb(gb());
            }
        }
        this.ax.gb(this.CJb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xQf() {
        try {
            int iLw = this.LQ.lw();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", Math.max(iLw, 0));
            com.bytedance.sdk.openadsdk.gq.ax.Czi(this.id, this.gq.jK, jSONObject);
        } catch (Throwable unused) {
        }
        lw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void Czi() {
        com.bytedance.sdk.component.utils.CJb.gb("TTAD.EndCardScene", "onPlayableLoadingDismiss()---" + this.Is + ",scene = " + this);
        pFY pfy = this.LQ;
        if (pfy != null) {
            pfy.gb(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void Is() {
        if (this.LQ == null) {
            return;
        }
        this.gq.UF.gb(this.Wm.gb.getBoolean("isSkip", false), this.Wm.gb.getBoolean("force", false), this.Wm.gb.getBoolean("isFromLandingPage", false), this.ax, this.Wm.pFY);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public String Wm() {
        return this.gq.we;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void YM() {
        if (!this.gq.pn.getAndSet(true) || ixo.ZMn(this.gq.pFY)) {
            this.gq.ixo.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean a_() {
        return this.gq.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final void ax() {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy;
        super.ax();
        if (this.gq == null || (pfy = this.ax) == null) {
            return;
        }
        pfy.ZMn();
        this.gq.Bn = true;
        if (jtD()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gq;
            gbVar.vA.gb(gbVar.pFY.EIm());
        }
        this.gq.Xia.kf();
        this.gq.MW.ED();
        this.gq.lw.Db();
        if (this.ax.pFY()) {
            this.gq.bwT.gb(this.ax);
            this.gq.bwT.gb(false, this, this.bwT != 0);
        }
        this.bwT++;
        LQ lq = this.gq.lK;
        if (lq != null) {
            lq.Czi();
        }
        this.gq.rpe.gb(this.pFY);
        this.ax.BPf();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public String b_() {
        return this.gq.jK;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean bwT() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gq;
        return gbVar != null && gbVar.bwT.oD();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void cHk() {
        QLD();
        this.gq.pFY.ce();
        this.gq.pFY.ax(true);
        if (bwT.jK(this.gq.pFY)) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gq;
            bwT bwt = gbVar.pFY;
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, gbVar.jK, bwt.GZH());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void c_() {
        this.gq.pst.gb(this.ax);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean d_() {
        return this.gq.td;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public List<bwT> ixo() {
        return this.LQ.bwT();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public com.bytedance.sdk.openadsdk.component.reward.gb.gb lK() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void pFY(boolean z) {
        if (!z || this.gq.KiD) {
            return;
        }
        we();
    }

    public boolean pst() {
        return this.gq.MW.Xia();
    }

    private void tR() {
        try {
            MW();
        } catch (Throwable unused) {
            Dy();
        }
        nU();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void BPf() {
        boolean z;
        boolean z2 = true;
        boolean z3 = false;
        if ((1.0f - (this.gq.lw.pFY() / this.gq.pFY.cTe())) * 100.0f >= ZMn.gq().lw(String.valueOf(this.gq.cHk)).cHk) {
            z = true;
        } else {
            z = false;
        }
        int iGb = ZMn.gq().gb(String.valueOf(this.gq.cHk));
        if (iGb == 0) {
            boolean zCHk = this.gq.MW.Rct().cHk();
            if (this.gq.lw.ax()) {
                zCHk = true;
            }
            if (!z || !zCHk) {
                z2 = false;
            }
            z3 = z2;
        } else if (iGb == 1) {
            z3 = z;
        }
        if (z3) {
            we();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void CJb() {
        super.CJb();
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.ED();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final void Db() {
        super.Db();
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.CJb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void OR() {
        YM();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final void Rct() {
        super.Rct();
        if (this.gq != null && !com.bytedance.sdk.component.utils.pFY.gb(Lb())) {
            this.gq.MW.MW();
            com.bytedance.sdk.openadsdk.utils.gq.gb(Lb(), this.gq.pFY);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void ZMn() {
        we();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void e_() {
        QLD();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void eo() {
        super.eo();
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy != null) {
            pfy.bwT();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public boolean gb(long j, boolean z) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gq() {
        super.gq();
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.eo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void id() {
        jnv();
    }

    public void lw() {
        if (!Xia()) {
            pFY.jK jKVar = new pFY.jK(8, this.gq);
            jKVar.gq = this.gq.td;
            pFY pfy = this.LQ;
            if (pfy != null) {
                pfy.gb(this, jKVar);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final void gb(Activity activity, Bundle bundle) {
        this.ED = bundle;
        super.gb(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final com.bytedance.sdk.openadsdk.component.reward.view.id gb() {
        return this.gq.iwK;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Activity activity, pFY.jK jKVar) {
        pFY pfy;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar;
        this.Wm = jKVar;
        Intent intent = activity.getIntent();
        this.YM = intent.getStringExtra("media_extra");
        this.kf = intent.getStringExtra("user_id");
        try {
            if (Ofk == null) {
                Ofk = com.bytedance.sdk.component.utils.bwT.gb(this.gq.HzY, "tt_reward_msg");
                jK = com.bytedance.sdk.component.utils.bwT.gb(this.gq.HzY, "tt_msgPlayable");
                Czi = com.bytedance.sdk.component.utils.bwT.gb(this.gq.HzY, "tt_negtiveBtnBtnText");
                eo = com.bytedance.sdk.component.utils.bwT.gb(this.gq.HzY, "tt_postiveBtnText");
                cHk = com.bytedance.sdk.component.utils.bwT.gb(this.gq.HzY, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("TTAD.EndCardScene", th.getMessage());
        }
        if (jKVar != null && (gbVar = jKVar.ax) != null) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gq;
            gbVar2.sF = gbVar.sF;
            gbVar2.td = gbVar.td;
            if ((this.pn || this.ZMn) && !Xia()) {
                this.gq.Rct.set(gbVar.Rct.get());
            }
            if (!this.pst) {
                this.gq.Db.set(gbVar.Db.get());
                this.gq.pn.set(gbVar.pn.get());
            }
            this.gq.bwT.gb(gbVar.bwT.jK());
            gb(this.gq, gbVar);
        }
        if (this.pn || this.ZMn) {
            try {
                MW();
            } catch (Throwable unused) {
                Dy();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gq;
        if (gbVar3 != null && (pfy = this.LQ) != null) {
            gbVar3.gX = pfy.gb;
        }
        nU();
        cP();
        Is();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void ax(boolean z) {
        Is is;
        long j = this.oD ? this.gq.sF : 0L;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gq;
        if (gbVar != null && (is = gbVar.ixo) != null) {
            is.pFY(z);
            this.gq.ixo.ax(z);
            if (z && j > 0) {
                this.gq.sF = j;
            }
        }
        if (z) {
            this.oD = false;
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar, com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2) {
        if (!this.pn || Xia() || gbVar == null || gbVar2 == null) {
            return;
        }
        try {
            this.rpe = gbVar2.bwT.Db();
            if (this.id.QLD()) {
                this.rpe = gbVar2.ax();
            }
            this.OR = gbVar2.bwT.bwT();
            this.ixo = iwK.gb(this.id, gbVar2.bwT.YM(), gbVar2.bwT.ZMn());
        } catch (Throwable unused) {
        }
    }

    private void gb(bwT bwt, Bundle bundle) {
        Activity activityLb = Lb();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = new com.bytedance.sdk.openadsdk.component.reward.gb.gb(activityLb, this.pFY, bwt, this, 2);
        this.gq = gbVar;
        gbVar.JCb = this.ZMn;
        gbVar.KiD = this.LQ.ax();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gq;
        gbVar2.WM = this.pn;
        gbVar2.lm = this.LQ.gb();
        if (!this.gb) {
            this.gq.fOT = this.LQ.BPf();
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gq;
        gbVar3.yF = this;
        gbVar3.oD = this.LQ.ZMn();
        com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(this.gq, activityLb.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfyGb = com.bytedance.sdk.openadsdk.component.reward.pFY.cHk.gb(this.gq);
        this.ax = pfyGb;
        this.gq.FR = pfyGb;
        Objects.toString(this.ax);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(String str) {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy != null && pfy.gq() != null) {
            this.ax.gq().gb(this.gq.td);
        }
        this.gq.td = !r0.td;
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.gq.td);
        sb.append(" mLastVolume=");
        sb.append(this.gq.oD.gb());
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gq;
        gbVar.bwT.gb(gbVar.td, str);
        if (!ixo.fw(this.gq.pFY) || this.gq.LQ.get()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.gq;
            gbVar2.MW.jK(gbVar2.td);
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.gq;
            gbVar3.lw.cHk(gbVar3.td);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Activity activity) {
        super.gb(activity);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gq;
        if (gbVar == null) {
            return;
        }
        gbVar.rpe.gb();
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public final void gb(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.gb(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || this.LQ == null || Xia()) {
            return;
        }
        if (this.LQ.CJb() == null && gb(ixo.ax(this.gq.pFY), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.jK.4
            @Override // java.lang.Runnable
            public void run() {
                jK.this.VsY();
            }
        })) {
            return;
        }
        VsY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(boolean z) {
        pFY pfy = this.LQ;
        if (pfy != null) {
            pfy.gb(this, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Ofk ofk, Ofk ofk2, pFY.jK jKVar) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar;
        super.gb(ofk, ofk2, jKVar);
        com.bytedance.sdk.component.utils.CJb.gb("TTAD.EndCardScene", "【onActiveSceneChanged】" + this.Is + ",scene = " + this + ",newScene = " + ofk2 + ",oldScene = " + ofk + ",isPlayable = " + this.ZMn);
        boolean z = this.Is == ofk2.Is + 1;
        if (ofk != null && (gbVar = this.gq) != null) {
            gbVar.td = jKVar.gq;
        }
        if (z) {
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.EndCardScene", "preload index =" + this.Is + ",new index =" + ofk2.Is + ",isPlayableProxy = " + this.ZMn);
            tR();
        }
        if (ofk == null && this.gb) {
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.EndCardScene", "preload agg-endcard =" + this.Is + ",new index =" + ofk2.Is + ",isPlayableProxy = " + this.ZMn);
            tR();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(final boolean z, boolean z2, final Runnable runnable) {
        if (!this.gq.gq || this.LQ.id().getBoolean("reward_verify", false) || this.LQ.Db()) {
            return false;
        }
        if (!z2 && this.LQ.id().getBoolean("user_has_give_up_reward", false)) {
            return false;
        }
        if (!ZMn.gq().Czi(String.valueOf(this.gq.cHk))) {
            if (!z2) {
                return false;
            }
            if (runnable == null && z) {
                Dy();
                return true;
            }
        }
        this.gq.CJb.set(true);
        if (z) {
            this.gq.lw.pn();
        }
        final com.bytedance.sdk.openadsdk.core.widget.pFY pfy = new com.bytedance.sdk.openadsdk.core.widget.pFY(this.gq.Lb);
        this.ax.Db = pfy;
        if (z) {
            pfy.gb(jK).pFY(cHk).ax(Czi);
        } else {
            pfy.gb(Ofk).pFY(eo).ax(Czi);
        }
        this.ax.Db.gb(new pFY.InterfaceC0278pFY() { // from class: com.bytedance.sdk.openadsdk.activity.jK.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.pFY.InterfaceC0278pFY
            public void gb() {
                if (z) {
                    jK.this.gq.lw.jK(1000);
                }
                pfy.dismiss();
                jK.this.gq.CJb.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.pFY.InterfaceC0278pFY
            public void pFY() {
                pfy.dismiss();
                jK.this.LQ.id().putBoolean("user_has_give_up_reward", true);
                jK.this.gq.CJb.set(false);
                jK.this.gq.lw.cHk(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                if (!z) {
                    jK.this.HMo();
                    return;
                }
                if (!ixo.Ofk(jK.this.gq.pFY)) {
                    jK.this.gq.ixo.cHk();
                    if (jK.this.gq.lw.gb()) {
                        jK.this.gq.lw.gb(4);
                    }
                    jK.this.Dy();
                    return;
                }
                if (jK.this.gq.lw.gb()) {
                    jK.this.gq.lw.gb(5);
                } else {
                    jK.this.gq.MW.Ofk();
                    jK.this.HMo();
                }
            }
        }).show();
        return true;
    }
}
