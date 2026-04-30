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
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class id extends FrameLayout {
    private com.bytedance.sdk.openadsdk.core.jK.Ofk Czi;
    private com.bytedance.sdk.openadsdk.core.pFY.gb Is;
    private boolean LQ;
    private bwT Ofk;
    private TextView ax;
    private PAGLogoView cHk;
    private boolean gb;
    private YM gq;
    private String id;
    private TextView jK;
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
        boolean z = this.Ofk.Rnz() == 1;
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
        this.Czi = ofk2;
        ofk2.setEllipsize(truncateAt);
        this.Czi.setGravity(17);
        this.Czi.setMaxLines(2);
        this.Czi.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.Czi.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Lb.pFY(context, 8.0f);
        jKVar.addView(this.Czi, layoutParams3);
        this.gq = new YM(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Lb.pFY(context, 16.0f));
        layoutParams4.topMargin = Lb.pFY(context, 12.0f);
        this.gq.setVisibility(8);
        jKVar.addView(this.gq, layoutParams4);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.jK = ofk3;
        ofk3.setId(520093707);
        this.jK.setGravity(17);
        this.jK.setText(com.bytedance.sdk.component.utils.bwT.gb(context, "tt_video_download_apk"));
        this.jK.setTextColor(-1);
        this.jK.setTextSize(2, 16.0f);
        this.jK.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, Lb.pFY(context, 44.0f));
        layoutParams5.topMargin = Lb.pFY(context, 54.0f);
        jKVar.addView(this.jK, layoutParams5);
        if (!this.LQ && this.Ofk.le() && ixo.ax(this.Ofk)) {
            this.jK.setVisibility(8);
        }
        this.cHk = PAGLogoView.createPAGLogoViewByMaterial(context, this.Ofk);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, Lb.pFY(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = Lb.pFY(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = Lb.pFY(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = Lb.pFY(context, 24.0f);
        }
        addView(this.cHk, layoutParams6);
    }

    public void gb(bwT bwt, String str, com.bytedance.sdk.openadsdk.core.pFY.gb gbVar, boolean z) {
        this.Ofk = bwt;
        this.id = str;
        this.LQ = z;
        this.Is = gbVar;
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        this.Is = gbVar;
        TextView textView = this.jK;
        if (textView != null) {
            textView.setOnClickListener(gbVar);
            this.jK.setOnTouchListener(this.Is);
        }
    }

    public id(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.YM.osh);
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
        this.jK.setOnClickListener(this.Is);
        this.jK.setOnTouchListener(this.Is);
        String strJoy = this.Ofk.Joy();
        if (!TextUtils.isEmpty(strJoy)) {
            this.jK.setText(strJoy);
        }
        if (this.pFY != null && this.Ofk.SMs() != null && !TextUtils.isEmpty(this.Ofk.SMs().gb())) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.Ofk.SMs(), this.pFY, this.Ofk);
        }
        YM ym = this.gq;
        if (ym != null) {
            Lb.gb((TextView) null, ym, this.Ofk);
            if (this.Ofk.pqc() != null) {
                this.gq.setVisibility(0);
            }
        }
        if (this.ax != null) {
            if (this.Ofk.pqc() != null && !TextUtils.isEmpty(this.Ofk.pqc().pFY())) {
                this.ax.setText(this.Ofk.pqc().pFY());
            } else if (!TextUtils.isEmpty(this.Ofk.Bt())) {
                this.ax.setText(this.Ofk.Bt());
            } else {
                this.ax.setVisibility(8);
            }
        }
        if (this.Czi != null) {
            String strAqy = this.Ofk.Aqy();
            if (!TextUtils.isEmpty(strAqy)) {
                this.Czi.setText(strAqy);
            } else {
                this.Czi.setVisibility(8);
            }
        }
        this.cHk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.id.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/id$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_id$1_onClick_2d625e978cbf5b32d8d7cd9cefffa7fe(view);
            }

            public void safedk_id$1_onClick_2d625e978cbf5b32d8d7cd9cefffa7fe(View p0) {
                try {
                    View p02 = id.this;
                    TTWebsiteActivity.gb(p02.getContext(), id.this.Ofk, id.this.id);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
