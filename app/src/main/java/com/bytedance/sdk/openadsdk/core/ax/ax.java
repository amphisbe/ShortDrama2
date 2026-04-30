package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.id.BPf;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax extends gq {
    private int LQ;
    private com.bytedance.sdk.openadsdk.gb.gb.pFY Ofk;
    private int id;

    @Override // com.bytedance.sdk.openadsdk.core.ax.gq, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.ax.gq, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax.gq
    public void ax() {
        BPf bPf = new BPf(this.gb, this.ax, this.gq, this.cHk, this.Czi) { // from class: com.bytedance.sdk.openadsdk.core.ax.ax.1
            @Override // com.bytedance.sdk.openadsdk.core.id.BPf, com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent me) {
                DetectTouchUtils.viewOnTouch(h.u, this, me);
                return super.dispatchTouchEvent(me);
            }

            @Override // com.bytedance.sdk.openadsdk.core.id.BPf, com.bytedance.sdk.openadsdk.core.id.CJb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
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
                return ax.this.gb(super.ax(i));
            }
        };
        this.pFY = bPf;
        com.bytedance.sdk.openadsdk.core.Db.pFY.ax videoController = bPf.getVideoController();
        if (videoController != null) {
            videoController.gq(this.id);
        }
        addView(this.pFY, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.jK;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
        CJb cJb = this.pFY;
        if (cJb != null) {
            ((BPf) cJb).setVideoAdListener(new com.bytedance.sdk.openadsdk.gb.pFY.ax() { // from class: com.bytedance.sdk.openadsdk.core.ax.ax.2
                @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
                public void gb(int i, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
                public void pFY(PAGNativeAd pAGNativeAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
                public void ax(PAGNativeAd pAGNativeAd) {
                    if (ax.this.Ofk != null) {
                        ax.this.Ofk.gb();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.gb.pFY.ax
                public void gb(PAGNativeAd pAGNativeAd) {
                    if (ax.this.LQ == 3) {
                        ax axVar = ax.this;
                        axVar.gb(axVar.Ofk);
                    } else if (ax.this.LQ == 2) {
                        ax.this.gb();
                    }
                }
            });
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.gb.gb.pFY pfy) {
        CJb cJb = this.pFY;
        if (cJb != null) {
            ((BPf) cJb).YM();
            this.Ofk = pfy;
            this.LQ = 3;
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.pFY.gb getVideoModel() {
        CJb cJb = this.pFY;
        if (cJb != null) {
            return ((BPf) cJb).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ax.gq
    public void gq() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.ax videoController;
        CJb cJb = this.pFY;
        if ((cJb instanceof BPf) && (videoController = ((BPf) cJb).getVideoController()) != null) {
            this.id = videoController.Dy();
        }
        super.gq();
    }

    public void pFY() {
        CJb cJb = this.pFY;
        if (cJb != null) {
            ((BPf) cJb).ZMn();
        }
    }

    public ax(@NonNull Context context, bwT bwt, AdSlot adSlot, boolean z) {
        super(context, bwt, adSlot, z);
        this.id = 1;
        this.LQ = -1;
    }

    public void gb() {
        CJb cJb = this.pFY;
        if (cJb != null) {
            ((BPf) cJb).kf();
            this.LQ = 2;
        }
    }
}
