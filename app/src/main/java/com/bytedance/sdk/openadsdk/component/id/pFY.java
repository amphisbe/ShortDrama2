package com.bytedance.sdk.openadsdk.component.id;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import com.bytedance.sdk.component.adexpress.pFY.pn;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.id.Wm;
import com.bytedance.sdk.openadsdk.core.id.kf;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends CJb {
    private final com.bytedance.sdk.openadsdk.component.Ofk.gb Czi;
    private com.bytedance.sdk.openadsdk.component.cHk.gb OR;
    private com.bytedance.sdk.openadsdk.component.Ofk.ax Ofk;
    int ax;
    private final com.bytedance.sdk.openadsdk.component.cHk.pFY cHk;
    boolean gb;
    float gq;
    private final com.bytedance.sdk.openadsdk.component.gb jK;
    private ax.gb oD;
    boolean pFY;
    private FrameLayout pst;

    public pFY(@NonNull Context context, bwT bwt, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.gb gbVar, com.bytedance.sdk.openadsdk.component.cHk.pFY pfy, com.bytedance.sdk.openadsdk.component.Ofk.gb gbVar2) {
        super(context, bwt, adSlot, str, true, true);
        this.gb = true;
        this.pFY = false;
        this.ax = 0;
        this.gq = 1.0f;
        this.jK = gbVar;
        this.cHk = pfy;
        this.Czi = gbVar2;
        if (bwt == null || bwt.Rs() == null) {
            return;
        }
        this.ax = bwt.Rs().pFY();
        this.gq = bwt.Rs().gb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(pn pnVar) {
        if (pnVar == null) {
            return;
        }
        if (pnVar.gb() != null) {
            if (this.gb) {
                pnVar.gb().setTag(com.bytedance.sdk.component.adexpress.dynamic.gb.cHk, 1);
                ((FrameLayout) pnVar.gb()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) pnVar.gb();
                this.pst = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.gb = false;
                return;
            }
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
                    frameLayoutKf.addView(this.pst, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.pst.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iPFY3, iPFY4);
            }
            layoutParams2.width = iPFY3;
            layoutParams2.height = iPFY4;
            layoutParams2.topMargin = iPFY2;
            layoutParams2.leftMargin = iPFY;
            layoutParams2.setMarginStart(iPFY);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.pst.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public void Czi() {
        this.kf = true;
        this.pst = new FrameLayout(this.id);
        if (!com.bytedance.sdk.openadsdk.core.Is.gq.gb(this.Rct) && !com.bytedance.sdk.openadsdk.core.Is.gq.pFY(this.Rct)) {
            addView(this.pst, new FrameLayout.LayoutParams(-1, -1));
        }
        super.Czi();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.Rct.Czi() { // from class: com.bytedance.sdk.openadsdk.component.id.pFY.1
            @Override // com.bytedance.sdk.openadsdk.Rct.Czi
            public void gb(pn pnVar) {
                pFY.this.gb(pnVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(int i, String str) {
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

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void cHk() {
        com.bytedance.sdk.openadsdk.component.cHk.gb gbVar = this.OR;
        if (gbVar != null) {
            gbVar.pFY(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public int getDynamicShowType() {
        if (this.ixo == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.Czi.gb.gb(this.Rct, ZMn.gq().cHk(String.valueOf(this.Rct.ItR())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.pst;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public long gq() {
        return this.Czi.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public int jK() {
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar = this.Ofk;
        if (axVar != null && axVar.Czi()) {
            return 1;
        }
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar2 = this.Ofk;
        if (axVar2 != null && axVar2.cHk()) {
            return 3;
        }
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar3 = this.Ofk;
        if (axVar3 != null && axVar3.jK()) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar4 = this.Ofk;
        if (axVar4 == null || !axVar4.ax()) {
            com.bytedance.sdk.openadsdk.component.Ofk.ax axVar5 = this.Ofk;
            return (axVar5 == null || !axVar5.gq()) ? 3 : 5;
        }
        Czi(4);
        return 4;
    }

    public void setExpressVideoListenerProxy(ax.gb gbVar) {
        this.oD = gbVar;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.cHk.gb gbVar) {
        this.OR = gbVar;
    }

    public void setVideoManager(com.bytedance.sdk.openadsdk.component.Ofk.ax axVar) {
        this.Ofk = axVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.component.adexpress.pFY.kf
    public void gb(com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar, pn pnVar) {
        this.ixo = gqVar;
        if (gqVar instanceof Wm) {
            Wm wm = (Wm) gqVar;
            if (wm.YM() != null) {
                wm.YM().gb((kf) this);
            }
        }
        if (pnVar != null && pnVar.pFY()) {
            gb(pnVar);
        }
        super.gb(gqVar, pnVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void pFY() {
        super.pFY();
    }

    public void gb(final pn pnVar) {
        if (pnVar == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.id.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.ax(pnVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb() {
        com.bytedance.sdk.openadsdk.component.cHk.gb gbVar = this.OR;
        if (gbVar != null) {
            gbVar.gb(this);
        }
    }

    public void gb(long j, long j2) {
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.ax) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.ax) gqVar).gb(j, j2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public boolean gb(JSONObject jSONObject) {
        bwT bwt;
        if (jSONObject == null) {
            this.pFY = false;
            return false;
        }
        int i = this.ax;
        if (i != 1 && i != 2) {
            this.pFY = false;
            return false;
        }
        int iOptInt = jSONObject.optInt("switch", 0);
        float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
        this.gq = fOptDouble;
        if (fOptDouble <= 0.0f && (bwt = this.Rct) != null && bwt.Rs() != null) {
            this.gq = this.Rct.Rs().gb();
        }
        boolean z = iOptInt == 1;
        this.pFY = z;
        com.bytedance.sdk.openadsdk.component.cHk.pFY pfy = this.cHk;
        if (pfy != null) {
            pfy.gb(this.ax, this.gq, z);
            com.bytedance.sdk.openadsdk.component.Ofk.ax axVar = this.Ofk;
            if (axVar != null && axVar.pFY() != null && this.Czi != null) {
                this.Ofk.pFY().gb(this.Czi.gb());
                com.bytedance.sdk.component.utils.CJb.gb("PAGAppOpenAdExpressView", "isAccelerate =" + this.pFY + ",total duration = " + this.Ofk.pFY().ZMn());
            }
        }
        if (this.ax == 1) {
            return true;
        }
        if (!this.pFY) {
            this.gq = 1.0f;
        }
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar2 = this.Ofk;
        if (axVar2 != null) {
            return axVar2.gb(this.gq);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public long ax() {
        return this.Czi.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public void ax(JSONObject jSONObject) {
        bwT bwt = this.Rct;
        boolean z = bwt != null && bwt.KiD() == 0;
        bwT bwt2 = this.Rct;
        com.bytedance.sdk.openadsdk.component.Czi.gb.gb(jSONObject, bwt2 != null ? bwt2.ItR() : 0, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(int i) {
        com.bytedance.sdk.openadsdk.component.Ofk.ax axVar = this.Ofk;
        if (axVar == null) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                axVar.Ofk();
                this.cHk.gq();
                return;
            } else if (i == 3) {
                axVar.id();
                this.cHk.ax();
                return;
            } else if (i == 4) {
                axVar.LQ();
                return;
            } else if (i != 5) {
                return;
            }
        }
        if (axVar.jK() || this.Ofk.cHk()) {
            return;
        }
        this.Ofk.gb(getVideoFrameLayout(), this.jK, this.Rct);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.component.adexpress.pFY.Ofk
    public void gb(View view, int i, com.bytedance.sdk.component.adexpress.ax axVar) {
        if (i != -1 && axVar != null && i == 3) {
            cHk();
        } else {
            super.gb(view, i, axVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb
    public void gb(Db.gb gbVar) {
        gbVar.jK(com.bytedance.sdk.openadsdk.component.Czi.gb.gb());
    }
}
