package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb implements Application.ActivityLifecycleCallbacks {
    public static long ax;
    public static boolean gb;
    public static long pFY;
    private final gq Ofk;
    private final gq id;
    private volatile WeakReference<Activity> pn;
    private final AtomicBoolean gq = new AtomicBoolean(false);
    private final RunnableC0352gb jK = new RunnableC0352gb();
    private final cHk cHk = new cHk();
    private final jK Czi = new jK();
    private int LQ = 0;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.gb>> Is = new CopyOnWriteArrayList<>();
    private HandlerThread Rct = null;
    private Handler Db = null;
    private final LinkedList<Activity> kf = new LinkedList<>();

    public class Czi implements Runnable {
        private long ax;
        private boolean gq;
        private long pFY;

        public Czi(long j, long j2, boolean z) {
            this.pFY = j;
            this.ax = j2;
            this.gq = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.gq) {
                com.bytedance.sdk.openadsdk.kf.ax.gb().gb(this.pFY / 1000, this.ax / 1000);
            }
            gb.this.gq();
        }
    }

    public class cHk implements Runnable {
        public cHk() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.pn.pFY().removeMessages(1001);
            com.bytedance.sdk.openadsdk.core.ZMn.gb();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.gb$gb, reason: collision with other inner class name */
    public static class RunnableC0352gb implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.gb.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    public class jK implements Runnable {
        public jK() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler handlerPFY = com.bytedance.sdk.openadsdk.core.pn.pFY();
                Message messageObtain = Message.obtain(handlerPFY, gb.this.jK);
                messageObtain.what = 1001;
                handlerPFY.sendMessageDelayed(messageObtain, 30000L);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        Window window;
        try {
            if (Lb.pFY() && (window = activity.getWindow()) != null) {
                final View decorView = window.getDecorView();
                decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.gb.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                        if (Lb.gq(activity)) {
                            Lb.gb(true);
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                    }
                });
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb("TTAD.ActivityLifecycle", th);
        }
        this.LQ++;
        if (this.gq.get()) {
            this.Db.removeCallbacks(this.id);
            this.Db.removeCallbacks(this.Ofk);
            gb(this.id);
        }
        this.gq.set(false);
    }

    public static class ax extends gq {
        private ax() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.gb.gq, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.utils.jK.gb();
        }
    }

    public static class gq implements Runnable {
        private gq() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.gq.gb.pn pnVarYF = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().yF();
            if (pnVarYF != null && !pnVarYF.gb() && com.bytedance.sdk.component.utils.fw.Ofk(com.bytedance.sdk.openadsdk.core.ZMn.gb())) {
                com.bytedance.sdk.openadsdk.gq.gb.gq.gb(com.bytedance.sdk.openadsdk.core.Rct.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb()));
            }
        }
    }

    public static class pFY extends gq {
        private pFY() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.gb.gq, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().pFY();
            com.bytedance.sdk.openadsdk.utils.jK.pFY();
        }
    }

    private void ax() {
        this.Rct = com.bytedance.sdk.component.utils.Ofk.gb("lifecycle", 10);
        this.Db = new Handler(this.Rct.getLooper());
    }

    private void gb(Runnable runnable) {
        if (!this.Rct.isAlive()) {
            ax();
        }
        this.Db.postDelayed(runnable, 1000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.kf.addFirst(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.Is != null && this.Is.size() > 0) {
            for (WeakReference<com.bytedance.sdk.component.adexpress.gb> weakReference : this.Is) {
                if (weakReference != null && weakReference.get() != null) {
                    try {
                        weakReference.get().gb(activity);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.pn != null && this.pn.get() == activity) {
            this.pn = null;
        }
        this.kf.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i = this.LQ - 1;
        this.LQ = i;
        if (i < 0) {
            this.LQ = 0;
        }
        if (ApmHelper.isIsInit()) {
            gb(this.Czi);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        gb(this.cHk);
        if (!gb) {
            pFY = System.currentTimeMillis();
            gb = true;
        }
        this.pn = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.LQ <= 0) {
            this.gq.set(true);
        }
        if (gb()) {
            gb = false;
            com.bytedance.sdk.openadsdk.core.pn.pFY.set(false);
            ax = System.currentTimeMillis();
            this.Db.removeCallbacks(this.id);
            this.Db.removeCallbacks(this.Ofk);
            gb(this.Ofk);
        }
        gb(new Czi(pFY, ax, gb()));
    }

    public boolean pFY(com.bytedance.sdk.component.adexpress.gb gbVar) {
        return this.Is.remove(new WeakReference(gbVar));
    }

    public gb() {
        this.Ofk = new pFY();
        this.id = new ax();
        ax();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        com.bytedance.sdk.openadsdk.gq.gb.gb.gb();
    }

    public Activity pFY() {
        if (this.kf.isEmpty()) {
            return null;
        }
        return this.kf.getFirst();
    }

    public void gb(com.bytedance.sdk.component.adexpress.gb gbVar) {
        this.Is.add(new WeakReference<>(gbVar));
    }

    public boolean gb() {
        return this.gq.get();
    }

    public boolean gb(boolean z) {
        Activity activity;
        Window window;
        return (this.pn == null || (activity = this.pn.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }
}
