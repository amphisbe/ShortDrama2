package com.bytedance.sdk.openadsdk.core.LQ.gb;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb implements Application.ActivityLifecycleCallbacks {
    private static volatile gb gb;
    private final pFY pFY;

    public static gb gb(Application application) {
        if (gb == null) {
            synchronized (gb.class) {
                try {
                    if (gb == null) {
                        gb = new gb(application);
                        application.registerActivityLifecycleCallbacks(gb);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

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
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        pFY pfy = this.pFY;
        if (pfy != null) {
            pfy.gb(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        pFY pfy = this.pFY;
        if (pfy != null) {
            pfy.pFY(activity);
        }
    }

    private gb(Application application) {
        this.pFY = pFY.gb(application);
    }

    public String gb(String str, long j, int i) {
        pFY pfy = this.pFY;
        if (pfy != null) {
            return pfy.gb(str, j, i);
        }
        return AbstractJsonLexerKt.NULL;
    }
}
