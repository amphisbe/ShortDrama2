package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Is extends Rct {
    @Override // com.bytedance.sdk.openadsdk.component.reward.view.Rct
    public boolean gb() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.Rct
    public void gb(int i, int i2) {
        super.gb(i, i2);
        if (bwT.jK(this.gq) && this.gq.fOT() == 3 && this.gq.gX() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.ax.iwK.findViewById(YM.LQ);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.gq.Rnz() == 1) {
                    int iPFY = Lb.pFY(ZMn.gb(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iPFY;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public Is(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar);
    }
}
