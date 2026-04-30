package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C2395s;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2395s {
    public static AudioManager b;
    public static C2316n c;
    public static ScheduledFuture f;
    public static C2364q h;
    public static final C2395s a = new C2395s();
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AtomicReference e = new AtomicReference(null);
    public static final Set g = Collections.synchronizedSet(new LinkedHashSet());

    public static void a(final InterfaceC2513z5 interfaceC2513z5, final Ib listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).execute(new Runnable() { // from class: i丨l.l1i
            @Override // java.lang.Runnable
            public final void run() {
                C2395s.b(interfaceC2513z5, listener);
            }
        });
    }

    public static final void b(InterfaceC2513z5 interfaceC2513z5, Ib listener) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("AdAudioTracker", "Adding audio volume change listener. Existing listeners - " + g.size());
        }
        Set<WeakReference> listeners = g;
        Intrinsics.checkNotNullExpressionValue(listeners, "listeners");
        for (WeakReference weakReference : listeners) {
            if (weakReference.get() == null) {
                g.remove(weakReference);
            }
        }
        Set set = g;
        boolean zIsEmpty = set.isEmpty();
        set.add(new WeakReference(listener));
        Float f2 = (Float) e.get();
        Float fValueOf = f2 != null ? Float.valueOf(B2.a(f2.floatValue() * 100.0f)) : null;
        listener.a.c("window.mraidview.broadcastEvent('audioVolumeChange', " + fValueOf + ");");
        if (!zIsEmpty) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c("AdAudioTracker", "Resuming audio volume change listener");
                return;
            }
            return;
        }
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("AdAudioTracker", "Starting audio volume change listener");
        }
        Context contextD = Uc.d();
        if (contextD == null) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("AdAudioTracker", "Context is null. Cannot start audio volume tracking");
            }
            a((Float) null);
            return;
        }
        LinkedHashMap linkedHashMap = O2.a;
        Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(C2.a(new r(interfaceC2513z5, contextD, ((AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getMraid3().getMuteChangeInterval())));
        if (thM11162exceptionOrNullimpl != null) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("AdAudioTracker", "Error starting audio volume tracking - " + thM11162exceptionOrNullimpl.getMessage());
            }
            a((Float) null);
        }
    }

    public static void c(final InterfaceC2513z5 interfaceC2513z5, final Ib listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).execute(new Runnable() { // from class: i丨l.lL1丨lLI
            @Override // java.lang.Runnable
            public final void run() {
                C2395s.d(interfaceC2513z5, listener);
            }
        });
    }

    public static final void d(InterfaceC2513z5 interfaceC2513z5, Ib listener) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("AdAudioTracker", "Removing audio volume change listener");
        }
        Set<WeakReference> listeners = g;
        Intrinsics.checkNotNullExpressionValue(listeners, "listeners");
        for (WeakReference weakReference : listeners) {
            if (Intrinsics.areEqual(weakReference.get(), listener)) {
                g.remove(weakReference);
            }
        }
        if (g.isEmpty()) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c("AdAudioTracker", "Stopping audio volume change listener");
            }
            Context contextD = Uc.d();
            if (contextD == null) {
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).b("AdAudioTracker", "Context is null. Cannot stop audio volume tracking");
                }
                a((Float) null);
                return;
            }
            if (!d.compareAndSet(true, false)) {
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).c("AdAudioTracker", "Audio volume tracking is already stopped");
                    return;
                }
                return;
            }
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c("AdAudioTracker", "Stopping audio volume tracking");
            }
            Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(C2.a(new C2348p(contextD)));
            if (thM11162exceptionOrNullimpl == null || interfaceC2513z5 == null) {
                return;
            }
            ((A5) interfaceC2513z5).b("AdAudioTracker", "Error cleaning up audio volume tracker - " + thM11162exceptionOrNullimpl.getMessage());
        }
    }

    public static final void e() {
        if (d.get() && b()) {
            a(Float.valueOf(0.0f));
        }
    }

    public static void a(long j) {
        f = ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).scheduleWithFixedDelay(new Runnable() { // from class: i丨l.I1iIl
            @Override // java.lang.Runnable
            public final void run() {
                C2395s.e();
            }
        }, 0L, j, TimeUnit.MILLISECONDS);
    }

    public static void c() {
        if (!L3.a.H()) {
            a((Float) null);
        } else {
            ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).execute(new Runnable() { // from class: i丨l.iL丨
                @Override // java.lang.Runnable
                public final void run() {
                    C2395s.d();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized float a() {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = b()     // Catch: java.lang.Throwable -> L10
            android.media.AudioManager r1 = com.inmobi.media.C2395s.b     // Catch: java.lang.Throwable -> L10
            r2 = 0
            r3 = 3
            if (r1 == 0) goto L12
            int r1 = r1.getStreamVolume(r3)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r0 = move-exception
            goto L2f
        L12:
            r1 = r2
        L13:
            android.media.AudioManager r4 = com.inmobi.media.C2395s.b     // Catch: java.lang.Throwable -> L10
            if (r4 == 0) goto L1b
            int r2 = r4.getStreamMaxVolume(r3)     // Catch: java.lang.Throwable -> L10
        L1b:
            if (r0 == 0) goto L1e
            goto L28
        L1e:
            if (r1 >= 0) goto L21
            goto L28
        L21:
            if (r1 <= r2) goto L26
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L2d
        L26:
            if (r2 != 0) goto L2a
        L28:
            r0 = 0
            goto L2d
        L2a:
            float r0 = (float) r1
            float r1 = (float) r2
            float r0 = r0 / r1
        L2d:
            monitor-exit(r5)
            return r0
        L2f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2395s.a():float");
    }

    public static void a(Float f2) {
        if (Intrinsics.areEqual((Float) e.getAndSet(f2), f2)) {
            return;
        }
        Iterator it = g.iterator();
        while (it.hasNext()) {
            Ib ib = (Ib) ((WeakReference) it.next()).get();
            if (ib != null) {
                Float fValueOf = f2 != null ? Float.valueOf(B2.a(f2.floatValue() * 100.0f)) : null;
                ib.a.c("window.mraidview.broadcastEvent('audioVolumeChange', " + fValueOf + ");");
            }
        }
    }

    public static final void d() {
        a(Float.valueOf(a.a()));
    }

    public static boolean b() {
        AudioManager audioManager;
        AudioManager audioManager2;
        if (!L3.a.H() ? (audioManager = b) == null || audioManager.getStreamVolume(3) != 0 : (audioManager2 = b) == null || !audioManager2.isStreamMute(3)) {
            if (!Uc.o()) {
                return false;
            }
        }
        return true;
    }
}
