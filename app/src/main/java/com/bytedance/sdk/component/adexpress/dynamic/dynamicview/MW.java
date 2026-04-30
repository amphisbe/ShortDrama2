package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class MW extends cHk implements com.bytedance.sdk.component.adexpress.dynamic.jK {
    boolean CJb;
    TextView gb;
    FrameLayout pFY;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK
    public boolean jK() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void ax(View view) {
        if (view == this.gb || view == ((cHk) this).BPf) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.gb.cHk)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            ax(viewGroup.getChildAt(i));
            i++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.jK
    public void gb() {
        this.gb.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.jK
    public void setTimeUpdate(int i) {
        if (!this.Db.LQ().jK().HSF() || i <= 0 || this.CJb) {
            this.CJb = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                ax(getChildAt(i2));
            }
            this.gb.setVisibility(8);
            return;
        }
        String str = (i >= 60 ? "0" + (i / 60) : "00") + ":";
        int i3 = i % 60;
        this.gb.setText(i3 > 9 ? str + i3 : str + "0" + i3);
        this.gb.setVisibility(0);
    }

    public MW(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        super(context, dynamicRootView, ofk);
        this.CJb = false;
        View view = new View(context);
        this.kf = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.gb = new TextView(context);
        this.pFY = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.gb.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.gb.setBackground(gradientDrawable);
        this.gb.setTextSize(10.0f);
        this.gb.setGravity(17);
        this.gb.setTextColor(-1);
        this.gb.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            addView(this.pFY, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.gb);
        addView(this.kf, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.gq.pFY()) {
            addView(this.pFY, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.pFY;
        dynamicRootView.setVideoListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.cHk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nU
    public boolean id() {
        super.id();
        double dJK = 0.0d;
        double dGq = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofkRct = this.Db; ofkRct != null; ofkRct = ofkRct.Rct()) {
            double dCHk = dGq + ((double) ofkRct.cHk());
            double dCzi = dJK + ((double) ofkRct.Czi());
            dGq = dCHk - ((double) ofkRct.gq());
            dJK = dCzi - ((double) ofkRct.jK());
        }
        try {
            float f = (float) dGq;
            int iGb = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), f);
            int iGb2 = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), f + this.jK);
            if (com.bytedance.sdk.component.adexpress.gq.pFY.gb(getContext())) {
                int dynamicWidth = ((fw) this.pn.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - iGb2;
                iGb2 = dynamicWidth - iGb;
                iGb = i;
            }
            if (!"open_ad".equals(this.pn.getRenderRequest().gq())) {
                float f2 = (float) dJK;
                ((fw) this.pn.getChildAt(0)).gb.gb(iGb, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), f2), iGb2, (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(getContext(), f2 + this.cHk));
            } else {
                this.pn.videoView = this.pFY;
            }
        } catch (Exception unused) {
        }
        this.pn.updateRenderInfoForVideo(dGq, dJK, this.jK, this.cHk, this.Rct.kf());
        return true;
    }
}
