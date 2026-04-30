package com.inmobi.media;

import android.content.Context;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.Cb;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Cb implements N2 {
    public static final EnumC2112a7 a;
    public static C2196f7 b;
    public static final AtomicBoolean c;
    public static TelemetryConfig d;
    public static CrashConfig e;
    public static final ReentrantLock f;
    public static final Bb g;
    public static final ReferenceQueue h;
    public static final ConcurrentHashMap i;
    public static final AtomicBoolean j;

    public static A5 a(String logType, String placementType, boolean z) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Context context = Uc.d();
        if (context != null) {
            try {
                b();
                TelemetryConfig.LoggingConfig loggingConfig = d.getLoggingConfig();
                double dB = b(logType, placementType, loggingConfig);
                EnumC2112a7 logLevel = a(logType, placementType, loggingConfig);
                boolean z2 = !loggingConfig.getEnabled();
                long expiry = loggingConfig.getExpiry() * ((long) 1000);
                int maxNoOfEntries = loggingConfig.getMaxNoOfEntries();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                return new A5(context, dB, logLevel, z2, z, maxNoOfEntries, expiry, false);
            } catch (Exception e2) {
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e2, "event"));
            }
        }
        return null;
    }

    public static void b() {
        if (b != null) {
            return;
        }
        ReentrantLock reentrantLock = f;
        if (reentrantLock.tryLock()) {
            try {
                if (b == null && c.get()) {
                    Context contextD = Uc.d();
                    if (contextD != null) {
                        TelemetryConfig.LoggingConfig loggingConfig = d.getLoggingConfig();
                        b = new C2196f7(contextD, loggingConfig.getLoggingUrl(), loggingConfig.getRetryInterval() * ((long) 1000), loggingConfig.getExpiry(), loggingConfig.getMaxRetries(), loggingConfig.getMaxNoOfEntries());
                    }
                    C2196f7 c2196f7 = b;
                    if (c2196f7 != null) {
                        D5.a(c2196f7);
                    }
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                f.unlock();
                throw th;
            }
        }
    }

    static {
        Cb cb = new Cb();
        a = EnumC2112a7.c;
        c = new AtomicBoolean(false);
        f = new ReentrantLock();
        g = Bb.a;
        h = new ReferenceQueue();
        i = new ConcurrentHashMap();
        j = new AtomicBoolean(false);
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("telemetry", Uc.b(), cb);
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        d = (TelemetryConfig) configA;
        Config configA2 = M2.a("crashReporting", Uc.b(), cb);
        Intrinsics.checkNotNull(configA2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        e = (CrashConfig) configA2;
    }

    public static final void c() throws InterruptedException {
        WeakReference weakReference;
        InterfaceC2513z5 interfaceC2513z5;
        while (c.get()) {
            Reference referenceRemove = h.remove();
            ConcurrentHashMap concurrentHashMap = i;
            if (CollectionsKt.contains(concurrentHashMap.keySet(), referenceRemove)) {
                Pair pair = (Pair) concurrentHashMap.get(referenceRemove);
                if (pair != null && (weakReference = (WeakReference) pair.getSecond()) != null && (interfaceC2513z5 = (InterfaceC2513z5) weakReference.get()) != null) {
                    ((A5) interfaceC2513z5).a("ReferenceTracker", " reference " + ((String) pair.getFirst()) + " reference is GCed.");
                }
                TypeIntrinsics.asMutableMap(concurrentHashMap).remove(referenceRemove);
            }
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                if (((WeakReference) ((Pair) entry.getValue()).getSecond()).get() == null) {
                    i.remove(entry.getKey());
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static EnumC2112a7 a(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (str.equals("banner")) {
                    if (Intrinsics.areEqual(str2, "AB")) {
                        return AbstractC2129b7.a(loggingConfig.getBanner().getAb().getLogLevel());
                    }
                    return AbstractC2129b7.a(loggingConfig.getBanner().getNonAb().getLogLevel());
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    if (Intrinsics.areEqual(str2, "AB")) {
                        return AbstractC2129b7.a(loggingConfig.getNative().getAb().getLogLevel());
                    }
                    return AbstractC2129b7.a(loggingConfig.getNative().getNonAb().getLogLevel());
                }
                break;
            case -171121434:
                if (str.equals("intNative")) {
                    if (Intrinsics.areEqual(str2, "AB")) {
                        return AbstractC2129b7.a(loggingConfig.getInt_native().getAb().getLogLevel());
                    }
                    return AbstractC2129b7.a(loggingConfig.getInt_native().getNonAb().getLogLevel());
                }
                break;
            case 93166550:
                if (str.equals("audio")) {
                    return AbstractC2129b7.a(loggingConfig.getAudio().getNonAb().getLogLevel());
                }
                break;
            case 1957200954:
                if (str.equals("intHtml")) {
                    if (Intrinsics.areEqual(str2, "AB")) {
                        return AbstractC2129b7.a(loggingConfig.getInt_html().getAb().getLogLevel());
                    }
                    return AbstractC2129b7.a(loggingConfig.getInt_html().getNonAb().getLogLevel());
                }
                break;
            case 1966366787:
                if (str.equals("getToken")) {
                    return AbstractC2129b7.a(loggingConfig.getGetToken().getLogLevel());
                }
                break;
        }
        return a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static double b(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (!str.equals("banner")) {
                    return 0.01d;
                }
                if (Intrinsics.areEqual(str2, "AB")) {
                    return loggingConfig.getBanner().getAb().getSamplePercent();
                }
                return loggingConfig.getBanner().getNonAb().getSamplePercent();
            case -1052618729:
                if (!str.equals("native")) {
                    return 0.01d;
                }
                if (Intrinsics.areEqual(str2, "AB")) {
                    return loggingConfig.getNative().getAb().getSamplePercent();
                }
                return loggingConfig.getNative().getNonAb().getSamplePercent();
            case -171121434:
                if (!str.equals("intNative")) {
                    return 0.01d;
                }
                if (Intrinsics.areEqual(str2, "AB")) {
                    return loggingConfig.getInt_native().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_native().getNonAb().getSamplePercent();
            case 93166550:
                if (str.equals("audio")) {
                    return loggingConfig.getAudio().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case 1957200954:
                if (!str.equals("intHtml")) {
                    return 0.01d;
                }
                if (Intrinsics.areEqual(str2, "AB")) {
                    return loggingConfig.getInt_html().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_html().getNonAb().getSamplePercent();
            case 1966366787:
                if (str.equals("getToken")) {
                    return loggingConfig.getGetToken().getSamplePercent();
                }
                return 0.01d;
            default:
                return 0.01d;
        }
    }

    public static void a(Object obj, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        try {
            if (d.getLoggingConfig().getEnabled()) {
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).a("RemoteLoggerComponent", "starting to track reference of " + obj);
                }
                if (interfaceC2513z5 != null) {
                    i.put(new PhantomReference(obj, h), new Pair(obj.toString(), new WeakReference(interfaceC2513z5)));
                    if (j.getAndSet(true)) {
                        return;
                    }
                    ScheduledExecutorService scheduledExecutorService = AbstractC2292l7.a;
                    Runnable runnable = new Runnable() { // from class: i丨l.IL1
                        @Override // java.lang.Runnable
                        public final void run() throws InterruptedException {
                            Cb.c();
                        }
                    };
                    Intrinsics.checkNotNullParameter("RemoteLoggerComponent", ViewHierarchyConstants.TAG_KEY);
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    try {
                        AbstractC2292l7.b.submit(runnable);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e2) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e2, "event"));
        }
    }

    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof TelemetryConfig) {
            d = (TelemetryConfig) config;
            C2196f7 c2196f7 = b;
            if (c2196f7 != null) {
                c2196f7.g.set(true);
            }
            b = null;
            Runnable runnable = new Runnable() { // from class: i丨l.Ll1
                @Override // java.lang.Runnable
                public final void run() {
                    Cb.a();
                }
            };
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Ie.a.execute(runnable);
            return;
        }
        if (config instanceof CrashConfig) {
            e = (CrashConfig) config;
        }
    }

    public static final void a() {
        b();
    }
}
