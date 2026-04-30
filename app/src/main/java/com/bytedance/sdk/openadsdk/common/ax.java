package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax extends Rct {
    @Override // com.bytedance.sdk.openadsdk.common.Rct, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.common.Rct
    public void gb() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ax.1
            @Override // java.lang.Runnable
            public void run() {
                ax axVar = ax.this;
                if (axVar.gb != null) {
                    axVar.setVisibility(0);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.common.Rct, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void gb(bwT bwt, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, i, str2, SystemClock.elapsedRealtime() - j, z, i2, j2);
            super.pFY();
        }
    }

    public ax(@NonNull Context context) {
        super(context);
        this.pFY = false;
    }
}
