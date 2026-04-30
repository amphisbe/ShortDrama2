package com.smartdigimkt.o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.smartdigimkt.o.l;
import com.smartdigimkt.s0.a;
import com.smartdigimkt.v0.u;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class m extends d implements a.InterfaceC0847a {
    public static final int r = 1;
    public static final int s = 2;
    private static final String t = "302";
    private e i;
    private com.smartdigimkt.p.b j;
    private boolean l;
    private Context m;
    private com.smartdigimkt.s0.c n;
    private com.smartdigimkt.p.a o;
    private boolean q;
    private boolean k = true;
    private Handler p = new Handler(Looper.getMainLooper());

    public class a implements h {
        public a() {
        }

        @Override // com.smartdigimkt.o.h
        public void a(com.smartdigimkt.p.b bVar) {
            m.this.j = bVar;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.this.i != null) {
                if (m.this.j.l()) {
                    m.this.i.a(m.this.j);
                } else {
                    m.this.i.a(m.this.j, m.this.j.f());
                }
            }
        }
    }

    public class c extends com.smartdigimkt.s0.a {
        private static final int p0 = 10;
        private final Context f0;
        private String g0;
        private String h0;
        private String i0;
        private com.smartdigimkt.x.d j0;
        private boolean k0;
        private boolean l0;
        private int m0;
        private final Semaphore e0 = new Semaphore(0);
        private l.f n0 = new a();

        public class a implements l.f {
            @Override // com.smartdigimkt.o.l.f
            public boolean a(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.smartdigimkt.o.l.f
            public boolean b(String str) {
                return false;
            }

            public a() {
            }

            @Override // com.smartdigimkt.o.l.f
            public boolean c(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.smartdigimkt.o.l.f
            public void a(String str, boolean z, String str2) {
                c.this.d(str);
                m.this.j.b(str2);
                a();
            }

            @Override // com.smartdigimkt.o.l.f
            public void a(int i, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    m.this.j.c(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    m.this.j.b(str3);
                }
                c.this.d(str);
                a();
            }

            private void a() {
                synchronized (m.this) {
                    m.this.j.b(true);
                    c.this.h();
                }
            }
        }

        private boolean b(int i) {
            return i == 301 || i == 302 || i == 307;
        }

        @Override // com.smartdigimkt.s0.a
        public void a(boolean z) {
        }

        @Override // com.smartdigimkt.s0.a
        public void c() {
        }

        public c(Context context, String str, String str2, String str3, com.smartdigimkt.x.d dVar, boolean z, boolean z2, int i) {
            this.f0 = context;
            this.g0 = str;
            this.h0 = str2;
            this.i0 = str3;
            this.j0 = dVar;
            this.k0 = z;
            this.l0 = z2;
            this.m0 = i;
        }

        private boolean a(int i) {
            return i == 200;
        }

        private boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        private boolean c(String str) {
            return str.startsWith("/");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d(String str) {
            return n.a(str, this.j0, m.this.j);
        }

        private void g() {
            this.e0.acquireUninterruptibly();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.e0.release();
        }

        @Override // com.smartdigimkt.s0.a
        public void f() {
            if (m.this.i != null) {
                m.this.i.b(null);
            }
            m.this.j = new com.smartdigimkt.p.b();
            m.this.j.g(this.g0);
            m.this.j = a(this.g0, this.k0, this.l0, this.j0, this.m0);
            if (!TextUtils.isEmpty(m.this.j.d())) {
                m.this.j.b(true);
            }
            if (m.this.k && m.this.j.l()) {
                if (m.this.o != null) {
                    m.this.j.b(m.this.o.f);
                }
                n.a(this.j0, m.this.j, m.this.o, this.h0, this.i0, this.f0, this.n0, this.e0);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x012f, code lost:
        
            r2.c(true);
            r2.g(r6);
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01d5 A[EDGE_INSN: B:76:0x01d5->B:69:0x01d5 BREAK  A[LOOP:0: B:20:0x0053->B:62:0x0180], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private com.smartdigimkt.p.b a(java.lang.String r14, boolean r15, boolean r16, com.smartdigimkt.x.d r17, int r18) {
            /*
                Method dump skipped, instruction units count: 470
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.o.m.c.a(java.lang.String, boolean, boolean, com.smartdigimkt.x.d, int):com.smartdigimkt.p.b");
        }

        private boolean a(String str) {
            return u.a.b(str);
        }
    }

    @Override // com.smartdigimkt.o.d
    public void f() {
        this.k = false;
    }

    public boolean g() {
        return this.k;
    }

    public m(Context context) {
        this.m = context;
        this.n = new com.smartdigimkt.s0.c(context, 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a(String str, e eVar, boolean z, String str2, String str3, com.smartdigimkt.x.d dVar, boolean z2, boolean z3, int i) {
        com.smartdigimkt.s0.a cVar;
        this.i = eVar;
        this.l = z;
        com.smartdigimkt.p.c cVar2 = new com.smartdigimkt.p.c();
        cVar2.a(this.m);
        cVar2.c(str);
        cVar2.b(z);
        cVar2.a(str2);
        cVar2.b(str3);
        cVar2.a(dVar);
        cVar2.a(z2);
        cVar2.c(z3);
        cVar2.a(i);
        if (str.startsWith("tcp")) {
            i iVar = new i(cVar2);
            iVar.a(this.i);
            iVar.a(new a());
            cVar = iVar;
        } else {
            cVar = new c(this.m, str, str2, str3, dVar, z2, z3, i);
        }
        this.n.b(cVar, this);
    }

    @Override // com.smartdigimkt.s0.a.InterfaceC0847a
    public void a(a.b bVar) {
        if (bVar == a.b.FINISH && this.k) {
            this.p.post(new b());
        }
    }
}
