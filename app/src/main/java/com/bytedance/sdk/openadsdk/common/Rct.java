package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.eo;
import com.bytedance.sdk.openadsdk.utils.ixo;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Rct extends com.bytedance.sdk.openadsdk.core.jK.ax {
    private boolean Czi;
    private int Ofk;
    private int ax;
    private Runnable cHk;
    protected Is gb;
    private long gq;
    private Runnable jK;
    protected boolean pFY;

    private void ax() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(int i) {
        Is is = this.gb;
        if (is != null) {
            is.gb(i);
        }
        if (i == 100 && this.pFY) {
            pFY();
        }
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

    public Is getLoadingStyle() {
        return this.gb;
    }

    public void setOnlyLoading(boolean z) {
        this.Czi = z;
    }

    public Rct(@NonNull Context context) {
        super(context);
        this.gq = 10L;
        this.pFY = true;
        this.Czi = false;
        this.Ofk = 1;
        ax();
    }

    private void ax(int i) {
        if (this.Ofk != i) {
            this.Ofk = i;
        }
    }

    public void gb(bwT bwt) {
        eo eoVarBPf;
        if (bwt != null && (eoVarBPf = bwt.BPf()) != null) {
            this.gq = eoVarBPf.gb();
        }
        Is is = new Is(getContext());
        this.gb = is;
        View viewGb = is.gb();
        if (viewGb.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewGb.getParent()).removeView(viewGb);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        viewGb.setLayoutParams(layoutParams);
        if (bwt != null) {
            boolean zHSF = bwt.HSF();
            com.bytedance.sdk.openadsdk.core.widget.ZMn zMnPFY = this.gb.pFY();
            if (zMnPFY != null) {
                if (!this.Czi && !zHSF) {
                    com.bytedance.sdk.openadsdk.core.model.fw fwVarSMs = (bwt.SMs() == null || TextUtils.isEmpty(bwt.SMs().gb())) ? null : bwt.SMs();
                    if (fwVarSMs != null && !TextUtils.isEmpty(fwVarSMs.gb())) {
                        try {
                            com.bytedance.sdk.openadsdk.id.gq.gb(fwVarSMs).ax(1).gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, fwVarSMs.gb(), new ixo(zMnPFY)));
                        } catch (Throwable unused) {
                            zMnPFY.setVisibility(8);
                        }
                    } else {
                        zMnPFY.setVisibility(8);
                    }
                } else {
                    zMnPFY.setVisibility(8);
                }
            }
            com.bytedance.sdk.openadsdk.core.jK.Ofk ofkAx = this.gb.ax();
            if (ofkAx != null) {
                if (!this.Czi && !zHSF) {
                    if (!TextUtils.isEmpty(bwt.Aqy())) {
                        ofkAx.setText(bwt.Aqy());
                    } else {
                        ofkAx.setVisibility(8);
                    }
                } else {
                    ofkAx.setText("Loading");
                }
            }
        }
        addView(viewGb);
        ax(getResources().getConfiguration().orientation);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ax(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.jK;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.jK = null;
        }
    }

    public void pFY() {
        this.ax = 0;
        Is is = this.gb;
        if (is != null) {
            removeView(is.gb);
            this.gb.gq();
        }
        setVisibility(8);
        this.gb = null;
        Runnable runnable = this.jK;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.cHk;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.cHk = null;
        this.jK = null;
    }

    public void gb() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.Rct.1
            @Override // java.lang.Runnable
            public void run() {
                Rct rct = Rct.this;
                if (rct.gb != null) {
                    rct.setVisibility(0);
                }
            }
        });
        if (this.jK == null) {
            this.jK = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.Rct.2
                @Override // java.lang.Runnable
                public void run() {
                    Rct.this.pFY();
                }
            };
        }
        postDelayed(this.jK, this.gq * 1000);
    }

    public void gb(int i) {
        if (i == 100 || Math.abs(i - this.ax) >= 7) {
            this.ax = i;
            if (com.bykv.vk.openvk.gb.gb.pFY.pFY.gb.gb()) {
                pFY(this.ax);
                return;
            }
            if (this.cHk == null) {
                this.cHk = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.Rct.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Rct rct = Rct.this;
                        rct.pFY(rct.ax);
                    }
                };
            }
            post(this.cHk);
        }
    }
}
