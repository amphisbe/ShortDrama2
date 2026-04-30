package com.inmobi.media;

import com.inmobi.media.D5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class D5 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final C5 c = new C5();

    public static void a(C2196f7 finishListener) {
        Intrinsics.checkNotNullParameter(finishListener, "finishListener");
        if (!b.getAndSet(true)) {
            b();
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = a;
        copyOnWriteArrayList.add(new WeakReference(finishListener));
        try {
            for (WeakReference weakReference : copyOnWriteArrayList) {
                if (weakReference.get() == null) {
                    a.remove(weakReference);
                }
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public static void b() {
        Runnable runnable = new Runnable() { // from class: i丨l.lIlIl
            @Override // java.lang.Runnable
            public final void run() {
                D5.c();
            }
        };
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Ie.a.execute(runnable);
    }

    public static final void c() {
        Z6 z6D = Nc.d();
        C5 listener = c;
        z6D.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        z6D.b = listener;
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = AbstractC2260j7.a;
        ArrayList arrayList2 = new ArrayList();
        try {
            Iterator it = AbstractC2260j7.a.iterator();
            while (it.hasNext()) {
                Ab ab = (Ab) ((WeakReference) it.next()).get();
                if (ab != null) {
                    arrayList2.add(ab);
                }
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = AbstractC2260j7.a;
        arrayList2.toString();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList.add(new Fc((Ab) it2.next()));
        }
        return arrayList;
    }
}
