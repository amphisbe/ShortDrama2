package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.kf;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class TTAdActivity extends TTBaseActivity {
    private pFY gb;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean gb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.gb.jK.gb gbVarPFY = ixo.gb().pFY();
        com.bytedance.sdk.openadsdk.gb.ax.pFY pfyAx = ixo.gb().ax();
        bwT bwtGb = com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.Db.gq.pFY) null);
        if (bwtGb == null) {
            finish();
            return;
        }
        pFY pfy = new pFY(this, bwtGb);
        this.gb = pfy;
        pfy.gb(this, bundle, gbVarPFY, pfyAx);
        com.bytedance.sdk.openadsdk.utils.pFY.gb(bwtGb);
    }

    private void ax() {
        pFY pfy = this.gb;
        if (pfy == null) {
            super.onBackPressed();
        } else {
            pfy.cHk();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.gb((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        ax();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.jK(this);
        }
        ixo.gb().gb((com.bytedance.sdk.openadsdk.gb.jK.gb) null);
        ixo.gb().gb((com.bytedance.sdk.openadsdk.gb.ax.pFY) null);
        kf.gb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.ax(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.pFY(this);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.gb(this, bundle);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.gb(this);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.gq(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        pFY pfy = this.gb;
        if (pfy != null) {
            pfy.gb(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void pFY() {
        ax();
    }
}
