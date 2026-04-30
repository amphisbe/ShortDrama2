package com.blankj.utilcode.util;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.iIlLiL;
import com.safedk.android.internal.SafeDKWebAppInterface;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.blankj.utilcode.util.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class lL implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final lL f24844LLL = new lL();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinkedList f4458ill = new LinkedList();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final List f4460 = new ArrayList();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Map f4456L11 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f4457LlIl = 0;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f4455IIiI = 0;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f4459lliiI1 = false;

    /* JADX INFO: renamed from: com.blankj.utilcode.util.丨lL$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Activity f4462ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Object f4463;

        public IL1Iii(Activity activity, Object obj) {
            this.f4462ill = activity;
            this.f4463 = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            Window window = this.f4462ill.getWindow();
            if (window != null) {
                window.setSoftInputMode(((Integer) this.f4463).intValue());
            }
        }
    }

    public final Object Ilil() {
        try {
            Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Application m4164IiL() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("getApplication", null).invoke(m4163IL(), null);
            if (objInvoke == null) {
                return null;
            }
            return (Application) objInvoke;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Object m4168lLi1LL() {
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m4161lIiI() {
        if (Build.VERSION.SDK_INT < 26 || !ValueAnimator.areAnimatorsEnabled()) {
            try {
                Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
                declaredField.setAccessible(true);
                if (((Float) declaredField.get(null)).floatValue() == 0.0f) {
                    declaredField.set(null, Float.valueOf(1.0f));
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
    }

    public List I1I() {
        if (!this.f4458ill.isEmpty()) {
            return this.f4458ill;
        }
        this.f4458ill.addAll(ILil());
        return this.f4458ill;
    }

    public final void IL1Iii(Activity activity, Lifecycle.Event event) {
        List list = (List) this.f4456L11.get(activity);
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                throw null;
            }
            if (event.equals(Lifecycle.Event.ON_DESTROY)) {
                this.f4456L11.remove(activity);
            }
        }
    }

    public final void ILL(Activity activity, boolean z) {
        if (this.f4460.isEmpty()) {
            return;
        }
        Iterator it = this.f4460.iterator();
        if (it.hasNext()) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public final List ILil() {
        Object obj;
        LinkedList linkedList = new LinkedList();
        Activity activity = null;
        try {
            Object objM4163IL = m4163IL();
            Field declaredField = objM4163IL.getClass().getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            obj = declaredField.get(objM4163IL);
        } catch (Exception e) {
            e.getMessage();
        }
        if (!(obj instanceof Map)) {
            return linkedList;
        }
        for (Object obj2 : ((Map) obj).values()) {
            Class<?> cls = obj2.getClass();
            Field declaredField2 = cls.getDeclaredField("activity");
            declaredField2.setAccessible(true);
            Activity activity2 = (Activity) declaredField2.get(obj2);
            if (activity == null) {
                Field declaredField3 = cls.getDeclaredField(SafeDKWebAppInterface.d);
                declaredField3.setAccessible(true);
                if (declaredField3.getBoolean(obj2)) {
                    linkedList.add(activity2);
                } else {
                    activity = activity2;
                }
            } else {
                linkedList.add(activity2);
            }
        }
        if (activity != null) {
            linkedList.addFirst(activity);
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4162ILl(Activity activity) {
        if (!this.f4458ill.contains(activity)) {
            this.f4458ill.addFirst(activity);
        } else {
            if (((Activity) this.f4458ill.getFirst()).equals(activity)) {
                return;
            }
            this.f4458ill.remove(activity);
            this.f4458ill.addFirst(activity);
        }
    }

    public void Lil(Application application) {
        this.f4458ill.clear();
        application.unregisterActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m4165Ll1(Activity activity, boolean z) {
        if (z) {
            activity.getWindow().getDecorView().setTag(-123, Integer.valueOf(activity.getWindow().getAttributes().softInputMode));
            activity.getWindow().setSoftInputMode(3);
        } else {
            Object tag = activity.getWindow().getDecorView().getTag(-123);
            if (tag instanceof Integer) {
                I11L.I11L(new IL1Iii(activity, tag), 100L);
            }
        }
    }

    public void addOnAppStatusChangedListener(iIlLiL.IL1Iii iL1Iii) {
        this.f4460.add(iL1Iii);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Object m4167iILLL1() {
        try {
            Field declaredField = Application.class.getDeclaredField("mLoadedApk");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(iIlLiL.IL1Iii());
            Field declaredField2 = obj.getClass().getDeclaredField("mActivityThread");
            declaredField2.setAccessible(true);
            return declaredField2.get(obj);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        I11L.IL1Iii(activity);
        m4161lIiI();
        m4162ILl(activity);
        IL1Iii(activity, Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        this.f4458ill.remove(activity);
        I11L.Ilil(activity);
        IL1Iii(activity, Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        IL1Iii(activity, Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        m4162ILl(activity);
        if (this.f4459lliiI1) {
            this.f4459lliiI1 = false;
            ILL(activity, true);
        }
        m4165Ll1(activity, false);
        IL1Iii(activity, Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (!this.f4459lliiI1) {
            m4162ILl(activity);
        }
        int i = this.f4455IIiI;
        if (i < 0) {
            this.f4455IIiI = i + 1;
        } else {
            this.f4457LlIl++;
        }
        IL1Iii(activity, Lifecycle.Event.ON_START);
    }

    public void removeOnAppStatusChangedListener(iIlLiL.IL1Iii iL1Iii) {
        this.f4460.remove(iL1Iii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object m4163IL() {
        Object objIlil = Ilil();
        if (objIlil != null) {
            return objIlil;
        }
        Object objM4168lLi1LL = m4168lLi1LL();
        if (objM4168lLi1LL != null) {
            return objM4168lLi1LL;
        }
        return m4167iILLL1();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Activity m4166L11I() {
        for (Activity activity : I1I()) {
            if (I11L.m4113llL1ii(activity)) {
                return activity;
            }
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f4455IIiI--;
        } else {
            int i = this.f4457LlIl - 1;
            this.f4457LlIl = i;
            if (i <= 0) {
                this.f4459lliiI1 = true;
                ILL(activity, false);
            }
        }
        m4165Ll1(activity, true);
        IL1Iii(activity, Lifecycle.Event.ON_STOP);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m4169il(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }
}
