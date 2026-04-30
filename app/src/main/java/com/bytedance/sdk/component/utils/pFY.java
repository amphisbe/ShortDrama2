package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY {
    private static gb gb;

    public interface gb {
        ExecutorService getAsyncStartActivityThreadPool();

        boolean isEnableAsyncStartActivity();

        boolean isStartActivityBySubThread();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.pFY$pFY, reason: collision with other inner class name */
    public interface InterfaceC0231pFY {
        void gb();

        void gb(Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ax(Context context, Intent intent, InterfaceC0231pFY interfaceC0231pFY) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                if (interfaceC0231pFY == null) {
                    return true;
                }
                interfaceC0231pFY.gb();
                return true;
            } catch (Throwable th) {
                if (interfaceC0231pFY != null) {
                    interfaceC0231pFY.gb(th);
                }
            }
        }
        return false;
    }

    public static void gb(gb gbVar) {
        gb = gbVar;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    public static void gb(final Context context, final Intent intent, final InterfaceC0231pFY interfaceC0231pFY) {
        ExecutorService asyncStartActivityThreadPool;
        gb gbVar = gb;
        if (gbVar == null || !gbVar.isStartActivityBySubThread() || (asyncStartActivityThreadPool = gb.getAsyncStartActivityThreadPool()) == null) {
            ax(context, intent, interfaceC0231pFY);
        } else {
            asyncStartActivityThreadPool.execute(new com.bytedance.sdk.component.Ofk.Ofk("startAct") { // from class: com.bytedance.sdk.component.utils.pFY.1
                @Override // java.lang.Runnable
                public void run() {
                    pFY.ax(context, intent, interfaceC0231pFY);
                }
            });
        }
    }

    public static boolean gb(final Context context, final Intent intent, final InterfaceC0231pFY interfaceC0231pFY, boolean z) {
        gb gbVar;
        ExecutorService asyncStartActivityThreadPool;
        if (z && (gbVar = gb) != null && gbVar.isEnableAsyncStartActivity() && (asyncStartActivityThreadPool = gb.getAsyncStartActivityThreadPool()) != null) {
            asyncStartActivityThreadPool.execute(new com.bytedance.sdk.component.Ofk.Ofk("startAct") { // from class: com.bytedance.sdk.component.utils.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    pFY.ax(context, intent, interfaceC0231pFY);
                }
            });
            return true;
        }
        return ax(context, intent, interfaceC0231pFY);
    }

    public static Activity gb(View view) {
        View viewFindViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (viewFindViewById = rootView.findViewById(R.id.content)) == null || (context = viewFindViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }

    public static boolean gb(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }
}
