package com.bytedance.sdk.openadsdk.mediation.Is;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk {
    private gb gb;
    private final Application.ActivityLifecycleCallbacks pFY = new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.sdk.openadsdk.mediation.Is.cHk.1
        private int pFY = 0;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i = this.pFY - 1;
            this.pFY = i;
            if (i != 0 || cHk.this.gb == null) {
                return;
            }
            cHk.this.gb.pFY();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(activity);
            int i = this.pFY + 1;
            this.pFY = i;
            if (i == 1 && cHk.this.gb != null) {
                cHk.this.gb.gb();
            }
        }
    };

    public interface gb {
        void gb();

        void pFY();
    }

    public void gb(Application application, gb gbVar) {
        if (application != null) {
            this.gb = gbVar;
            application.registerActivityLifecycleCallbacks(this.pFY);
        }
    }

    public void gb(Application application) {
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.pFY);
        }
    }
}
