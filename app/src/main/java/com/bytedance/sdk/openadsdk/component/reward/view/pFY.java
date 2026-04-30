package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Outline;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends com.bytedance.sdk.openadsdk.core.jK.ax {
    private boolean Czi;
    private com.bytedance.sdk.openadsdk.core.jK.ax ax;
    private com.bytedance.sdk.openadsdk.activity.Ofk cHk;
    private final boolean gb;
    private float gq;
    private float jK;
    private final boolean pFY;

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb(id idVar, FrameLayout.LayoutParams layoutParams) {
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = this.ax;
        if (axVar != null) {
            axVar.addView(idVar, layoutParams);
        } else {
            addView(idVar, layoutParams);
        }
    }

    public void setScene(com.bytedance.sdk.openadsdk.activity.Ofk ofk) {
        this.cHk = ofk;
    }

    public void setWidthAndHeightRatio(float f) {
        this.gq = f;
    }

    public void setWidthOrHeightInParentRatio(float f) {
        this.jK = f;
    }

    public pFY(@NonNull Context context, boolean z, boolean z2, final int i) {
        super(context);
        this.gb = z;
        this.pFY = z2;
        if (!z) {
            this.ax = new com.bytedance.sdk.openadsdk.core.jK.ax(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            addView(this.ax, layoutParams);
            this.ax.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.pFY.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
                }
            });
            this.ax.setClipToOutline(true);
            return;
        }
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.pFY.2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
            }
        });
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVarLK;
        super.onAttachedToWindow();
        if (!this.Czi && (ofk = this.cHk) != null && (gbVarLK = ofk.lK()) != null) {
            gbVarLK.ixo.pFY(true);
            this.Czi = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVarLK;
        super.onDetachedFromWindow();
        if (this.Czi && (ofk = this.cHk) != null && (gbVarLK = ofk.lK()) != null) {
            gbVarLK.ixo.pFY(false);
            this.Czi = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (!this.pFY) {
            if (this.gb) {
                float f = this.gq;
                if (f > 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                } else {
                    float f2 = this.jK;
                    if (f2 > 0.0f) {
                        i2 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                    }
                }
            } else {
                float f3 = this.gq;
                if (f3 > 0.0f) {
                    int iMax = Math.max(0, (size - ((int) (size2 * f3))) / 2);
                    setPadding(iMax, 0, iMax, 0);
                } else {
                    float f4 = this.jK;
                    if (f4 > 0.0f) {
                        int iMax2 = Math.max(0, (size - ((int) (size * f4))) / 2);
                        setPadding(iMax2, 0, iMax2, 0);
                    }
                }
            }
        } else {
            float f5 = this.gq;
            if (f5 > 0.0f) {
                int iMax3 = Math.max(0, (size - ((int) (size2 * f5))) / 2);
                setPadding(iMax3, 0, iMax3, 0);
            } else {
                float f6 = this.jK;
                if (f6 > 0.0f) {
                    int iMax4 = Math.max(0, (size - ((int) (size * f6))) / 2);
                    setPadding(iMax4, 0, iMax4, 0);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVarLK;
        super.onWindowFocusChanged(z);
        if (this.Czi != z && (ofk = this.cHk) != null && (gbVarLK = ofk.lK()) != null) {
            gbVarLK.ixo.pFY(z);
        }
    }

    public void gb() {
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = this.ax;
        if (axVar != null) {
            axVar.removeAllViews();
        } else {
            removeAllViews();
        }
    }
}
