package com.smartdigimkt.v0;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class t {
    private static final String a = "common-exception";
    private static final String b = "SameSDCardTool";
    static boolean c = false;
    static String d = "";
    private static boolean e = false;
    private static int f = -1;
    private static int g = -1;
    private static int h = -1;
    private static int i = -1;
    public static char[] j = {'P', 'a', 'c', 'k', 'a', 'g', 'e', 'M', 'a', 'n', 'a', 'g', 'e', 'r'};
    private static String k;

    private static File a(File file) {
        File file2 = new File(file, UUID.randomUUID() + "");
        if (file2.exists()) {
            file2.delete();
        }
        if (!file2.mkdirs()) {
            return null;
        }
        file2.delete();
        return file.getAbsoluteFile();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[PHI: r1
  0x0053: PHI (r1v2 java.io.File) = (r1v1 java.io.File), (r1v4 java.io.File) binds: [B:9:0x000f, B:13:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String b(android.content.Context r4) {
        /*
            r0 = 0
            java.io.File r1 = r4.getExternalFilesDir(r0)     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto Lc
            java.io.File r1 = a(r1)     // Catch: java.lang.Throwable -> Lc
            goto Ld
        Lc:
            r1 = r0
        Ld:
            boolean r2 = com.smartdigimkt.v0.t.c
            if (r2 == 0) goto L53
            if (r1 != 0) goto L4c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()
            java.lang.String r2 = r2.getPath()
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r3 = "Android"
            r1.append(r3)
            r1.append(r2)
            java.lang.String r3 = "data"
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = r4.getPackageName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            java.io.File r1 = a(r2)
        L4c:
            boolean r2 = j()
            if (r2 != 0) goto L53
            goto L54
        L53:
            r0 = r1
        L54:
            if (r0 == 0) goto L5c
            boolean r1 = r0.exists()
            if (r1 != 0) goto L64
        L5c:
            java.io.File r4 = r4.getFilesDir()
            java.io.File r0 = r4.getAbsoluteFile()
        L64:
            java.lang.String r4 = r0.getAbsolutePath()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.v0.t.b(android.content.Context):java.lang.String");
    }

    public static void c(Context context) {
        if (e) {
            return;
        }
        try {
            try {
                d = context.getFilesDir().getAbsolutePath() + File.separator;
                if (context.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", context.getPackageName()) == 0) {
                    c = true;
                } else {
                    c = false;
                }
                d(context);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            d = context.getFilesDir().getAbsolutePath() + File.separator;
            d(context);
        }
        e = true;
    }

    private static void d(Context context) {
        String strB = b(context);
        k = strB;
        com.smartdigimkt.e0.d.a(new com.smartdigimkt.e0.b(strB));
        com.smartdigimkt.e0.d.b().a();
    }

    public static String e() {
        return k;
    }

    public static int f() {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            long jLongValue = ((Long) x.b(contextD, "TotalDataSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || h == -1) {
                h = Long.valueOf((i() / 1000) / 1000).intValue();
                x.d(contextD, "TotalDataSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return h;
    }

    public static int h() {
        if (f == -1) {
            try {
                f = new Long((g() / 1000) / 1000).intValue();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return f;
    }

    public static boolean k() {
        return c;
    }

    public static long g() {
        if (l()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return 0L;
    }

    public static long i() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
    }

    public static boolean j() {
        if (b() > 31457280) {
            return true;
        }
        return false;
    }

    public static boolean l() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static long d() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static long a(Context context) {
        try {
            String absolutePath = context.getFilesDir().getAbsolutePath();
            StatFs statFs = new StatFs(absolutePath);
            statFs.restat(absolutePath);
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long b() {
        if (l()) {
            try {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return 0L;
    }

    public static boolean a(long j2) {
        return b() > j2;
    }

    public static int a() {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            long jLongValue = ((Long) x.b(contextD, "FreeDataSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || i == -1) {
                i = Long.valueOf((d() / 1000) / 1000).intValue();
                x.d(contextD, "FreeDataSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return i;
    }

    public static int c() {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            long jLongValue = ((Long) x.b(contextD, "freeExternalSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || g == -1) {
                g = Long.valueOf((b() / 1000) / 1000).intValue();
                x.d(contextD, "freeExternalSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return g;
    }
}
