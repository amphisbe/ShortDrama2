package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class id implements pn, Runnable {
    private final gb Czi;
    private boolean Ofk;
    private boolean cHk;
    private long gq;
    private long jK;
    private final Activity pFY;
    private final AtomicBoolean id = new AtomicBoolean(false);
    private final Handler ax = new Handler(Looper.getMainLooper());
    private View gb = gq();

    public interface gb {
        View gb();

        void pFY();
    }

    public static pn gb(Activity activity, gb gbVar) {
        int iKY = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().KY();
        return iKY < 0 ? new pn() { // from class: com.bytedance.sdk.openadsdk.utils.id.1
            @Override // com.bytedance.sdk.openadsdk.utils.pn
            public void ax() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.pn
            public void gb() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.pn
            public void pFY() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.pn
            public void gb(long j) {
            }
        } : new id(activity, Math.min(iKY, 50) * 1000, gbVar);
    }

    private void jK() {
        this.Ofk = false;
        this.jK = SystemClock.elapsedRealtime();
        Handler handler = this.ax;
        if (handler != null) {
            handler.postDelayed(this, this.gq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.pn
    public void pFY() {
        if (this.jK <= 0 || this.cHk) {
            return;
        }
        if (!this.Ofk) {
            this.gq -= SystemClock.elapsedRealtime() - this.jK;
        }
        this.Ofk = true;
        if (this.gq <= 0) {
            cHk();
            return;
        }
        Handler handler = this.ax;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax(th.getMessage(), new Object[0]);
            }
        }
    }

    private void Czi() {
        ViewParent parent = this.gb.getParent();
        if (parent instanceof ViewGroup) {
            if (((ViewGroup) parent).indexOfChild(this.gb) != r0.getChildCount() - 1) {
                this.gb.bringToFront();
            }
        }
    }

    private void cHk() {
        Activity activity;
        View childAt;
        if (this.cHk || (activity = this.pFY) == null || activity.isFinishing() || this.pFY.isDestroyed()) {
            return;
        }
        if (this.gb == null) {
            this.gb = gq();
        }
        View view = this.gb;
        if (view != null) {
            if (pFY(view)) {
                gb(this.gb);
                View view2 = this.gb;
                if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.gb).getChildAt(0)) != null && pFY(childAt)) {
                    gb(childAt);
                }
                gb gbVar = this.Czi;
                if (gbVar != null) {
                    gbVar.pFY();
                }
            }
            Czi();
        }
        this.cHk = true;
    }

    private View gq() {
        gb gbVar = this.Czi;
        if (gbVar != null) {
            return gbVar.gb();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.pn
    public void ax() {
        if (this.cHk) {
            return;
        }
        this.cHk = true;
        Handler handler = this.ax;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax(th.getMessage(), new Object[0]);
            }
        }
    }

    private id(Activity activity, int i, gb gbVar) {
        this.Czi = gbVar;
        this.pFY = activity;
        this.gq = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        cHk();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.pn
    public void gb(long j) {
        if (this.id.compareAndSet(false, true)) {
            if (j < 0) {
                j = 0;
            }
            this.gq += j;
            jK();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.pn
    public void gb() {
        if (this.jK == 0 || !this.Ofk) {
            return;
        }
        jK();
    }

    private void gb(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    private boolean pFY(View view) {
        if (view == null) {
            return true;
        }
        return !view.isShown() || ((double) view.getAlpha()) <= 0.9d;
    }
}
