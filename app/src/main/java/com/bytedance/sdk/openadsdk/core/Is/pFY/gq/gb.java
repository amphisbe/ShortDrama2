package com.bytedance.sdk.openadsdk.core.Is.pFY.gq;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends com.bytedance.adsdk.ugeno.id.pFY.gb {
    private final com.bytedance.adsdk.ugeno.id.pFY.gb gb;
    private final com.bytedance.adsdk.ugeno.id.pFY.gb pFY;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.ugeno.id.pFY.gb, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public com.bytedance.adsdk.ugeno.id.pFY.gb getVideoView() {
        return this.gb;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.pFY.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.pFY.setOnTouchListener(onTouchListener);
    }

    public gb(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.id.pFY.gb gbVar = new com.bytedance.adsdk.ugeno.id.pFY.gb(context);
        this.gb = gbVar;
        addView(gbVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.adsdk.ugeno.id.pFY.gb gbVar2 = new com.bytedance.adsdk.ugeno.id.pFY.gb(context);
        this.pFY = gbVar2;
        gbVar2.setBackgroundColor(0);
        addView(gbVar2, new FrameLayout.LayoutParams(-1, -1));
    }
}
