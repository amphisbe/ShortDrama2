package com.bytedance.sdk.openadsdk.core.Is.pFY;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class jK extends com.bytedance.adsdk.ugeno.pFY.ax<FrameLayout> {
    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public FrameLayout gb() {
        FrameLayout frameLayout = new FrameLayout(this.pFY);
        com.bytedance.sdk.openadsdk.core.model.pFY pfy = new com.bytedance.sdk.openadsdk.core.model.pFY();
        pfy.gb(true);
        PAGLogoView pAGLogoView = new PAGLogoView(this.pFY);
        pAGLogoView.initData(pfy);
        frameLayout.addView(pAGLogoView);
        return frameLayout;
    }

    public jK(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
    }
}
