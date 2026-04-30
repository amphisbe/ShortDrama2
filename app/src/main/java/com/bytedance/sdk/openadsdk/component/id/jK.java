package com.bytedance.sdk.openadsdk.component.id;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.id.jK;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class jK extends ax {
    gb Db;

    public interface gb {
        void gb(View view, int i);
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax, com.bytedance.sdk.openadsdk.core.jK.Czi, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public com.bytedance.sdk.openadsdk.core.jK.gq getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public com.bytedance.sdk.openadsdk.core.jK.Ofk getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public YM getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.id.ax
    public View getUserInfo() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.component.id.ax, com.bytedance.sdk.openadsdk.core.jK.Czi, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void gb(Context context, bwT bwt) {
        com.bytedance.sdk.openadsdk.core.id.jK jKVar = new com.bytedance.sdk.openadsdk.core.id.jK(context);
        com.bytedance.sdk.openadsdk.core.id.gq.gb().ax(jKVar);
        jKVar.gb(bwt, new jK.pFY() { // from class: com.bytedance.sdk.openadsdk.component.id.jK.1
            @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
            public void gb(int i, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
            public void k_() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
            public View gb() {
                Czi czi = jK.this.Ofk;
                if (czi != null) {
                    return czi.getTopDislike();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
            public View pFY() {
                return jK.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.jK.pFY
            public void gb(View view, int i) {
                gb gbVar = jK.this.Db;
                if (gbVar != null) {
                    gbVar.gb(view, i);
                }
            }
        }, "open_ad");
        addView(jKVar, new ViewGroup.LayoutParams(-1, -1));
        jKVar.CJb();
        int iPFY = Lb.pFY(context, 9.0f);
        int iPFY2 = Lb.pFY(context, 10.0f);
        this.gq = PAGLogoView.createPAGLogoViewByMaterial(context, bwt);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, Lb.pFY(context, 14.0f));
        layoutParams.leftMargin = iPFY2;
        layoutParams.bottomMargin = iPFY2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.gq, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.ax axVar = new com.bytedance.sdk.openadsdk.core.widget.ax(context);
        this.Rct = axVar;
        axVar.setPadding(iPFY, 0, iPFY, 0);
        this.Rct.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Lb.pFY(context, 32.0f), Lb.pFY(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, iPFY2, iPFY2);
        addView(this.Rct, layoutParams2);
        View view = this.Ofk;
        if (view != null) {
            addView(view);
        }
    }

    public void setRenderListener(gb gbVar) {
        this.Db = gbVar;
    }

    public jK(Context context, bwT bwt) {
        super(context);
        gb(context, bwt);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Db = null;
    }
}
