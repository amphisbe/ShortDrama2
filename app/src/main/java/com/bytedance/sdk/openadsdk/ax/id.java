package com.bytedance.sdk.openadsdk.ax;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.ax.LQ;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class id extends com.bytedance.sdk.openadsdk.core.jK.ax implements LQ.ax, LQ.gb, LQ.gq, LQ.pFY {
    private Is Czi;
    private int Db;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk Is;
    private com.bytedance.sdk.openadsdk.core.jK.gq LQ;
    private View Ofk;
    private int Rct;
    private int ax;
    private TextView cHk;
    cHk gb;
    private final LQ gq;
    private View id;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk jK;
    private int pFY;
    private FilterWord pn;

    public id(Context context, LQ lq) {
        this(context, lq, null);
    }

    private void ax() {
        if (this.Rct > 0) {
            return;
        }
        this.Rct = Lb.ax(getContext());
        int iJK = Lb.jK(getContext());
        this.Db = iJK;
        this.gq.gb(this.Rct, iJK);
    }

    private boolean gq() {
        if (this.Rct == 0) {
            ax();
        }
        return this.Rct < this.Db;
    }

    private com.bytedance.sdk.openadsdk.core.jK.Ofk pFY(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = gq() ? this.pFY : Lb.pFY(context, 12.0f);
        layoutParams.gravity = 80;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.ax);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.ax);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        int i = this.ax;
        ofk.setPadding(0, i, 0, i);
        ofk.setGravity(17);
        ofk.setBackground(stateListDrawable);
        ofk.setTextColor(-1);
        ofk.setTextSize(16.0f);
        ofk.setText(bwT.gb(context, "tt_suggestion_commit"));
        ofk.setEnabled(false);
        ofk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ax.id.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/id$3;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_id$3_onClick_8ea6b94ca180f4c0a236d35b921e2b28(view);
            }

            public void safedk_id$3_onClick_8ea6b94ca180f4c0a236d35b921e2b28(View p0) {
                id.this.gq.gq();
            }
        });
        ofk.setLayoutParams(layoutParams);
        return ofk;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public id(Context context, LQ lq, List<FilterWord> list) {
        super(context);
        this.gq = lq;
        lq.gb((LQ.ax) this);
        lq.gb((LQ.pFY) this);
        lq.gb((LQ.gq) this);
        lq.gb((LQ.gb) this);
        ax();
        gb(context);
        if (list == null || list.isEmpty()) {
            return;
        }
        pFY(list);
    }

    private void gb(Context context) {
        this.ax = Lb.pFY(context, 8.0f);
        this.pFY = Lb.pFY(context, 20.0f);
        int iPFY = Lb.pFY(context, 56.0f);
        int iPFY2 = Lb.pFY(context, 30.0f);
        int iPFY3 = Lb.pFY(context, 12.0f);
        if (gq()) {
            iPFY3 = this.pFY;
        }
        if (!gq()) {
            iPFY = iPFY2;
        }
        View view = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, Lb.pFY(getContext(), 98.0f));
        view.setBackground(bwT.ax(context, "tt_ad_bg_header_gradient"));
        addView(view, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.ax);
        gradientDrawable.setColor(-1);
        setBackground(gradientDrawable);
        setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        int iPFY4 = Lb.pFY(context, 24.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iPFY4, iPFY4);
        layoutParams3.setMargins(0, iPFY3, iPFY3, 0);
        layoutParams3.gravity = 8388661;
        gqVar.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_titlebar_close_seletor"));
        addView(gqVar, layoutParams3);
        gqVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ax.id.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/id$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view2);
                safedk_id$1_onClick_073b92e570cd191f43ac99bf88c68603(view2);
            }

            public void safedk_id$1_onClick_073b92e570cd191f43ac99bf88c68603(View p0) {
                id.this.gq.jK();
            }
        });
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        this.LQ = gqVar2;
        gqVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ax.id.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/id$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view2);
                safedk_id$2_onClick_b798d4aef64732a3c801bd309a922da2(view2);
            }

            public void safedk_id$2_onClick_b798d4aef64732a3c801bd309a922da2(View p0) {
                id.this.pFY();
            }
        });
        this.LQ.setVisibility(8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iPFY4, iPFY4);
        layoutParams4.setMargins(iPFY3, iPFY3, 0, 0);
        layoutParams4.gravity = 8388659;
        Drawable drawableGb = com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_leftbackicon_selector");
        drawableGb.setAutoMirrored(true);
        this.LQ.setImageDrawable(drawableGb);
        addView(this.LQ, layoutParams4);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams5.setMargins(iPFY3, iPFY, iPFY3, iPFY3);
        jKVar.setOrientation(1);
        addView(jKVar, layoutParams5);
        View viewAx = ax(context);
        this.Ofk = viewAx;
        jKVar.addView(viewAx);
        View viewGq = gq(context);
        this.id = viewGq;
        jKVar.addView(viewGq);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofkPFY = pFY(context);
        this.jK = ofkPFY;
        jKVar.addView(ofkPFY);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams != null) {
            if (this.Rct == 0) {
                ax();
            }
            layoutParams.width = Math.min(this.Rct, this.Db) - (Lb.pFY(getContext(), 16.0f) * 2);
        }
    }

    private View gq(Context context) {
        int iPFY;
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(1);
        if (!gq()) {
            iPFY = Lb.pFY(context, 200.0f);
        } else {
            iPFY = Lb.pFY(context, 358.0f);
        }
        jKVar.setLayoutParams(new LinearLayout.LayoutParams(-1, iPFY));
        TextView textView = new TextView(context);
        textView.setText(bwT.gb(context, "tt_select_reason"));
        textView.setTextSize(gq() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = Lb.pFY(context, gq() ? 24.0f : 4.0f);
        jKVar.addView(textView, layoutParams);
        cHk chk = new cHk(context, this.gq);
        this.gb = chk;
        jKVar.addView(chk);
        if (Db.Bt().jnv()) {
            com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
            this.Is = ofk;
            ofk.setId(YM.Qj);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = gq() ? this.pFY : Lb.pFY(context, 6.0f);
            layoutParams2.gravity = 17;
            this.Is.setLayoutParams(layoutParams2);
            this.Is.setFocusable(false);
            this.Is.setHint(bwT.gb(context, "tt_add_bad_reason"));
            this.Is.setHintTextColor(Color.parseColor("#57000000"));
            this.Is.setTextColor(Color.rgb(22, 24, 35));
            this.Is.setTextSize(15.0f);
            this.Is.setGravity(GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK);
            this.Is.setVisibility(0);
            this.Is.setPadding(0, Lb.pFY(context, 15.0f), 0, Lb.pFY(context, 14.0f));
            this.Is.setEllipsize(TextUtils.TruncateAt.END);
            this.Is.setSingleLine();
            this.Is.setMaxLines(1);
            this.Is.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ax.id.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/id$5;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_id$5_onClick_9a4a3e79900f8582ebec73fed1e4f587(view);
                }

                public void safedk_id$5_onClick_9a4a3e79900f8582ebec73fed1e4f587(View p0) {
                    id.this.gq.cHk();
                }
            });
            jKVar.addView(this.Is, layoutParams2);
            jKVar.addView(new Is(context, Color.argb(128, 0, 0, 0)));
        }
        jKVar.setVisibility(8);
        return jKVar;
    }

    private View ax(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        jKVar.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setText(bwT.gb(context, "tt_like_this_ad"));
        textView.setTextSize(gq() ? 23 : 16);
        textView.setGravity(1);
        textView.setTextColor(Color.parseColor("#161823"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        jKVar.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        textView2.setText(bwT.gb(context, "tt_feel_hint"));
        textView2.setTextSize(gq() ? 14 : 10);
        textView2.setAlpha(0.5f);
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        if (gq()) {
            layoutParams2.topMargin = Lb.pFY(context, 4.0f);
        }
        jKVar.addView(textView2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        int iPFY = Lb.pFY(context, 16.0f);
        int iPFY2 = Lb.pFY(context, 12.0f);
        int iPFY3 = Lb.pFY(context, 8.0f);
        if (gq()) {
            layoutParams3.topMargin = iPFY;
            layoutParams3.bottomMargin = iPFY;
        } else {
            layoutParams3.topMargin = iPFY2;
            layoutParams3.bottomMargin = iPFY3;
        }
        jKVar.addView(jKVar2, layoutParams3);
        jKVar2.addView(new jK(context, 1, this.gq));
        jK jKVar3 = new jK(context, 2, this.gq);
        ViewGroup.LayoutParams layoutParams4 = jKVar3.getLayoutParams();
        boolean z = layoutParams4 instanceof LinearLayout.LayoutParams;
        ViewGroup.LayoutParams layoutParams5 = layoutParams4;
        if (!z) {
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2);
            layoutParams6.weight = 1.0f;
            layoutParams5 = layoutParams6;
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams7.leftMargin = iPFY;
        layoutParams7.rightMargin = iPFY;
        jKVar2.addView(jKVar3, layoutParams5);
        jKVar2.addView(new jK(context, 3, this.gq));
        Is is = new Is(context);
        this.Czi = is;
        jKVar.addView(is);
        this.cHk = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        if (!gq()) {
            iPFY = iPFY3;
        }
        layoutParams8.topMargin = iPFY;
        this.cHk.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.cHk.setPadding(iPFY2, iPFY3, iPFY2, iPFY3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(iPFY3);
        gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
        this.cHk.setBackground(gradientDrawable);
        this.cHk.setText(bwT.gb(context, "tt_report_this_ad"));
        this.cHk.setTextSize(gq() ? 14 : 12);
        Drawable drawableAx = bwT.ax(context, "tt_report_ad_arrow");
        drawableAx.setBounds(0, 0, iPFY2, iPFY2);
        this.cHk.setCompoundDrawables(null, null, drawableAx, null);
        this.cHk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ax.id.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/id$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_id$4_onClick_667e087df54544a4a85da2c67ddc83e8(view);
            }

            public void safedk_id$4_onClick_667e087df54544a4a85da2c67ddc83e8(View p0) {
                id.this.gb();
            }
        });
        jKVar.addView(this.cHk, layoutParams8);
        return jKVar;
    }

    private void pFY(List<FilterWord> list) {
        this.gb.gb(list);
    }

    public void pFY() {
        View view = this.id;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.Ofk;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = this.LQ;
        if (gqVar != null) {
            gqVar.setVisibility(8);
        }
        LQ lq = this.gq;
        if (lq != null) {
            FilterWord filterWord = this.pn;
            if (filterWord != null) {
                lq.gb(filterWord);
            } else {
                lq.gb(LQ.gb);
            }
            this.gq.ax(null);
        }
    }

    public void gb() {
        View view = this.id;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.Ofk;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = this.LQ;
        if (gqVar != null) {
            gqVar.setVisibility(0);
        }
        LQ lq = this.gq;
        if (lq == null || !lq.ax()) {
            return;
        }
        this.pn = this.gq.pFY();
    }

    @Override // com.bytedance.sdk.openadsdk.ax.LQ.ax
    public void gb(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.jK != null && TextUtils.isEmpty(this.gq.Czi())) {
            this.jK.setEnabled(!LQ.gb.equals(filterWord));
        }
        if (jK.gb.equals(filterWord) || jK.pFY.equals(filterWord)) {
            this.cHk.setVisibility(8);
            this.Czi.setVisibility(8);
        }
        if (jK.ax.equals(filterWord) || LQ.gb.equals(filterWord)) {
            this.cHk.setVisibility(0);
            this.Czi.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ax.LQ.pFY
    public void gb(int i) {
        if (LQ.ax == i) {
            this.pn = null;
            pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ax.LQ.gq
    public void gb(String str) {
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk;
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = this.Is;
        if (ofk2 != null) {
            ofk2.setText(str);
        }
        if (TextUtils.isEmpty(str)) {
            LQ lq = this.gq;
            if (lq == null || (ofk = this.jK) == null) {
                return;
            }
            ofk.setEnabled(lq.ax());
            return;
        }
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = this.jK;
        if (ofk3 != null) {
            ofk3.setEnabled(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ax.LQ.gb
    public void gb(List<FilterWord> list) {
        pFY(list);
    }
}
