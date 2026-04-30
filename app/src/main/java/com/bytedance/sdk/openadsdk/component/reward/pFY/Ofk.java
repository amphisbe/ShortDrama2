package com.bytedance.sdk.openadsdk.component.reward.pFY;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.pFY.pFY;
import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ofk extends pFY {
    private com.bytedance.sdk.openadsdk.component.reward.view.ax kf;

    private boolean pst() {
        return bwT.jK(this.pFY);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void Czi() {
        this.cHk.gq(8);
        this.cHk.pFY(8);
        if (this.pFY.sF() == 2) {
            this.Ofk.gb(false);
            this.Ofk.ax(false);
            this.Ofk.gq(false);
            this.cHk.cHk(8);
            return;
        }
        this.Ofk.gb(this.pFY.EIm());
        this.Ofk.ax(pst());
        this.Ofk.gq(pst());
        if (pst()) {
            this.cHk.cHk(8);
        } else {
            this.Ofk.jK();
            this.cHk.cHk(0);
        }
    }

    public FrameLayout OR() {
        com.bytedance.sdk.openadsdk.component.reward.view.ax axVar = this.kf;
        if (axVar != null) {
            return axVar.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void gb(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.view.ax axVar = new com.bytedance.sdk.openadsdk.component.reward.view.ax(this.gb.Lb, this.Is);
        this.kf = axVar;
        axVar.setDownloadListener(this.Rct);
        com.bytedance.sdk.openadsdk.component.reward.view.ax axVar2 = this.kf;
        bwT bwt = this.pFY;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
        axVar2.gb(bwt, gbVar.HMo, gbVar.xQf, this.ax, this.gq);
        frameLayout.addView(this.kf.getInteractionStyleRootView());
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public pFY.gb gq() {
        return new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY.gb
            public void gb(boolean z) {
                if (Ofk.this.kf != null) {
                    Ofk.this.kf.setIsMute(z);
                }
            }
        };
    }

    public Ofk(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean cHk() {
        return pst();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean jK() {
        return pst();
    }

    public static boolean gb(bwT bwt) {
        return (bwt.BQT() || bwt.wIH() == 100.0f) ? false : true;
    }
}
