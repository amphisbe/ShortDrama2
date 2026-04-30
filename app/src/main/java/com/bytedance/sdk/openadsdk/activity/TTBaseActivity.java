package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.window.OnBackInvokedCallback;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.utils.bwT;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TTBaseActivity extends Activity {
    protected boolean Ofk = false;
    private OnBackInvokedCallback gb;

    public static class gb implements OnBackInvokedCallback {
        private final WeakReference<TTBaseActivity> gb;

        public void onBackInvoked() {
            TTBaseActivity tTBaseActivity = this.gb.get();
            if (tTBaseActivity != null) {
                tTBaseActivity.pFY();
            }
        }

        public gb(TTBaseActivity tTBaseActivity) {
            this.gb = new WeakReference<>(tTBaseActivity);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    public boolean gb() {
        return false;
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (gb() && bwT.gb()) {
            this.gb = new gb(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.gb);
        }
    }

    public void ax(boolean z) {
        this.Ofk = z;
    }

    @Override // android.app.Activity
    public void onPause() {
        if (Build.VERSION.SDK_INT < 33) {
            super.onPause();
            return;
        }
        try {
            try {
                super.onPause();
            } catch (IllegalArgumentException unused) {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            }
        } catch (Exception unused2) {
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        int i = Build.VERSION.SDK_INT;
        if (i > 28 || i < 24) {
            super.onResume();
            return;
        }
        try {
            super.onResume();
        } catch (IllegalArgumentException e) {
            CJb.gb("TTBaseActivity", "super.onResume() run fail", e);
            try {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            } catch (Exception e2) {
                CJb.gb("TTBaseActivity", "onResume set mCalled fail", e2);
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (bwT.gb() && this.gb != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.gb);
            this.gb = null;
        }
    }

    public void pFY() {
        onBackPressed();
    }
}
