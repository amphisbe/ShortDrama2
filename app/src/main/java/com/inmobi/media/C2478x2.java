package com.inmobi.media;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C2478x2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2478x2 implements N2 {
    public static final C2478x2 a = new C2478x2();
    public static ThreadPoolExecutor b;
    public static HandlerC2351p2 c;
    public static HandlerThread d;
    public static List e;
    public static final AtomicBoolean f;
    public static AdConfig.ImaiConfig g;
    public static final AtomicBoolean h;
    public static final Object i;
    public static final LinkedHashMap j;
    public static final C2430u2 k;
    public static final Lazy l;
    public static final C2462w2 m;

    public static final HashMap a(C2478x2 c2478x2, C2287l2 c2287l2) {
        c2478x2.getClass();
        HashMap map = new HashMap();
        try {
            AdConfig.ImaiConfig imaiConfig = g;
            int maxRetries = ((imaiConfig != null ? imaiConfig.getMaxRetries() : 0) - c2287l2.f) + 1;
            if (maxRetries > 0) {
                map.put("X-im-retry-count", String.valueOf(maxRetries));
                return map;
            }
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
        }
        return map;
    }

    public final void h() {
        HandlerThread handlerThread;
        try {
            if (T9.a(false) != null) {
                return;
            }
            synchronized (i) {
                try {
                    AtomicBoolean atomicBoolean = f;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                        if (d == null) {
                            HandlerThread handlerThread2 = new HandlerThread("pingHandlerThread");
                            d = handlerThread2;
                            D4.a(handlerThread2, "pingHandlerThread");
                        }
                        if (c == null && (handlerThread = d) != null) {
                            Looper looper = handlerThread.getLooper();
                            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
                            c = new HandlerC2351p2(looper);
                        }
                        C2303m2 c2303m2B = Nc.b();
                        if (c2303m2B == null || T1.a(c2303m2B, null, null, 63) == 0) {
                            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                            atomicBoolean.set(false);
                            i();
                        } else {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            HandlerC2351p2 handlerC2351p2 = c;
                            if (handlerC2351p2 != null) {
                                handlerC2351p2.sendMessage(messageObtain);
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
        }
    }

    static {
        String TAG = C2478x2.class.getSimpleName();
        e = new ArrayList();
        f = new AtomicBoolean(false);
        h = new AtomicBoolean(true);
        i = new Object();
        j = new LinkedHashMap();
        k = C2430u2.a;
        l = LazyKt.lazy(C2446v2.a);
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        Uc.a(new Runnable() { // from class: i丨l.丨丨Ii丨I1l
            @Override // java.lang.Runnable
            public final void run() {
                C2478x2.a();
            }
        });
        m = new C2462w2();
    }

    public static final void b(C2478x2 c2478x2, C2287l2 c2287l2) {
        c2478x2.getClass();
        LinkedHashMap linkedHashMap = j;
        Z1 z1 = (Z1) linkedHashMap.get(Integer.valueOf(c2287l2.a));
        if (z1 != null) {
            z1.a(c2287l2);
        }
        linkedHashMap.remove(Integer.valueOf(c2287l2.a));
    }

    public static final void c(C2478x2 c2478x2, C2287l2 click) {
        c2478x2.getClass();
        int i2 = click.f;
        if (i2 > 0) {
            click.f = i2 - 1;
            click.g = System.currentTimeMillis();
            C2303m2 c2303m2B = Nc.b();
            c2303m2B.getClass();
            Intrinsics.checkNotNullParameter(click, "click");
            c2303m2B.b(click, "id = ?", new String[]{String.valueOf(click.a)});
        }
    }

    public static final /* synthetic */ String f() {
        return "x2";
    }

    public static void i() {
        try {
            AtomicBoolean atomicBoolean = f;
            atomicBoolean.set(false);
            synchronized (i) {
                try {
                    if (!atomicBoolean.get()) {
                        HandlerThread handlerThread = d;
                        if (handlerThread != null) {
                            handlerThread.getLooper().quit();
                            handlerThread.interrupt();
                        }
                        d = null;
                        c = null;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
        }
    }

    public final boolean g() {
        return ((Boolean) l.getValue()).booleanValue();
    }

    public static final /* synthetic */ void a(C2478x2 c2478x2) {
        c2478x2.getClass();
        i();
    }

    public static /* synthetic */ void b(C2478x2 c2478x2, String str, boolean z, Z1 z1, InterfaceC2513z5 interfaceC2513z5, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z1 = null;
        }
        c2478x2.b(str, z, z1, interfaceC2513z5);
    }

    public static final void a() {
        C2478x2 c2478x2 = a;
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, timeUnit, linkedBlockingQueue, new K5("x2"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            b = threadPoolExecutor;
            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
            d = handlerThread;
            D4.a(handlerThread, "pingHandlerThread");
            HandlerThread handlerThread2 = d;
            Intrinsics.checkNotNull(handlerThread2);
            Looper looper = handlerThread2.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            c = new HandlerC2351p2(looper);
            LinkedHashMap linkedHashMap = O2.a;
            Config configA = M2.a("ads", Uc.b(), c2478x2);
            Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            g = ((AdConfig) configA).getImai();
            Uc.f().a(new int[]{10, 11, 2, 1}, k);
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
        }
    }

    public final void b(@NotNull final String url, final boolean z, @Nullable final Z1 z1, @Nullable final InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Ua ua = AbstractC2494y2.a;
        AbstractC2494y2.a(new Runnable() { // from class: i丨l.liL丨i
            @Override // java.lang.Runnable
            public final void run() {
                C2478x2.b(url, z, interfaceC2513z5, z1);
            }
        }, Ta.b);
    }

    public static final void b(String url, boolean z, InterfaceC2513z5 interfaceC2513z5, Z1 z1) {
        Intrinsics.checkNotNullParameter(url, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C2287l2 c2287l2 = new C2287l2(url, null, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                    ((A5) interfaceC2513z5).a("x2", "Received click (" + url + ") for pinging over HTTP");
                }
                a(c2287l2, z1, interfaceC2513z5);
            }
        } catch (Exception e2) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("x2", rf.a(e2, H6.a("x2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public static final void c(String url, boolean z, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(url, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C2287l2 c2287l2 = new C2287l2(url, null, z, true, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                    ((A5) interfaceC2513z5).c("x2", "Received click (" + url + ") for pinging in WebView");
                }
                a(c2287l2, (Z1) null, interfaceC2513z5);
            }
        } catch (Exception e2) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("x2", rf.a(e2, H6.a("x2", "TAG", "SDK encountered unexpected error in pinging click over WebView; ")));
            }
        }
    }

    public final void b(@NotNull final String url, final boolean z, @Nullable final InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Ua ua = AbstractC2494y2.a;
        AbstractC2494y2.a(new Runnable() { // from class: i丨l.丨1II
            @Override // java.lang.Runnable
            public final void run() {
                C2478x2.c(url, z, interfaceC2513z5);
            }
        }, Ta.c);
    }

    @Override // com.inmobi.media.N2
    public void a(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AdConfig adConfig = config instanceof AdConfig ? (AdConfig) config : null;
        g = adConfig != null ? adConfig.getImai() : null;
    }

    public final void a(@NotNull String url, boolean z, @Nullable InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(url, "url");
        a(url, z, (Z1) null, interfaceC2513z5);
    }

    public static /* synthetic */ void a(C2478x2 c2478x2, String str, boolean z, Z1 z1, InterfaceC2513z5 interfaceC2513z5, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z1 = null;
        }
        c2478x2.a(str, z, z1, interfaceC2513z5);
    }

    public final void a(@NotNull final String url, final boolean z, @Nullable final Z1 z1, @Nullable final InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Ua ua = AbstractC2494y2.a;
        AbstractC2494y2.a(new Runnable() { // from class: i丨l.ILi丨i丨Ii
            @Override // java.lang.Runnable
            public final void run() {
                C2478x2.a(url, z, interfaceC2513z5, z1);
            }
        }, Ta.c);
    }

    public static final void a(String url, boolean z, InterfaceC2513z5 interfaceC2513z5, Z1 z1) {
        Intrinsics.checkNotNullParameter(url, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C2287l2 c2287l2 = new C2287l2(url, null, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                    ((A5) interfaceC2513z5).a("x2", "Received click (" + url + ") for pinging over HTTP");
                }
                a(c2287l2, z1, interfaceC2513z5);
            }
        } catch (Exception e2) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("x2", rf.a(e2, H6.a("x2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public static /* synthetic */ void a(C2478x2 c2478x2, String str, Map map, boolean z, Z1 z1, Ta ta, InterfaceC2513z5 interfaceC2513z5, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z1 = null;
        }
        c2478x2.a(str, map, z, z1, ta, interfaceC2513z5);
    }

    public final void a(@NotNull final String url, @Nullable final Map<String, String> map, final boolean z, @Nullable final Z1 z1, @NotNull Ta priority, @Nullable final InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Ua ua = AbstractC2494y2.a;
        AbstractC2494y2.a(new Runnable() { // from class: i丨l.iIIlI丨IL
            @Override // java.lang.Runnable
            public final void run() {
                C2478x2.a(url, map, z, interfaceC2513z5, z1);
            }
        }, priority);
    }

    public static final void a(String url, Map map, boolean z, InterfaceC2513z5 interfaceC2513z5, Z1 z1) {
        Intrinsics.checkNotNullParameter(url, "$url");
        try {
            if (a.g()) {
                AdConfig.ImaiConfig imaiConfig = g;
                C2287l2 c2287l2 = new C2287l2(url, map, z, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 193);
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                    ((A5) interfaceC2513z5).a("x2", "Received click (" + url + ") for pinging over HTTP");
                }
                a(c2287l2, z1, interfaceC2513z5);
            }
        } catch (Exception e2) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("x2", rf.a(e2, H6.a("x2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e2, "event"));
        }
    }

    public static void a(final C2287l2 click, Z1 z1, final InterfaceC2513z5 interfaceC2513z5) {
        HandlerC2351p2 handlerC2351p2 = c;
        if (handlerC2351p2 != null) {
            handlerC2351p2.a = interfaceC2513z5;
        }
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
            ((A5) interfaceC2513z5).c("x2", "record Click");
        }
        AdConfig.ImaiConfig imaiConfig = g;
        if (imaiConfig != null) {
            C2303m2 c2303m2B = Nc.b();
            int maxDbEvents = imaiConfig.getMaxDbEvents();
            synchronized (c2303m2B) {
                try {
                    Intrinsics.checkNotNullParameter(click, "click");
                    if (T1.a(c2303m2B, null, null, 63) >= maxDbEvents) {
                        Intrinsics.checkNotNullExpressionValue("m2", "TAG");
                        C2287l2 click2 = (C2287l2) c2303m2B.b("ts= (SELECT MIN(ts) FROM click LIMIT 1)", null);
                        if (click2 != null) {
                            Intrinsics.checkNotNullExpressionValue("m2", "TAG");
                            a.a(click, "DB_OVERLOAD");
                            Intrinsics.checkNotNullParameter(click2, "click");
                            c2303m2B.a("id = ?", new String[]{String.valueOf(click2.a)});
                        }
                    }
                    c2303m2B.a(click);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z1 != null) {
                j.put(Integer.valueOf(click.a), z1);
            }
        }
        if (T9.a(false) != null) {
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                ((A5) interfaceC2513z5).b("x2", "No network available. Saving click for later processing ...");
            }
            f.set(false);
            i();
            return;
        }
        if (interfaceC2513z5 != null) {
            StringBuilder sbA = H6.a("x2", "TAG", "submit click - ");
            sbA.append(click.a);
            ((A5) interfaceC2513z5).a("x2", sbA.toString());
        }
        ThreadPoolExecutor threadPoolExecutor = b;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.submit(new Runnable() { // from class: i丨l.丨LiL
                @Override // java.lang.Runnable
                public final void run() {
                    C2478x2.a(click, interfaceC2513z5);
                }
            });
        }
    }

    public static final void a(C2287l2 click, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(click, "$click");
        SystemClock.elapsedRealtime();
        if (click.e) {
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("x2", "TAG");
                ((A5) interfaceC2513z5).c("x2", "ping in web view");
            }
            new C2382r2(m, interfaceC2513z5).a(click);
            return;
        }
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("x2", "TAG");
            ((A5) interfaceC2513z5).c("x2", "ping in http executor");
        }
        new C2398s2(m, interfaceC2513z5).a(click);
    }

    public final void a(@NotNull C2287l2 click, @NotNull String error) {
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(error, "error");
        LinkedHashMap linkedHashMap = j;
        Z1 z1 = (Z1) linkedHashMap.get(Integer.valueOf(click.a));
        if (z1 != null) {
            z1.a(click, error);
        }
        linkedHashMap.remove(Integer.valueOf(click.a));
    }
}
