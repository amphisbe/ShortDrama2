package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class id extends com.bytedance.sdk.openadsdk.core.jK.ax {
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb gb;

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb(com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        RFEndCardBackUpLayout rFEndCardBackUpLayoutOfk;
        pfy.gb(this);
        if (this.gb.gb != 1 && (rFEndCardBackUpLayoutOfk = pfy.Ofk()) != null) {
            addView(rFEndCardBackUpLayoutOfk, new FrameLayout.LayoutParams(-1, -1));
        }
        gb(pfy.id(), this);
        gb(pfy.LQ(), this);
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

    public id(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        super(gbVar.HzY);
        this.gb = gbVar;
        if (gbVar.yF != null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        setFitsSystemWindows(true);
    }

    private void gb(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
