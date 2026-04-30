package com.smartdigimkt.m7;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    private static final String k = "sdm_AdLifecycleManager";
    private static volatile a l = null;
    private static final long m = 500;
    private volatile boolean b;
    private String c;
    private Runnable h;
    private Context i;
    private final Handler d = new Handler(Looper.getMainLooper());
    private int e = 0;
    private boolean f = true;
    private boolean g = false;
    private final List<Application.ActivityLifecycleCallbacks> j = new ArrayList();
    private final Set<WeakReference<b>> a = new HashSet();

    /* JADX INFO: renamed from: com.smartdigimkt.m7.a$a, reason: collision with other inner class name */
    public class C0814a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: com.smartdigimkt.m7.a$a$a, reason: collision with other inner class name */
        public class RunnableC0815a implements Runnable {
            final /* synthetic */ Activity X;

            public RunnableC0815a(Activity activity) {
                this.X = activity;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.e != 0 || a.this.g) {
                    return;
                }
                a.this.f = true;
                Context applicationContext = this.X;
                if (applicationContext != null) {
                    applicationContext = applicationContext.getApplicationContext();
                }
                com.smartdigimkt.r7.a.a().a(applicationContext, false);
                com.smartdigimkt.m6.b.p().d(false);
            }
        }

        public C0814a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Objects.toString(activity);
            Objects.toString(bundle);
            a.this.c = activity.getClass().getName();
            a.this.a(activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Objects.toString(activity);
            a.this.a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Objects.toString(activity);
            a.this.b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Objects.toString(activity);
            a.this.c = activity.getClass().getName();
            a.this.c(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Objects.toString(activity);
            Objects.toString(bundle);
            a.this.b(activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Context applicationContext;
            Objects.toString(activity);
            a.b(a.this);
            if (a.this.e == 1 && a.this.f) {
                a.this.f = false;
                if (activity != null) {
                    applicationContext = activity.getApplicationContext();
                } else {
                    applicationContext = activity;
                }
                com.smartdigimkt.r7.a.a().a(applicationContext, true);
                com.smartdigimkt.m6.b.p().d(true);
            }
            a.this.g = false;
            a.this.d(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Objects.toString(activity);
            a.c(a.this);
            a.this.g = activity.isChangingConfigurations();
            try {
                if (a.this.h != null) {
                    a.this.d.removeCallbacks(a.this.h);
                }
                a.this.h = new RunnableC0815a(activity);
                a.this.d.postDelayed(a.this.h, 500L);
            } catch (Throwable unused) {
            }
            a.this.e(activity);
        }
    }

    public interface b {
        void a(Activity activity);

        void b(Activity activity);

        void c(Activity activity);

        void d(Activity activity);

        void e(Activity activity);

        void f(Activity activity);
    }

    public static /* synthetic */ int b(a aVar) {
        int i = aVar.e;
        aVar.e = i + 1;
        return i;
    }

    public static /* synthetic */ int c(a aVar) {
        int i = aVar.e;
        aVar.e = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Activity activity) {
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStopped(activity);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.a).iterator();
            while (it.hasNext()) {
                b bVar = (b) ((WeakReference) it.next()).get();
                if (bVar != null) {
                    bVar.a(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String c() {
        return this.c;
    }

    public boolean d() {
        return this.f;
    }

    private boolean c(b bVar) {
        try {
            Iterator it = new CopyOnWriteArraySet(this.a).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == bVar) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void b(Application application) {
        try {
            if (this.b) {
                return;
            }
            if (application != null) {
                this.i = application.getApplicationContext();
            }
            a(application);
            this.b = true;
        } catch (Throwable unused) {
        }
    }

    public void d(b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            synchronized (this.a) {
                try {
                    Iterator<WeakReference<b>> it = this.a.iterator();
                    while (it.hasNext()) {
                        if (it.next().get() == bVar) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(Application application) {
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new C0814a());
    }

    public static a b() {
        if (l == null) {
            synchronized (a.class) {
                try {
                    if (l == null) {
                        l = new a();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Activity activity) {
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityResumed(activity);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.a).iterator();
            while (it.hasNext()) {
                b bVar = (b) ((WeakReference) it.next()).get();
                if (bVar != null) {
                    bVar.f(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            synchronized (this.a) {
                try {
                    if (!c(bVar)) {
                        this.a.add(new WeakReference<>(bVar));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Activity activity) {
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStarted(activity);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.a).iterator();
            while (it.hasNext()) {
                b bVar = (b) ((WeakReference) it.next()).get();
                if (bVar != null) {
                    bVar.c(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, Bundle bundle) {
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.a).iterator();
            while (it.hasNext()) {
                b bVar = (b) ((WeakReference) it.next()).get();
                if (bVar != null) {
                    bVar.d(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private WeakReference<b> b(b bVar) {
        for (WeakReference<b> weakReference : new CopyOnWriteArraySet(this.a)) {
            if (weakReference.get() == bVar) {
                return weakReference;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity) {
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityPaused(activity);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.a).iterator();
            while (it.hasNext()) {
                b bVar = (b) ((WeakReference) it.next()).get();
                if (bVar != null) {
                    bVar.b(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity) {
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityDestroyed(activity);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.a).iterator();
            while (it.hasNext()) {
                b bVar = (b) ((WeakReference) it.next()).get();
                if (bVar != null) {
                    bVar.e(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b(Activity activity, Bundle bundle) {
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            return;
        }
        try {
            synchronized (this.j) {
                try {
                    if (!this.j.contains(activityLifecycleCallbacks)) {
                        this.j.add(activityLifecycleCallbacks);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Context a() {
        return this.i;
    }
}
