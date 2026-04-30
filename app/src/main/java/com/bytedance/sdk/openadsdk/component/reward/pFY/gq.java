package com.bytedance.sdk.openadsdk.component.reward.pFY;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.Rct;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.LQ;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.pn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq extends pFY {
    public static boolean gb(bwT bwt) {
        return CJb.pFY(bwt) || CJb.gq(bwt) || CJb.jK(bwt);
    }

    private static LinearLayout pFY(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setId(YM.ED);
        jKVar.setOrientation(1);
        jKVar.setVisibility(8);
        jKVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return jKVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void Czi() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public RFEndCardBackUpLayout Ofk() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean jK() {
        return true;
    }

    private static ImageView ax(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setScaleType(ImageView.ScaleType.FIT_XY);
        gqVar.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(context, "tt_up_slide"));
        gqVar.setId(YM.bwT);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Lb.pFY(context, 18.0f), Lb.pFY(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = Lb.pFY(context, 45.0f);
        gqVar.setLayoutParams(layoutParams);
        return gqVar;
    }

    public static void gb(bwT bwt, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        if (CJb.pFY(bwt)) {
            gb(frameLayout, bwt);
        } else if (CJb.gq(bwt) || CJb.jK(bwt)) {
            pFY(frameLayout, bwt);
        } else {
            pFY.gb(frameLayout, gbVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void Db() {
        Rct rct;
        CJb cJb;
        if (CJb.pFY(this.gb.pFY) && (rct = this.gb.Xia) != null && (cJb = rct.kf) != null) {
            if (cJb.gq()) {
                this.gb.Xia.pFY(0);
                this.gb.YM.set(true);
            } else {
                this.gb.ZMn.set(true);
                gb(true, false, true, 80);
            }
        }
        if (CJb.gq(this.gb.pFY) || CJb.jK(this.gb.pFY)) {
            gb(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public boolean cHk() {
        if (CJb.pFY(this.gb.pFY)) {
            return true;
        }
        return (CJb.gq(this.gb.pFY) || CJb.jK(this.gb.pFY)) ? false : true;
    }

    public gq(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar);
    }

    public static void pFY(FrameLayout frameLayout, bwT bwt) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar.setId(YM.CJb);
        frameLayout.addView(axVar, new FrameLayout.LayoutParams(-1, -1));
        axVar.addView(gb(context, bwt));
        LinearLayout linearLayoutPFY = pFY(context);
        linearLayoutPFY.setBackgroundColor(Color.parseColor("#99161823"));
        axVar.addView(linearLayoutPFY);
        linearLayoutPFY.addView(ax(context));
        com.bytedance.sdk.openadsdk.component.reward.view.cHk.gb(axVar, bwt);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar2.setId(YM.nU);
        frameLayout.addView(axVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar3 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar3.setId(YM.LQ);
        axVar2.addView(axVar3, new FrameLayout.LayoutParams(-1, -1));
        axVar3.addView(pFY.gb(context));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar4 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar4.setId(YM.fw);
        axVar4.setVisibility(8);
        axVar4.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        axVar3.addView(axVar4, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setId(YM.BPf);
        gqVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        axVar4.addView(gqVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.cHk.gb(axVar2);
        View lq = new LQ(context);
        lq.setId(YM.vA);
        lq.setClickable(true);
        lq.setFocusable(true);
        frameLayout.addView(lq, new FrameLayout.LayoutParams(-1, -1));
    }

    public static void gb(FrameLayout frameLayout, bwT bwt) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(1);
        frameLayout.addView(jKVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar.setId(YM.nU);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        jKVar.addView(axVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar2.setId(YM.LQ);
        axVar.addView(axVar2, new FrameLayout.LayoutParams(-1, -1));
        axVar2.addView(pFY.gb(context));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar3 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar3.setId(YM.fw);
        axVar3.setVisibility(8);
        axVar3.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        axVar2.addView(axVar3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setId(YM.BPf);
        gqVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        axVar3.addView(gqVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.cHk.gb(axVar);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar4 = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
        axVar4.setId(YM.CJb);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        jKVar.addView(axVar4, layoutParams3);
        axVar4.addView(gb(context, bwt));
        LinearLayout linearLayoutPFY = pFY(context);
        linearLayoutPFY.setBackgroundColor(Color.parseColor("#70161823"));
        axVar4.addView(linearLayoutPFY);
        linearLayoutPFY.addView(ax(context));
        com.bytedance.sdk.openadsdk.component.reward.view.cHk.gb(axVar4, bwt);
    }

    public static com.bytedance.sdk.component.id.cHk gb(Context context, bwT bwt) {
        com.bytedance.sdk.component.id.cHk chkPFY = com.bytedance.sdk.openadsdk.Db.gb.gb().pFY(bwt);
        if (chkPFY != null) {
            chkPFY.setLpPreRender(true);
            ViewGroup viewGroup = (ViewGroup) chkPFY.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(chkPFY);
            }
        } else {
            chkPFY = new com.bytedance.sdk.component.id.cHk(context, true);
            chkPFY.setLayerType(2, null);
        }
        Lb.gb((View) chkPFY, 0);
        chkPFY.setId(YM.eo);
        chkPFY.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return chkPFY;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void gb(com.bytedance.sdk.openadsdk.component.reward.view.id idVar) {
        gb(this.pFY, idVar, this.gb);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pFY.pFY
    public void gb(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar;
        pn pnVar;
        if (!CJb.gq(this.gb.pFY) || (pnVar = (gbVar = this.gb).Kj) == null) {
            return;
        }
        pnVar.gb(gbVar.pFY.BPf().pFY() * 1000);
    }
}
