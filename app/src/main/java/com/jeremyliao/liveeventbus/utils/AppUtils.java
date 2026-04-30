package com.jeremyliao.liveeventbus.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.FileProvider;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class AppUtils {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IL1Iii f27497IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Application f27498ILil;

    public static class IL1Iii implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final LinkedList f7768ill = new LinkedList();

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Map f7770 = new HashMap();

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Map f7766L11 = new HashMap();

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f7767LlIl = 0;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f7765IIiI = 0;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public boolean f7769lliiI1 = false;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public static void ILil(Activity activity) {
            InputMethodManager inputMethodManager;
            if (activity == null || (inputMethodManager = (InputMethodManager) AppUtils.IL1Iii().getSystemService("input_method")) == null) {
                return;
            }
            String[] strArr = {"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"};
            for (int i = 0; i < 4; i++) {
                try {
                    Field declaredField = InputMethodManager.class.getDeclaredField(strArr[i]);
                    if (declaredField != null) {
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                        Object obj = declaredField.get(inputMethodManager);
                        if ((obj instanceof View) && ((View) obj).getRootView() == activity.getWindow().getDecorView().getRootView()) {
                            declaredField.set(inputMethodManager, null);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public final void I1I(boolean z) {
            if (this.f7770.isEmpty()) {
                return;
            }
            Iterator it = this.f7770.values().iterator();
            if (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
            }
        }

        public final void IL1Iii(Activity activity) {
            Iterator it = this.f7766L11.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getKey() == activity) {
                    Iterator it2 = ((Set) entry.getValue()).iterator();
                    if (it2.hasNext()) {
                        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it2.next());
                        throw null;
                    }
                    it.remove();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            this.f7768ill.remove(activity);
            IL1Iii(activity);
            ILil(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (!this.f7769lliiI1) {
                m6979IL(activity);
            }
            int i = this.f7765IIiI;
            if (i < 0) {
                this.f7765IIiI = i + 1;
            } else {
                this.f7767LlIl++;
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m6979IL(Activity activity) {
            if (!"com.blankj.utilcode.util.PermissionUtils$PermissionActivity".equals(activity.getClass().getName())) {
                if (this.f7768ill.contains(activity)) {
                    if (!((Activity) this.f7768ill.getLast()).equals(activity)) {
                        this.f7768ill.remove(activity);
                        this.f7768ill.addLast(activity);
                        return;
                    }
                    return;
                }
                this.f7768ill.addLast(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            m6979IL(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            m6979IL(activity);
            if (this.f7769lliiI1) {
                this.f7769lliiI1 = false;
                I1I(true);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (activity.isChangingConfigurations()) {
                this.f7765IIiI--;
                return;
            }
            int i = this.f7767LlIl - 1;
            this.f7767LlIl = i;
            if (i <= 0) {
                this.f7769lliiI1 = true;
                I1I(false);
            }
        }
    }

    public static final class FileProvider4UtilCode extends FileProvider {
        @Override // androidx.core.content.FileProvider, android.content.ContentProvider
        public boolean onCreate() {
            AppUtils.m6978IL(getContext());
            return true;
        }
    }

    public static void I1I(Application application) {
        if (f27498ILil == null) {
            if (application == null) {
                f27498ILil = ILil();
            } else {
                f27498ILil = application;
            }
            f27498ILil.registerActivityLifecycleCallbacks(f27497IL1Iii);
            return;
        }
        if (application == null || application.getClass() == f27498ILil.getClass()) {
            return;
        }
        Application application2 = f27498ILil;
        IL1Iii iL1Iii = f27497IL1Iii;
        application2.unregisterActivityLifecycleCallbacks(iL1Iii);
        iL1Iii.f7768ill.clear();
        f27498ILil = application;
        application.registerActivityLifecycleCallbacks(iL1Iii);
    }

    public static Application IL1Iii() {
        Application application = f27498ILil;
        if (application != null) {
            return application;
        }
        Application applicationILil = ILil();
        I1I(applicationILil);
        return applicationILil;
    }

    public static Application ILil() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("getApplication", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
            if (objInvoke != null) {
                return (Application) objInvoke;
            }
            throw new NullPointerException("u should init first");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m6978IL(Context context) {
        if (context == null) {
            I1I(ILil());
        } else {
            I1I((Application) context.getApplicationContext());
        }
    }
}
