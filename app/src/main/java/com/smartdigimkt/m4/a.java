package com.smartdigimkt.m4;

import androidx.annotation.Nullable;
import com.smartdigimkt.j4.e0;
import com.smartdigimkt.m4.f;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.w3.m;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a extends b {
    public static final int s = 10000;
    public static final int t = 25000;
    public static final int u = 25000;
    public static final float v = 0.75f;
    public static final float w = 0.75f;
    public static final long x = 2000;
    private final com.smartdigimkt.n4.d g;
    private final long h;
    private final long i;
    private final long j;
    private final float k;
    private final float l;
    private final long m;
    private final com.smartdigimkt.p4.c n;
    private float o;
    private int p;
    private int q;
    private long r;

    /* JADX INFO: renamed from: com.smartdigimkt.m4.a$a, reason: collision with other inner class name */
    public static final class C0807a implements f.a {
        private final com.smartdigimkt.n4.d a;
        private final int b;
        private final int c;
        private final int d;
        private final float e;
        private final float f;
        private final long g;
        private final com.smartdigimkt.p4.c h;

        public C0807a(com.smartdigimkt.n4.d dVar) {
            this(dVar, 10000, 25000, 25000, 0.75f, 0.75f, 2000L, com.smartdigimkt.p4.c.a);
        }

        public C0807a(com.smartdigimkt.n4.d dVar, int i, int i2, int i3, float f) {
            this(dVar, i, i2, i3, f, 0.75f, 2000L, com.smartdigimkt.p4.c.a);
        }

        @Override // com.smartdigimkt.m4.f.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(e0 e0Var, int... iArr) {
            return new a(e0Var, iArr, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        public C0807a(com.smartdigimkt.n4.d dVar, int i, int i2, int i3, float f, float f2, long j, com.smartdigimkt.p4.c cVar) {
            this.a = dVar;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = f;
            this.f = f2;
            this.g = j;
            this.h = cVar;
        }
    }

    public a(e0 e0Var, int[] iArr, com.smartdigimkt.n4.d dVar) {
        this(e0Var, iArr, dVar, 10000L, 25000L, 25000L, 0.75f, 0.75f, 2000L, com.smartdigimkt.p4.c.a);
    }

    @Override // com.smartdigimkt.m4.b, com.smartdigimkt.m4.f
    public void a(float f) {
        this.o = f;
    }

    @Override // com.smartdigimkt.m4.f
    @Nullable
    public Object k() {
        return null;
    }

    public a(e0 e0Var, int[] iArr, com.smartdigimkt.n4.d dVar, long j, long j2, long j3, float f, float f2, long j4, com.smartdigimkt.p4.c cVar) {
        super(e0Var, iArr);
        this.g = dVar;
        this.h = j * 1000;
        this.i = j2 * 1000;
        this.j = j3 * 1000;
        this.k = f;
        this.l = f2;
        this.m = j4;
        this.n = cVar;
        this.o = 1.0f;
        this.q = 1;
        this.r = -9223372036854775807L;
        this.p = a(Long.MIN_VALUE);
    }

    @Override // com.smartdigimkt.m4.f
    public void a(long j, long j2, long j3) {
        long jB = this.n.b();
        int i = this.p;
        int iA = a(jB);
        this.p = iA;
        if (iA == i) {
            return;
        }
        if (!b(i, jB)) {
            m mVarA = a(i);
            m mVarA2 = a(this.p);
            if (mVarA2.b > mVarA.b && j2 < b(j3)) {
                this.p = i;
            } else if (mVarA2.b < mVarA.b && j2 >= this.i) {
                this.p = i;
            }
        }
        if (this.p != i) {
            this.q = 3;
        }
    }

    @Override // com.smartdigimkt.m4.f
    public int h() {
        return this.q;
    }

    @Override // com.smartdigimkt.m4.f
    public int i() {
        return this.p;
    }

    private long b(long j) {
        if (j != -9223372036854775807L && j <= this.h) {
            return (long) (j * this.l);
        }
        return this.h;
    }

    @Override // com.smartdigimkt.m4.b, com.smartdigimkt.m4.f
    public void d() {
        this.r = -9223372036854775807L;
    }

    @Override // com.smartdigimkt.m4.b, com.smartdigimkt.m4.f
    public int a(long j, List<? extends com.smartdigimkt.l4.i> list) {
        int i;
        int i2;
        long jB = this.n.b();
        long j2 = this.r;
        if (j2 != -9223372036854775807L && jB - j2 < this.m) {
            return list.size();
        }
        this.r = jB;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (f0.b(list.get(size - 1).f - j, this.o) >= this.j) {
            m mVarA = a(a(jB));
            for (int i3 = 0; i3 < size; i3++) {
                com.smartdigimkt.l4.i iVar = list.get(i3);
                m mVar = iVar.c;
                if (f0.b(iVar.f - j, this.o) >= this.j && mVar.b < mVarA.b && (i = mVar.l) != -1 && i < 720 && (i2 = mVar.k) != -1 && i2 < 1280 && i < mVarA.l) {
                    return i3;
                }
            }
        }
        return size;
    }

    private int a(long j) {
        long jA = (long) (this.g.a() * this.k);
        int i = 0;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (j == Long.MIN_VALUE || !b(i2, j)) {
                if (Math.round(a(i2).b * this.o) <= jA) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }
}
