package com.bytedance.sdk.openadsdk.gb.pFY.gb;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.model.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb extends com.bytedance.sdk.openadsdk.core.id.gb {
    private com.bytedance.sdk.openadsdk.gb.pFY.gb Db;
    private CJb gb;

    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb
    public void gb(View view, int i, YM ym) {
        CJb cJb = this.gb;
        if (cJb != null) {
            cJb.gb(view, i, ym);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar) {
        this.Db = gbVar;
    }

    public gb(@NonNull Context context) {
        super(context);
    }

    public void gb(CJb cJb) {
        this.gb = cJb;
        cJb.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
