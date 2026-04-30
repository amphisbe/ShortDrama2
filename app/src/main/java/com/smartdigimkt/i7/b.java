package com.smartdigimkt.i7;

import android.text.TextUtils;
import com.smartdigimkt.w6.k;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class b {
    private static final String e = "b";
    private static volatile b f;
    private long a = 0;
    private long b = 0;
    private final Map<String, Long> c = new ConcurrentHashMap();
    private final Map<String, k> d = new ConcurrentHashMap();

    public static b b() {
        if (f == null) {
            synchronized (b.class) {
                try {
                    if (f == null) {
                        f = new b();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    private boolean c(com.smartdigimkt.a7.a aVar) {
        return aVar.W() == 66;
    }

    private boolean d(com.smartdigimkt.a7.a aVar) {
        return aVar == null || TextUtils.isEmpty(aVar.Y()) || TextUtils.isEmpty(aVar.a0());
    }

    private boolean e(com.smartdigimkt.a7.a aVar) {
        try {
            String strI = aVar.I();
            if (TextUtils.isEmpty(strI)) {
                return false;
            }
            return strI.equals("0");
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void a(int i, com.smartdigimkt.a7.a aVar) {
        if (d(aVar)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 4) {
            if (i != 6) {
                return;
            }
            aVar.a(jCurrentTimeMillis);
        } else {
            if (!e(aVar)) {
                this.a = jCurrentTimeMillis;
            }
            aVar.g(jCurrentTimeMillis);
        }
    }

    public void c(String str, long j) {
        a(str).d = j;
    }

    private b() {
    }

    public void d(String str, long j) {
        a(str).g = j;
    }

    public void f(String str, long j) {
        a(str).b = j;
    }

    public void g(String str, long j) {
        a(str).a = j;
    }

    public void e(String str, long j) {
        a(str).f = j;
    }

    public void a(com.smartdigimkt.a7.c cVar, com.smartdigimkt.a7.a aVar) {
        if (cVar == null || d(aVar)) {
            return;
        }
        String str = cVar.a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!str.equals("1004634") || e(aVar)) {
            return;
        }
        this.b = jCurrentTimeMillis;
        this.c.put(aVar.Y(), Long.valueOf(jCurrentTimeMillis));
    }

    public long b(com.smartdigimkt.a7.a aVar) {
        if (aVar != null && !TextUtils.isEmpty(aVar.Y())) {
            long jB = aVar.B();
            Long l = this.c.get(aVar.Y());
            if (l != null && l.longValue() != 0 && jB != 0) {
                return jB - l.longValue();
            }
        }
        return 0L;
    }

    public void b(String str, long j) {
        a(str).e = j;
    }

    public long a() {
        long j = this.b;
        if (j != 0) {
            long j2 = this.a;
            if (j2 != 0) {
                return j2 - j;
            }
        }
        return 0L;
    }

    public void b(String str) {
        this.d.remove(str);
    }

    public long a(com.smartdigimkt.a7.a aVar) {
        if (aVar == null) {
            return 0L;
        }
        return aVar.p() - aVar.B();
    }

    public String a(com.smartdigimkt.v6.a aVar) {
        return aVar.f + "_ " + aVar.e;
    }

    public k a(String str) {
        k kVar = this.d.get(str);
        if (kVar != null) {
            return kVar;
        }
        synchronized (this.d) {
            if (kVar == null) {
                try {
                    kVar = new k();
                    this.d.put(str, kVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kVar;
    }

    public void a(String str, long j) {
        a(str).c = j;
    }
}
