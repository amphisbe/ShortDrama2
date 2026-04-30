package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk extends com.bytedance.sdk.openadsdk.core.jK.gq {
    private float gb;
    private int pFY;

    public cHk(Context context) {
        super(context);
        this.gb = 2.25f;
        this.pFY = 12;
        gb();
    }

    private void gb() {
        setBackground(gq.gb());
        setImageResource(bwT.gq(getContext(), "tt_close_btn"));
        int iPFY = Lb.pFY(getContext(), this.gb);
        setPadding(iPFY, iPFY, iPFY, iPFY);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public static com.bytedance.sdk.openadsdk.core.jK.gq pFY(Context context) {
        return new cHk(context, 28, 5.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int iPFY = Lb.pFY(getContext(), this.pFY);
            layoutParams.width = iPFY;
            layoutParams.height = iPFY;
        }
        super.setLayoutParams(layoutParams);
    }

    public cHk(Context context, int i, float f) {
        super(context);
        this.gb = f;
        this.pFY = i;
        gb();
    }

    public static com.bytedance.sdk.openadsdk.core.jK.gq gb(Context context) {
        return new cHk(context);
    }
}
