package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gq extends com.bytedance.sdk.openadsdk.core.jK.ax {
    protected boolean Czi;
    private int Ofk;
    protected bwT ax;
    protected String cHk;
    protected final Context gb;
    protected AdSlot gq;
    private boolean id;
    protected PAGBannerAdWrapperListener jK;
    protected CJb pFY;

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

    public void ax() {
        CJb cJb = new CJb(this.gb, this.ax, this.gq, this.cHk) { // from class: com.bytedance.sdk.openadsdk.core.ax.gq.1
            @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent me) {
                DetectTouchUtils.viewOnTouch(h.u, this, me);
                return super.dispatchTouchEvent(me);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (1 == 0) {
                    setMeasuredDimension(0, 0);
                } else {
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                    CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.CJb
            public jK.gb ax(int i) {
                return gq.this.gb(super.ax(i));
            }
        };
        this.pFY = cJb;
        addView(cJb, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.jK;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public jK.gb gb(jK.gb gbVar) {
        int i;
        if (this.Czi && (i = this.Ofk) >= 0) {
            gbVar.pFY = i;
        }
        return gbVar;
    }

    public CJb getCurView() {
        return this.pFY;
    }

    public void gq() {
        if (this.pFY != null) {
            com.bytedance.sdk.openadsdk.core.id.pFY().cHk(this.pFY.getClosedListenerKey());
            removeView(this.pFY);
            this.pFY.Rct();
            this.pFY = null;
        }
        com.bytedance.sdk.openadsdk.core.id.pFY().ED();
    }

    public void jK() {
        CJb cJb = this.pFY;
        if (cJb != null) {
            cJb.BPf();
        }
    }

    public void setCurrentIndex(int i) {
        this.Ofk = i;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.jK = pAGBannerAdWrapperListener;
        CJb cJb = this.pFY;
        if (cJb != null) {
            cJb.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.jK() { // from class: com.bytedance.sdk.openadsdk.core.ax.gq.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.jK
                public void gb() {
                    gq.this.jK.onAdClicked();
                }
            });
            this.pFY.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.gq.3
                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    bwT bwt = gq.this.ax;
                    if (bwt == null || !bwt.TTY() || (pAGBannerAdWrapperListener2 = gq.this.jK) == null) {
                        return;
                    }
                    pAGBannerAdWrapperListener2.onAdClicked();
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                    gq gqVar = gq.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = gqVar.jK;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(gqVar, str, i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    CJb cJb2 = gq.this.pFY;
                    if (cJb2 != null) {
                        cJb2.setSoundMute(true);
                    }
                    CJb cJb3 = gq.this.pFY;
                    if (cJb3 != null && !com.bytedance.sdk.openadsdk.core.Is.gq.gb(cJb3.getDynamicShowType())) {
                        gq.this.gb(f, f2);
                    }
                    if (gq.this.id) {
                        gq.this.pFY.fw();
                    }
                    gq gqVar = gq.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = gqVar.jK;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(gqVar, f, f2);
                    }
                }
            });
        }
    }

    public void setIsShow(boolean z) {
        this.id = z;
    }

    public gq(@NonNull Context context, bwT bwt, AdSlot adSlot, boolean z) {
        super(context);
        this.cHk = "banner_ad";
        this.Czi = false;
        this.Ofk = -1;
        this.id = false;
        if (bwt != null && bwt.sF() != 2) {
            bwt.kf(1);
        }
        this.Czi = z;
        this.gb = context;
        this.ax = bwt;
        this.gq = adSlot;
        ax();
        AdSlot adSlot2 = this.gq;
        if (adSlot2 != null) {
            gb(adSlot2.getExpressViewAcceptedWidth(), this.gq.getExpressViewAcceptedHeight());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.pFY == null) {
            ax();
        }
        com.bytedance.sdk.openadsdk.utils.gq.gb(this, this.ax);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void gb(float f, float f2) {
        int iPFY = Lb.pFY(this.gb, f);
        int iPFY2 = Lb.pFY(this.gb, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iPFY, iPFY2);
        }
        layoutParams.width = iPFY;
        layoutParams.height = iPFY2;
        setLayoutParams(layoutParams);
    }
}
