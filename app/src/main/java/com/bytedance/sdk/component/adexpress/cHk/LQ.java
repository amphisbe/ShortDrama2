package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LQ extends com.bytedance.adsdk.pFY.cHk {
    private Map<String, Bitmap> gb;
    private String pFY;

    public static class gb implements com.bytedance.sdk.component.jK.YM {
        private final String ax;
        private final WeakReference<LQ> gb;
        private final Map<String, Bitmap> gq;
        private final com.bytedance.adsdk.pFY.LQ pFY;

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(com.bytedance.sdk.component.jK.Is is) {
            Object objPFY = is.pFY();
            if (objPFY instanceof Bitmap) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap((Bitmap) objPFY, this.pFY.gb(), this.pFY.pFY(), false);
                this.gq.put(this.ax, bitmapCreateScaledBitmap);
                LQ lq = this.gb.get();
                if (lq != null) {
                    lq.gb(this.pFY.Ofk(), bitmapCreateScaledBitmap);
                }
            }
        }

        public gb(LQ lq, com.bytedance.adsdk.pFY.LQ lq2, String str, Map<String, Bitmap> map) {
            this.gb = new WeakReference<>(lq);
            this.pFY = lq2;
            this.ax = str;
            this.gq = map;
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setAnimationsLoop(boolean z) {
    }

    public void setData(Map<String, String> map) {
    }

    public void setLottieAdDescMaxLength(int i) {
    }

    public void setLottieAdTitleMaxLength(int i) {
    }

    public void setLottieAppNameMaxLength(int i) {
    }

    public void Ofk() {
        if (TextUtils.isEmpty(this.pFY)) {
            return;
        }
        setProgress(0.0f);
        gb(true);
        setAnimationFromUrl(this.pFY);
        setImageAssetDelegate(new com.bytedance.adsdk.pFY.gq() { // from class: com.bytedance.sdk.component.adexpress.cHk.LQ.1
            @Override // com.bytedance.adsdk.pFY.gq
            public Bitmap gb(final com.bytedance.adsdk.pFY.LQ lq) {
                final String strOfk = lq.Ofk();
                String strLQ = lq.LQ();
                String strId = lq.id();
                if (TextUtils.equals(strOfk, "image_0") && TextUtils.equals(strId, "Lark20201123-180048_2.png")) {
                    strId = "hand.png";
                }
                Bitmap bitmap = (Bitmap) LQ.this.gb.get(strOfk);
                if (bitmap != null) {
                    return bitmap;
                }
                if (TextUtils.isEmpty(strLQ) || !TextUtils.isEmpty(strId)) {
                    if (!TextUtils.isEmpty(strId) && TextUtils.isEmpty(strLQ)) {
                        strLQ = strId;
                    } else if (!TextUtils.isEmpty(strId) && !TextUtils.isEmpty(strLQ)) {
                        strLQ = strLQ + strId;
                    } else {
                        strLQ = "";
                    }
                }
                if (TextUtils.isEmpty(strLQ)) {
                    return null;
                }
                com.bytedance.sdk.component.jK.LQ lqGb = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().jK().gb(strLQ).ax(2).gb(new com.bytedance.sdk.component.jK.Ofk() { // from class: com.bytedance.sdk.component.adexpress.cHk.LQ.1.1
                    @Override // com.bytedance.sdk.component.jK.Ofk
                    public Bitmap gb(Bitmap bitmap2) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, lq.gb(), lq.pFY(), false);
                        LQ.this.gb.put(strOfk, bitmapCreateScaledBitmap);
                        return bitmapCreateScaledBitmap;
                    }
                });
                LQ lq2 = LQ.this;
                lqGb.gb(new gb(lq2, lq, strOfk, lq2.gb));
                return (Bitmap) LQ.this.gb.get(strOfk);
            }
        });
        gb();
    }

    public void setImageLottieTosPath(String str) {
        this.pFY = str;
    }

    public LQ(Context context) {
        super(context);
        this.gb = new HashMap();
    }
}
