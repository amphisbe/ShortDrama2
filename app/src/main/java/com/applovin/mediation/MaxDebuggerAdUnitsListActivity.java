package com.applovin.mediation;

import android.view.MotionEvent;
import com.applovin.impl.q;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class MaxDebuggerAdUnitsListActivity extends q {
    @Override // com.applovin.impl.q, com.applovin.impl.k3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.a, me);
        return super.dispatchTouchEvent(me);
    }
}
