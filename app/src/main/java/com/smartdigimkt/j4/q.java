package com.smartdigimkt.j4;

import androidx.annotation.Nullable;
import com.smartdigimkt.j4.a0;
import com.smartdigimkt.j4.s;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class q extends f<Void> {
    private final s j0;
    private final int k0;
    private int l0;

    public static final class a extends p {
        @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
        public int a(int i, int i2, boolean z) {
            int iA = this.b.a(i, i2, z);
            return iA == -1 ? a(z) : iA;
        }

        @Override // com.smartdigimkt.j4.p, com.smartdigimkt.w3.e0
        public int b(int i, int i2, boolean z) {
            int iB = this.b.b(i, i2, z);
            return iB == -1 ? b(z) : iB;
        }

        public a(com.smartdigimkt.w3.e0 e0Var) {
            super(e0Var);
        }
    }

    public static final class b extends com.smartdigimkt.j4.a {
        private final com.smartdigimkt.w3.e0 e;
        private final int f;
        private final int g;
        private final int h;

        @Override // com.smartdigimkt.w3.e0
        public int a() {
            return this.f * this.h;
        }

        @Override // com.smartdigimkt.w3.e0
        public int b() {
            return this.g * this.h;
        }

        public b(com.smartdigimkt.w3.e0 e0Var, int i) {
            super(false, new a0.b(i));
            this.e = e0Var;
            int iA = e0Var.a();
            this.f = iA;
            this.g = e0Var.b();
            this.h = i;
            if (iA > 0) {
                com.smartdigimkt.p4.a.b(i <= Integer.MAX_VALUE / iA, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.smartdigimkt.j4.a
        public int a(int i) {
            return i / this.f;
        }

        @Override // com.smartdigimkt.j4.a
        public int b(int i) {
            return i / this.g;
        }

        @Override // com.smartdigimkt.j4.a
        public int d(int i) {
            return i * this.f;
        }

        @Override // com.smartdigimkt.j4.a
        public int e(int i) {
            return i * this.g;
        }

        @Override // com.smartdigimkt.j4.a
        public com.smartdigimkt.w3.e0 f(int i) {
            return this.e;
        }

        @Override // com.smartdigimkt.j4.a
        public int b(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }

        @Override // com.smartdigimkt.j4.a
        public Object c(int i) {
            return Integer.valueOf(i);
        }
    }

    public q(s sVar) {
        this(sVar, Integer.MAX_VALUE);
    }

    public q(s sVar, int i) {
        com.smartdigimkt.p4.a.a(i > 0);
        this.j0 = sVar;
        this.k0 = i;
    }

    @Override // com.smartdigimkt.j4.f, com.smartdigimkt.j4.c
    public void a(com.smartdigimkt.w3.h hVar, boolean z) {
        super.a(hVar, z);
        a((Object) null, this.j0);
    }

    @Override // com.smartdigimkt.j4.f, com.smartdigimkt.j4.c
    public void g() {
        super.g();
        this.l0 = 0;
    }

    @Override // com.smartdigimkt.j4.s
    public r a(s.a aVar, com.smartdigimkt.n4.b bVar) {
        if (this.k0 != Integer.MAX_VALUE) {
            return this.j0.a(aVar.a(aVar.a % this.l0), bVar);
        }
        return this.j0.a(aVar, bVar);
    }

    @Override // com.smartdigimkt.j4.s
    public void a(r rVar) {
        this.j0.a(rVar);
    }

    @Override // com.smartdigimkt.j4.f
    public void a(Void r1, s sVar, com.smartdigimkt.w3.e0 e0Var, @Nullable Object obj) {
        com.smartdigimkt.w3.e0 aVar;
        this.l0 = e0Var.a();
        if (this.k0 != Integer.MAX_VALUE) {
            aVar = new b(e0Var, this.k0);
        } else {
            aVar = new a(e0Var);
        }
        a(aVar, obj);
    }
}
