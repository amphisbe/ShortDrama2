package com.bytedance.sdk.openadsdk.ax;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.ax.LQ;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class jK extends com.bytedance.sdk.openadsdk.core.jK.jK implements View.OnClickListener, LQ.ax {
    private final int Czi;
    private StateListDrawable cHk;
    private final LQ gq;
    private FilterWord jK;
    public static FilterWord gb = new FilterWord("100:1", "GOOD");
    public static FilterWord pFY = new FilterWord("100:2", "NOT_BAD");
    public static FilterWord ax = new FilterWord("100:3", "BAD");

    private void gb(int i) {
        if (i == 1) {
            this.jK = gb;
        } else if (i == 2) {
            this.jK = pFY;
        } else {
            if (i != 3) {
                return;
            }
            this.jK = ax;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/jK;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked(h.u, view);
        safedk_jK_onClick_d3a5979283d5365e3dbbd65dba9e07c9(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.jK, android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void pFY() {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(getContext());
        ofk.setTextSize(this.gq.id() ? 40 : 30);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.setMargins(0, Lb.pFY(getContext(), 12.0f), 0, Lb.pFY(getContext(), this.gq.id() ? 8.0f : 4.0f));
        addView(ofk, layoutParams);
        gb gbVar = new gb(getContext());
        gbVar.setTextSize(this.gq.id() ? 17 : 12);
        gbVar.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        gbVar.setMaxLines(1);
        gbVar.setSingleLine();
        gbVar.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, Lb.pFY(getContext(), 12.0f));
        addView(gbVar, layoutParams2);
        int i = this.Czi;
        if (i == 1) {
            ofk.setText("😍");
            gbVar.setText(bwT.gb(getContext(), "tt_good"));
        } else if (i == 2) {
            gbVar.setText(bwT.gb(getContext(), "tt_not_bad"));
            ofk.setText("😐");
        } else {
            if (i != 3) {
                return;
            }
            gbVar.setText(bwT.gb(getContext(), "tt_bad"));
            ofk.setText("😡");
        }
    }

    public jK(@NonNull Context context, int i, LQ lq) {
        super(context);
        this.Czi = i;
        this.gq = lq;
        if (lq != null) {
            lq.gb(this);
        }
        gb(i);
        gb();
        pFY();
    }

    public void safedk_jK_onClick_d3a5979283d5365e3dbbd65dba9e07c9(View p0) {
        if (isSelected()) {
            this.gq.gb(LQ.gb);
        } else {
            this.gq.gb(this.jK);
        }
    }

    private void gb() {
        if (this.cHk == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(Lb.pFY(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(Lb.pFY(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius(Lb.pFY(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.cHk = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
            this.cHk.addState(new int[0], gradientDrawable);
        }
        setBackground(this.cHk);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    @Override // com.bytedance.sdk.openadsdk.ax.LQ.ax
    public void gb(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord == null || (filterWord2 = this.jK) == null) {
            return;
        }
        setSelected(filterWord.equals(filterWord2));
    }
}
