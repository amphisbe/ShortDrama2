package p259llii;

import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p046LIIi.ILil;

/* JADX INFO: renamed from: 丨llii丨.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C3812lIII extends L111 {

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public static final char[] f20246li1Ii1i = "$missing$".toCharArray();

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public boolean f20247I11IIi;

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public int[] f20248IL11L;

    /* JADX INFO: renamed from: L1ii1, reason: collision with root package name */
    public int f33910L1ii1;

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public LL1IL f33911L1li1;

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public int f20249LL;

    /* JADX INFO: renamed from: Li1l, reason: collision with root package name */
    public char[] f33912Li1l;

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public boolean f20250IL1iLI;

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public boolean f20251llI11I;

    public C3812lIII(L111 l111, LL1IL ll1il) {
        super(false, l111.f33813Lil, l111.f20101li11, l111.f33806IL1Iii, l111.f33808ILil, l111.f20108LLlI1, l111.f20107, l111.f33822llI, l111.f33809Ilil);
        this.f33910L1ii1 = -1;
        this.f33912Li1l = null;
        this.f20251llI11I = true;
        this.f20247I11IIi = false;
        this.f20249LL = -1;
        this.f20250IL1iLI = true;
        m16890iI1L1Ll(ll1il);
    }

    public final int[] lLIL1(int[] iArr) {
        int length = iArr.length;
        int i = length / 2;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int i4 = (length - i2) - 1;
            iArr[i2] = iArr[i4];
            iArr[i4] = i3;
        }
        return iArr;
    }

    public LL1IL LIlLi() {
        return this.f33911L1li1;
    }

    @Override // p259llii.L111
    /* JADX INFO: renamed from: L丨1l */
    public int mo16569L1l() throws InvalidInputException {
        int i;
        int i2;
        int i3 = this.f33910L1ii1;
        if (i3 > -1) {
            int[] iArr = this.f20248IL11L;
            this.f33910L1ii1 = i3 - 1;
            int i4 = iArr[i3];
            if (i4 == 22) {
                this.f33912Li1l = f20246li1Ii1i;
                return i4;
            }
            this.f33912Li1l = ILil.f22451IL1Iii;
            return i4;
        }
        this.f33912Li1l = null;
        this.f20247I11IIi = false;
        if (this.f33911L1li1.f33837ILil != null) {
            int i5 = 0;
            while (true) {
                LL1IL ll1il = this.f33911L1li1;
                if (i5 > ll1il.f33835IL1Iii) {
                    this.f20249LL = -1;
                    break;
                }
                int i6 = ll1il.f33834I1I[i5];
                int i7 = this.f20104il;
                if (i6 == i7 - 1 && i5 > this.f20249LL) {
                    ll1il.f20121IL[i5] = true;
                    int[] iArr2 = ll1il.f33837ILil[i5];
                    this.f20248IL11L = iArr2;
                    int length = iArr2.length;
                    this.f20251llI11I = true;
                    this.f20086L11I = i7;
                    this.f20249LL = i5;
                    this.f33910L1ii1 = length - 2;
                    int i8 = iArr2[length - 1];
                    if (i8 == 22) {
                        this.f33912Li1l = f20246li1Ii1i;
                        return i8;
                    }
                    this.f33912Li1l = ILil.f22451IL1Iii;
                    return i8;
                }
                i5++;
            }
        }
        int i9 = this.f20104il;
        int iMo16569L1l = super.mo16569L1l();
        if (this.f33911L1li1.f20127lLi1LL != null) {
            int i10 = 0;
            while (true) {
                LL1IL ll1il2 = this.f33911L1li1;
                if (i10 > ll1il2.f33838Ilil) {
                    break;
                }
                int i11 = ll1il2.f20125iILLL1[i10];
                if (i11 >= i9 && i11 <= this.f20086L11I && (i2 = ll1il2.f20122IiL[i10]) >= this.f20104il - 1) {
                    ll1il2.f20124L11I[i10] = true;
                    int[] iArr3 = ll1il2.f20127lLi1LL[i10];
                    this.f20248IL11L = iArr3;
                    int length2 = iArr3.length;
                    int i12 = length2 - 1;
                    this.f33910L1ii1 = i12;
                    char[] cArr = f20246li1Ii1i;
                    this.f33912Li1l = cArr;
                    this.f20251llI11I = false;
                    this.f20104il = i2 + 1;
                    this.f33910L1ii1 = length2 - 2;
                    int i13 = iArr3[i12];
                    if (i13 == 22) {
                        this.f33912Li1l = cArr;
                        return i13;
                    }
                    this.f33912Li1l = ILil.f22451IL1Iii;
                    return i13;
                }
                i10++;
            }
        }
        if (this.f33911L1li1.f33836ILL != null) {
            int i14 = 0;
            while (true) {
                LL1IL ll1il3 = this.f33911L1li1;
                if (i14 > ll1il3.f20128il) {
                    break;
                }
                int i15 = ll1il3.f33836ILL[i14];
                if (i15 >= i9 && i15 <= this.f20086L11I && (i = ll1il3.f20123Ll1[i14]) >= this.f20104il - 1) {
                    ll1il3.f20126lIiI[i14] = true;
                    this.f20104il = i + 1;
                    this.f20247I11IIi = false;
                    return mo16569L1l();
                }
                i14++;
            }
        }
        return iMo16569L1l;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void m16890iI1L1Ll(LL1IL ll1il) {
        if (ll1il == null) {
            this.f33911L1li1 = new LL1IL();
        } else {
            this.f33911L1li1 = ll1il;
        }
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public void m16891iLiLI(int[] iArr) {
        this.f20248IL11L = iArr;
        this.f33910L1ii1 = iArr.length - 1;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m16892iil1(int i, int i2) {
        if (this.f20250IL1iLI) {
            LL1IL ll1il = this.f33911L1li1;
            int i3 = ll1il.f20128il + 1;
            ll1il.f20128il = i3;
            int[] iArr = ll1il.f33836ILL;
            if (iArr == null) {
                ll1il.f33836ILL = new int[10];
                ll1il.f20123Ll1 = new int[10];
                ll1il.f20126lIiI = new boolean[10];
            } else if (iArr.length == i3) {
                int length = iArr.length;
                int i4 = length * 2;
                int[] iArr2 = new int[i4];
                ll1il.f33836ILL = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, length);
                LL1IL ll1il2 = this.f33911L1li1;
                int[] iArr3 = ll1il2.f20123Ll1;
                int[] iArr4 = new int[i4];
                ll1il2.f20123Ll1 = iArr4;
                System.arraycopy(iArr3, 0, iArr4, 0, length);
                LL1IL ll1il3 = this.f33911L1li1;
                boolean[] zArr = ll1il3.f20126lIiI;
                boolean[] zArr2 = new boolean[i4];
                ll1il3.f20126lIiI = zArr2;
                System.arraycopy(zArr, 0, zArr2, 0, length);
            }
            LL1IL ll1il4 = this.f33911L1li1;
            int[] iArr5 = ll1il4.f33836ILL;
            int i5 = ll1il4.f20128il;
            iArr5[i5] = i;
            ll1il4.f20123Ll1[i5] = i2;
            ll1il4.f20126lIiI[i5] = false;
        }
    }

    @Override // p259llii.L111
    /* JADX INFO: renamed from: lIi丨I */
    public char[] mo16584lIiI() {
        char[] cArr = this.f33912Li1l;
        return cArr != null ? cArr : super.mo16584lIiI();
    }

    @Override // p259llii.L111
    /* JADX INFO: renamed from: lI丨lii */
    public char[] mo16586lIlii() {
        char[] cArr = this.f33912Li1l;
        return cArr != null ? cArr : super.mo16586lIlii();
    }

    public void li(int i, int i2) {
        if (this.f20250IL1iLI) {
            int[] iArr = this.f33911L1li1.f33837ILil[i2];
            int length = iArr.length;
            int[] iArr2 = new int[length + 1];
            System.arraycopy(iArr, 0, iArr2, 1, length);
            iArr2[0] = i;
            this.f33911L1li1.f33837ILil[i2] = iArr2;
        }
    }

    @Override // p259llii.L111
    /* JADX INFO: renamed from: ll丨L1ii */
    public char[] mo16587llL1ii() {
        char[] cArr = this.f33912Li1l;
        return cArr != null ? cArr : super.mo16587llL1ii();
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public void m16893ILI(int[] iArr, int i, int i2) {
        if (this.f20250IL1iLI) {
            LL1IL ll1il = this.f33911L1li1;
            int i3 = ll1il.f33838Ilil + 1;
            ll1il.f33838Ilil = i3;
            int[] iArr2 = ll1il.f20125iILLL1;
            if (iArr2 == null) {
                ll1il.f20127lLi1LL = new int[10][];
                ll1il.f20125iILLL1 = new int[10];
                ll1il.f20122IiL = new int[10];
                ll1il.f20124L11I = new boolean[10];
            } else if (iArr2.length == i3) {
                int length = iArr2.length;
                int[][] iArr3 = ll1il.f20127lLi1LL;
                int i4 = length * 2;
                int[][] iArr4 = new int[i4][];
                ll1il.f20127lLi1LL = iArr4;
                System.arraycopy(iArr3, 0, iArr4, 0, length);
                LL1IL ll1il2 = this.f33911L1li1;
                int[] iArr5 = ll1il2.f20125iILLL1;
                int[] iArr6 = new int[i4];
                ll1il2.f20125iILLL1 = iArr6;
                System.arraycopy(iArr5, 0, iArr6, 0, length);
                LL1IL ll1il3 = this.f33911L1li1;
                int[] iArr7 = ll1il3.f20122IiL;
                int[] iArr8 = new int[i4];
                ll1il3.f20122IiL = iArr8;
                System.arraycopy(iArr7, 0, iArr8, 0, length);
                LL1IL ll1il4 = this.f33911L1li1;
                boolean[] zArr = ll1il4.f20124L11I;
                boolean[] zArr2 = new boolean[i4];
                ll1il4.f20124L11I = zArr2;
                System.arraycopy(zArr, 0, zArr2, 0, length);
            }
            LL1IL ll1il5 = this.f33911L1li1;
            ll1il5.f20127lLi1LL[ll1il5.f33838Ilil] = lLIL1(iArr);
            LL1IL ll1il6 = this.f33911L1li1;
            int[] iArr9 = ll1il6.f20125iILLL1;
            int i5 = ll1il6.f33838Ilil;
            iArr9[i5] = i;
            ll1il6.f20122IiL[i5] = i2;
            ll1il6.f20124L11I[i5] = false;
        }
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void m16894IillIi(int[] iArr, int i, int i2) {
        if (this.f20250IL1iLI) {
            if (i <= -1 || iILLL1.f20175Lii[i] == 0) {
                LL1IL ll1il = this.f33911L1li1;
                int i3 = ll1il.f33835IL1Iii + 1;
                ll1il.f33835IL1Iii = i3;
                int[][] iArr2 = ll1il.f33837ILil;
                if (iArr2 == null) {
                    ll1il.f33837ILil = new int[10][];
                    ll1il.f33834I1I = new int[10];
                    ll1il.f20121IL = new boolean[10];
                } else if (iArr2.length == i3) {
                    int length = iArr2.length;
                    int i4 = length * 2;
                    int[][] iArr3 = new int[i4][];
                    ll1il.f33837ILil = iArr3;
                    System.arraycopy(iArr2, 0, iArr3, 0, length);
                    LL1IL ll1il2 = this.f33911L1li1;
                    int[] iArr4 = ll1il2.f33834I1I;
                    int[] iArr5 = new int[i4];
                    ll1il2.f33834I1I = iArr5;
                    System.arraycopy(iArr4, 0, iArr5, 0, length);
                    LL1IL ll1il3 = this.f33911L1li1;
                    boolean[] zArr = ll1il3.f20121IL;
                    boolean[] zArr2 = new boolean[i4];
                    ll1il3.f20121IL = zArr2;
                    System.arraycopy(zArr, 0, zArr2, 0, length);
                }
                LL1IL ll1il4 = this.f33911L1li1;
                ll1il4.f33837ILil[ll1il4.f33835IL1Iii] = lLIL1(iArr);
                LL1IL ll1il5 = this.f33911L1li1;
                int[] iArr6 = ll1il5.f33834I1I;
                int i5 = ll1il5.f33835IL1Iii;
                iArr6[i5] = i2;
                ll1il5.f20121IL[i5] = false;
            }
        }
    }

    public void iIlL1(int i, int i2, int i3) {
        m16893ILI(new int[]{i}, i2, i3);
    }

    public void lI1I1(int i, int i2, int i3) {
        m16894IillIi(new int[]{i}, i2, i3);
    }

    public C3812lIII(boolean z, boolean z2, long j, long j2, char[][] cArr, char[][] cArr2, boolean z3, boolean z4, LL1IL ll1il) {
        super(false, z, z2, j, j2, cArr, cArr2, z3, z4);
        this.f33910L1ii1 = -1;
        this.f33912Li1l = null;
        this.f20251llI11I = true;
        this.f20247I11IIi = false;
        this.f20249LL = -1;
        this.f20250IL1iLI = true;
        m16890iI1L1Ll(ll1il);
    }
}
