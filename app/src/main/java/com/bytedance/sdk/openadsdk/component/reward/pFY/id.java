package com.bytedance.sdk.openadsdk.component.reward.pFY;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class id extends pFY {
    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void Czi() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean cHk() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void gb(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean jK() {
        return true;
    }

    public static boolean gb(bwT bwt) {
        return ixo.Czi(bwt) || ixo.ZMn(bwt);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void BPf() {
        if (this.gb.lw.Ofk(com.bytedance.sdk.openadsdk.component.reward.gb.Ofk.ax) && ixo.ZMn(this.gb.pFY)) {
            this.gb.lw.ax("return_foreground");
            com.bytedance.sdk.openadsdk.core.widget.pFY pfy = this.Db;
            if ((pfy == null || !pfy.isShowing()) && this.gb.lw.pFY() >= 0.0f) {
                this.gb.lw.jK(0);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void ZMn() {
        if (ixo.Ofk(this.pFY) && this.gb.MW.iwK() && !this.gb.MW.HzY()) {
            fw();
        }
        if (ixo.Czi(this.gb.pFY)) {
            if (DeviceUtils.Czi() == 0) {
                this.gb.td = true;
            }
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.gb;
            if (gbVar.td) {
                gbVar.vA.pFY(true);
                this.gb.lw.jK(true);
            }
        }
        this.gb.Kj.gb();
    }

    public id(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void CJb() {
        super.CJb();
        if (ixo.ZMn(this.gb.pFY)) {
            this.LQ.removeMessages(600);
            this.gb.lw.ax("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void eo() {
        super.eo();
        if (ixo.ZMn(this.gb.pFY)) {
            this.LQ.removeMessages(600);
            this.gb.lw.ax("go_background");
        }
    }
}
