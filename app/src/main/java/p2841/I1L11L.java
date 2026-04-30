package p2841;

import LlIII.llI;
import p259llii.L111;

/* JADX INFO: renamed from: 丨丨丨1.I1L丨11L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I1L11L {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f34115I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public LIll[] f34116IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public L111 f34117ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long[] f34118Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public AbstractC3824IiL[] f20452IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public AbstractC3824IiL[] f20453IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long[] f20454L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f20455iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f20456lLi1LL;

    /* JADX INFO: renamed from: 丨丨丨1.I1L丨11L$IL1Iii */
    public class IL1Iii extends LLL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public AbstractC3824IiL f34120IL1Iii = null;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public AbstractC3824IiL[] f34121ILil = new AbstractC3824IiL[10];

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int[][] f34119I1I = new int[10][];

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f20457IL = -1;

        @Override // p2841.LLL, p2841.AbstractC3828Ll1
        public boolean visit(IIi1II iIi1II) {
            return false;
        }

        public IL1Iii() {
        }

        @Override // p2841.LLL
        public void IL1Iii(AbstractC3824IiL abstractC3824IiL) {
            AbstractC3824IiL abstractC3824IiL2 = this.f34120IL1Iii == abstractC3824IiL ? this.f34121ILil[this.f20457IL] : null;
            if (abstractC3824IiL2 != null) {
                try {
                    I1L11L.this.m17219il(abstractC3824IiL2, (abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl()) - 1, true, this.f34119I1I[this.f20457IL]);
                } catch (Exception unused) {
                }
            }
            AbstractC3824IiL abstractC3824IiL3 = this.f34120IL1Iii;
            if (abstractC3824IiL3 == null || abstractC3824IiL3 != abstractC3824IiL) {
                return;
            }
            this.f20457IL--;
            this.f34120IL1Iii = abstractC3824IiL.m17318lIlii();
        }

        @Override // p2841.LLL, p2841.AbstractC3828Ll1
        public boolean visit(C3832ill c3832ill) {
            return true;
        }

        @Override // p2841.LLL
        public boolean ILil(AbstractC3824IiL abstractC3824IiL) {
            AbstractC3824IiL abstractC3824IiL2;
            int[] iArr;
            AbstractC3824IiL abstractC3824IiLM17318lIlii = abstractC3824IiL.m17318lIlii();
            int iI11li1 = abstractC3824IiLM17318lIlii.I11li1();
            if (abstractC3824IiLM17318lIlii == this.f34120IL1Iii) {
                abstractC3824IiL2 = this.f34121ILil[this.f20457IL];
            } else {
                abstractC3824IiL2 = null;
            }
            if (abstractC3824IiL2 != null) {
                try {
                    iI11li1 = I1L11L.this.m17219il(abstractC3824IiL2, abstractC3824IiL.I11li1(), false, this.f34119I1I[this.f20457IL]);
                } catch (Exception unused) {
                }
            }
            if ((abstractC3824IiL.f20521iILLL1 & 1) != 0) {
                return false;
            }
            int i = this.f20457IL;
            if (i > -1) {
                iArr = this.f34119I1I[i];
            } else {
                iArr = new int[]{1, I1L11L.this.f34117ILil.f20103iILLl + 1};
            }
            try {
                I1L11L.this.m17216L11I(abstractC3824IiL, iI11li1, iArr);
            } catch (Exception unused2) {
            }
            if (this.f34120IL1Iii != abstractC3824IiLM17318lIlii) {
                AbstractC3824IiL[] abstractC3824IiLArr = this.f34121ILil;
                int length = abstractC3824IiLArr.length;
                int i2 = this.f20457IL + 1;
                this.f20457IL = i2;
                if (length == i2) {
                    AbstractC3824IiL[] abstractC3824IiLArr2 = new AbstractC3824IiL[i2 * 2];
                    this.f34121ILil = abstractC3824IiLArr2;
                    System.arraycopy(abstractC3824IiLArr, 0, abstractC3824IiLArr2, 0, i2);
                    int[][] iArr2 = this.f34119I1I;
                    int i3 = this.f20457IL;
                    int[][] iArr3 = new int[i3 * 2][];
                    this.f34119I1I = iArr3;
                    System.arraycopy(iArr2, 0, iArr3, 0, i3);
                }
                if (this.f34120IL1Iii == null) {
                    this.f34119I1I[this.f20457IL] = iArr;
                } else {
                    int iI11li12 = abstractC3824IiLM17318lIlii.I11li1();
                    int iM17218lLi1LL = I1L11L.this.m17218lLi1LL(iI11li12, iArr);
                    int iM17218lLi1LL2 = I1L11L.this.m17218lLi1LL((iI11li12 + abstractC3824IiLM17318lIlii.m17302ILl()) - 1, iArr);
                    int[][] iArr4 = this.f34119I1I;
                    int i4 = this.f20457IL;
                    int[] iArr5 = iArr4[i4];
                    if (iArr5 == null) {
                        iArr4[i4] = new int[]{iM17218lLi1LL, iM17218lLi1LL2};
                    } else {
                        iArr5[0] = iM17218lLi1LL;
                        iArr5[1] = iM17218lLi1LL2;
                    }
                }
                this.f34120IL1Iii = abstractC3824IiLM17318lIlii;
            }
            this.f34121ILil[this.f20457IL] = abstractC3824IiL;
            return true;
        }
    }

    public final int ILil(int i, int i2, int i3) {
        int i4 = -1;
        int i5 = 0;
        if (i2 == 0) {
            LIll[] lIllArr = this.f34116IL1Iii;
            return (lIllArr.length <= 0 || lIllArr[0].I11li1() != 0) ? -1 : 0;
        }
        int length = this.f34116IL1Iii.length - 1;
        while (true) {
            if (i > length) {
                break;
            }
            i5 = ((length - i) / 2) + i;
            LIll lIll = this.f34116IL1Iii[i5];
            int iI11li1 = lIll.I11li1();
            if (i2 >= iI11li1) {
                if (i2 < iI11li1 + lIll.m17302ILl()) {
                    i4 = i5;
                    break;
                }
                i = i5 + 1;
            } else {
                length = i5 - 1;
            }
        }
        if (i4 >= 0 || i3 == 0) {
            return i4;
        }
        if (i2 < this.f34116IL1Iii[i5].I11li1()) {
            if (i3 < 0) {
                return i5 - 1;
            }
        } else if (i3 >= 0) {
            return i5 + 1;
        }
        return i5;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m17215IiL(C3832ill c3832ill, L111 l111) {
        this.f34115I1I = -1;
        this.f20456lLi1LL = -1;
        LIll[] lIllArr = c3832ill.f34321Lil;
        this.f34116IL1Iii = lIllArr;
        if (lIllArr == null || lIllArr.length == 0) {
            return;
        }
        this.f34117ILil = l111;
        l111.f33813Lil = true;
        c3832ill.ILil(new IL1Iii());
        int i = this.f34115I1I + 1;
        if (i > 0 && i < this.f34118Ilil.length) {
            AbstractC3824IiL[] abstractC3824IiLArr = this.f20452IL;
            AbstractC3824IiL[] abstractC3824IiLArr2 = new AbstractC3824IiL[i];
            this.f20452IL = abstractC3824IiLArr2;
            System.arraycopy(abstractC3824IiLArr, 0, abstractC3824IiLArr2, 0, i);
            long[] jArr = this.f34118Ilil;
            long[] jArr2 = new long[i];
            this.f34118Ilil = jArr2;
            System.arraycopy(jArr, 0, jArr2, 0, i);
        }
        if (this.f20456lLi1LL >= 0) {
            while (true) {
                long[] jArr3 = this.f20454L11I;
                int i2 = this.f20456lLi1LL;
                if (jArr3[i2] != -1) {
                    break;
                }
                int i3 = i2 - 1;
                this.f20456lLi1LL = i3;
                if (i3 < 0) {
                    this.f20454L11I = null;
                    this.f20453IiL = null;
                    break;
                }
            }
            int i4 = this.f20456lLi1LL + 1;
            if (i4 > 0 && i4 < this.f20454L11I.length) {
                AbstractC3824IiL[] abstractC3824IiLArr3 = this.f20453IiL;
                AbstractC3824IiL[] abstractC3824IiLArr4 = new AbstractC3824IiL[i4];
                this.f20453IiL = abstractC3824IiLArr4;
                System.arraycopy(abstractC3824IiLArr3, 0, abstractC3824IiLArr4, 0, i4);
                long[] jArr4 = this.f20454L11I;
                long[] jArr5 = new long[i4];
                this.f20454L11I = jArr5;
                System.arraycopy(jArr4, 0, jArr5, 0, i4);
            }
        }
        this.f34117ILil = null;
    }

    public LIll IL1Iii(int i) {
        int iILil;
        LIll[] lIllArr = this.f34116IL1Iii;
        if (lIllArr == null || lIllArr.length == 0 || (iILil = ILil(0, i, 0)) < 0) {
            return null;
        }
        return this.f34116IL1Iii[iILil];
    }

    public int Ilil(AbstractC3824IiL abstractC3824IiL) {
        if (this.f34115I1I >= 0) {
            long j = -1;
            for (int i = 0; j < 0 && i <= this.f34115I1I; i++) {
                if (this.f20452IL[i] == abstractC3824IiL) {
                    j = this.f34118Ilil[i];
                }
            }
            if (j >= 0) {
                return this.f34116IL1Iii[(int) (j >> 32)].I11li1();
            }
        }
        return abstractC3824IiL.I11li1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r9 == r8) goto L29;
     */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m17216L11I(p2841.AbstractC3824IiL r17, int r18, int[] r19) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p2841.I1L11L.m17216L11I(丨丨丨1.I丨iL, int, int[]):int");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m17217iILLL1(LIll[] lIllArr) {
        return this.f34116IL1Iii == lIllArr;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m17218lLi1LL(int i, int[] iArr) {
        int[] iArr2 = this.f34117ILil.f20085L1l;
        int length = iArr2.length;
        int i2 = iArr[0];
        if (i2 > length) {
            i2 = length;
        }
        int i3 = i2 - 1;
        int i4 = iArr[1];
        if (i4 <= length) {
            length = i4;
        }
        return llI.Lil(i, iArr2, i3, length - 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
    
        if (r15 == r12) goto L75;
     */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m17219il(p2841.AbstractC3824IiL r21, int r22, boolean r23, int[] r24) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p2841.I1L11L.m17219il(丨丨丨1.I丨iL, int, boolean, int[]):int");
    }

    public I1L11L(LIll[] lIllArr) {
        this.f34116IL1Iii = lIllArr;
    }

    public int I1I(AbstractC3824IiL abstractC3824IiL) {
        int iI11li1 = abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl();
        if (this.f20456lLi1LL >= 0) {
            long j = -1;
            for (int i = 0; j < 0 && i <= this.f20456lLi1LL; i++) {
                if (this.f20453IiL[i] == abstractC3824IiL) {
                    j = this.f20454L11I[i];
                }
            }
            if (j >= 0) {
                LIll lIll = this.f34116IL1Iii[(int) j];
                iI11li1 = lIll.I11li1() + lIll.m17302ILl();
            }
        }
        return iI11li1 - 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m17214IL(AbstractC3824IiL abstractC3824IiL) {
        return (I1I(abstractC3824IiL) - Ilil(abstractC3824IiL)) + 1;
    }
}
