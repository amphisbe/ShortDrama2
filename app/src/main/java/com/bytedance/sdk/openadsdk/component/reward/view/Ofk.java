package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.gb.fw;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Ofk {
    private boolean ax;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb gb;
    private fw gq;
    private boolean jK;

    @Nullable
    private RFEndCardBackUpLayout pFY;

    public void gb() {
        if (this.ax) {
            return;
        }
        this.ax = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.gb.iwK.findViewById(YM.osh);
        this.pFY = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.gb);
        }
        if (this.gb.pFY.QU()) {
            this.gq = new fw(this.gb);
        }
    }

    public void pFY() {
        this.jK = true;
        Lb.gb((View) this.pFY, 0);
    }

    public void ax() {
        fw fwVar = this.gq;
        if (fwVar != null) {
            fwVar.gb();
        }
    }

    public void gq() {
        fw fwVar = this.gq;
        if (fwVar != null) {
            fwVar.pFY();
        }
    }

    public boolean jK() {
        return this.jK;
    }

    public Ofk(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.gb = gbVar;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.jK jKVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.pFY;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        Lb.gb(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Ofk.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/Ofk$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_Ofk$1_onClick_94f3e8a5aee0f87609d4114a51df2ac5(view);
            }

            public void safedk_Ofk$1_onClick_94f3e8a5aee0f87609d4114a51df2ac5(View p0) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        fw fwVar = this.gq;
        if (fwVar != null) {
            fwVar.gb(jKVar);
        }
    }

    public boolean gb(com.bytedance.sdk.openadsdk.component.reward.gb.YM ym) {
        this.jK = true;
        fw fwVar = this.gq;
        if (fwVar == null || !fwVar.gb(ym)) {
            return false;
        }
        Lb.gb((View) this.pFY, 0);
        return true;
    }

    public void gb(int i) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.pFY;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i);
    }
}
