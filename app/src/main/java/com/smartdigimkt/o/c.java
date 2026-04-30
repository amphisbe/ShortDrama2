package com.smartdigimkt.o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.smartdigimkt.s0.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class c extends d {
    private static final boolean r = true;
    private int i;
    private String j;
    com.smartdigimkt.p.b k;
    private int l;
    private e m;
    private boolean n;
    private com.smartdigimkt.s0.c o;
    private m p;
    private Handler q;

    public class a implements a.InterfaceC0847a {

        /* JADX INFO: renamed from: com.smartdigimkt.o.c$a$a, reason: collision with other inner class name */
        public class RunnableC0824a implements Runnable {
            public RunnableC0824a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.m != null) {
                    if (c.this.k.l()) {
                        c.this.m.a(c.this.k);
                        return;
                    }
                    e eVar = c.this.m;
                    com.smartdigimkt.p.b bVar = c.this.k;
                    eVar.a(bVar, bVar.f());
                }
            }
        }

        public a() {
        }

        @Override // com.smartdigimkt.s0.a.InterfaceC0847a
        public void a(a.b bVar) {
            if (bVar == a.b.FINISH && c.this.n) {
                c.this.q.post(new RunnableC0824a());
            }
        }
    }

    public class b extends com.smartdigimkt.s0.a {
        private b() {
        }

        @Override // com.smartdigimkt.s0.a
        public void a(boolean z) {
        }

        @Override // com.smartdigimkt.s0.a
        public void c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:108:0x0099 A[EDGE_INSN: B:108:0x0099->B:35:0x0099 BREAK  A[LOOP:0: B:5:0x000b->B:71:0x0146], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:110:0x0103 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00fd A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x010b A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x014c A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01c4 A[Catch: Exception -> 0x007d, TryCatch #2 {Exception -> 0x007d, blocks: (B:3:0x0001, B:7:0x0015, B:10:0x001f, B:16:0x0079, B:49:0x00c7, B:51:0x00cd, B:53:0x00d5, B:56:0x00de, B:58:0x00ed, B:57:0x00e6, B:59:0x00f5, B:60:0x00fd, B:62:0x0103, B:63:0x010b, B:65:0x0117, B:66:0x0124, B:68:0x0135, B:71:0x0146, B:37:0x00ad, B:39:0x00b4, B:73:0x014c, B:74:0x014f, B:75:0x0150, B:77:0x0162, B:80:0x0175, B:82:0x0185, B:90:0x01dd, B:83:0x019f, B:85:0x01a7, B:88:0x01b8, B:87:0x01b1, B:89:0x01c4), top: B:96:0x0001 }] */
        @Override // com.smartdigimkt.s0.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void f() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 525
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.o.c.b.f():void");
        }

        public /* synthetic */ b(c cVar, a aVar) {
            this();
        }
    }

    public c(Context context) {
        this(context, false);
    }

    public c(Context context, boolean z) {
        this.i = 0;
        this.j = null;
        this.k = null;
        this.m = null;
        this.n = true;
        this.q = new Handler(Looper.getMainLooper());
        this.o = new com.smartdigimkt.s0.c(context);
        this.p = new m(context);
    }

    public static /* synthetic */ int e(c cVar) {
        int i = cVar.i;
        cVar.i = i + 1;
        return i;
    }

    @Override // com.smartdigimkt.o.d
    public void f() {
        this.n = false;
    }

    public boolean g() {
        return this.n;
    }

    public void a(String str, com.smartdigimkt.x.d dVar, e eVar, String str2, boolean z, boolean z2, int i) {
        String strJ;
        this.j = str2;
        this.m = eVar;
        this.k = null;
        this.l = i;
        if (dVar != null) {
            z = "5".equals(dVar.q0()) || "6".equals(dVar.q0());
            strJ = dVar.j();
        } else {
            strJ = "";
        }
        this.p.a(str2, eVar, z, strJ, str, dVar, z, z2, i);
    }

    public void a(String str, com.smartdigimkt.x.d dVar, e eVar) {
        this.j = new String(dVar.p0());
        this.m = eVar;
        this.k = null;
        this.p.a(dVar.p0(), eVar, "5".equals(dVar.q0()) || "6".equals(dVar.q0()), dVar.j(), str, dVar, true, false, com.smartdigimkt.q.a.s);
    }
}
