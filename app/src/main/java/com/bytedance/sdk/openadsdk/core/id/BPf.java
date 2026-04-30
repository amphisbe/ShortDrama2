package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.Ll1;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.Db.pFY.cHk;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class BPf extends CJb implements ax.InterfaceC0185ax, ax.gq {
    boolean Czi;
    private com.bytedance.sdk.openadsdk.gb.pFY.ax MW;
    private com.bytedance.sdk.openadsdk.multipro.pFY.gb OR;
    int Ofk;
    boolean ax;
    boolean cHk;
    private YM gb;
    boolean gq;
    int jK;
    private boolean nU;
    private long oD;
    int pFY;
    private long pst;
    private com.bytedance.sdk.openadsdk.core.Db.pFY.cHk vA;

    public BPf(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, AdSlot adSlot, String str, boolean z) {
        super(context, bwt, adSlot, str, false, true);
        this.pFY = 1;
        this.ax = false;
        this.gq = true;
        this.cHk = true;
        this.Czi = true;
        this.Ofk = -1;
        this.nU = z;
        pn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(@NonNull com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        if (gb(pnVar, false)) {
            this.Db.removeAllViews();
            if (this.gb != null) {
                int i = this.Ofk;
                if ((i == 7 || i == 10) && (pnVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.pFY)) {
                    FrameLayout frameLayoutKf = ((com.bytedance.sdk.openadsdk.core.Is.cHk.pFY) pnVar).kf();
                    if (frameLayoutKf != null) {
                        frameLayoutKf.removeAllViews();
                        if (this.Ofk == 10) {
                            this.gb.setClickable(false);
                        }
                        frameLayoutKf.addView(this.gb, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (pnVar.gb() == null) {
                    this.Db.addView(this.gb);
                } else if (this.Czi) {
                    pnVar.gb().setTag(com.bytedance.sdk.component.adexpress.dynamic.gb.cHk, 1);
                    ((FrameLayout) pnVar.gb()).removeAllViews();
                    ((FrameLayout) pnVar.gb()).addView(this.gb, new FrameLayout.LayoutParams(-1, -1));
                    this.Czi = false;
                }
                this.gb.gb(0L, true, false);
                gq(this.jK);
                if (!com.bytedance.sdk.component.utils.fw.gq(this.id) && !this.gq && this.cHk) {
                    this.gb.jK();
                }
                if (TextUtils.equals("embeded_ad", this.LQ)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void cHk() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void g_() {
        this.cHk = false;
        this.pFY = 2;
        com.bytedance.sdk.openadsdk.gb.pFY.ax axVar = this.MW;
        if (axVar != null) {
            axVar.gb(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb() {
    }

    public void gq(int i) {
        int iPFY = com.bytedance.sdk.openadsdk.core.ZMn.gq().pFY(i);
        if (3 == iPFY) {
            this.ax = false;
            this.gq = false;
        } else if (4 == iPFY) {
            this.ax = true;
        } else {
            int iAx = com.bytedance.sdk.component.utils.fw.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb());
            if (1 == iPFY) {
                this.ax = false;
                this.gq = iwK.gq(iAx);
            } else if (2 == iPFY) {
                if (iwK.jK(iAx) || iwK.gq(iAx) || iwK.cHk(iAx)) {
                    this.ax = false;
                    this.gq = true;
                }
            } else if (5 == iPFY && (iwK.gq(iAx) || iwK.cHk(iAx))) {
                this.ax = false;
                this.gq = true;
            }
        }
        if (this.gq) {
            return;
        }
        this.pFY = 3;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void h_() {
        this.cHk = false;
        this.pn = true;
        this.pFY = 3;
        com.bytedance.sdk.openadsdk.gb.pFY.ax axVar = this.MW;
        if (axVar != null) {
            axVar.pFY(null);
        }
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void i_() {
        this.cHk = false;
        this.pn = false;
        this.pFY = 2;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void j_() {
        this.cHk = false;
        this.pFY = 5;
        com.bytedance.sdk.component.adexpress.pFY.pFY pfy = this.rpe;
        if (pfy != null && pfy.pFY() != null) {
            this.rpe.pFY().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.gb.pFY.ax axVar = this.MW;
        if (axVar != null) {
            axVar.ax(null);
        }
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.ax) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.ax) gqVar).onvideoComplate();
        }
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
    public void pFY() {
    }

    private void lw() {
        try {
            this.OR = new com.bytedance.sdk.openadsdk.multipro.pFY.gb();
            YM ym = new YM(this.id, this.Rct, this.LQ, this.lw, this.nU);
            this.gb = ym;
            ym.setShouldCheckNetChange(false);
            this.gb.setControllerStatusCallBack(new cHk.pFY() { // from class: com.bytedance.sdk.openadsdk.core.id.BPf.2
                @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.pFY
                public void gb(boolean z, long j, long j2, long j3, boolean z2) {
                    BPf.this.OR.gb = z;
                    BPf.this.OR.jK = j;
                    BPf.this.OR.cHk = j2;
                    BPf.this.OR.Czi = j3;
                    BPf.this.OR.gq = z2;
                }
            });
            this.gb.setVideoAdLoadListener(this);
            this.gb.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.LQ)) {
                this.gb.setIsAutoPlay(this.ax ? this.Is.isAutoPlay() : this.gq);
            } else if ("open_ad".equals(this.LQ)) {
                this.gb.setIsAutoPlay(true);
            } else {
                this.gb.setIsAutoPlay(this.gq);
            }
            if ("open_ad".equals(this.LQ)) {
                this.gb.gb(true, "initVideo");
            } else {
                boolean zPFY = com.bytedance.sdk.openadsdk.core.ZMn.gq().pFY(String.valueOf(this.jK));
                this.ED = zPFY;
                this.gb.gb(zPFY, "initVideo");
            }
            this.gb.gq();
        } catch (Exception unused) {
            this.gb = null;
        }
    }

    private void setShowAdInteractionView(boolean z) {
        YM ym = this.gb;
        if (ym != null) {
            ym.setShowAdInteractionView(z);
        }
    }

    public boolean Db() {
        return this.nU;
    }

    public void YM() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.vA;
        if (chk != null) {
            chk.kf();
            return;
        }
        YM ym = this.gb;
        if (ym != null) {
            ym.kf();
        }
    }

    public YM getExpressVideoView() {
        return this.gb;
    }

    public com.bytedance.sdk.openadsdk.gb.pFY.ax getVideoAdListener() {
        return this.MW;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.Db.pFY.ax getVideoController() {
        YM ym = this.gb;
        if (ym != null) {
            return ym.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.pFY.gb getVideoModel() {
        return this.OR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public int jK() {
        YM ym;
        if (this.pFY == 3 && (ym = this.gb) != null) {
            ym.gq();
        }
        YM ym2 = this.gb;
        if (ym2 != null && ym2.getNativeVideoController().pn()) {
            this.pFY = 1;
        }
        Czi(this.pFY);
        return this.pFY;
    }

    public void kf() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.vA;
        if (chk != null) {
            chk.Db();
            return;
        }
        YM ym = this.gb;
        if (ym != null) {
            ym.Db();
        }
    }

    public void pn() {
        this.Db = new FrameLayout(this.id);
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.Rct;
        int iItR = bwt != null ? bwt.ItR() : 0;
        this.jK = iItR;
        gq(iItR);
        lw();
        addView(this.Db, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.Rct.Czi() { // from class: com.bytedance.sdk.openadsdk.core.id.BPf.1
            @Override // com.bytedance.sdk.openadsdk.Rct.Czi
            public void gb(final com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
                UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.BPf.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BPf.this.gb(pnVar, true);
                    }
                });
            }
        });
    }

    public void setBackupVideoView(com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk) {
        this.vA = chk;
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.gb.pFY.ax axVar) {
        this.MW = axVar;
    }

    private void pFY(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.fw) - j);
        int i = this.fw;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || this.CJb.contains(this.BPf)) {
            return;
        }
        if (this.fw > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.BPf.4
                @Override // java.lang.Runnable
                public void run() {
                    BPf.this.gb.setCanInterruptVideoPlay(true);
                    BPf.this.gb.performClick();
                    BPf bPf = BPf.this;
                    bPf.pFY(bPf.fw, bPf.BPf);
                }
            }, iAbs);
        } else {
            this.gb.setCanInterruptVideoPlay(true);
            this.gb.performClick();
            pFY(this.fw, this.BPf);
        }
        this.CJb.add(this.BPf);
    }

    public void ZMn() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.ax videoController = getVideoController();
        if (Ll1.IL1Iii(videoController)) {
            videoController.gb(3, true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.component.adexpress.pFY.kf
    public void gb(com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar, com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        this.ixo = gqVar;
        this.Ofk = gqVar.ax();
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar2 = this.ixo;
        if ((gqVar2 instanceof Wm) && ((Wm) gqVar2).YM() != null) {
            ((Wm) this.ixo).YM().gb((kf) this);
        }
        if (pnVar != null && pnVar.pFY()) {
            gb(pnVar);
        }
        super.gb(gqVar, pnVar);
    }

    private void gb(final com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        if (pnVar == null) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.BPf.3
            @Override // java.lang.Runnable
            public void run() {
                BPf.this.ax(pnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(com.bytedance.sdk.component.adexpress.pFY.pn pnVar, boolean z) {
        int i;
        double dJK = pnVar.jK();
        double dCHk = pnVar.cHk();
        double dCzi = pnVar.Czi();
        double dOfk = pnVar.Ofk();
        if ((dCzi == 0.0d || dOfk == 0.0d) && (i = this.Ofk) != 7 && i != 10 && i != 9) {
            return false;
        }
        int iPFY = Lb.pFY(this.id, (float) dJK);
        int iPFY2 = Lb.pFY(this.id, (float) dCHk);
        int iPFY3 = Lb.pFY(this.id, (float) dCzi);
        int iPFY4 = Lb.pFY(this.id, (float) dOfk);
        float fMin = Math.min(Math.min(Lb.pFY(this.id, pnVar.Is()), Lb.pFY(this.id, pnVar.Rct())), Math.min(Lb.pFY(this.id, pnVar.Db()), Lb.pFY(this.id, pnVar.pn())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Db.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iPFY3, iPFY4);
        }
        layoutParams.width = iPFY3;
        layoutParams.height = iPFY4;
        layoutParams.topMargin = iPFY2;
        layoutParams.leftMargin = iPFY;
        layoutParams.setMarginStart(iPFY);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.Db.setLayoutParams(layoutParams);
        Lb.pFY(this.Db, fMin);
        YM ym = this.gb;
        if (ym == null || !z) {
            return true;
        }
        ym.gb(iPFY3, iPFY4);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public long gq() {
        return this.pst;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public long ax() {
        return this.pst;
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(boolean z, String str) {
        YM ym;
        if (this.Rct.GV() || (ym = this.gb) == null) {
            return;
        }
        ym.gb(z, str);
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(int i) {
        YM ym = this.gb;
        if (ym == null) {
            return;
        }
        if (i == 1) {
            ym.gb(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            ym.setCanInterruptVideoPlay(true);
            this.gb.performClick();
        } else if (i == 4) {
            ym.getNativeVideoController().jK();
        } else {
            if (i != 5) {
                return;
            }
            ym.gb(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.component.adexpress.pFY.Ofk
    public void gb(View view, int i, com.bytedance.sdk.component.adexpress.ax axVar) {
        if (i == -1 || axVar == null) {
            return;
        }
        if (i == 11) {
            try {
                YM ym = this.gb;
                if (ym != null) {
                    ym.setCanInterruptVideoPlay(true);
                    this.gb.performClick();
                    if (this.pn) {
                        this.gb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.AHb).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.gb(view, i, axVar);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.InterfaceC0185ax
    public void gb(long j, long j2) {
        this.cHk = false;
        int i = this.pFY;
        if (i != 5 && i != 3 && j > this.pst) {
            this.pFY = 2;
        }
        this.pst = j;
        this.oD = j2;
        com.bytedance.sdk.component.adexpress.pFY.pFY pfy = this.rpe;
        if (pfy != null && pfy.pFY() != null) {
            this.rpe.pFY().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.pFY.gq<? extends View> gqVar = this.ixo;
        if (gqVar instanceof com.bytedance.sdk.openadsdk.core.Is.cHk.ax) {
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.ax) gqVar).setTimeUpdate(((int) (j2 - j)) / 1000);
            ((com.bytedance.sdk.openadsdk.core.Is.cHk.ax) this.ixo).gb(j, j2);
        }
        pFY(j, j2);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gq
    public void gb(int i, int i2) {
        this.pst = this.oD;
        this.pFY = 4;
        com.bytedance.sdk.openadsdk.gb.pFY.ax axVar = this.MW;
        if (axVar != null) {
            axVar.gb(i, i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.id.kf
    public void gb(int i, String str) {
        this.fw = i;
        this.BPf = str;
    }
}
