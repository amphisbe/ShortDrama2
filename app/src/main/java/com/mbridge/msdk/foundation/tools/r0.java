package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class r0 {
    private final Object a;
    private final Object b;
    private final Object c;
    private final Object d;
    public volatile JSONObject e;
    private String f;
    private volatile ConcurrentHashMap<String, Boolean> g;
    private volatile ConcurrentHashMap<String, Integer> h;
    private volatile ConcurrentHashMap<String, String> i;
    private volatile com.mbridge.msdk.setting.g j;

    public static final class b {
        private static final r0 a = new r0();
    }

    public static r0 a() {
        return b.a;
    }

    private static Integer b(String str, ConcurrentHashMap<String, Integer> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String c(String str, ConcurrentHashMap<String, String> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private r0() {
        this.a = new Object();
        this.b = new Object();
        this.c = new Object();
        this.d = new Object();
    }

    private int a(String str, String str2, int i) {
        if (!a(true)) {
            try {
                String strOptString = this.e.optString(str, "");
                if (!TextUtils.isEmpty(strOptString)) {
                    String strA = j0.a(strOptString);
                    if (!TextUtils.isEmpty(strA)) {
                        return MintegralNetworkBridge.jsonObjectInit(strA).optInt(str2, i);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return i;
    }

    private ConcurrentHashMap<String, Integer> c() {
        synchronized (this.a) {
            try {
                if (this.h == null) {
                    this.h = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.h;
    }

    private ConcurrentHashMap<String, String> d() {
        synchronized (this.b) {
            try {
                if (this.i == null) {
                    this.i = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.i;
    }

    private boolean e() {
        return this.j.D() == 1;
    }

    public int b(String str, int i) {
        Integer numValueOf;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMapC = c();
        Integer numB = b(str, concurrentHashMapC);
        if (numB != null) {
            return numB.intValue();
        }
        try {
            numValueOf = Integer.valueOf(a(str, i));
        } catch (Exception unused) {
            numValueOf = Integer.valueOf(i);
        }
        concurrentHashMapC.put(str, numValueOf);
        return numValueOf.intValue();
    }

    private int a(String str, int i) {
        if (!a(true)) {
            try {
                return this.e.optInt(str, i);
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public String b(String str, String str2, boolean z) {
        String strA;
        String strC;
        try {
            if (!TextUtils.isEmpty(str)) {
                ConcurrentHashMap<String, String> concurrentHashMapD = d();
                if (z && (strC = c(str, concurrentHashMapD)) != null) {
                    return strC;
                }
                try {
                    strA = a(str, str2, z);
                } catch (Exception unused) {
                    strA = str2;
                }
                concurrentHashMapD.put(str, strA);
                return strA;
            }
        } catch (Exception unused2) {
        }
        return str2;
    }

    private String a(String str, String str2, boolean z) {
        if (!a(z)) {
            try {
                return this.e.optString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    public boolean a(String str, boolean z) {
        try {
            return b(str, z, true);
        } catch (Exception unused) {
            return z;
        }
    }

    private static Boolean a(String str, ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean a(String str, boolean z, boolean z2) {
        if (!a(z2)) {
            try {
                return this.e.optInt(str, z ? 1 : 0) != 0;
            } catch (Exception unused) {
            }
        }
        return z;
    }

    public int b(String str, String str2, int i) {
        Integer numValueOf;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String str3 = str + "_" + str2;
                ConcurrentHashMap<String, Integer> concurrentHashMapC = c();
                Integer numB = b(str3, concurrentHashMapC);
                if (numB != null) {
                    return numB.intValue();
                }
                try {
                    numValueOf = Integer.valueOf(a(str, str2, i));
                } catch (Exception unused) {
                    numValueOf = Integer.valueOf(i);
                }
                concurrentHashMapC.put(str3, numValueOf);
                return numValueOf.intValue();
            }
            return b(str2, i);
        } catch (Exception unused2) {
            return i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: all -> 0x0010, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:21:0x0046, B:23:0x004a, B:24:0x0052, B:12:0x0012, B:14:0x001a, B:16:0x002a, B:17:0x0036, B:20:0x0044), top: B:35:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(boolean r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.d
            monitor-enter(r0)
            com.mbridge.msdk.setting.g r1 = r2.j     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L12
            boolean r1 = r2.e()     // Catch: java.lang.Throwable -> L10
            if (r1 != 0) goto L12
            if (r3 != 0) goto L46
            goto L12
        L10:
            r3 = move-exception
            goto L60
        L12:
            java.lang.String r3 = r2.f     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            if (r3 == 0) goto L36
            com.mbridge.msdk.foundation.controller.c r3 = com.mbridge.msdk.foundation.controller.c.m()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            java.lang.String r3 = r3.b()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            r2.f = r3     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            if (r3 == 0) goto L36
            com.mbridge.msdk.foundation.buffer.sharedperference.a r3 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            java.lang.String r1 = "app_id"
            java.lang.String r3 = r3.a(r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            r2.f = r3     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
        L36:
            com.mbridge.msdk.setting.h r3 = com.mbridge.msdk.setting.h.b()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            java.lang.String r1 = r2.f     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            com.mbridge.msdk.setting.g r3 = r3.b(r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            r2.j = r3     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L43
            goto L46
        L43:
            r3 = 0
            r2.j = r3     // Catch: java.lang.Throwable -> L10
        L46:
            com.mbridge.msdk.setting.g r3 = r2.j     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L52
            com.mbridge.msdk.setting.g r3 = r2.j     // Catch: java.lang.Throwable -> L10
            org.json.JSONObject r3 = r3.j0()     // Catch: java.lang.Throwable -> L10
            r2.e = r3     // Catch: java.lang.Throwable -> L10
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            com.mbridge.msdk.setting.g r3 = r2.j
            if (r3 == 0) goto L5e
            org.json.JSONObject r3 = r2.e
            if (r3 != 0) goto L5c
            goto L5e
        L5c:
            r3 = 0
            goto L5f
        L5e:
            r3 = 1
        L5f:
            return r3
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.r0.a(boolean):boolean");
    }

    public boolean b(String str, boolean z, boolean z2) {
        Boolean boolValueOf;
        Boolean boolA;
        try {
            if (!TextUtils.isEmpty(str)) {
                ConcurrentHashMap<String, Boolean> concurrentHashMapB = b();
                if (z2 && (boolA = a(str, concurrentHashMapB)) != null) {
                    return boolA.booleanValue();
                }
                try {
                    boolValueOf = Boolean.valueOf(a(str, z, z2));
                } catch (Exception unused) {
                    boolValueOf = Boolean.valueOf(z);
                }
                concurrentHashMapB.put(str, boolValueOf);
                return boolValueOf.booleanValue();
            }
        } catch (Exception unused2) {
        }
        return z;
    }

    private ConcurrentHashMap<String, Boolean> b() {
        synchronized (this.c) {
            try {
                if (this.g == null) {
                    this.g = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.g;
    }
}
