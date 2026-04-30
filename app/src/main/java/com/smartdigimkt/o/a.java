package com.smartdigimkt.o;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.smartdigimkt.f1.q;
import com.smartdigimkt.v0.u;
import com.smartdigimkt.v0.y;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    private static final int m = 1;
    public static final String n = "Smartdigimkt SDK M";
    public static boolean o = false;
    public static Map<String, Long> p = new HashMap();
    public static Set<String> q = new HashSet();
    public static final String r = "2";
    private String a;
    private long b;
    private com.smartdigimkt.v.c c;
    private Context d;
    private c e;
    private com.smartdigimkt.f1.f f;
    private com.smartdigimkt.n1.a h;
    private boolean i;
    private boolean l;
    private q.c g = null;
    private boolean j = false;
    private boolean k = true;

    /* JADX INFO: renamed from: com.smartdigimkt.o.a$a, reason: collision with other inner class name */
    public class C0823a implements e {
        @Override // com.smartdigimkt.o.e
        public void a(int i, Object obj) {
        }

        @Override // com.smartdigimkt.o.e
        public void b(Object obj) {
        }

        @Override // com.smartdigimkt.o.e
        public void c(Object obj) {
        }

        @Override // com.smartdigimkt.o.e
        public void a(Object obj) {
        }

        @Override // com.smartdigimkt.o.e
        public void a(Object obj, String str) {
        }
    }

    public class b implements Runnable {
        final /* synthetic */ boolean X;
        final /* synthetic */ com.smartdigimkt.f1.k Y;

        public b(boolean z, com.smartdigimkt.f1.k kVar) {
            this.X = z;
            this.Y = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.X && !a.o && com.smartdigimkt.b.b.p) {
                a.this.b();
            }
            if (a.this.g == null || a.o || !com.smartdigimkt.b.b.p) {
                return;
            }
            a.this.g.c(this.Y);
        }
    }

    public static void b(com.smartdigimkt.x.d dVar, Context context, String str) {
    }

    private void c(com.smartdigimkt.x.d dVar) {
    }

    private int e() {
        try {
            com.smartdigimkt.n1.a aVar = this.h;
            if (aVar != null) {
                return aVar.p0();
            }
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }

    public void a(com.smartdigimkt.x.d dVar) {
    }

    public boolean d(com.smartdigimkt.x.d dVar) {
        return false;
    }

    public void g() {
        try {
            this.g = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(com.smartdigimkt.x.d dVar, Context context, String str) {
    }

    public com.smartdigimkt.f1.f c() {
        return this.f;
    }

    public com.smartdigimkt.v.c d() {
        return this.c;
    }

    public boolean f() {
        return this.k;
    }

    public a(Context context, String str) {
        this.c = null;
        this.d = null;
        com.smartdigimkt.n1.a aVarC = com.smartdigimkt.n1.b.b().c(str);
        this.h = aVarC;
        if (aVarC == null) {
            this.h = com.smartdigimkt.n1.b.b().a();
        }
        this.i = this.h.v1();
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        this.a = str;
        if (this.c == null) {
            this.c = com.smartdigimkt.v.c.a(applicationContext);
        }
    }

    public boolean b(com.smartdigimkt.x.d dVar) {
        Long l;
        if (dVar == null) {
            return true;
        }
        try {
            if (2 != dVar.e1() && 3 != dVar.e1()) {
                return true;
            }
            String strJ = dVar.j();
            Map<String, Long> map = p;
            if (map == null) {
                return true;
            }
            if (map.containsKey(strJ) && (l = p.get(strJ)) != null) {
                if (l.longValue() > System.currentTimeMillis() || q.contains(dVar.j())) {
                    return false;
                }
            }
            p.put(dVar.j(), Long.valueOf(System.currentTimeMillis() + ((long) (dVar.o0() * 1000))));
            return true;
        } catch (Exception e) {
            if (!com.smartdigimkt.b.b.a) {
                return true;
            }
            e.printStackTrace();
            return true;
        }
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(q.c cVar) {
        this.g = cVar;
    }

    public void a(boolean z) {
        this.k = z;
    }

    public void a(com.smartdigimkt.f1.f fVar) {
        this.f = fVar;
    }

    public void a(com.smartdigimkt.x.d dVar, q.b bVar) {
        if (bVar != null && dVar != null) {
            bVar.a(dVar);
        }
        a(dVar);
    }

    public void a() {
        c cVar = this.e;
        if (cVar == null || !cVar.g()) {
            return;
        }
        this.e.f();
    }

    private void a(com.smartdigimkt.x.d dVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(this.d, dVar, this.a, str, true, false, com.smartdigimkt.q.a.r);
    }

    public static void a(Context context, com.smartdigimkt.x.d dVar, String str, String str2, boolean z, boolean z2) {
        if (context == null) {
            return;
        }
        new c(context.getApplicationContext()).a(str, dVar, null, str2, z, z2, com.smartdigimkt.q.a.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            com.smartdigimkt.s6.b.a(this.d).a(intent);
        } catch (Exception unused) {
        }
    }

    public static void a(Context context, com.smartdigimkt.x.d dVar, String str, String str2, boolean z, boolean z2, int i) {
        if (context == null) {
            return;
        }
        new c(context.getApplicationContext()).a(str, dVar, null, str2, z, z2, i);
    }

    private static String a(int i) {
        if (i == 1) {
            return com.smartdigimkt.q0.c.n;
        }
        if (i == 2) {
            return com.smartdigimkt.q0.c.o;
        }
        if (i == 3) {
            return com.smartdigimkt.q0.c.q;
        }
        if (i != 4) {
            return "";
        }
        return com.smartdigimkt.q0.c.p;
    }

    public static void a(Context context, com.smartdigimkt.x.d dVar, String str, String[] strArr, boolean z, boolean z2) {
        if (context == null || dVar == null || TextUtils.isEmpty(str) || strArr == null) {
            return;
        }
        c cVar = new c(context.getApplicationContext());
        for (String str2 : strArr) {
            cVar.a(str, dVar, new C0823a(), str2, z, z2, com.smartdigimkt.q.a.o);
        }
    }

    private void a(boolean z, com.smartdigimkt.f1.k kVar) {
        new Handler(Looper.getMainLooper()).post(new b(z, kVar));
    }

    public void a(com.smartdigimkt.p.b bVar, com.smartdigimkt.x.d dVar, int i, boolean z) {
        if (dVar == null || bVar == null) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            com.smartdigimkt.x.g gVar = new com.smartdigimkt.x.g();
            gVar.i(dVar.O1());
            gVar.a(i);
            gVar.c(jCurrentTimeMillis + "");
            gVar.a(dVar.j());
            gVar.h(bVar.i());
            if (!TextUtils.isEmpty(bVar.j())) {
                gVar.g(URLEncoder.encode(bVar.j(), com.smartdigimkt.b0.a.R1));
            }
            gVar.b((this.b / 1000) + "");
            gVar.d(Integer.parseInt(dVar.d1()));
            gVar.e(dVar.e1());
            gVar.j(this.a);
            gVar.h(bVar.i());
            if (!TextUtils.isEmpty(bVar.j())) {
                gVar.g(URLEncoder.encode(bVar.j(), com.smartdigimkt.b0.a.R1));
            }
            if (this.i) {
                gVar.b(bVar.h());
                if (!TextUtils.isEmpty(bVar.e())) {
                    gVar.f(URLEncoder.encode(bVar.e(), com.smartdigimkt.b0.a.R1));
                }
                if (!TextUtils.isEmpty(bVar.c())) {
                    gVar.d(URLEncoder.encode(bVar.c(), "UTF-8"));
                }
                if (!TextUtils.isEmpty(bVar.d())) {
                    gVar.e(URLEncoder.encode(bVar.d(), com.smartdigimkt.b0.a.R1));
                }
            }
            if (z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(gVar);
            y.b(com.smartdigimkt.x.g.a(arrayList));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private boolean a(int i, String str) {
        try {
            return i == 2 ? u.a.b(str) : !TextUtils.isEmpty(str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
