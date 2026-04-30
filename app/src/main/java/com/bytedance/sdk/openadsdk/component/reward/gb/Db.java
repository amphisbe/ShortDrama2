package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Db {
    private final Activity ax;
    private boolean cHk;
    com.bytedance.sdk.openadsdk.component.reward.top.ax gb;
    private final gb gq;
    private boolean jK = false;
    com.bytedance.sdk.component.adexpress.dynamic.gq pFY;

    public void ax(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.setShowSound(z);
    }

    public void gb() {
        if (this.jK) {
            return;
        }
        this.jK = true;
        gb gbVar = this.gq;
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = gbVar.fOT;
        if (axVar != null) {
            this.gb = axVar;
            this.cHk = true;
        } else {
            this.gb = (com.bytedance.sdk.openadsdk.component.reward.top.ax) gbVar.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.XlP);
        }
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar2 = this.gb;
        if (axVar2 != null) {
            axVar2.gb(this.gq.pFY);
            if (this.gq.pFY.QU()) {
                gb(false);
            } else {
                gb(this.gq.pFY.EIm());
            }
        }
    }

    public void gq(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.setShowSkip(z);
    }

    public void jK(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.setSkipEnable(z);
    }

    public void pFY(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.gb;
        if (axVar != null) {
            axVar.setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.dynamic.gq gqVar = this.pFY;
        if (gqVar != null) {
            gqVar.setSoundMute(z);
        }
    }

    public Db(gb gbVar) {
        this.ax = gbVar.Lb;
        this.gq = gbVar;
    }

    public void ax() {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.showSkipButton();
    }

    public void gq() {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.gb;
        if (axVar != null) {
            axVar.clickSkip();
        }
    }

    public void jK() {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.setSkipInvisiable();
    }

    public void pFY() {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.showCountDownText();
    }

    public void gb(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.setShowDislike(z);
    }

    public void gb(String str, CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.setTime(String.valueOf(str), charSequence);
    }

    public void gb(CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar;
        if (this.cHk || (axVar = this.gb) == null) {
            return;
        }
        axVar.setSkipText(charSequence);
    }

    public void gb(String str) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.gb;
        if (axVar != null) {
            axVar.clickSound(str);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.component.reward.top.pFY pfy) {
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.gb;
        if (axVar != null) {
            axVar.setListener(pfy);
        }
    }

    public void gb(com.bytedance.sdk.component.adexpress.dynamic.gq gqVar) {
        this.pFY = gqVar;
    }

    public void gb(int i) {
        View viewFindViewById;
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.gb;
        if (axVar == null || axVar.getITopLayout() == null || i == 0 || (viewFindViewById = this.gb.getITopLayout().findViewById(520093713)) == null || !(viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || viewFindViewById.getWidth() <= 0 || viewFindViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        viewFindViewById.getLocationOnScreen(iArr);
        int width = i - (iArr[0] + viewFindViewById.getWidth());
        if (width < Lb.pFY(this.ax, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin += Lb.pFY(this.ax, 16.0f) - width;
            viewFindViewById.requestLayout();
        }
    }
}
