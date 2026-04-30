package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.activity.pFY;
import com.bytedance.sdk.openadsdk.component.reward.gb.Is;
import com.bytedance.sdk.openadsdk.component.reward.gb.YM;
import com.bytedance.sdk.openadsdk.component.reward.gb.jK;
import com.bytedance.sdk.openadsdk.component.reward.view.LQ;
import com.bytedance.sdk.openadsdk.core.Db.gq.gb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.kf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class gb extends Ofk implements rpe.gb, jK.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY {
    private int Czi;
    private boolean ED;
    private Bundle Ofk;
    private int Wm;
    protected com.bytedance.sdk.openadsdk.component.reward.gb.gb ax;
    private boolean bwT;
    private final AtomicBoolean cHk;
    private int eo;
    protected final rpe gb;
    protected int gq;
    private CountDownTimer ixo;
    protected boolean jK;
    private long lK;
    private long lw;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pFY;
    private boolean rpe;

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void BPf() {
    }

    public abstract void LQ();

    public void ZMn() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void ax() {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy;
        super.ax();
        if (this.ax == null || (pfy = this.pFY) == null) {
            return;
        }
        pfy.ZMn();
        this.ax.Bn = true;
        if (HMo()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
            gbVar.vA.gb(gbVar.pFY.EIm());
        }
        this.ax.Xia.kf();
        this.ax.MW.ED();
        this.ax.lw.Db();
        if (this.pFY.pFY()) {
            this.ax.bwT.gb(this.pFY);
            if (this.ax.bwT.QLD()) {
                gb(this.ax.bwT.pn(), true);
            } else if (this.ax.bwT.Czi() && this.LQ.eo()) {
                UF();
            } else {
                this.ax.bwT.gb(false, this, this.eo != 0);
            }
        }
        this.eo++;
        jtD();
        LQ lq = this.ax.lK;
        if (lq != null) {
            lq.Czi();
        }
        this.ax.rpe.gb(this.gb);
        if (this.LQ.eo()) {
            this.ax.lK.gb(0, false);
        }
        this.pFY.BPf();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.rpe) {
            long j = this.lw;
            if (j != 0 && jCurrentTimeMillis - j > this.lK) {
                CJb.gb("TTAD.AdScene", "onResume: Exceed playable_duration_time, switch to next ad");
                iwK().gb(this, pFY(8));
                return;
            }
            if (j != 0) {
                this.lK -= jCurrentTimeMillis - j;
            }
            CJb.gb("TTAD.AdScene", "onResume: The playable display time has not yet arrived, continue the countdown -> remainingTime = " + this.lK);
            gb(this.lK);
        }
    }

    public void gb(int i) {
    }

    public abstract void gb(Bundle bundle);

    public abstract boolean gb(long j, boolean z);

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gq() {
        super.gq();
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.pFY;
        if (pfy == null) {
            return;
        }
        pfy.eo();
    }

    public abstract void jK();

    public abstract void pFY();

    public void pFY(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void vA() {
        this.jK = true;
    }

    private boolean HMo() {
        if (this.ax.LQ.get() && this.ax.Czi) {
            return false;
        }
        if (this.id.jK()) {
            return this.ax.LQ.get();
        }
        return true;
    }

    private void VsY() {
        if (this.id.jK()) {
            return;
        }
        if (ixo.ZMn(this.ax.pFY)) {
            gb(false, pFY.C0287pFY.ax);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.pFY;
        if (pfy != null) {
            pfy.gb(this.ax.Xia.cHk());
            this.pFY.lK();
        }
    }

    private void cP() {
        this.ax.iwK.gb(this.pFY);
        this.pFY.gb(this, this.gb);
        this.pFY.Is();
    }

    private void jtD() {
        if (this.id.jK() && !this.ED) {
            this.ED = true;
            gb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.gb.3
                @Override // java.lang.Runnable
                public void run() {
                    float[] fArrGb;
                    if (gb.this.LQ.eo()) {
                        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = gb.this.ax;
                        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = gb.this.ax;
                        fArrGb = new float[]{Lb.ax(gbVar.Lb, gbVar.iwK.getWidth()), Lb.ax(gbVar2.Lb, gbVar2.iwK.getHeight())};
                    } else {
                        gb gbVar3 = gb.this;
                        fArrGb = gbVar3.ax.rpe.gb(gbVar3.Czi);
                    }
                    gb gbVar4 = gb.this;
                    gbVar4.ax.OR.gb(fArrGb, gbVar4, gbVar4.pFY);
                }
            });
        }
    }

    private void xQf() {
        this.pFY.gb(this.CJb);
        this.gq = (int) this.ax.bwT.UF();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar.KiD) {
            gb(gbVar.ixo.jK());
            gb(this.ax.ixo.gq());
        }
        jK();
        VsY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void Czi() {
        CJb.gb("TTAD.AdScene", "onPlayableLoadingDismiss()---" + this.Is);
    }

    public void ED() {
        if (this.bwT) {
            CJb.gb("TTAD.AdScene", "tryPreloadNextAdVideo: Already tried preloading the video");
        } else {
            this.bwT = true;
            Bn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void Is() {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.pFY;
        if (pfy == null) {
            return;
        }
        pfy.Db();
    }

    public void MW() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar == null) {
            return;
        }
        gbVar.bwT.kf();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void OR() {
        this.ax.ixo.gb();
    }

    public final void Ofk() {
        Message message = new Message();
        message.what = 400;
        if (this.id.BQT()) {
            gb(10000);
        }
        this.gb.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public String Wm() {
        return this.ax.we;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void YM() {
        if (!this.ax.pn.getAndSet(true) || ixo.ax(this.ax.pFY)) {
            this.ax.ixo.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean bwT() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        return gbVar != null && gbVar.bwT.oD();
    }

    public final void fw() {
        this.gb.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void id() {
        if (this.cHk.compareAndSet(false, true)) {
            CJb.gb("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            LQ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public List<bwT> ixo() {
        return this.LQ.bwT();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final View kf() {
        return this.ax.bwT.iwK();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public com.bytedance.sdk.openadsdk.component.reward.gb.gb lK() {
        return this.ax;
    }

    public void lw() {
        this.LQ.gb(this, pFY(pFY.C0287pFY.pFY));
    }

    public void nU() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar != null && gbVar.bwT.id()) {
            this.ax.bwT.CJb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void pn() {
        this.ax.bwT.Xia();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean rpe() {
        return this.ax.lK.id();
    }

    public gb(pFY pfy, bwT bwt, int i, int i2, boolean z) {
        super(pfy, bwt, i, i2, z);
        this.gb = new rpe(Looper.getMainLooper(), this);
        boolean z2 = false;
        this.cHk = new AtomicBoolean(false);
        this.Czi = 1;
        this.eo = 0;
        this.ED = false;
        this.jK = false;
        this.Wm = 0;
        this.rpe = false;
        if (ixo.ax(bwt) && bwt.le()) {
            z2 = true;
        }
        this.rpe = z2;
        CJb.gb("TTAD.AdScene", "current scene is isOnlyPlayable -> " + this.rpe);
        if (this.rpe) {
            int iCTe = bwt.cTe() * 1000;
            this.Wm = iCTe;
            this.lK = iCTe;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void CJb() {
        super.CJb();
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.pFY;
        if (pfy == null) {
            return;
        }
        pfy.ED();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void Db() {
        super.Db();
        if (this.rpe) {
            this.lw = System.currentTimeMillis();
            CJb.gb("TTAD.AdScene", "onPause: remainingTime = " + this.lK);
            CountDownTimer countDownTimer = this.ixo;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.pFY;
        if (pfy != null) {
            pfy.CJb();
            LQ lq = this.ax.lK;
            if (lq != null) {
                lq.Ofk();
            }
            if (this.LQ.eo()) {
                this.ax.lK.gb(8, false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final void Rct() {
        super.Rct();
        if (this.ax != null && !com.bytedance.sdk.component.utils.pFY.gb(Lb())) {
            this.ax.MW.MW();
            com.bytedance.sdk.openadsdk.utils.gq.gb(Lb(), this.ax.pFY);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void cHk() {
        QLD();
        this.ax.pFY.ce();
        this.ax.pFY.ax(true);
        if (bwT.jK(this.ax.pFY)) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
            bwT bwt = gbVar.pFY;
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, gbVar.jK, bwt.GZH());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void eo() {
        super.eo();
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.pFY;
        if (pfy != null) {
            pfy.bwT();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void oD() {
        com.bytedance.sdk.openadsdk.component.reward.view.gq gqVarGb;
        super.oD();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar != null && (gqVarGb = gbVar.lK.gb()) != null && gqVarGb.bwT()) {
            OR();
        }
    }

    public pFY.jK pFY(int i) {
        pFY.jK jKVar = new pFY.jK(i, this.ax);
        jKVar.gq = this.ax.td;
        return jKVar;
    }

    public void pst() {
        jtD();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final void gb(Activity activity, Bundle bundle) {
        this.Ofk = bundle;
        super.gb(activity, bundle);
        gb(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gq(boolean z) {
        pFY pfy = this.LQ;
        if (pfy != null) {
            pfy.gb(this, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public final com.bytedance.sdk.openadsdk.component.reward.view.id gb() {
        return this.ax.iwK;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Activity activity, pFY.jK jKVar) {
        this.Czi = this.id.Rnz();
        gb(activity, this.id, this.Ofk);
        if (this.ax.KiD && this.id.le()) {
            this.ax.td = jKVar.gq;
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar.KiD && this.Is > 0) {
            gbVar.td = jKVar.gq;
        }
        try {
            cP();
            xQf();
        } catch (Throwable th) {
            CJb.gb("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.kf.ax.pFY();
            Dy();
        }
    }

    private void gb(Activity activity, bwT bwt, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = new com.bytedance.sdk.openadsdk.component.reward.gb.gb(activity, this.gb, bwt, this, 1);
        this.ax = gbVar;
        gbVar.KiD = this.LQ.ax();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.ax;
        gbVar2.WM = this.pn;
        gbVar2.lm = this.LQ.gb();
        this.ax.fOT = this.LQ.BPf();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.ax;
        gbVar3.yF = this;
        gbVar3.oD = this.LQ.ZMn();
        Intent intent = activity.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(this.ax, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(intent, this.ax);
            bwt.gb(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.ax.sNp) {
            pFY();
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfyGb = com.bytedance.sdk.openadsdk.component.reward.pFY.cHk.gb(this.ax);
        this.pFY = pfyGb;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = this.ax;
        gbVar4.FR = pfyGb;
        gbVar4.UF.gb(this);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar5 = this.ax;
        if (gbVar5.KiD) {
            gbVar5.bwT.gb(new gb.InterfaceC0249gb() { // from class: com.bytedance.sdk.openadsdk.activity.gb.1
                @Override // com.bytedance.sdk.openadsdk.core.Db.gq.gb.InterfaceC0249gb
                public void gb(int i) {
                    gb gbVar6 = gb.this;
                    pFY pfy = gbVar6.LQ;
                    if (pfy == null) {
                        return;
                    }
                    pfy.pFY(gbVar6, i);
                }
            });
            if (!this.LQ.eo()) {
                this.LQ.BPf().setShowSound(bwT.jK(bwt));
            }
        }
        kf.gb(this.ax);
        Objects.toString(this.pFY);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void ax(boolean z) {
        Is is;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar == null || (is = gbVar.ixo) == null) {
            return;
        }
        is.pFY(z);
        this.ax.ixo.ax(z);
    }

    private void gb(com.bytedance.sdk.openadsdk.core.pFY.pFY pfy) {
        if (pfy != null) {
            HashMap map = new HashMap();
            try {
                int i = this.Rct + 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            pfy.gb(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Activity activity) {
        super.gb(activity);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar == null) {
            return;
        }
        gbVar.rpe.gb();
    }

    private void gb(long j) {
        this.ixo = new CountDownTimer(j, 1000L) { // from class: com.bytedance.sdk.openadsdk.activity.gb.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                CJb.gb("TTAD.AdScene", "onFinish: remainingTime = " + gb.this.lK);
                pFY pfyIwK = gb.this.iwK();
                gb gbVar = gb.this;
                pfyIwK.gb(gbVar, gbVar.pFY(8));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                gb.this.lK = j2;
                CJb.gb("TTAD.AdScene", "onTick: remainingTime = " + gb.this.lK);
            }
        }.start();
    }

    public final void gb(boolean z, int i) {
        gb(z, false, i);
    }

    public final void gb(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        gbVar.UF.gb(z, z2, false, gbVar.FR, i);
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.pFY;
        if (pfy == null) {
            return;
        }
        pfy.gb(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(boolean z) {
        CJb.gb("TTAD.AdScene", "onPlayableHappenInteraction()---" + this.Is + " isHappenInteraction:" + z);
    }

    public void gb(String str, JSONObject jSONObject) {
        pFY pfy;
        if (str == null || !"skipToNextAd".equals(str) || (pfy = this.LQ) == null) {
            return;
        }
        pfy.pFY(this, pFY(7));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.gb.jK.gb
    public void gb(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy, int i) {
        gb(z, z2, z3, i);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Ofk ofk, Ofk ofk2, pFY.jK jKVar) {
        super.gb(ofk, ofk2, jKVar);
        if (ofk == this && (ofk2 instanceof jK)) {
            int i = jKVar.pFY;
            if (i == 3) {
                YM ym = this.ax.bwT;
                ym.gb(!ym.vA() ? 1 : 0, 2);
            } else if (i == 6) {
                YM ym2 = this.ax.bwT;
                ym2.gb(!ym2.vA() ? 1 : 0, !this.ax.bwT.vA() ? 1 : 0);
            } else if (i == 5 && !bwT.jK(this.ax.pFY) && jKVar.jK) {
                this.ax.bwT.gb("skip", true);
            }
            this.ax.vA.gb(false);
            this.ax.vA.gq(false);
        }
        CJb.gb("TTAD.AdScene", "【onActiveSceneChanged】" + this.Is + ",scene = " + this + ",newScene = " + ofk2 + ",oldScene = " + ofk + ",isPlayable = " + this.ZMn + ",isNextShow=" + (this.Is == ofk2.Is + 1));
        if (ofk2.Is != 0 || this.Is == 0) {
            return;
        }
        this.id.wQh();
    }

    public void gb(float f) {
        pFY pfy = this.LQ;
        if (pfy == null) {
            return;
        }
        pfy.gb(f);
        if (this.bwT || this.id.HMo() == 43 || f < this.id.Lb() / 100.0f) {
            return;
        }
        Ofk ofkCJb = this.LQ.CJb();
        if (ofkCJb instanceof gb) {
            ((gb) ofkCJb).ED();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Map<String, Object> map, float f, float f2) {
        super.gb(map, f, f2);
        this.LQ.gb(map, this, f, f2);
    }
}
