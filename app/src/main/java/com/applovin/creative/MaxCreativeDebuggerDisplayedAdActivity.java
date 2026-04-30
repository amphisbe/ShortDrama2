package com.applovin.creative;

import android.view.MotionEvent;
import com.applovin.impl.n1;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class MaxCreativeDebuggerDisplayedAdActivity extends n1 {
    @Override // com.applovin.impl.n1, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.a, me);
        return super.dispatchTouchEvent(me);
    }
}
