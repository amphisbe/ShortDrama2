package com.bytedance.sdk.openadsdk.component.reward.pFY;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax extends pFY {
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
        return false;
    }

    public static boolean gb(bwT bwt) {
        CJb.ax(bwt);
        return CJb.ax(bwt);
    }

    private void pFY(com.bytedance.sdk.openadsdk.component.reward.view.id idVar) {
        if (idVar == null) {
            return;
        }
        Context context = idVar.getContext();
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(1);
        idVar.addView(jKVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar.setId(YM.nU);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 100.0f;
        jKVar.addView(axVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar2.setId(YM.LQ);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        axVar.addView(axVar2, layoutParams2);
        axVar2.addView(pFY.gb(context));
        if (this.pFY.ZU() != 3 && this.pFY.ZU() != 5) {
            com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
            gqVar.setId(YM.hgp);
            gqVar.setVisibility(8);
            gqVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(Lb.pFY(context, 28.0f), Lb.pFY(context, 28.0f));
            layoutParams3.gravity = 8388693;
            layoutParams3.rightMargin = Lb.pFY(context, 20.0f);
            layoutParams3.bottomMargin = Lb.pFY(context, 10.0f);
            axVar.addView(gqVar, layoutParams3);
        }
        com.bytedance.sdk.openadsdk.core.jK.ax axVar3 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar3.setId(YM.CJb);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 0.0f;
        jKVar.addView(axVar3, layoutParams4);
        axVar3.addView(gq.gb(context, this.gb.pFY));
        com.bytedance.sdk.openadsdk.component.reward.view.cHk.gb(axVar3, this.pFY);
        com.bytedance.sdk.openadsdk.component.reward.view.cHk.gb(axVar);
    }

    public ax(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void gb(com.bytedance.sdk.openadsdk.component.reward.view.id idVar) {
        pFY(idVar);
    }
}
