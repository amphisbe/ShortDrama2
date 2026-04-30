package Lllii;

import java.lang.reflect.Array;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C3733ILl;
import p185lil.IL11L;
import p185lil.LIll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I1I {

    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f23276IL1Iii = 0;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int[] f23277ILil = new int[10];

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int[] f23275I1I = new int[10];

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int[] f2237IL = new int[10];

        public final int I1I(int i, int i2) {
            return i - i2;
        }

        public void IL1Iii(int i, int i2) {
            ILil(i, i2, 0);
        }

        public void ILil(int i, int i2, int i3) {
            int i4 = this.f23276IL1Iii;
            int[] iArr = this.f23277ILil;
            if (i4 >= iArr.length) {
                int[] iArr2 = new int[i4 * 2];
                this.f23277ILil = iArr2;
                System.arraycopy(iArr, 0, iArr2, 0, i4);
                int[] iArr3 = this.f23275I1I;
                int i5 = this.f23276IL1Iii;
                int[] iArr4 = new int[i5 * 2];
                this.f23275I1I = iArr4;
                System.arraycopy(iArr3, 0, iArr4, 0, i5);
                int[] iArr5 = this.f2237IL;
                int i6 = this.f23276IL1Iii;
                int[] iArr6 = new int[i6 * 2];
                this.f2237IL = iArr6;
                System.arraycopy(iArr5, 0, iArr6, 0, i6);
            }
            int[] iArr7 = this.f23277ILil;
            int i7 = this.f23276IL1Iii;
            iArr7[i7] = i;
            this.f23275I1I[i7] = i2;
            this.f2237IL[i7] = i3;
            this.f23276IL1Iii = i7 + 1;
        }

        public final void Ilil(int[] iArr, int[] iArr2, int[] iArr3, int i, int i2) {
            int i3;
            int i4;
            int[] iArr4;
            int[] iArr5;
            int[] iArr6;
            int i5 = iArr[((i2 - i) / 2) + i];
            int i6 = i;
            int i7 = i2;
            while (true) {
                if (I1I(iArr[i6], i5) >= 0) {
                    while (I1I(i5, iArr[i7]) < 0) {
                        i7--;
                        iArr = iArr;
                    }
                    if (i6 <= i7) {
                        int i8 = iArr[i6];
                        iArr[i6] = iArr[i7];
                        iArr[i7] = i8;
                        int i9 = iArr2[i6];
                        iArr2[i6] = iArr2[i7];
                        iArr2[i7] = i9;
                        int i10 = iArr3[i6];
                        iArr3[i6] = iArr3[i7];
                        iArr3[i7] = i10;
                        i6++;
                        i7--;
                    }
                    i3 = i6;
                    i4 = i7;
                    if (i3 > i4) {
                        break;
                    }
                    i7 = i4;
                    i6 = i3;
                } else {
                    i6++;
                    iArr = iArr;
                }
            }
            if (i < i4) {
                iArr4 = iArr;
                iArr5 = iArr2;
                iArr6 = iArr3;
                Ilil(iArr4, iArr5, iArr6, i, i4);
            } else {
                iArr4 = iArr;
                iArr5 = iArr2;
                iArr6 = iArr3;
            }
            if (i3 < i2) {
                Ilil(iArr4, iArr5, iArr6, i3, i2);
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int[][] m2685IL() {
            int i = this.f23276IL1Iii;
            int[] iArr = new int[i];
            int[] iArr2 = new int[i];
            int[] iArr3 = new int[i];
            System.arraycopy(this.f23277ILil, 0, iArr, 0, i);
            System.arraycopy(this.f23275I1I, 0, iArr2, 0, this.f23276IL1Iii);
            System.arraycopy(this.f2237IL, 0, iArr3, 0, this.f23276IL1Iii);
            if (i > 1) {
                Ilil(iArr, iArr2, iArr3, 0, i - 1);
            }
            return new int[][]{iArr, iArr2, iArr3};
        }
    }

    public static void ILil(IL11L[] il11lArr, IL1Iii iL1Iii) {
        int i;
        for (int i2 = 0; i2 < il11lArr.length; i2++) {
            IL11L[] il11lArr2 = il11lArr[i2].f17831Ill;
            if (il11lArr2 != null && il11lArr2.length > 0) {
                ILil(il11lArr2, iL1Iii);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil[] iLilArr = il11lArr[i2].f17833i1i;
            if (iLilArr != null) {
                for (org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil : iLilArr) {
                    if (m2684IL(iLil)) {
                        if (I1I(iLil)) {
                            iLil.f18149lILiL |= 32;
                            iL1Iii.ILil(iLil.f32226LIIiL, iLil.f32229LlIILI, 2);
                        } else {
                            int i3 = iLil.f32218ILiL + 1;
                            int i4 = iLil.f32232l1LIiIl;
                            iL1Iii.ILil(i4, iLil.f18155lIliI, i3 != i4 ? 0 : 1);
                        }
                    }
                }
            }
            C3733ILl[] c3733ILlArr = il11lArr[i2].f31971LIL;
            if (c3733ILlArr != null) {
                for (C3733ILl c3733ILl : c3733ILlArr) {
                    if (c3733ILl instanceof LIll) {
                        LIll lIll = (LIll) c3733ILl;
                        int i5 = lIll.f31997liliiL1;
                        int i6 = lIll.f17881lilIL;
                        if (i5 != i6 || (i = lIll.f31993LIIiL) == i5) {
                            iL1Iii.IL1Iii(lIll.f17880ILi, i6);
                        } else {
                            lIll.f18149lILiL |= 32;
                            iL1Iii.ILil(i, i5, 2);
                        }
                    }
                }
            }
        }
    }

    public static boolean I1I(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil) {
        return iLil.f32218ILiL + 1 == iLil.f32232l1LIiIl || iLil.f18155lIliI == iLil.f32229LlIILI;
    }

    public static int[][] IL1Iii(IL11L[] il11lArr) {
        if (il11lArr == null || il11lArr.length == 0) {
            return (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 0);
        }
        IL1Iii iL1Iii = new IL1Iii();
        ILil(il11lArr, iL1Iii);
        return iL1Iii.m2685IL();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m2684IL(org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil) {
        if (!iLil.mo14535iIl1il() && !iLil.mo14540lIIiIlL() && (iLil.f32230ii1IlLLL & 16777216) == 0) {
            return true;
        }
        return false;
    }
}
