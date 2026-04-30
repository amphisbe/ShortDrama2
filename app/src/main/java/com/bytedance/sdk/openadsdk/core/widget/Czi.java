package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.ixo;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Czi extends com.bytedance.sdk.openadsdk.core.jK.Czi {
    private Ofk ax;
    private boolean cHk;
    private ZMn gb;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk gq;
    private boolean jK;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk pFY;

    @Override // com.bytedance.sdk.openadsdk.core.jK.Czi, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public boolean gb() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.Czi, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void gb(bwT bwt, int i) {
        if (!this.jK || bwt == null || this.cHk) {
            return;
        }
        this.cHk = true;
        boolean zHSF = bwt.HSF();
        if (zHSF || bwt.SMs() == null || TextUtils.isEmpty(bwt.SMs().gb())) {
            this.gb.setVisibility(8);
        } else {
            try {
                com.bytedance.sdk.openadsdk.id.gq.gb(bwt.SMs()).ax(1).gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, bwt.SMs().gb(), new ixo(this.gb)));
            } catch (Throwable unused) {
                this.gb.setVisibility(8);
            }
        }
        if (zHSF) {
            this.pFY.setText("Loading");
        } else if (TextUtils.isEmpty(bwt.Aqy())) {
            this.pFY.setVisibility(8);
        } else {
            this.pFY.setText(bwt.Aqy());
        }
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = this.gq;
        if (ofk != null) {
            ofk.setText(bwt.Joy());
        }
    }

    public com.bytedance.sdk.openadsdk.core.jK.Ofk getDownloadButton() {
        return this.gq;
    }

    public Ofk getLoadingProgressBar() {
        return this.ax;
    }

    public void pFY() {
        if (this.jK) {
            return;
        }
        this.jK = true;
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        ZMn zMn = new ZMn(context);
        this.gb = zMn;
        zMn.setId(520093745);
        int iPFY = Lb.pFY(context, 64.0f);
        this.gb.setLayoutParams(new RelativeLayout.LayoutParams(iPFY, iPFY));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.pFY = ofk;
        ofk.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Lb.pFY(context, 219.0f), -2);
        layoutParams2.topMargin = Lb.pFY(context, 16.0f);
        this.pFY.setLayoutParams(layoutParams2);
        this.pFY.setEllipsize(TextUtils.TruncateAt.END);
        this.pFY.setGravity(17);
        this.pFY.setMaxWidth(Lb.pFY(context, 150.0f));
        this.pFY.setMaxLines(2);
        this.pFY.setTextColor(-1);
        this.pFY.setTextSize(1, 16.0f);
        Ofk ofk2 = new Ofk(context);
        this.ax = ofk2;
        ofk2.setId(520093748);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(Lb.pFY(context, 219.0f), Lb.pFY(context, 6.0f));
        layoutParams3.topMargin = Lb.pFY(context, 24.0f);
        this.ax.setLayoutParams(layoutParams3);
        this.gq = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(Lb.pFY(context, 138.0f), Lb.pFY(context, 42.0f));
        layoutParams4.topMargin = Lb.pFY(context, 48.0f);
        this.gq.setLayoutParams(layoutParams4);
        this.gq.setTextColor(-1);
        this.gq.setTextSize(16.0f);
        this.gq.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(2, -1);
        gradientDrawable.setCornerRadius(layoutParams4.height / 2);
        this.gq.setBackground(gradientDrawable);
        linearLayout.addView(this.gb);
        linearLayout.addView(this.pFY);
        linearLayout.addView(this.ax);
        linearLayout.addView(this.gq);
        addView(linearLayout);
    }

    public void setProgress(int i) {
        Ofk ofk = this.ax;
        if (ofk != null) {
            ofk.setProgress(i);
        }
    }

    public Czi(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (gb()) {
            pFY();
        }
    }
}
