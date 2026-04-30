package com.smartdigimkt.j4;

import com.smartdigimkt.j4.r;
import com.smartdigimkt.j4.t;
import com.smartdigimkt.n4.h;
import com.smartdigimkt.n4.t;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class c0 implements r, t.a<c> {
    private static final int r0 = 1024;
    private final com.smartdigimkt.n4.k X;
    private final h.a Y;
    private final int Z;
    private final t.a e0;
    private final f0 f0;
    private final long h0;
    final com.smartdigimkt.w3.m j0;
    final boolean k0;
    boolean l0;
    boolean m0;
    boolean n0;
    byte[] o0;
    int p0;
    private int q0;
    private final ArrayList<b> g0 = new ArrayList<>();
    final com.smartdigimkt.n4.t i0 = new com.smartdigimkt.n4.t("Loader:SingleSampleMediaPeriod");

    public final class b implements y {
        private static final int e0 = 0;
        private static final int f0 = 1;
        private static final int g0 = 2;
        private int X;
        private boolean Y;

        private b() {
        }

        @Override // com.smartdigimkt.j4.y
        public void a() throws IOException {
            c0 c0Var = c0.this;
            if (c0Var.k0) {
                return;
            }
            c0Var.i0.a();
        }

        private void c() {
            if (this.Y) {
                return;
            }
            c0.this.e0.a(com.smartdigimkt.p4.o.f(c0.this.j0.f), c0.this.j0, 0, (Object) null, 0L);
            this.Y = true;
        }

        public void b() {
            if (this.X == 2) {
                this.X = 1;
            }
        }

        @Override // com.smartdigimkt.j4.y
        public int d(long j) {
            if (j <= 0 || this.X == 2) {
                return 0;
            }
            this.X = 2;
            c();
            return 1;
        }

        @Override // com.smartdigimkt.j4.y
        public boolean isReady() {
            return c0.this.m0;
        }

        @Override // com.smartdigimkt.j4.y
        public int a(com.smartdigimkt.w3.n nVar, com.smartdigimkt.z3.e eVar, boolean z) {
            int i = this.X;
            if (i == 2) {
                eVar.a(4);
                return -4;
            }
            if (!z && i != 0) {
                c0 c0Var = c0.this;
                if (!c0Var.m0) {
                    return -3;
                }
                if (c0Var.n0) {
                    eVar.d = 0L;
                    eVar.a(1);
                    eVar.f(c0.this.p0);
                    ByteBuffer byteBuffer = eVar.c;
                    c0 c0Var2 = c0.this;
                    byteBuffer.put(c0Var2.o0, 0, c0Var2.p0);
                    c();
                } else {
                    eVar.a(4);
                }
                this.X = 2;
                return -4;
            }
            nVar.a = c0.this.j0;
            this.X = 1;
            return -5;
        }
    }

    public static final class c implements t.c {
        public final com.smartdigimkt.n4.k a;
        private final com.smartdigimkt.n4.h b;
        private int c;
        private byte[] d;

        @Override // com.smartdigimkt.n4.t.c
        public void b() {
        }

        @Override // com.smartdigimkt.n4.t.c
        public void a() throws InterruptedException, IOException {
            int iA = 0;
            this.c = 0;
            try {
                this.b.a(this.a);
                while (iA != -1) {
                    int i = this.c + iA;
                    this.c = i;
                    byte[] bArr = this.d;
                    if (bArr == null) {
                        this.d = new byte[1024];
                    } else if (i == bArr.length) {
                        this.d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    com.smartdigimkt.n4.h hVar = this.b;
                    byte[] bArr2 = this.d;
                    int i2 = this.c;
                    iA = hVar.a(bArr2, i2, bArr2.length - i2);
                }
                com.smartdigimkt.p4.f0.a(this.b);
            } catch (Throwable th) {
                com.smartdigimkt.p4.f0.a(this.b);
                throw th;
            }
        }

        public c(com.smartdigimkt.n4.k kVar, com.smartdigimkt.n4.h hVar) {
            this.a = kVar;
            this.b = hVar;
        }
    }

    @Override // com.smartdigimkt.j4.r
    public long a(long j, com.smartdigimkt.w3.c0 c0Var) {
        return j;
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public void b(long j) {
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public long c() {
        return this.m0 ? Long.MIN_VALUE : 0L;
    }

    @Override // com.smartdigimkt.j4.r
    public void g() throws IOException {
    }

    @Override // com.smartdigimkt.j4.r
    public void a(long j, boolean z) {
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public long b() {
        return (this.m0 || this.i0.c()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.smartdigimkt.j4.r
    public long c(long j) {
        for (int i = 0; i < this.g0.size(); i++) {
            this.g0.get(i).b();
        }
        return j;
    }

    @Override // com.smartdigimkt.j4.r
    public long e() {
        if (this.l0) {
            return -9223372036854775807L;
        }
        this.e0.c();
        this.l0 = true;
        return -9223372036854775807L;
    }

    @Override // com.smartdigimkt.j4.r
    public f0 f() {
        return this.f0;
    }

    public c0(com.smartdigimkt.n4.k kVar, h.a aVar, com.smartdigimkt.w3.m mVar, long j, int i, t.a aVar2, boolean z) {
        this.X = kVar;
        this.Y = aVar;
        this.j0 = mVar;
        this.h0 = j;
        this.Z = i;
        this.e0 = aVar2;
        this.k0 = z;
        this.f0 = new f0(new e0(mVar));
        aVar2.a();
    }

    public void a() {
        this.i0.d();
        this.e0.b();
    }

    @Override // com.smartdigimkt.j4.r
    public void a(r.a aVar, long j) {
        aVar.a((r) this);
    }

    @Override // com.smartdigimkt.j4.r
    public long a(com.smartdigimkt.m4.f[] fVarArr, boolean[] zArr, y[] yVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < fVarArr.length; i++) {
            y yVar = yVarArr[i];
            if (yVar != null && (fVarArr[i] == null || !zArr[i])) {
                this.g0.remove(yVar);
                yVarArr[i] = null;
            }
            if (yVarArr[i] == null && fVarArr[i] != null) {
                b bVar = new b();
                this.g0.add(bVar);
                yVarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.smartdigimkt.j4.r, com.smartdigimkt.j4.z
    public boolean a(long j) {
        if (this.m0 || this.i0.c()) {
            return false;
        }
        this.e0.a(this.X, 1, -1, this.j0, 0, null, 0L, this.h0, this.i0.a(new c(this.X, this.Y.a()), this, this.Z));
        return true;
    }

    @Override // com.smartdigimkt.n4.t.a
    public void a(c cVar, long j, long j2) {
        this.e0.b(cVar.a, 1, -1, this.j0, 0, null, 0L, this.h0, j, j2, cVar.c);
        this.p0 = cVar.c;
        this.o0 = cVar.d;
        this.m0 = true;
        this.n0 = true;
    }

    @Override // com.smartdigimkt.n4.t.a
    public void a(c cVar, long j, long j2, boolean z) {
        this.e0.a(cVar.a, 1, -1, null, 0, null, 0L, this.h0, j, j2, cVar.c);
    }

    @Override // com.smartdigimkt.n4.t.a
    public int a(c cVar, long j, long j2, IOException iOException) {
        int i = this.q0 + 1;
        this.q0 = i;
        boolean z = this.k0 && i >= this.Z;
        this.e0.a(cVar.a, 1, -1, this.j0, 0, null, 0L, this.h0, j, j2, cVar.c, iOException, z);
        if (!z) {
            return 0;
        }
        this.m0 = true;
        return 2;
    }
}
