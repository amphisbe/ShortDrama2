package com.safedk.android.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class e {
    private static final String a = "MemoryUtils";
    private static final int b = 5000;
    private static final double c = 1.5d;
    private static final double d = 2.0d;
    private static final long e = 1024;
    private static final long f = 1048576;
    private static final long g = 1073741824;
    private static final long h = 1099511627776L;
    private static final long i = 1125899906842624L;
    private static final long j = 1152921504606846976L;
    private static long k = 0;
    private static final a l = new a();
    private static final Object m = new Object();
    private static final long n = 33554432;
    private static final long o = 67108864;

    public static long a(Context context) {
        return Runtime.getRuntime().freeMemory();
    }

    public static String a() {
        try {
            return a(a(Environment.getDataDirectory()));
        } catch (Throwable th) {
            Logger.e(a, "error in getHumanReadableFreeInternalMemory()");
            return "";
        }
    }

    public static long b() {
        return a(Environment.getDataDirectory());
    }

    private static long a(File file) {
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            return Build.VERSION.SDK_INT >= 18 ? statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() : ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            Logger.e(a, "error in getAvailableMemoryInPath");
            return 0L;
        }
    }

    public static String a(long j2) {
        if (j2 < 1024) {
            return a(j2) + " byte";
        }
        if (j2 >= 1024 && j2 < 1048576) {
            StringBuilder sb = new StringBuilder();
            double d2 = j2;
            Double.isNaN(d2);
            sb.append(a(d2 / 1024.0d));
            sb.append(" Kb");
            return sb.toString();
        }
        if (j2 >= 1048576 && j2 < 1073741824) {
            StringBuilder sb2 = new StringBuilder();
            double d3 = j2;
            Double.isNaN(d3);
            sb2.append(a(d3 / 1048576.0d));
            sb2.append(" Mb");
            return sb2.toString();
        }
        if (j2 >= 1073741824 && j2 < 1099511627776L) {
            StringBuilder sb3 = new StringBuilder();
            double d4 = j2;
            Double.isNaN(d4);
            sb3.append(a(d4 / 1.073741824E9d));
            sb3.append(" Gb");
            return sb3.toString();
        }
        if (j2 >= 1099511627776L && j2 < 1125899906842624L) {
            StringBuilder sb4 = new StringBuilder();
            double d5 = j2;
            Double.isNaN(d5);
            sb4.append(a(d5 / 1.099511627776E12d));
            sb4.append(" Tb");
            return sb4.toString();
        }
        if (j2 >= 1125899906842624L && j2 < 1152921504606846976L) {
            StringBuilder sb5 = new StringBuilder();
            double d6 = j2;
            Double.isNaN(d6);
            sb5.append(a(d6 / 1.125899906842624E15d));
            sb5.append(" Pb");
            return sb5.toString();
        }
        if (j2 < 1152921504606846976L) {
            return "???";
        }
        StringBuilder sb6 = new StringBuilder();
        double d7 = j2;
        Double.isNaN(d7);
        sb6.append(a(d7 / 1.15292150460684698E18d));
        sb6.append(" Eb");
        return sb6.toString();
    }

    private static String a(double d2) {
        return new DecimalFormat("#.##").format(d2);
    }

    public static long c() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
    }

    public static void a(String str) {
        String strA = a(str.getBytes().length);
        String strA2 = a(c());
        Logger.d(a, "loaded from prefs: ", strA);
        Logger.d(a, "available heap size: ", strA2);
        if (b(SafeDK.getInstance().m())) {
            Logger.e(a, "android low memory!");
        }
    }

    public static void b(String str) {
        String strA = a(str.getBytes().length);
        String strA2 = a(c());
        Logger.d(a, "saved in prefs: ", strA);
        boolean zB = b(SafeDK.getInstance().m());
        Logger.d(a, "available heap size: ", strA2);
        if (zB) {
            Logger.e(a, "android low memory!");
        }
    }

    public static void a(Map<?, ?> map, String str) {
        char c2;
        if (map == null || map.isEmpty()) {
            return;
        }
        String string = UUID.randomUUID().toString();
        try {
            String strA = a(map);
            if (!CreativeInfoManager.a(strA, AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_EXPIRATION, true)) {
                Logger.d(a, "clear CIs from memory, don't clean on CI expiration, sdk: ", strA);
                return;
            }
            long jA = CreativeInfoManager.a(strA, AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_THRESHOLD, SafeDK.getInstance().U());
            long jA2 = CreativeInfoManager.a(strA, AdNetworkConfiguration.FULL_SCREEN_CI_MAX_AGE, 1200000L);
            long jA3 = CreativeInfoManager.a(strA, AdNetworkConfiguration.BANNER_CI_MAX_AGE, 600000L);
            Logger.d(a, "clear CIs from memory for ", str, ", map size:", Integer.valueOf(map.size()), ", sdk: ", strA, ", threshold: ", Long.valueOf(jA), ", fullscreen max age: ", Long.valueOf(jA2), ", banner max age: ", Long.valueOf(jA3));
            c2 = 1;
            try {
                Map<BrandSafetyUtils.AdType, Integer> mapA = a(map, str, jA, jA2, jA3, string);
                for (BrandSafetyUtils.AdType adType : mapA.keySet()) {
                    if (mapA.get(adType) != null && r2.intValue() > jA) {
                        a(adType, map, str, jA, string);
                    }
                }
            } catch (Throwable th) {
                th = th;
                Object[] objArr = new Object[5];
                objArr[0] = "Exception in clear CIs from memory ";
                objArr[c2] = string;
                objArr[2] = " for ";
                objArr[3] = str;
                objArr[4] = th;
                Logger.d(a, objArr);
            }
        } catch (Throwable th2) {
            th = th2;
            c2 = 1;
        }
    }

    private static String a(Map<?, ?> map) {
        CreativeInfo creativeInfoA;
        if (map != null && !map.isEmpty() && map.values().iterator().hasNext() && (creativeInfoA = a(map.values().iterator().next())) != null) {
            return creativeInfoA.Q();
        }
        return null;
    }

    private static Map<BrandSafetyUtils.AdType, Integer> a(Map<?, ?> map, String str, long j2, long j3, long j4, String str2) {
        Iterator it;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (map) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                CreativeInfo creativeInfoA = a(entry.getValue());
                if (creativeInfoA != null) {
                    BrandSafetyUtils.AdType adTypeK = creativeInfoA.K();
                    Integer num = (Integer) map2.get(adTypeK);
                    if (num == null) {
                        num = 0;
                    }
                    map2.put(adTypeK, Integer.valueOf(num.intValue() + 1));
                    if (creativeInfoA.ac() + (adTypeK == BrandSafetyUtils.AdType.INTERSTITIAL ? j3 : j4) < jElapsedRealtime) {
                        List arrayList = (List) map3.get(adTypeK);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map3.put(adTypeK, arrayList);
                        }
                        arrayList.add(entry.getKey());
                    }
                }
            }
        }
        char c2 = 4;
        char c3 = 3;
        Logger.d(a, "clear CIs from memory (expired) ", str2, ", total CI counts: ", map2);
        Iterator it2 = map3.keySet().iterator();
        while (it2.hasNext()) {
            BrandSafetyUtils.AdType adType = (BrandSafetyUtils.AdType) it2.next();
            Integer num2 = (Integer) map2.get(adType);
            if (num2 == null || num2.intValue() <= j2) {
                it = it2;
            } else {
                Object[] objArr = new Object[8];
                objArr[0] = "clear CIs from memory (expired) ";
                objArr[1] = str2;
                objArr[2] = " for ";
                objArr[c3] = str;
                objArr[c2] = ", type:";
                objArr[5] = adType;
                objArr[6] = ", total count: ";
                objArr[7] = num2;
                Logger.d(a, objArr);
                long jIntValue = ((long) num2.intValue()) - j2;
                List list = (List) map3.get(adType);
                if (list == null) {
                    it = it2;
                } else {
                    int i2 = 0;
                    while (true) {
                        it = it2;
                        if (i2 >= jIntValue || i2 >= list.size()) {
                            break;
                        }
                        Object obj = list.get(i2);
                        synchronized (map) {
                            if (map.remove(obj) != null) {
                                Integer numValueOf = Integer.valueOf(num2.intValue() - 1);
                                map2.put(adType, numValueOf);
                                Logger.d(a, "clear CIs from memory (expired) ", str2, ", removing item with key: ", obj, ", remaining items: ", numValueOf);
                                num2 = numValueOf;
                            }
                        }
                        i2++;
                        it2 = it;
                    }
                }
            }
            it2 = it;
            c2 = 4;
            c3 = 3;
        }
        return map2;
    }

    private static void a(BrandSafetyUtils.AdType adType, Map<?, ?> map, String str, long j2, String str2) {
        Map<Long, List<Object>> mapA = a(map, adType, str2);
        int iB = b(mapA, str2);
        long j3 = iB;
        if (j3 > j2) {
            long j4 = j3 - j2;
            if (j4 > 0) {
                ArrayList arrayList = new ArrayList(mapA.keySet());
                Collections.sort(arrayList);
                Logger.d(a, "clear CIs from memory (oldest) ", str2, " for ", str, ", type:", adType, ", total count: ", Integer.valueOf(iB));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    List<Object> list = mapA.get((Long) it.next());
                    if (list != null) {
                        for (Object obj : list) {
                            if (map.containsKey(obj)) {
                                synchronized (map) {
                                    map.remove(obj);
                                }
                                iB--;
                                Logger.d(a, "clear CIs from memory (oldest) ", str2, ", removing item with key: ", obj, ", remaining items: ", Integer.valueOf(iB));
                                j4--;
                                if (j4 <= 0) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static CreativeInfo a(Object obj) {
        if (obj instanceof CreativeInfo) {
            return (CreativeInfo) obj;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty() && (list.get(0) instanceof CreativeInfo)) {
                return (CreativeInfo) list.get(0);
            }
        }
        return null;
    }

    private static int b(Map<Long, List<Object>> map, String str) {
        int size;
        if (map == null) {
            size = 0;
        } else {
            Iterator<List<Object>> it = map.values().iterator();
            size = 0;
            while (it.hasNext()) {
                size += it.next().size();
            }
        }
        if (size > 0) {
            Logger.d(a, "clear CIs from memory (oldest) ", str, ", total values in TS map: ", Integer.valueOf(size));
        }
        return size;
    }

    private static Map<Long, List<Object>> a(Map<?, ?> map, BrandSafetyUtils.AdType adType, String str) {
        HashMap map2 = new HashMap();
        synchronized (map) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                CreativeInfo creativeInfoA = a(entry.getValue());
                if (creativeInfoA != null && ((creativeInfoA.K() == null && adType == null) || (creativeInfoA.K() != null && creativeInfoA.K().equals(adType)))) {
                    List arrayList = (List) map2.get(Long.valueOf(creativeInfoA.ag()));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map2.put(Long.valueOf(creativeInfoA.ag()), arrayList);
                    }
                    arrayList.add(entry.getKey());
                }
            }
        }
        if (!map2.isEmpty()) {
            Object[] objArr = new Object[6];
            objArr[0] = "clear CIs from memory (oldest) ";
            objArr[1] = str;
            objArr[2] = ", total keys in TS map: ";
            objArr[3] = Integer.valueOf(map2.size());
            objArr[4] = ", adType: ";
            objArr[5] = adType != null ? adType.name() : AbstractJsonLexerKt.NULL;
            Logger.d(a, objArr);
        }
        return map2;
    }

    public static boolean a(com.safedk.android.analytics.brandsafety.c cVar) {
        if (b(SafeDK.getInstance().m())) {
            cVar.b(com.safedk.android.analytics.brandsafety.m.H, new m.a(com.safedk.android.analytics.brandsafety.m.W, com.safedk.android.analytics.brandsafety.m.ab));
            return true;
        }
        if (d()) {
            cVar.b(com.safedk.android.analytics.brandsafety.m.H, new m.a(com.safedk.android.analytics.brandsafety.m.W, com.safedk.android.analytics.brandsafety.m.aa));
        } else if (e()) {
            cVar.b(com.safedk.android.analytics.brandsafety.m.H, new m.a(com.safedk.android.analytics.brandsafety.m.W, com.safedk.android.analytics.brandsafety.m.Z));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d() {
        /*
            com.safedk.android.SafeDK r0 = com.safedk.android.SafeDK.getInstance()
            android.content.Context r0 = r0.m()
            com.safedk.android.utils.e.a.a(r0)
            com.safedk.android.utils.e$a r0 = com.safedk.android.utils.e.l
            android.app.ActivityManager$MemoryInfo r0 = r0.a
            if (r0 == 0) goto L2a
            com.safedk.android.utils.e$a r0 = com.safedk.android.utils.e.l
            android.app.ActivityManager$MemoryInfo r0 = r0.a
            long r0 = r0.availMem
            double r0 = (double) r0
            r2 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            com.safedk.android.utils.e$a r4 = com.safedk.android.utils.e.l
            android.app.ActivityManager$MemoryInfo r4 = r4.a
            long r4 = r4.threshold
            double r4 = (double) r4
            java.lang.Double.isNaN(r4)
            double r4 = r4 * r2
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 < 0) goto L30
        L2a:
            boolean r0 = l()
            if (r0 == 0) goto L32
        L30:
            r0 = 1
            goto L33
        L32:
            r0 = 0
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.e.d():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e() {
        /*
            com.safedk.android.SafeDK r0 = com.safedk.android.SafeDK.getInstance()
            android.content.Context r0 = r0.m()
            com.safedk.android.utils.e.a.a(r0)
            com.safedk.android.utils.e$a r0 = com.safedk.android.utils.e.l
            android.app.ActivityManager$MemoryInfo r0 = r0.a
            if (r0 == 0) goto L2a
            com.safedk.android.utils.e$a r0 = com.safedk.android.utils.e.l
            android.app.ActivityManager$MemoryInfo r0 = r0.a
            long r0 = r0.availMem
            double r0 = (double) r0
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            com.safedk.android.utils.e$a r4 = com.safedk.android.utils.e.l
            android.app.ActivityManager$MemoryInfo r4 = r4.a
            long r4 = r4.threshold
            double r4 = (double) r4
            java.lang.Double.isNaN(r4)
            double r4 = r4 * r2
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 < 0) goto L30
        L2a:
            boolean r0 = l()
            if (r0 == 0) goto L32
        L30:
            r0 = 1
            goto L33
        L32:
            r0 = 0
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.e.e():boolean");
    }

    public static String f() {
        if (l.a != null) {
            return "{ available=" + a(l.a.availMem) + ", total=" + a(l.a.totalMem) + ", threshold=" + a(l.a.threshold) + ", app heap free mem =" + a(l.b) + " }";
        }
        return "{ }";
    }

    private static String a(Timestamp timestamp) {
        return new SimpleDateFormat(com.smartdigimkt.n8.g.a, Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    public static String b(long j2) {
        return new SimpleDateFormat(com.smartdigimkt.n8.g.a).format((Object) new Date(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long j() {
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        if (jMaxMemory < 0) {
            return 0L;
        }
        return jMaxMemory;
    }

    private static boolean k() {
        long j2 = j();
        if (j2 >= n) {
            return false;
        }
        Logger.d(a, "app heap free mem critical : ", a(j2));
        return true;
    }

    private static boolean l() {
        long j2 = j();
        if (j2 >= o || j2 < n) {
            return false;
        }
        Logger.d(a, "app heap free mem low : ", a(j2));
        return true;
    }

    public static boolean b(Context context) {
        a.b(context);
        return (l.a != null && l.a.lowMemory) || k();
    }

    public static class a {
        public ActivityManager.MemoryInfo a = null;
        public long b;

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - e.k > 5000 && SafeDK.getInstance() != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                e.l.a = memoryInfo;
                long unused = e.k = jElapsedRealtime;
                e.l.b = e.j();
                if (memoryInfo.lowMemory) {
                    Logger.d(e.a, Logger.FeatureTag.MEMORY_LOAD, "critical RAM memory level reached: ", e.f());
                    return;
                }
                double d = memoryInfo.availMem;
                double d2 = memoryInfo.threshold;
                Double.isNaN(d2);
                if (d < d2 * e.c) {
                    Logger.d(e.a, Logger.FeatureTag.MEMORY_LOAD, "low RAM memory level reached: ", e.f());
                    return;
                }
                double d3 = memoryInfo.availMem;
                double d4 = memoryInfo.threshold;
                Double.isNaN(d4);
                if (d3 < d4 * 2.0d) {
                    Logger.d(e.a, Logger.FeatureTag.MEMORY_LOAD, "medium RAM memory level reached: ", e.f());
                } else if (e.l.b < e.n) {
                    Logger.d(e.a, Logger.FeatureTag.MEMORY_LOAD, "critical app-heap: avail app heap=", e.f());
                } else {
                    Logger.d(e.a, Logger.FeatureTag.MEMORY_LOAD, "update memory info: ", e.f());
                }
            }
        }
    }
}
