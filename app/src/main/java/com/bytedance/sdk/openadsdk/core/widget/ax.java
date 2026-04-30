package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax extends com.bytedance.sdk.openadsdk.core.jK.gq {
    private void gb() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.YM.PQ);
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

    public ax(Context context) {
        super(context);
        gb();
    }

    public void gb(int i, bwT bwt) {
        if (bwt.QU() || (bwt.TTY() && bwt.fw())) {
            Lb.gb((View) this, 0);
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb((int) Lb.gb(getContext(), i, true), this, bwt);
        }
    }
}
