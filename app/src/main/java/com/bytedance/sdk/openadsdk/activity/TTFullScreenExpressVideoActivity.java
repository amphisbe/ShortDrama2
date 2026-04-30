package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean Wm() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void jK() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        lw();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean gb(long r10, boolean r12) {
        /*
            r9 = this;
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r9.pFY
            com.bytedance.sdk.openadsdk.component.reward.view.LQ r0 = r0.lK
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.view.gq r0 = r0.gb()
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r9.pFY
            com.bytedance.sdk.openadsdk.component.reward.view.LQ r0 = r0.lK
            com.bytedance.sdk.openadsdk.component.reward.view.gq r0 = r0.gb()
            com.bytedance.sdk.openadsdk.gq.Czi r0 = r0.getAdShowTime()
            goto L1e
        L19:
            com.bytedance.sdk.openadsdk.gq.Czi r0 = new com.bytedance.sdk.openadsdk.gq.Czi
            r0.<init>()
        L1e:
            com.bytedance.sdk.openadsdk.component.reward.pFY.pFY r1 = r9.ax
            if (r1 == 0) goto L38
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk
            if (r2 == 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r2 = r9.pFY
            boolean r3 = r2.cP
            if (r3 != 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r2 = r2.bwT
            com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk r1 = (com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk) r1
            android.widget.FrameLayout r1 = r1.OR()
            r2.gb(r1, r0)
            goto L45
        L38:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r9.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r2 = r1.bwT
            com.bytedance.sdk.openadsdk.component.reward.view.LQ r1 = r1.lK
            android.widget.FrameLayout r1 = r1.pFY()
            r2.gb(r1, r0)
        L45:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r9.pFY
            com.bytedance.sdk.openadsdk.component.reward.view.LQ r0 = r0.lK
            if (r0 == 0) goto L80
            int r0 = r0.LQ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "dynamic_show_type"
            r7.put(r1, r0)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r9.pFY
            com.bytedance.sdk.openadsdk.component.reward.view.LQ r0 = r0.lK
            r1 = 0
            org.json.JSONObject r0 = r0.gb(r1)
            if (r0 == 0) goto L80
            java.util.Iterator r1 = r0.keys()
        L6c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L80
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.get(r2)     // Catch: org.json.JSONException -> L6c
            r7.put(r2, r3)     // Catch: org.json.JSONException -> L6c
            goto L6c
        L80:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r9.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r0 = r0.bwT
            com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1 r1 = new com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1
            r1.<init>()
            r0.gb(r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r9.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r3 = r0.bwT
            com.bytedance.sdk.openadsdk.component.reward.pFY.pFY r8 = r9.ax
            r4 = r10
            r6 = r12
            boolean r10 = r3.gb(r4, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.gb(long, boolean):boolean");
    }
}
