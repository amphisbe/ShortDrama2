package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.ax.LQ;
import com.bytedance.sdk.openadsdk.ax.Rct;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class kf extends com.bytedance.sdk.openadsdk.core.jK.ax implements LQ.pFY {
    private final com.bytedance.sdk.openadsdk.ax.LQ Czi;
    private gb ax;
    private boolean cHk;
    private View gb;
    private Context gq;
    private String jK;
    private bwT pFY;

    public interface gb {
        void gb(View view);

        void gb(FilterWord filterWord);

        void pFY(View view);
    }

    public kf(@NonNull Context context, @NonNull bwT bwt) {
        this(context.getApplicationContext());
        this.pFY = bwt;
        this.gq = context;
        gq();
        jK();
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

    private Rct.gb cHk() {
        return new Rct.gb() { // from class: com.bytedance.sdk.openadsdk.common.kf.2
            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void gb() {
                kf.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void ax() {
                kf.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void gb(int i, FilterWord filterWord, String str) {
                kf.this.Czi.ax(str);
                kf.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void pFY() {
                kf.this.setVisibility(0);
            }
        };
    }

    private void gb(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.kf.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/kf$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_kf$1_onClick_657943b3c20e244b7bc704890a1dc063(view);
            }

            public void safedk_kf$1_onClick_657943b3c20e244b7bc704890a1dc063(View p0) {
                if (kf.this.Czi != null) {
                    kf.this.Czi.jK();
                } else {
                    kf.this.pFY();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.gb = new com.bytedance.sdk.openadsdk.ax.id(context, this.Czi);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = Lb.pFY(getContext(), 20.0f);
        layoutParams.rightMargin = Lb.pFY(getContext(), 20.0f);
        this.gb.setLayoutParams(layoutParams);
        this.gb.setClickable(true);
        jK();
    }

    private void gq() {
        this.Czi.gb(this.pFY.Ii());
        this.Czi.gb(this);
    }

    private void jK() {
        com.bytedance.sdk.openadsdk.ax.LQ lq;
        bwT bwt = this.pFY;
        if (bwt == null || (lq = this.Czi) == null) {
            return;
        }
        lq.gb(bwt.lka());
    }

    public void ax() {
        Context context = this.gq;
        if (context instanceof Activity) {
            boolean zIsFinishing = ((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.ax.Rct rct = new com.bytedance.sdk.openadsdk.ax.Rct(this.gq, this.Czi);
            rct.gb(cHk());
            rct.gb("", this.pFY);
            if (zIsFinishing || rct.isShowing()) {
                return;
            }
            rct.show();
        }
    }

    public void pFY() {
        setVisibility(8);
        this.cHk = false;
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.pFY(this);
        }
    }

    public void setCallback(gb gbVar) {
        this.ax = gbVar;
    }

    public void setDislikeSource(String str) {
        this.jK = str;
        this.Czi.pFY(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.ax.LQ lq = this.Czi;
        if (lq != null) {
            lq.gb();
        }
    }

    public kf(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public kf(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public kf(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cHk = false;
        this.Czi = new com.bytedance.sdk.openadsdk.ax.LQ();
        gb(context, attributeSet);
    }

    public void gb() {
        if (this.gb.getParent() == null) {
            addView(this.gb);
        }
        setVisibility(0);
        this.cHk = true;
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gb(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ax.LQ.pFY
    public void gb(int i) {
        if (com.bytedance.sdk.openadsdk.ax.LQ.pFY == i) {
            FilterWord filterWordPFY = this.Czi.pFY();
            if (filterWordPFY == null || com.bytedance.sdk.openadsdk.ax.LQ.gb.equals(filterWordPFY)) {
                return;
            }
            gb gbVar = this.ax;
            if (gbVar != null) {
                try {
                    gbVar.gb(filterWordPFY);
                } catch (Throwable unused) {
                }
            }
            pFY();
            return;
        }
        if (com.bytedance.sdk.openadsdk.ax.LQ.ax == i) {
            pFY();
        } else if (com.bytedance.sdk.openadsdk.ax.LQ.jK == i) {
            ax();
        }
    }
}
