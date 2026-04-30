package com.smartdigimkt.w3;

import com.smartdigimkt.j4.f0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class d implements p {
    public static final int k = 15000;
    public static final int l = 50000;
    public static final int m = 2500;
    public static final int n = 5000;
    public static final int o = -1;
    public static final boolean p = true;
    private final com.smartdigimkt.n4.l a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;
    private final boolean g;
    private final com.smartdigimkt.p4.v h;
    private int i;
    private boolean j;

    public static final class a {
        private com.smartdigimkt.n4.l a = null;
        private int b = 15000;
        private int c = 50000;
        private int d = 2500;
        private int e = 5000;
        private int f = -1;
        private boolean g = true;
        private com.smartdigimkt.p4.v h = null;

        public a a(com.smartdigimkt.n4.l lVar) {
            this.a = lVar;
            return this;
        }

        public a a(int i, int i2, int i3, int i4) {
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            return this;
        }

        public a a(int i) {
            this.f = i;
            return this;
        }

        public a a(boolean z) {
            this.g = z;
            return this;
        }

        public a a(com.smartdigimkt.p4.v vVar) {
            this.h = vVar;
            return this;
        }

        public d a() {
            if (this.a == null) {
                this.a = new com.smartdigimkt.n4.l(true, 65536);
            }
            return new d(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }
    }

    public d() {
        this(new com.smartdigimkt.n4.l(true, 65536));
    }

    @Override // com.smartdigimkt.w3.p
    public boolean a() {
        return false;
    }

    @Override // com.smartdigimkt.w3.p
    public void b() {
        a(true);
    }

    @Override // com.smartdigimkt.w3.p
    public void d() {
        a(true);
    }

    @Override // com.smartdigimkt.w3.p
    public long e() {
        return 0L;
    }

    @Override // com.smartdigimkt.w3.p
    public void f() {
        a(false);
    }

    @Deprecated
    public d(com.smartdigimkt.n4.l lVar) {
        this(lVar, 15000, 50000, 2500, 5000, -1, true);
    }

    @Override // com.smartdigimkt.w3.p
    public void a(y[] yVarArr, f0 f0Var, com.smartdigimkt.m4.g gVar) {
        int iA = this.f;
        if (iA == -1) {
            iA = a(yVarArr, gVar);
        }
        this.i = iA;
        this.a.a(iA);
    }

    @Override // com.smartdigimkt.w3.p
    public com.smartdigimkt.n4.b c() {
        return this.a;
    }

    @Deprecated
    public d(com.smartdigimkt.n4.l lVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(lVar, i, i2, i3, i4, i5, z, null);
    }

    @Deprecated
    public d(com.smartdigimkt.n4.l lVar, int i, int i2, int i3, int i4, int i5, boolean z, com.smartdigimkt.p4.v vVar) {
        a(i3, 0, "bufferForPlaybackMs", "0");
        a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i, "maxBufferMs", "minBufferMs");
        this.a = lVar;
        this.b = ((long) i) * 1000;
        this.c = ((long) i2) * 1000;
        this.d = ((long) i3) * 1000;
        this.e = ((long) i4) * 1000;
        this.f = i5;
        this.g = z;
        this.h = vVar;
    }

    @Override // com.smartdigimkt.w3.p
    public boolean a(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.a.b() >= this.i;
        boolean z4 = this.j;
        long jMin = this.b;
        if (f > 1.0f) {
            jMin = Math.min(com.smartdigimkt.p4.f0.a(jMin, f), this.c);
        }
        if (j < jMin) {
            if (!this.g && z3) {
                z2 = false;
            }
            this.j = z2;
        } else if (j > this.c || z3) {
            this.j = false;
        }
        com.smartdigimkt.p4.v vVar = this.h;
        if (vVar != null && (z = this.j) != z4) {
            if (z) {
                vVar.a(0);
            } else {
                vVar.e(0);
            }
        }
        return this.j;
    }

    @Override // com.smartdigimkt.w3.p
    public boolean a(long j, float f, boolean z) {
        long jB = com.smartdigimkt.p4.f0.b(j, f);
        long j2 = z ? this.e : this.d;
        if (j2 <= 0 || jB >= j2) {
            return true;
        }
        return !this.g && this.a.b() >= this.i;
    }

    public int a(y[] yVarArr, com.smartdigimkt.m4.g gVar) {
        int iC = 0;
        for (int i = 0; i < yVarArr.length; i++) {
            if (gVar.a(i) != null) {
                iC += com.smartdigimkt.p4.f0.c(yVarArr[i].e());
            }
        }
        return iC;
    }

    private void a(boolean z) {
        this.i = 0;
        com.smartdigimkt.p4.v vVar = this.h;
        if (vVar != null && this.j) {
            vVar.e(0);
        }
        this.j = false;
        if (z) {
            this.a.e();
        }
    }

    private static void a(int i, int i2, String str, String str2) {
        com.smartdigimkt.p4.a.a(i >= i2, str + " cannot be less than " + str2);
    }
}
