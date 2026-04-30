package com.inmobi.media;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C2413t1;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2413t1 implements N2 {
    public static final C2413t1 a;
    public static final Object b;
    public static AdConfig.AssetCacheConfig c;
    public static AdConfig.VastVideoConfig d;
    public static final ExecutorService e;
    public static final ThreadPoolExecutor f;
    public static HandlerC2350p1 g;
    public static HandlerThread h;
    public static final AtomicBoolean i;
    public static final AtomicBoolean j;
    public static final ConcurrentHashMap k;
    public static final ArrayList l;
    public static final AtomicBoolean m;
    public static final C2381r1 n;
    public static final C2397s1 o;

    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!(config instanceof AdConfig)) {
            c = null;
            d = null;
        } else {
            AdConfig adConfig = (AdConfig) config;
            c = adConfig.getAssetCache();
            d = adConfig.getVastVideo();
        }
    }

    public final void b(C2252j c2252j) {
        String locationOnDisk = c2252j.c;
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        if (locationOnDisk == null || locationOnDisk.length() == 0 || assetCacheConfig == null) {
            return;
        }
        File file = new File(locationOnDisk);
        long jMin = Math.min((c2252j.g - c2252j.e) + System.currentTimeMillis(), (assetCacheConfig.getTimeToLive() * ((long) 1000)) + System.currentTimeMillis());
        int iNextInt = new Random().nextInt() & Integer.MAX_VALUE;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String url = c2252j.b;
        int maxRetries = assetCacheConfig.getMaxRetries();
        long j2 = c2252j.h;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(locationOnDisk, "locationOnDisk");
        if (url == null) {
            url = "";
        }
        C2252j c2252j2 = new C2252j(iNextInt, url, locationOnDisk, maxRetries, jCurrentTimeMillis, jCurrentTimeMillis2, jMin, j2);
        c2252j2.e = System.currentTimeMillis();
        Nc.a().a(c2252j2);
        long j3 = c2252j.e;
        c2252j2.j = AbstractC2284l.a(c2252j, file, j3, j3);
        c2252j2.i = true;
        a(c2252j2, (byte) -1);
    }

    public final synchronized void c(String str) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2268k c2268k = (C2268k) l.get(i2);
            Iterator it = c2268k.h.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((C2487xb) it.next()).b, str)) {
                        c2268k.b++;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
    }

    public final synchronized void d(String str) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2268k c2268k = (C2268k) l.get(i2);
            Set set = c2268k.h;
            HashSet hashSet = c2268k.e;
            Iterator it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((C2487xb) it.next()).b, str)) {
                    if (!hashSet.contains(str)) {
                        c2268k.e.add(str);
                        c2268k.a++;
                    }
                }
            }
        }
    }

    public final synchronized void e() {
        try {
            ArrayList arrayList = new ArrayList();
            int size = l.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2268k c2268k = (C2268k) l.get(i2);
                if (c2268k.a == c2268k.h.size()) {
                    try {
                        InterfaceC2429u1 interfaceC2429u1 = (InterfaceC2429u1) c2268k.d.get();
                        if (interfaceC2429u1 != null) {
                            interfaceC2429u1.a(c2268k);
                        }
                        arrayList.add(c2268k);
                    } catch (Exception e2) {
                        Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                        S5 s5 = S5.a;
                        S5.d.a(AbstractC2465w5.a(e2, "event"));
                    }
                }
            }
            b(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    static {
        C2413t1 c2413t1 = new C2413t1();
        a = c2413t1;
        String simpleName = C2413t1.class.getSimpleName();
        b = new Object();
        i = new AtomicBoolean(false);
        j = new AtomicBoolean(false);
        l = new ArrayList();
        m = new AtomicBoolean(true);
        n = C2381r1.a;
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("ads", Uc.b(), c2413t1);
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        AdConfig adConfig = (AdConfig) configA;
        c = adConfig.getAssetCache();
        d = adConfig.getVastVideo();
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new K5(simpleName.concat("-AP")));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        e = executorServiceNewCachedThreadPool;
        int i2 = AbstractC2512z4.a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new K5(simpleName.concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f = threadPoolExecutor;
        HandlerThread handlerThread = new HandlerThread("assetFetcher");
        h = handlerThread;
        D4.a(handlerThread, "assetFetcher");
        HandlerThread handlerThread2 = h;
        Intrinsics.checkNotNull(handlerThread2);
        Looper looper = handlerThread2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        g = new HandlerC2350p1(looper, c2413t1);
        k = new ConcurrentHashMap(2, 0.9f, 2);
        o = new C2397s1();
    }

    public final synchronized void a(C2252j c2252j) {
        int size = l.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2268k c2268k = (C2268k) l.get(i2);
            Iterator it = c2268k.h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (Intrinsics.areEqual(((C2487xb) it.next()).b, c2252j.b)) {
                    if (!c2268k.g.contains(c2252j)) {
                        c2268k.g.add(c2252j);
                    }
                }
            }
        }
    }

    public final void c() {
        if (m.get()) {
            j.set(false);
            if (T9.a(false) != null) {
                H7 h7F = Uc.f();
                C2381r1 c2381r1 = n;
                h7F.a(c2381r1);
                Uc.f().a(new int[]{10, 2, 1}, c2381r1);
                return;
            }
            synchronized (b) {
                try {
                    if (i.compareAndSet(false, true)) {
                        if (h == null) {
                            HandlerThread handlerThread = new HandlerThread("assetFetcher");
                            h = handlerThread;
                            D4.a(handlerThread, "assetFetcher");
                        }
                        if (g == null) {
                            HandlerThread handlerThread2 = h;
                            Intrinsics.checkNotNull(handlerThread2);
                            Looper looper = handlerThread2.getLooper();
                            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
                            g = new HandlerC2350p1(looper, this);
                        }
                        if (Nc.a().b().isEmpty()) {
                            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                            d();
                        } else {
                            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                            H7 h7F2 = Uc.f();
                            C2381r1 c2381r12 = n;
                            h7F2.a(c2381r12);
                            Uc.f().a(new int[]{10, 2, 1}, c2381r12);
                            HandlerC2350p1 handlerC2350p1 = g;
                            Intrinsics.checkNotNull(handlerC2350p1);
                            handlerC2350p1.sendEmptyMessage(1);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void d() {
        if (m.get()) {
            synchronized (b) {
                try {
                    i.set(false);
                    k.clear();
                    HandlerThread handlerThread = h;
                    if (handlerThread != null) {
                        handlerThread.getLooper().quit();
                        handlerThread.interrupt();
                        h = null;
                        g = null;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x012c, code lost:
    
        r20.l = 4;
        r20.d = 0;
        com.inmobi.media.C2300m.a(r1, r14, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0136, code lost:
    
        r19.a.a(r20);
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0140, code lost:
    
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0143, code lost:
    
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0146, code lost:
    
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0149, code lost:
    
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014c, code lost:
    
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014f, code lost:
    
        r8 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0188, code lost:
    
        r2 = r12;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x018b, code lost:
    
        r2 = r12;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018d, code lost:
    
        r2 = r12;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018f, code lost:
    
        r2 = r12;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0191, code lost:
    
        r2 = r12;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0193, code lost:
    
        r2 = r12;
        r11 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9 A[Catch: all -> 0x00b1, Exception -> 0x0199, IOException -> 0x01aa, ProtocolException -> 0x01b9, MalformedURLException -> 0x01c8, FileNotFoundException -> 0x01d7, SocketTimeoutException -> 0x01e6, TryCatch #8 {FileNotFoundException -> 0x01d7, MalformedURLException -> 0x01c8, ProtocolException -> 0x01b9, SocketTimeoutException -> 0x01e6, IOException -> 0x01aa, Exception -> 0x0199, all -> 0x00b1, blocks: (B:15:0x0062, B:17:0x0091, B:19:0x00a1, B:21:0x00a8, B:23:0x00ae, B:26:0x00b6, B:27:0x00b9, B:29:0x00bd, B:30:0x00c9, B:32:0x00d5, B:34:0x00dc, B:36:0x00ea, B:38:0x00fb, B:40:0x0101, B:41:0x0104), top: B:115:0x0062 }] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.inmobi.media.C2252j r20, com.inmobi.media.InterfaceC2318n1 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2413t1.a(com.inmobi.media.j, com.inmobi.media.n1):boolean");
    }

    public final synchronized void b(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            l.remove(arrayList.get(i2));
        }
    }

    public static void b() {
        ArrayList arrayListA = Nc.a().a();
        long length = 0;
        if (!arrayListA.isEmpty()) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                String str = ((C2252j) it.next()).c;
                if (str != null) {
                    length += new File(str).length();
                }
            }
        }
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        Unit unit = null;
        if (assetCacheConfig != null) {
            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
            assetCacheConfig.getMaxCacheSize();
            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
            if (length > assetCacheConfig.getMaxCacheSize()) {
                C2302m1 c2302m1A = Nc.a();
                c2302m1A.getClass();
                ArrayList arrayListA2 = T1.a(c2302m1A, null, null, null, null, "ts ASC ", 1, 15);
                C2252j asset = arrayListA2.isEmpty() ? null : (C2252j) arrayListA2.get(0);
                if (asset != null) {
                    if (m.get()) {
                        C2302m1 c2302m1A2 = Nc.a();
                        c2302m1A2.getClass();
                        Intrinsics.checkNotNullParameter(asset, "asset");
                        c2302m1A2.a("id = ?", new String[]{String.valueOf(asset.a)});
                        String str2 = asset.c;
                        if (str2 != null) {
                            File file = new File(str2);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                    b();
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
        }
    }

    public static final void b(C2268k assetBatch) {
        Intrinsics.checkNotNullParameter(assetBatch, "$assetBatch");
        synchronized (a) {
            ArrayList arrayList = l;
            if (!arrayList.contains(assetBatch)) {
                arrayList.add(assetBatch);
            }
        }
        Intrinsics.checkNotNullExpressionValue("t1", "TAG");
        assetBatch.h.size();
        Iterator it = assetBatch.h.iterator();
        while (it.hasNext()) {
            String str = ((C2487xb) it.next()).b;
            C2413t1 c2413t1 = a;
            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
            C2252j c2252jA = Nc.a().a(str);
            if (c2252jA != null && c2252jA.a()) {
                Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                c2413t1.b(c2252jA);
            } else {
                a(str);
            }
        }
    }

    public static final void b(C2268k assetBatch, String adType) {
        String str;
        long jElapsedRealtime;
        Context contextD;
        Intrinsics.checkNotNullParameter(assetBatch, "$assetBatch");
        Intrinsics.checkNotNullParameter(adType, "$adType");
        synchronized (a) {
            ArrayList arrayList = l;
            if (!arrayList.contains(assetBatch)) {
                arrayList.add(assetBatch);
            }
        }
        Intrinsics.checkNotNullExpressionValue("t1", "TAG");
        assetBatch.h.size();
        ArrayList<String> arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = new ArrayList();
        for (C2487xb c2487xb : assetBatch.h) {
            String str2 = c2487xb.b;
            int length = str2.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i2 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            if (str2.subSequence(i2, length + 1).toString().length() > 0 && c2487xb.a == 2) {
                arrayList2.add(c2487xb.b);
            } else {
                arrayList3.add(c2487xb.b);
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        for (String str3 : arrayList2) {
            try {
                Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                jElapsedRealtime = SystemClock.elapsedRealtime();
                contextD = Uc.d();
            } catch (Exception unused) {
                str = adType;
            }
            if (contextD != null) {
                C2502ya c2502ya = C2502ya.a;
                RequestCreator requestCreatorLoad = c2502ya.a(contextD).load(str3);
                str = adType;
                try {
                    Object objA = c2502ya.a(new C2366q1(countDownLatch, str3, jElapsedRealtime, str));
                    requestCreatorLoad.fetch(objA instanceof Callback ? (Callback) objA : null);
                } catch (Exception unused2) {
                    countDownLatch.countDown();
                }
                adType = str;
            }
        }
        try {
            countDownLatch.await();
            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
        } catch (InterruptedException unused3) {
        }
        C2413t1 c2413t1 = a;
        c2413t1.e();
        c2413t1.a((byte) 0);
        for (String str4 : arrayList3) {
            C2413t1 c2413t12 = a;
            Intrinsics.checkNotNullExpressionValue("t1", "TAG");
            C2252j c2252jA = Nc.a().a(str4);
            if (c2252jA != null && c2252jA.a()) {
                Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                c2413t12.b(c2252jA);
            } else {
                a(str4);
            }
        }
    }

    public final synchronized void a(C2252j c2252j, byte b2) {
        a(c2252j);
        k.remove(c2252j.b);
        if (b2 == -1) {
            d(c2252j.b);
            e();
        } else {
            c(c2252j.b);
            a(b2);
        }
    }

    public static final void b(String remoteUrl) {
        Intrinsics.checkNotNullParameter(remoteUrl, "$remoteUrl");
        C2252j c2252jA = Nc.a().a(remoteUrl);
        if (c2252jA != null) {
            if (c2252jA.a()) {
                a.b(c2252jA);
            } else if (a(c2252jA, o)) {
                Intrinsics.checkNotNullExpressionValue("t1", "TAG");
            } else {
                Intrinsics.checkNotNullExpressionValue("t1", "TAG");
            }
        }
    }

    public final synchronized void a(byte b2) {
        try {
            ArrayList arrayList = new ArrayList();
            int size = l.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2268k c2268k = (C2268k) l.get(i2);
                if (c2268k.b > 0) {
                    try {
                        InterfaceC2429u1 interfaceC2429u1 = (InterfaceC2429u1) c2268k.d.get();
                        if (interfaceC2429u1 != null) {
                            interfaceC2429u1.a(c2268k, b2);
                        }
                        arrayList.add(c2268k);
                    } catch (Exception e2) {
                        Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                        S5 s5 = S5.a;
                        S5.d.a(AbstractC2465w5.a(e2, "event"));
                    }
                }
            }
            b(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void a() {
        if (m.get()) {
            synchronized (b) {
                try {
                    ArrayList<C2252j> arrayListA = Nc.a().a();
                    if (arrayListA.isEmpty()) {
                        return;
                    }
                    for (C2252j asset : arrayListA) {
                        asset.getClass();
                        if (System.currentTimeMillis() > asset.g && m.get()) {
                            C2302m1 c2302m1A = Nc.a();
                            c2302m1A.getClass();
                            Intrinsics.checkNotNullParameter(asset, "asset");
                            c2302m1A.a("id = ?", new String[]{String.valueOf(asset.a)});
                            String str = asset.c;
                            if (str != null) {
                                File file = new File(str);
                                if (file.exists()) {
                                    file.delete();
                                }
                            }
                        }
                    }
                    b();
                    a(arrayListA);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void a(ArrayList arrayList) {
        File[] fileArrListFiles;
        File fileB = Uc.a.b(Uc.d());
        if (!fileB.exists() || (fileArrListFiles = fileB.listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(file.getAbsolutePath(), ((C2252j) it.next()).c)) {
                        break;
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue("t1", "TAG");
                    file.getAbsolutePath();
                    file.delete();
                    break;
                }
            }
        }
    }

    public static void a(final C2268k assetBatch) {
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        if (m.get()) {
            e.execute(new Runnable() { // from class: i丨l.iLLlI
                @Override // java.lang.Runnable
                public final void run() {
                    C2413t1.b(assetBatch);
                }
            });
        }
    }

    public static void a(final C2268k assetBatch, final String adType) {
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        Intrinsics.checkNotNullParameter(adType, "adType");
        if (m.get()) {
            e.execute(new Runnable() { // from class: i丨l.II丨LLi
                @Override // java.lang.Runnable
                public final void run() {
                    C2413t1.b(assetBatch, adType);
                }
            });
        }
    }

    public static void a(final String url) {
        C2252j asset;
        AdConfig.AssetCacheConfig assetCacheConfig = c;
        if (assetCacheConfig != null) {
            int iNextInt = new Random().nextInt() & Integer.MAX_VALUE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int maxRetries = assetCacheConfig.getMaxRetries();
            long timeToLive = assetCacheConfig.getTimeToLive();
            Intrinsics.checkNotNullParameter(url, "url");
            asset = new C2252j(iNextInt, url == null ? "" : url, null, maxRetries, jCurrentTimeMillis, jCurrentTimeMillis2, System.currentTimeMillis() + timeToLive, 0L);
        } else {
            asset = null;
        }
        if (Nc.a().a(url) == null && asset != null) {
            C2302m1 c2302m1A = Nc.a();
            synchronized (c2302m1A) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                c2302m1A.a(asset, "url = ?", new String[]{asset.b});
            }
        }
        f.execute(new Runnable() { // from class: i丨l.i丨1Ii11l
            @Override // java.lang.Runnable
            public final void run() {
                C2413t1.b(url);
            }
        });
    }
}
