package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Is {
    private com.bytedance.sdk.openadsdk.core.widget.Ofk ax;
    protected View gb = jK();
    private com.bytedance.sdk.openadsdk.core.widget.ZMn gq;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk jK;
    protected Context pFY;

    public View gb() {
        return this.gb;
    }

    public void gq() {
        this.gb = null;
        this.pFY = null;
    }

    private View jK() {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(this.pFY);
        jKVar.setGravity(1);
        jKVar.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.widget.ZMn zMn = new com.bytedance.sdk.openadsdk.core.widget.ZMn(this.pFY);
        this.gq = zMn;
        zMn.setId(520093745);
        int iPFY = Lb.pFY(this.pFY, 64.0f);
        jKVar.addView(this.gq, new LinearLayout.LayoutParams(iPFY, iPFY));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this.pFY);
        this.jK = ofk;
        ofk.setId(520093746);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Lb.pFY(this.pFY, 219.0f), -2);
        layoutParams.topMargin = Lb.pFY(this.pFY, 16.0f);
        this.jK.setLayoutParams(layoutParams);
        this.jK.setEllipsize(TextUtils.TruncateAt.END);
        this.jK.setGravity(17);
        this.jK.setMaxWidth(Lb.pFY(this.pFY, 150.0f));
        this.jK.setMaxLines(2);
        this.jK.setTextColor(-1);
        this.jK.setTextSize(1, 16.0f);
        jKVar.addView(this.jK);
        this.ax = new com.bytedance.sdk.openadsdk.core.widget.Ofk(this.pFY);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(Lb.pFY(this.pFY, 219.0f), Lb.pFY(this.pFY, 6.0f));
        layoutParams2.topMargin = Lb.pFY(this.pFY, 32.0f);
        jKVar.addView(this.ax, layoutParams2);
        return jKVar;
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk ax() {
        return this.jK;
    }

    public void gb(int i) {
        this.ax.setProgress(i);
    }

    public com.bytedance.sdk.openadsdk.core.widget.ZMn pFY() {
        return this.gq;
    }

    public Is(Context context) {
        this.pFY = context;
    }
}
