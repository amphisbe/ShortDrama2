package com.google.common.collect;

import com.google.common.collect.LI1l;
import com.google.common.collect.il1L;
import java.util.Arrays;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.丨丨I11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I11 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public transient int f26621I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public transient Object[] f26622IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public transient int[] f26623ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public transient int[] f26624Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public transient int f7090IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public transient int f7091IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public transient float f7092iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public transient long[] f7093lLi1LL;

    /* JADX INFO: renamed from: com.google.common.collect.丨丨I11$IL1Iii */
    public class IL1Iii extends LI1l.ILil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f7095ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f7096;

        public IL1Iii(int i) {
            this.f7095ill = I11.this.f26622IL1Iii[i];
            this.f7096 = i;
        }

        public void IL1Iii() {
            int i = this.f7096;
            if (i == -1 || i >= I11.this.LL1IL() || !lIiI.IL1Iii(this.f7095ill, I11.this.f26622IL1Iii[this.f7096])) {
                this.f7096 = I11.this.m6313lIiI(this.f7095ill);
            }
        }

        @Override // com.google.common.collect.il1L.IL1Iii
        public Object getElement() {
            return this.f7095ill;
        }

        @Override // com.google.common.collect.il1L.IL1Iii
        public int getCount() {
            IL1Iii();
            int i = this.f7096;
            if (i == -1) {
                return 0;
            }
            return I11.this.f26623ILil[i];
        }
    }

    public I11() {
        mo6049ILl(3, 1.0f);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m6303IiL(long j) {
        return (int) (j >>> 32);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static long m6304L111(long j, int i) {
        return (j & (-4294967296L)) | (4294967295L & ((long) i));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m6307il(long j) {
        return (int) j;
    }

    /* JADX INFO: renamed from: IL丨丨l */
    public void mo6049ILl(int i, float f) {
        p016IiL.LlLI1.Ilil(i >= 0, "Initial capacity must be non-negative");
        p016IiL.LlLI1.Ilil(f > 0.0f, "Illegal load factor");
        int iIL1Iii = AbstractC2016l11.IL1Iii(i, f);
        this.f26624Ilil = m6305lIlii(iIL1Iii);
        this.f7092iILLL1 = f;
        this.f26622IL1Iii = new Object[i];
        this.f26623ILil = new int[i];
        this.f7093lLi1LL = m6306llL1ii(i);
        this.f7091IiL = Math.max(1, (int) (iIL1Iii * f));
    }

    public int iIlLiL(int i, int i2) {
        return i - 1;
    }

    public static I11 I1I(int i) {
        return new I11(i);
    }

    public static I11 ILil() {
        return new I11();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static int[] m6305lIlii(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static long[] m6306llL1ii(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    public int I11li1(Object obj, int i) {
        AbstractC2034i.m6275IL(i, "count");
        long[] jArr = this.f7093lLi1LL;
        Object[] objArr = this.f26622IL1Iii;
        int[] iArr = this.f26623ILil;
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iM6309Ll1 = m6309Ll1() & iM6187IL;
        int i2 = this.f26621I1I;
        int[] iArr2 = this.f26624Ilil;
        int i3 = iArr2[iM6309Ll1];
        if (i3 == -1) {
            iArr2[iM6309Ll1] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (m6303IiL(j) == iM6187IL && lIiI.IL1Iii(obj, objArr[i3])) {
                    int i4 = iArr[i3];
                    iArr[i3] = i;
                    return i4;
                }
                int iM6307il = m6307il(j);
                if (iM6307il == -1) {
                    jArr[i3] = m6304L111(j, i2);
                    break;
                }
                i3 = iM6307il;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i5 = i2 + 1;
        m63171(i5);
        Lil(i2, obj, i, iM6187IL);
        this.f26621I1I = i5;
        if (i2 >= this.f7091IiL) {
            m6311LlLLL(this.f26624Ilil.length * 2);
        }
        this.f7090IL++;
        return 0;
    }

    public void IL1Iii() {
        this.f7090IL++;
        Arrays.fill(this.f26622IL1Iii, 0, this.f26621I1I, (Object) null);
        Arrays.fill(this.f26623ILil, 0, this.f26621I1I, 0);
        Arrays.fill(this.f26624Ilil, -1);
        Arrays.fill(this.f7093lLi1LL, -1L);
        this.f26621I1I = 0;
    }

    public int ILL(int i) {
        p016IiL.LlLI1.Lil(i, this.f26621I1I);
        return this.f26623ILil[i];
    }

    public int Ilil() {
        return this.f26621I1I == 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m6308IL(int i) {
        if (i > this.f7093lLi1LL.length) {
            mo6052l(i);
        }
        if (i >= this.f7091IiL) {
            m6311LlLLL(Math.max(2, Integer.highestOneBit(i - 1) << 1));
        }
    }

    public int LL1IL() {
        return this.f26621I1I;
    }

    public void Lil(int i, Object obj, int i2, int i3) {
        this.f7093lLi1LL[i] = (((long) i3) << 32) | 4294967295L;
        this.f26622IL1Iii[i] = obj;
        this.f26623ILil[i] = i2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int m6309Ll1() {
        return this.f26624Ilil.length - 1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Object m6310L11I(int i) {
        p016IiL.LlLI1.Lil(i, this.f26621I1I);
        return this.f26622IL1Iii[i];
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m6311LlLLL(int i) {
        if (this.f26624Ilil.length >= 1073741824) {
            this.f7091IiL = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.f7092iILLL1)) + 1;
        int[] iArrM6305lIlii = m6305lIlii(i);
        long[] jArr = this.f7093lLi1LL;
        int length = iArrM6305lIlii.length - 1;
        for (int i3 = 0; i3 < this.f26621I1I; i3++) {
            int iM6303IiL = m6303IiL(jArr[i3]);
            int i4 = iM6303IiL & length;
            int i5 = iArrM6305lIlii[i4];
            iArrM6305lIlii[i4] = i3;
            jArr[i3] = (((long) iM6303IiL) << 32) | (4294967295L & ((long) i5));
        }
        this.f7091IiL = i2;
        this.f26624Ilil = iArrM6305lIlii;
    }

    public int iIi1(int i) {
        int i2 = i + 1;
        if (i2 < this.f26621I1I) {
            return i2;
        }
        return -1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public il1L.IL1Iii m6312iILLL1(int i) {
        p016IiL.LlLI1.Lil(i, this.f26621I1I);
        return new IL1Iii(i);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m6314lIII(int i, int i2) {
        p016IiL.LlLI1.Lil(i, this.f26621I1I);
        this.f26623ILil[i] = i2;
    }

    public int llliI(int i) {
        return I11L(this.f26622IL1Iii[i], m6303IiL(this.f7093lLi1LL[i]));
    }

    /* JADX INFO: renamed from: 丨l丨 */
    public void mo6052l(int i) {
        this.f26622IL1Iii = Arrays.copyOf(this.f26622IL1Iii, i);
        this.f26623ILil = Arrays.copyOf(this.f26623ILil, i);
        long[] jArr = this.f7093lLi1LL;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(jArrCopyOf, length, i, -1L);
        }
        this.f7093lLi1LL = jArrCopyOf;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m63171(int i) {
        int length = this.f7093lLi1LL.length;
        if (i > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                mo6052l(iMax);
            }
        }
    }

    public I11(I11 i11) {
        mo6049ILl(i11.LL1IL(), 1.0f);
        int iIlil = i11.Ilil();
        while (iIlil != -1) {
            I11li1(i11.m6310L11I(iIlil), i11.ILL(iIlil));
            iIlil = i11.iIi1(iIlil);
        }
    }

    public final int I11L(Object obj, int i) {
        int iM6309Ll1 = m6309Ll1() & i;
        int i2 = this.f26624Ilil[iM6309Ll1];
        if (i2 == -1) {
            return 0;
        }
        int i3 = -1;
        while (true) {
            if (m6303IiL(this.f7093lLi1LL[i2]) == i && lIiI.IL1Iii(obj, this.f26622IL1Iii[i2])) {
                int i4 = this.f26623ILil[i2];
                if (i3 == -1) {
                    this.f26624Ilil[iM6309Ll1] = m6307il(this.f7093lLi1LL[i2]);
                } else {
                    long[] jArr = this.f7093lLi1LL;
                    jArr[i3] = m6304L111(jArr[i3], m6307il(jArr[i2]));
                }
                LlLI1(i2);
                this.f26621I1I--;
                this.f7090IL++;
                return i4;
            }
            int iM6307il = m6307il(this.f7093lLi1LL[i2]);
            if (iM6307il == -1) {
                return 0;
            }
            i3 = i2;
            i2 = iM6307il;
        }
    }

    public void LlLI1(int i) {
        int iLL1IL = LL1IL() - 1;
        if (i < iLL1IL) {
            Object[] objArr = this.f26622IL1Iii;
            objArr[i] = objArr[iLL1IL];
            int[] iArr = this.f26623ILil;
            iArr[i] = iArr[iLL1IL];
            objArr[iLL1IL] = null;
            iArr[iLL1IL] = 0;
            long[] jArr = this.f7093lLi1LL;
            long j = jArr[iLL1IL];
            jArr[i] = j;
            jArr[iLL1IL] = -1;
            int iM6303IiL = m6303IiL(j) & m6309Ll1();
            int[] iArr2 = this.f26624Ilil;
            int i2 = iArr2[iM6303IiL];
            if (i2 == iLL1IL) {
                iArr2[iM6303IiL] = i;
                return;
            }
            while (true) {
                long j2 = this.f7093lLi1LL[i2];
                int iM6307il = m6307il(j2);
                if (iM6307il == iLL1IL) {
                    this.f7093lLi1LL[i2] = m6304L111(j2, i);
                    return;
                }
                i2 = iM6307il;
            }
        } else {
            this.f26622IL1Iii[i] = null;
            this.f26623ILil[i] = 0;
            this.f7093lLi1LL[i] = -1;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m6313lIiI(Object obj) {
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iM6307il = this.f26624Ilil[m6309Ll1() & iM6187IL];
        while (iM6307il != -1) {
            long j = this.f7093lLi1LL[iM6307il];
            if (m6303IiL(j) == iM6187IL && lIiI.IL1Iii(obj, this.f26622IL1Iii[iM6307il])) {
                return iM6307il;
            }
            iM6307il = m6307il(j);
        }
        return -1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m6315lLi1LL(Object obj) {
        int iM6313lIiI = m6313lIiI(obj);
        if (iM6313lIiI == -1) {
            return 0;
        }
        return this.f26623ILil[iM6313lIiI];
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int m6316lL(Object obj) {
        return I11L(obj, AbstractC2016l11.m6187IL(obj));
    }

    public I11(int i) {
        this(i, 1.0f);
    }

    public I11(int i, float f) {
        mo6049ILl(i, f);
    }
}
