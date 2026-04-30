package com.smartdigimkt.y7;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.n8.p;
import com.thinkup.core.common.om.n;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class g {
    private static final String f = "HttpReqLimitInterceptor";
    private final Object a = new Object();
    private final Context b;
    private final Map<String, Long> c;
    private final a d;
    private long e;

    private void b(com.smartdigimkt.x7.e eVar, com.smartdigimkt.x7.c cVar) {
        String strE = e(cVar);
        String strC = c(cVar);
        this.c.put(strE, 0L);
        com.smartdigimkt.g8.a aVarC = p.c(this.b, "sdm_app_pl_cl_retry");
        aVarC.a(strE, 0L);
        aVarC.a(strC, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:7:0x0017, B:9:0x0028, B:11:0x0034, B:13:0x003e, B:19:0x0064, B:21:0x006f, B:23:0x0075, B:24:0x0077, B:26:0x0082, B:27:0x0089, B:28:0x0091, B:17:0x004b, B:18:0x005a, B:29:0x009b), top: B:36:0x0017, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:7:0x0017, B:9:0x0028, B:11:0x0034, B:13:0x003e, B:19:0x0064, B:21:0x006f, B:23:0x0075, B:24:0x0077, B:26:0x0082, B:27:0x0089, B:28:0x0091, B:17:0x004b, B:18:0x005a, B:29:0x009b), top: B:36:0x0017, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.smartdigimkt.x7.e a(com.smartdigimkt.x7.c r14, com.smartdigimkt.x7.e r15) {
        /*
            r13 = this;
            if (r15 != 0) goto L4
            r14 = 0
            return r14
        L4:
            java.lang.String r0 = r13.e(r14)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r1 = r13.d(r14)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r2 = r13.c(r14)     // Catch: java.lang.Throwable -> L9f
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r5 = r13.a     // Catch: java.lang.Throwable -> L9f
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L9f
            android.content.Context r6 = r13.b     // Catch: java.lang.Throwable -> L49
            java.lang.String r7 = "sdm_app_pl_cl_retry"
            com.smartdigimkt.g8.a r6 = com.smartdigimkt.n8.p.c(r6, r7)     // Catch: java.lang.Throwable -> L49
            r13.a(r15, r14, r6)     // Catch: java.lang.Throwable -> L49
            boolean r14 = r15.g()     // Catch: java.lang.Throwable -> L49
            if (r14 != 0) goto L9b
            long r7 = r13.a(r6, r1)     // Catch: java.lang.Throwable -> L49
            r13.e = r7     // Catch: java.lang.Throwable -> L49
            r9 = 0
            int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r14 <= 0) goto L5a
            long r7 = r3 - r7
            long r11 = r13.a()     // Catch: java.lang.Throwable -> L49
            int r14 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r14 < 0) goto L4b
            r13.e = r3     // Catch: java.lang.Throwable -> L49
            java.lang.Long r14 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L49
            r6.a(r1, r14)     // Catch: java.lang.Throwable -> L49
        L47:
            r7 = r9
            goto L64
        L49:
            r14 = move-exception
            goto L9d
        L4b:
            java.lang.Long r14 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r14 = r6.b(r2, r14)     // Catch: java.lang.Throwable -> L49
            java.lang.Long r14 = (java.lang.Long) r14     // Catch: java.lang.Throwable -> L49
            long r7 = r14.longValue()     // Catch: java.lang.Throwable -> L49
            goto L64
        L5a:
            r13.e = r3     // Catch: java.lang.Throwable -> L49
            java.lang.Long r14 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L49
            r6.a(r1, r14)     // Catch: java.lang.Throwable -> L49
            goto L47
        L64:
            int r14 = r13.b()     // Catch: java.lang.Throwable -> L49
            int r14 = r14 + (-1)
            long r11 = (long) r14     // Catch: java.lang.Throwable -> L49
            int r14 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r14 != 0) goto L91
            long r1 = r13.e     // Catch: java.lang.Throwable -> L49
            int r14 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r14 != 0) goto L77
            r13.e = r3     // Catch: java.lang.Throwable -> L49
        L77:
            long r1 = r13.e     // Catch: java.lang.Throwable -> L49
            long r3 = r13.a()     // Catch: java.lang.Throwable -> L49
            long r1 = r1 + r3
            java.util.Map<java.lang.String, java.lang.Long> r14 = r13.c     // Catch: java.lang.Throwable -> L49
            if (r14 == 0) goto L89
            java.lang.Long r3 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L49
            r14.put(r0, r3)     // Catch: java.lang.Throwable -> L49
        L89:
            java.lang.Long r14 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L49
            r6.a(r0, r14)     // Catch: java.lang.Throwable -> L49
            goto L9b
        L91:
            r0 = 1
            long r7 = r7 + r0
            java.lang.Long r14 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L49
            r6.a(r2, r14)     // Catch: java.lang.Throwable -> L49
        L9b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L49
            return r15
        L9d:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L49
            throw r14     // Catch: java.lang.Throwable -> L9f
        L9f:
            r14 = move-exception
            r14.getMessage()
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.y7.g.a(com.smartdigimkt.x7.c, com.smartdigimkt.x7.e):com.smartdigimkt.x7.e");
    }

    public static class a {
        public int a;
        public long b;
        public boolean c = true;

        public a(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    private String c(com.smartdigimkt.x7.c cVar) {
        if (cVar == null) {
            return "";
        }
        return cVar.c() + "_req_count";
    }

    private String d(com.smartdigimkt.x7.c cVar) {
        if (cVar == null) {
            return "";
        }
        return cVar.c() + "_req_frist_timestamp";
    }

    public String e(com.smartdigimkt.x7.c cVar) {
        if (cVar == null) {
            return "";
        }
        return cVar.c() + "_req_next_timestamp";
    }

    public g(Context context, Map<String, Long> map, a aVar) {
        this.b = context;
        this.c = map;
        this.d = aVar;
    }

    private String b(com.smartdigimkt.x7.c cVar) {
        if (cVar == null) {
            return "";
        }
        return cVar.c() + "_data_timestamp";
    }

    private int b() {
        a aVar = this.d;
        if (aVar != null) {
            return aVar.a;
        }
        return 5;
    }

    public void a(com.smartdigimkt.x7.e eVar, com.smartdigimkt.x7.c cVar) {
        Object objC = eVar.c();
        try {
            synchronized (this.a) {
                try {
                    a aVar = this.d;
                    if (aVar != null && aVar.c && objC != null) {
                        p.b(this.b, "sdm_app_pl_cl_retry", a(cVar), objC.toString());
                        p.b(this.b, "sdm_app_pl_cl_retry", b(cVar), System.currentTimeMillis());
                    }
                    b(eVar, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(com.smartdigimkt.x7.e eVar, com.smartdigimkt.x7.c cVar, com.smartdigimkt.g8.a aVar) {
        a aVar2 = this.d;
        if (aVar2 == null || aVar2.c) {
            long jLongValue = ((Long) aVar.b(b(cVar), 0L)).longValue();
            String jSONObject = (String) aVar.b(a(cVar), "");
            boolean z = jLongValue > 0 && System.currentTimeMillis() - jLongValue <= a();
            if (TextUtils.isEmpty(jSONObject) || !z) {
                return;
            }
            try {
                jSONObject = new JSONObject(jSONObject);
            } catch (Throwable unused) {
            }
            try {
                eVar.a(jSONObject);
                eVar.b(200);
                eVar.a(true);
            } catch (Throwable unused2) {
            }
        }
    }

    private String a(com.smartdigimkt.x7.c cVar) {
        if (cVar == null) {
            return "";
        }
        return cVar.c() + "_data";
    }

    private long a(com.smartdigimkt.g8.a aVar, String str) {
        long j = this.e;
        return j <= 0 ? ((Long) aVar.b(str, 0L)).longValue() : j;
    }

    private long a() {
        a aVar = this.d;
        return aVar != null ? aVar.b : n.m;
    }
}
