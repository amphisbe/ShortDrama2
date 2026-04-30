package LlILli11;

import org.greenrobot.eclipse.jdt.internal.compiler.env.IIi;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;

/* JADX INFO: renamed from: LlILli11.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l implements IIi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] f23226I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f23227Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f2198IL;

    public l(org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr) {
        this(llLI1Arr, (-1) >>> (64 - llLI1Arr.length));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: Ll丨1 */
    public IIi mo2550Ll1() {
        return mo2552llL1ii(0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public IIi mo2593L11I() {
        return mo2552llL1ii(1);
    }

    public l(org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr, long j) {
        this(llLI1Arr, j, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi I1I(short s) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i = 0;
        while (i < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 llLI1 = this.f23226I1I[i];
            if (llLI1.mo2625lIII() != 22 || ((short) llLI1.mo2623ILl()) != s) {
                j &= ~j2;
            }
            i++;
            j2 <<= 1;
        }
        return LlLI1(j, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi IL1Iii() {
        return m2639lIlii(20);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi ILL() {
        return m2639lIlii(19);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi ILil(int i) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i2 = 0;
        while (i2 < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 llLI1 = this.f23226I1I[i2];
            if (llLI1.mo2625lIII() != 23 || llLI1.LlLI1() != i) {
                j &= ~j2;
            }
            i2++;
            j2 <<= 1;
        }
        return LlLI1(j, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: IL丨丨l */
    public L11I[] mo2547ILl(int i, boolean z) {
        int length = this.f23226I1I.length;
        L11I[] l11iArr = new L11I[length];
        long j = 1;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            if ((this.f2198IL & j) != 0) {
                org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 llLI1 = this.f23226I1I[i2];
                if (llLI1.mo2626lIlii().length <= this.f23227Ilil) {
                    l11iArr[i3] = llLI1.getAnnotation();
                    i3++;
                }
            }
            i2++;
            j <<= 1;
        }
        if (i3 == 0) {
            return IIi.f32383IL1Iii;
        }
        if (i3 >= length) {
            return l11iArr;
        }
        L11I[] l11iArr2 = new L11I[i3];
        System.arraycopy(l11iArr, 0, l11iArr2, 0, i3);
        return l11iArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi Ilil(short s, char[] cArr) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i = 0;
        while (i < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 llLI1 = this.f23226I1I[i];
            if (llLI1.mo2625lIII() != 16 || ((short) llLI1.mo26271()) != s) {
                j &= ~j2;
            }
            i++;
            j2 <<= 1;
        }
        return LlLI1(j, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: I丨L */
    public IIi mo2548IL(short s) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i = 0;
        while (i < length) {
            if (((short) this.f23226I1I[i].mo2624iILLL1()) != s) {
                j &= ~j2;
            }
            i++;
            j2 <<= 1;
        }
        return LlLI1(j, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: I丨iL */
    public IIi mo2549IiL() {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i = 0;
        while (i < length) {
            int[] iArrMo2626lIlii = this.f23226I1I[i].mo2626lIlii();
            int i2 = this.f23227Ilil;
            if (i2 >= iArrMo2626lIlii.length || iArrMo2626lIlii[i2] != 2) {
                j &= ~j2;
            }
            i++;
            j2 <<= 1;
        }
        return LlLI1(j, this.f23227Ilil + 2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi Lil() {
        return m2639lIlii(21);
    }

    public IIi LlLI1(long j, int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr;
        return (this.f2198IL == j && this.f23227Ilil == i) ? this : (j == 0 || (llLI1Arr = this.f23226I1I) == null || llLI1Arr.length == 0) ? IIi.f32384ILil : new l(llLI1Arr, j, i);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: iI丨LLL1 */
    public IIi mo2551iILLL1(int i) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i2 = 0;
        while (i2 < length) {
            int[] iArrMo2626lIlii = this.f23226I1I[i2].mo2626lIlii();
            int i3 = this.f23227Ilil;
            if (i3 >= iArrMo2626lIlii.length || iArrMo2626lIlii[i3] != 3 || iArrMo2626lIlii[i3 + 1] != i) {
                j &= ~j2;
            }
            i2++;
            j2 <<= 1;
        }
        return LlLI1(j, this.f23227Ilil + 2);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public IIi m2639lIlii(int i) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i2 = 0;
        while (i2 < length) {
            if (this.f23226I1I[i2].mo2625lIII() != i) {
                j &= ~j2;
            }
            i2++;
            j2 <<= 1;
        }
        return LlLI1(j, 0);
    }

    /* JADX INFO: renamed from: ll丨L1ii */
    public IIi mo2552llL1ii(int i) {
        long j = this.f2198IL;
        if (j == 0) {
            return LlLI1(j, this.f23227Ilil + 2);
        }
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i2 = 0;
        while (i2 < length) {
            int[] iArrMo2626lIlii = this.f23226I1I[i2].mo2626lIlii();
            int i3 = this.f23227Ilil;
            if (i3 >= iArrMo2626lIlii.length || iArrMo2626lIlii[i3] != i) {
                j &= ~j2;
            }
            i2++;
            j2 <<= 1;
        }
        return LlLI1(j, this.f23227Ilil + 2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: l丨Li1LL */
    public IIi mo2553lLi1LL(boolean z, int i) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        boolean z2 = !z;
        int length = this.f23226I1I.length;
        long j2 = 1;
        int i2 = 0;
        while (i2 < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 llLI1 = this.f23226I1I[i2];
            if (llLI1.mo2625lIII() != z2 || llLI1.ILL() != i) {
                j &= ~j2;
            }
            i2++;
            j2 <<= 1;
        }
        return LlLI1(j, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: 丨il */
    public IIi mo2554il(boolean z, int i) {
        long j = this.f2198IL;
        if (j == 0) {
            return IIi.f32384ILil;
        }
        int length = this.f23226I1I.length;
        int i2 = z ? 17 : 18;
        long j2 = 1;
        int i3 = 0;
        while (i3 < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 llLI1 = this.f23226I1I[i3];
            if (llLI1.mo2625lIII() != i2 || ((short) llLI1.ILL()) != i) {
                j &= ~j2;
            }
            i3++;
            j2 <<= 1;
        }
        return LlLI1(j, 0);
    }

    public l(org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr, long j, int i) {
        this.f23226I1I = llLI1Arr;
        this.f2198IL = j;
        this.f23227Ilil = i;
    }
}
