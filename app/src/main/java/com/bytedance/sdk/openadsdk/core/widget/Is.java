package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Is extends FrameLayout {
    private bwT Czi;
    private String Ofk;
    private TextView ax;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk cHk;
    private boolean gb;
    private YM gq;
    private com.bytedance.sdk.openadsdk.core.pFY.gb id;
    private PAGLogoView jK;
    private ZMn pFY;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void pFY() {
        Context context = getContext();
        boolean z = this.Czi.Rnz() == 1;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setGravity(1);
        jKVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(Lb.pFY(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iPFY = Lb.pFY(context, 24.0f);
        layoutParams.rightMargin = iPFY;
        layoutParams.leftMargin = iPFY;
        addView(jKVar, layoutParams);
        ZMn zMn = new ZMn(context);
        this.pFY = zMn;
        zMn.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(Lb.pFY(context, 80.0f), Lb.pFY(context, 80.0f));
        layoutParams2.bottomMargin = Lb.pFY(context, 12.0f);
        jKVar.addView(this.pFY, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.ax = ofk;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        this.ax.setGravity(17);
        this.ax.setMaxLines(2);
        this.ax.setMaxWidth(Lb.pFY(context, 180.0f));
        this.ax.setTextColor(-1);
        this.ax.setTextSize(2, 24.0f);
        jKVar.addView(this.ax, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.cHk = ofk2;
        ofk2.setEllipsize(truncateAt);
        this.cHk.setGravity(17);
        this.cHk.setMaxLines(2);
        this.cHk.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.cHk.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Lb.pFY(context, 8.0f);
        jKVar.addView(this.cHk, layoutParams3);
        this.gq = new YM(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Lb.pFY(context, 16.0f));
        layoutParams4.topMargin = Lb.pFY(context, 12.0f);
        this.gq.setVisibility(8);
        jKVar.addView(this.gq, layoutParams4);
        this.jK = PAGLogoView.createPAGLogoViewByMaterial(context, this.Czi);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, Lb.pFY(context, 14.0f));
        layoutParams5.gravity = 8388691;
        layoutParams5.leftMargin = Lb.pFY(context, 18.0f);
        if (z) {
            layoutParams5.bottomMargin = Lb.pFY(context, 61.0f);
        } else {
            layoutParams5.bottomMargin = Lb.pFY(context, 24.0f);
        }
        addView(this.jK, layoutParams5);
    }

    public void gb(bwT bwt, String str, com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        this.Czi = bwt;
        this.Ofk = str;
        this.id = gbVar;
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        this.id = gbVar;
    }

    public Is(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.YM.Xr);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            gb();
        }
    }

    private void gb() {
        if (this.gb) {
            return;
        }
        this.gb = true;
        pFY();
        if (this.pFY != null && this.Czi.SMs() != null && !TextUtils.isEmpty(this.Czi.SMs().gb())) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.Czi.SMs(), this.pFY, this.Czi);
        }
        YM ym = this.gq;
        if (ym != null) {
            Lb.gb((TextView) null, ym, this.Czi);
            if (this.Czi.pqc() != null) {
                this.gq.setVisibility(0);
            }
        }
        if (this.ax != null) {
            if (this.Czi.pqc() != null && !TextUtils.isEmpty(this.Czi.pqc().pFY())) {
                this.ax.setText(this.Czi.pqc().pFY());
            } else if (!TextUtils.isEmpty(this.Czi.Bt())) {
                this.ax.setText(this.Czi.Bt());
            } else {
                this.ax.setVisibility(8);
            }
        }
        if (this.cHk != null) {
            String strAqy = this.Czi.Aqy();
            if (!TextUtils.isEmpty(strAqy)) {
                this.cHk.setText(strAqy);
            } else {
                this.cHk.setVisibility(8);
            }
        }
        this.jK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.Is.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/Is$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_Is$1_onClick_055a1b2f147ed7209fa60a69c558036f(view);
            }

            public void safedk_Is$1_onClick_055a1b2f147ed7209fa60a69c558036f(View p0) {
                try {
                    View p02 = Is.this;
                    TTWebsiteActivity.gb(p02.getContext(), Is.this.Czi, Is.this.Ofk);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
