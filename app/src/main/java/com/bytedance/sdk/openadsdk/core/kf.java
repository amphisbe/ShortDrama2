package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class kf {
    private final com.bytedance.sdk.openadsdk.utils.gb gb = new com.bytedance.sdk.openadsdk.utils.gb();
    private boolean pFY;

    public static class gb {
        private static final kf gb = new kf();
    }

    public static kf gb() {
        return gb.gb;
    }

    public boolean ax() {
        return this.pFY;
    }

    public boolean gb(boolean z) {
        return this.gb.gb(z);
    }

    public boolean gq() {
        return this.gb.gb();
    }

    public com.bytedance.sdk.openadsdk.utils.gb jK() {
        return this.gb;
    }

    public void pFY() {
        try {
            Context contextGb = ZMn.gb();
            if (contextGb instanceof Application) {
                ((Application) contextGb).registerActivityLifecycleCallbacks(this.gb);
                this.pFY = true;
            } else if (contextGb != null && contextGb.getApplicationContext() != null) {
                ((Application) contextGb.getApplicationContext()).registerActivityLifecycleCallbacks(this.gb);
                this.pFY = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }
}
