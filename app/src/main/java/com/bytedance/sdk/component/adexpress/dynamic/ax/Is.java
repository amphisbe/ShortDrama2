package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.component.utils.ixo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Is implements Czi<ViewGroup> {
    private final com.bytedance.sdk.component.adexpress.cHk.LQ gb;
    private final FrameLayout pFY;

    private void gb(Context context, FrameLayout frameLayout, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -ixo.gb(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(bwT.pFY(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, ixo.gb(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(bwT.pFY(context, "tt_splash_brush_mask_hint")));
        if (czi != null && !TextUtils.isEmpty(czi.xQf())) {
            textView2.setText(czi.xQf());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public ViewGroup ax() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void pFY() {
        this.gb.cHk();
        ViewParent parent = this.pFY.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.pFY);
        }
    }

    public Is(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi, String str, String str2) {
        int iTd;
        com.bytedance.sdk.component.adexpress.cHk.LQ lq = new com.bytedance.sdk.component.adexpress.cHk.LQ(context);
        this.gb = lq;
        lq.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.pFY = frameLayout;
        frameLayout.addView(lq, new FrameLayout.LayoutParams(-2, -2));
        double dCp = czi.Cp();
        dCp = dCp == 0.0d ? 1.0d : dCp;
        double dTXb = czi.TXb();
        double d = dTXb != 0.0d ? dTXb : 1.0d;
        if ("22".equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        if ("20".equals(str2)) {
            gb(context, frameLayout, czi);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 81;
            if (czi.td() > 0) {
                iTd = czi.td();
            } else if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                iTd = 0;
            } else {
                iTd = 120;
            }
            layoutParams2.bottomMargin = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, iTd);
            frameLayout.setLayoutParams(layoutParams2);
            frameLayout.setClipChildren(false);
            return;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) jKVar.getDynamicWidth()) * 0.32d * dCp), (int) (((double) jKVar.getDynamicWidth()) * 0.32d * d));
        layoutParams3.gravity = 17;
        frameLayout.setLayoutParams(layoutParams3);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Czi
    public void gb() {
        this.gb.Ofk();
    }
}
