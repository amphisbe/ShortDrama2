package com.smartdigimkt.o;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.o.l;
import com.smartdigimkt.s0.a;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i extends com.smartdigimkt.s0.a {
    public static final int t0 = 1;
    public static final int u0 = 2;
    public static final int v0 = 3;
    private static final String w0 = "SocketRequestTask";
    private static final int x0 = 10;
    private Context f0;
    private String g0;
    private String h0;
    private String i0;
    private com.smartdigimkt.x.d j0;
    private boolean k0;
    private boolean l0;
    private int m0;
    private boolean n0;
    private com.smartdigimkt.p.a o0;
    private com.smartdigimkt.p.b p0;
    private e q0;
    private h r0;
    private final Semaphore e0 = new Semaphore(0);
    private final l.f s0 = new a();

    public class a implements l.f {
        @Override // com.smartdigimkt.o.l.f
        public boolean a(String str) {
            boolean zB = i.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.smartdigimkt.o.l.f
        public boolean b(String str) {
            return false;
        }

        public a() {
        }

        @Override // com.smartdigimkt.o.l.f
        public boolean c(String str) {
            boolean zB = i.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.smartdigimkt.o.l.f
        public void a(String str, boolean z, String str2) {
            i.this.b(str);
            i.this.p0.b(str2);
            a();
        }

        private void a() {
            synchronized (this) {
                try {
                    i.this.p0.b(true);
                    if (i.this.r0 != null) {
                        i.this.r0.a(i.this.p0);
                    }
                    i.this.h();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.smartdigimkt.o.l.f
        public void a(int i, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                i.this.p0.c(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                i.this.p0.b(str3);
            }
            i.this.b(str);
            a();
        }
    }

    @Override // com.smartdigimkt.s0.a
    public void a(boolean z) {
    }

    @Override // com.smartdigimkt.s0.a
    public void c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        return j.a(str, this.j0, this.p0);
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
        e eVar = this.q0;
        if (eVar != null) {
            eVar.b(null);
        }
        com.smartdigimkt.p.b bVar = new com.smartdigimkt.p.b();
        this.p0 = bVar;
        bVar.g(this.g0);
        com.smartdigimkt.p.b bVarC = c(this.g0);
        this.p0 = bVarC;
        if (bVarC != null && !TextUtils.isEmpty(bVarC.d())) {
            this.p0.b(true);
        }
        if (this.X != a.b.RUNNING) {
            h hVar = this.r0;
            if (hVar != null) {
                hVar.a(this.p0);
                return;
            }
            return;
        }
        if (this.p0.l()) {
            com.smartdigimkt.p.a aVar = this.o0;
            if (aVar != null) {
                this.p0.b(aVar.f);
            }
            j.a(this.j0, this.p0, this.o0, this.h0, this.i0, this.f0, this.s0, this.r0, this.e0);
            return;
        }
        h hVar2 = this.r0;
        if (hVar2 != null) {
            hVar2.a(this.p0);
        }
    }

    public i(com.smartdigimkt.p.c cVar) {
        this.f0 = cVar.c();
        this.g0 = cVar.e();
        this.h0 = cVar.b();
        this.i0 = cVar.d();
        this.j0 = cVar.a();
        this.k0 = cVar.g();
        this.l0 = cVar.i();
        this.m0 = cVar.f();
        this.n0 = cVar.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0149, code lost:
    
        r1.c(true);
        r1.g(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015d A[LOOP:0: B:15:0x0038->B:65:0x015d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0165 A[EDGE_INSN: B:71:0x0165->B:66:0x0165 BREAK  A[LOOP:0: B:15:0x0038->B:65:0x015d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.smartdigimkt.p.b c(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.o.i.c(java.lang.String):com.smartdigimkt.p.b");
    }

    public void a(e eVar) {
        this.q0 = eVar;
    }

    public void a(h hVar) {
        this.r0 = hVar;
    }

    private String a(String str) {
        if (!this.n0) {
            return str;
        }
        String strA = com.smartdigimkt.n1.a.a(this.f0, str);
        if (TextUtils.isEmpty(strA)) {
            return str;
        }
        return str + strA;
    }
}
