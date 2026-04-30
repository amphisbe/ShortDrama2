package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LQ extends Czi {
    private long gb;
    private long pFY;

    @Override // com.bytedance.sdk.openadsdk.core.widget.Czi, com.bytedance.sdk.openadsdk.core.jK.Czi, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Czi
    public boolean gb() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Czi, com.bytedance.sdk.openadsdk.core.jK.Czi, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void ax() {
        setVisibility(8);
        if (this.gb != 0) {
            this.pFY = SystemClock.elapsedRealtime();
        }
    }

    public long getDisplayDuration() {
        if (this.gb == 0) {
            return 0L;
        }
        if (this.pFY == 0) {
            this.pFY = SystemClock.elapsedRealtime();
        }
        return this.pFY - this.gb;
    }

    public boolean gq() {
        return this.gb > 0 && this.pFY > 0;
    }

    public LQ(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public void pFY(bwT bwt, int i) {
        if (isShown()) {
            return;
        }
        pFY();
        setVisibility(0);
        this.gb = SystemClock.elapsedRealtime();
        gb(bwt, i);
    }
}
