package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PAGLogoView extends LinearLayout {
    protected int containerHeight;
    private com.bytedance.sdk.openadsdk.core.jK.gq mAdLogo;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk mAdText;

    public PAGLogoView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void initData(bwT bwt) {
        if (bwt == null) {
            return;
        }
        initData(bwt.wIL());
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = this.containerHeight;
        super.setLayoutParams(com.bytedance.sdk.openadsdk.core.jK.id.gb(this, layoutParams));
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static PAGLogoView createPAGLogoViewByMaterial(Context context, bwT bwt) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.initData(bwt);
        return pAGLogoView;
    }

    private void initView(Context context) {
        int iPFY = Lb.pFY(context, 2.0f);
        this.containerHeight = Lb.pFY(getContext(), 12.0f);
        this.mAdLogo = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Lb.pFY(context, 14.0f), Lb.pFY(context, 6.0f));
        layoutParams.leftMargin = iPFY;
        this.mAdLogo.setLayoutParams(layoutParams);
        this.mAdLogo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.mAdText = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, this.containerHeight);
        layoutParams2.leftMargin = iPFY;
        layoutParams2.rightMargin = iPFY;
        this.mAdText.setLayoutParams(layoutParams2);
        this.mAdText.setTextSize(1, 8.0f);
        this.mAdText.setGravity(17);
        this.mAdText.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(this.mAdLogo);
        addView(this.mAdText);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius(iPFY);
        setBackground(gradientDrawable);
        setGravity(16);
    }

    public void initData(com.bytedance.sdk.openadsdk.core.model.pFY pfy) {
        if (pfy == null) {
            return;
        }
        if (pfy.jK()) {
            this.mAdLogo.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb(), "tt_ad_logo"));
        } else {
            String strGb = pfy.gb();
            if (TextUtils.isEmpty(strGb)) {
                this.mAdLogo.setVisibility(8);
            } else {
                if (strGb.contains("logo")) {
                    this.mAdLogo.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb(), "tt_ad_logo"));
                } else {
                    com.bytedance.sdk.openadsdk.id.gq.gb(strGb).ax(1).gb(this.mAdLogo);
                }
                this.mAdLogo.setVisibility(0);
            }
        }
        String strPFY = pfy.pFY();
        if (pfy.jK()) {
            this.mAdText.setText(com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), "tt_logo_en"));
        } else if (TextUtils.isEmpty(strPFY)) {
            this.mAdText.setVisibility(8);
        } else {
            this.mAdText.setText(strPFY);
            this.mAdText.setVisibility(0);
        }
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @RequiresApi(api = 21)
    public PAGLogoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initView(context);
    }
}
