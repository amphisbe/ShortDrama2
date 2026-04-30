package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.pFY.pn;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.id.Wm;
import com.bytedance.sdk.openadsdk.core.id.ZMn;
import com.bytedance.sdk.openadsdk.core.id.kf;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq extends CJb {
    public static float gb = 100.0f;
    private com.bytedance.sdk.openadsdk.CJb.gb.gb Czi;
    ZMn ax;
    private float cHk;
    public int gq;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb jK;
    kf pFY;

    private void ax(pn pnVar) {
        FrameLayout frameLayoutYM;
        boolean z;
        try {
            if (!(pnVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.pFY) || (frameLayoutYM = ((com.bytedance.sdk.openadsdk.core.Is.cHk.pFY) pnVar).YM()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.jK.yF;
            boolean z2 = true;
            if (ofk == null || ofk.iwK() == null) {
                z = false;
            } else {
                com.bytedance.sdk.openadsdk.activity.Ofk Ofk = this.jK.yF.iwK().Ofk();
                com.bytedance.sdk.openadsdk.activity.Ofk ofk2 = this.jK.yF;
                z = Ofk == ofk2;
                if (!ofk2.iwK().fw() && z) {
                    z2 = false;
                }
            }
            boolean z3 = z2;
            com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = new com.bytedance.sdk.openadsdk.CJb.gb.gb(this.id, this.Rct, this.jK.xQf, z3, frameLayoutYM);
            this.Czi = gbVar;
            gbVar.gb(this.jK.Dy);
            this.Czi.gb(false, (com.bytedance.sdk.openadsdk.Rct.cHk) null);
            this.Czi.gb();
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.FRExpressView", "initPlayable success mute = " + this.jK.td + ",isCurrentScene->" + z + ",isMute = " + z3);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq(pn pnVar) {
        if (pnVar == null) {
            return;
        }
        double dJK = pnVar.jK();
        double dCHk = pnVar.cHk();
        double dCzi = pnVar.Czi();
        double dOfk = pnVar.Ofk();
        int iPFY = Lb.pFY(this.id, (float) dJK);
        int iPFY2 = Lb.pFY(this.id, (float) dCHk);
        int iPFY3 = Lb.pFY(this.id, (float) dCzi);
        int iPFY4 = Lb.pFY(this.id, (float) dOfk);
        if ((dOfk != 0.0d && dCzi != 0.0d) || this.ixo.ax() == 7 || this.ixo.ax() == 10) {
            if ((this.ixo.ax() == 7 || this.ixo.ax() == 10) && (pnVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.pFY)) {
                FrameLayout frameLayoutKf = ((com.bytedance.sdk.openadsdk.core.Is.cHk.pFY) pnVar).kf();
                if (frameLayoutKf != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutKf.addView(this.Db, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Db.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iPFY3, iPFY4);
            }
            layoutParams2.width = iPFY3;
            layoutParams2.height = iPFY4;
            layoutParams2.topMargin = iPFY2;
            layoutParams2.leftMargin = iPFY;
            layoutParams2.setMarginStart(iPFY);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.Db.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public void Czi() {
        this.kf = true;
        this.Db = new FrameLayout(this.id);
        if (!com.bytedance.sdk.openadsdk.core.Is.gq.gb(this.Rct) && !com.bytedance.sdk.openadsdk.core.Is.gq.pFY(this.Rct)) {
            addView(this.Db, new FrameLayout.LayoutParams(-1, -1));
        }
        super.Czi();
        com.bytedance.sdk.component.id.cHk webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        Db();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.Rct.Czi() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.gq.1
            @Override // com.bytedance.sdk.openadsdk.Rct.Czi
            public void gb(pn pnVar) {
                gq.this.gb(pnVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/gq;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        DetectTouchUtils.viewOnTouch(h.u, this, motionEvent);
        return safedk_gq_dispatchTouchEvent_25fa7248ab53705af77ca17010a14d74(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public gq(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar, AdSlot adSlot, String str) {
        super(gbVar.Lb, gbVar.pFY, adSlot, str, gbVar.td, !gbVar.KiD);
        this.gq = 1;
        this.cHk = -1.0f;
        this.jK = gbVar;
        setVideoBusiness(gbVar.Dy);
    }

    private void Db() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.pFY.ax() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.gq.2
            @Override // com.bytedance.sdk.component.adexpress.pFY.ax
            public boolean gb(ViewGroup viewGroup, int i) {
                try {
                    ((CJb) viewGroup).CJb();
                    gq.this.ax = new ZMn(viewGroup.getContext());
                    gq gqVar = gq.this;
                    gqVar.ax.gb(((CJb) gqVar).Rct, (CJb) viewGroup, gq.this.jK.iwK);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public boolean Ofk() {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.jK.yF;
        if (ofk == null || !ofk.iwK().eo()) {
            return true;
        }
        return this.jK.Bn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public void Rct() {
        try {
            com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.Czi;
            if (gbVar != null) {
                gbVar.gq();
            }
        } catch (Throwable unused) {
        }
        super.Rct();
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void cHk() {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.cHk();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public boolean id() {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.jK.yF;
        return ofk == null || !ofk.iwK().eo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public int jK() {
        kf kfVar = this.pFY;
        if (kfVar == null) {
            return 0;
        }
        int iJK = kfVar.jK();
        Czi(iJK);
        return iJK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public boolean pFY(JSONObject jSONObject) {
        return com.bytedance.sdk.openadsdk.component.reward.gb.gb(this.jK);
    }

    public boolean safedk_gq_dispatchTouchEvent_25fa7248ab53705af77ca17010a14d74(MotionEvent p0) {
        com.bytedance.sdk.openadsdk.core.model.CJb cJb;
        Rct rct = this.jK.Xia;
        if (rct != null && (cJb = rct.kf) != null && cJb.id()) {
            int action = p0.getAction();
            if (action == 0) {
                this.cHk = p0.getY();
            } else if (action == 1) {
            }
            if (Lb.gb(this.cHk, p0.getY(), this.id)) {
                cJb.gb(5);
            }
        }
        return super.dispatchTouchEvent(p0);
    }

    public void setExpressVideoListenerProxy(kf kfVar) {
        this.pFY = kfVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public void Is() {
        super.Is();
        if (this.Czi != null) {
            com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.jK.yF;
            if (ofk != null && ofk.iwK() != null) {
                this.Czi.gb(true);
            }
            this.Czi.ax();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public void LQ() {
        super.LQ();
        if (this.Czi != null) {
            com.bytedance.sdk.openadsdk.activity.Ofk ofk = this.jK.yF;
            if (ofk != null && ofk.iwK() != null) {
                this.Czi.gb(this.jK.yF.iwK().fw());
            }
            this.Czi.pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.component.adexpress.pFY.kf
    public void gb(com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar, pn pnVar) {
        this.ixo = gqVar;
        bwT bwt = this.Rct;
        if (bwt != null && bwt.uSv()) {
            super.gb(gqVar, pnVar);
            return;
        }
        if (gqVar instanceof Wm) {
            Wm wm = (Wm) gqVar;
            if (wm.YM() != null) {
                wm.YM().gb((kf) this);
            }
        }
        if (pnVar != null && pnVar.pFY()) {
            gb(pnVar);
            int iAx = gqVar.ax();
            this.gq = iAx;
            if (iAx == 10 && ixo.ax(this.Rct)) {
                ax(pnVar);
            }
        }
        super.gb(gqVar, pnVar);
    }

    public View getBackupContainerBackgroundView() {
        if (eo()) {
            return this.ax.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        if (eo()) {
            return this.ax.getVideoContainer();
        }
        return this.Db;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void pFY() {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setSoundMute(boolean z) {
        super.setSoundMute(z);
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.gb(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void pFY(int i) {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.pFY(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public long ax() {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            return kfVar.ax();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public jK.gb ax(int i) {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        jK.gb gbVarAx = super.ax(i);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.jK;
        if (gbVar.KiD && (ofk = gbVar.yF) != null) {
            gbVarAx.pFY = ofk.Rct;
        }
        return gbVarAx;
    }

    public void gb(final pn pnVar) {
        if (pnVar == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.gq.3
            @Override // java.lang.Runnable
            public void run() {
                gq.this.gq(pnVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(String str, JSONObject jSONObject) {
        super.gb(str, jSONObject);
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb(str, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(boolean z, String str) {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb(z, str);
        }
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public boolean gb(JSONObject jSONObject) {
        Objects.toString(jSONObject);
        kf kfVar = this.pFY;
        if (kfVar != null) {
            return kfVar.gb(jSONObject);
        }
        return super.gb(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public long gq() {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            return kfVar.gq();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb() {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(int i) {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(int i, pn pnVar) {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb(i, pnVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.component.adexpress.pFY.Ofk
    public void gb(View view, int i, com.bytedance.sdk.component.adexpress.ax axVar) {
        if (i != -1 && axVar != null && i == 3) {
            cHk();
        } else {
            super.gb(view, i, axVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(int i, String str) {
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb(i, str);
        }
    }

    public void gb(long j, long j2) {
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.ax) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.ax) gqVar).gb(j, j2);
        }
    }
}
