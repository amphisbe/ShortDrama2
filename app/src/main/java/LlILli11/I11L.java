package LlILli11;

import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IIi;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I11L extends l {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final L11I f23182ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f2081ILl;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f2082IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f23183Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final C3742il f2083Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean f2084L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f2085iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f2086lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f2087lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f2088il;

    public class IL1Iii implements L11I {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ char[] f2089ill;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public InterfaceC3739il[] mo2555IiL() {
            return null;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public /* synthetic */ boolean mo2556Ll1() {
            return IiL.IL1Iii(this);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        public /* synthetic */ boolean iIlLiL() {
            return IiL.ILil(this);
        }

        public IL1Iii(char[] cArr) {
            this.f2089ill = cArr;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        public char[] getTypeName() {
            return this.f2089ill;
        }
    }

    public I11L(org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr, int i, C3742il c3742il) {
        super(llLI1Arr);
        this.f23182ILL = iIi1(c3742il);
        this.f2087lLi1LL = i;
        this.f2083Ll1 = c3742il;
        this.f2085iILLL1 = false;
        this.f2082IiL = false;
        this.f2088il = false;
        this.f2084L11I = false;
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public L11I[] mo2547ILl(int i, boolean z) {
        L11I[] l11iArrMo2547ILl = this.f2088il ? IIi.f32383IL1Iii : super.mo2547ILl(i, z);
        if ((!this.f2085iILLL1 && (!z || !this.f2084L11I)) || i == -1 || (this.f2082IiL && i == 1)) {
            return l11iArrMo2547ILl;
        }
        if (l11iArrMo2547ILl == null || l11iArrMo2547ILl.length == 0) {
            return new L11I[]{this.f23182ILL};
        }
        if (this.f2083Ll1.LlLI1(l11iArrMo2547ILl)) {
            return l11iArrMo2547ILl;
        }
        int length = l11iArrMo2547ILl.length;
        L11I[] l11iArr = new L11I[1 + length];
        System.arraycopy(l11iArrMo2547ILl, 0, l11iArr, 0, length);
        l11iArr[length] = this.f23182ILL;
        return l11iArr;
    }

    @Override // LlILli11.l
    /* JADX INFO: renamed from: iIlLiL, reason: merged with bridge method [inline-methods] */
    public l LlLI1(long j, int i) {
        int i2;
        org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr;
        boolean z;
        try {
            if (this.f2198IL == j) {
                i2 = i;
                if (this.f23227Ilil == i2 && this.f2085iILLL1 == this.f2086lIiI && this.f2082IiL == this.f2081ILl && (z = this.f2084L11I) == this.f23183Lil) {
                    this.f2086lIiI = false;
                    this.f2081ILl = false;
                    this.f23183Lil = z;
                    return this;
                }
            } else {
                i2 = i;
            }
            I11L i11l = (j == 0 || (llLI1Arr = this.f23226I1I) == null || llLI1Arr.length == 0) ? new I11L(this.f2087lLi1LL, this.f23182ILL, this.f2086lIiI, this.f2081ILl, this.f2083Ll1, this.f23183Lil) : new I11L(llLI1Arr, j, i2, this.f2087lLi1LL, this.f23182ILL, this.f2086lIiI, this.f2081ILl, this.f2083Ll1, this.f23183Lil);
            this.f2086lIiI = false;
            this.f2081ILl = false;
            this.f23183Lil = this.f2084L11I;
            return i11l;
        } catch (Throwable th) {
            this.f2086lIiI = false;
            this.f2081ILl = false;
            this.f23183Lil = this.f2084L11I;
            throw th;
        }
    }

    public static IIi I11li1(IIi iIi, int i, C3742il c3742il) {
        L11I l11iIIi1;
        if (!c3742il.f18600i1i.f19117iiIIi11 || i == 0) {
            return iIi;
        }
        if (i == 2) {
            if (!(iIi instanceof I11L)) {
                return iIi;
            }
            I11L i11l = (I11L) iIi;
            return new l(i11l.f23226I1I, i11l.f2198IL, i11l.f23227Ilil);
        }
        if (!(iIi instanceof l)) {
            return new I11L(i, c3742il);
        }
        l lVar = (l) iIi;
        if (iIi instanceof I11L) {
            I11L i11l2 = (I11L) iIi;
            if (i11l2.f2088il) {
                return new I11L(i, c3742il);
            }
            l11iIIi1 = i11l2.f23182ILL;
        } else {
            l11iIIi1 = iIi1(c3742il);
        }
        return new I11L(lVar.f23226I1I, lVar.f2198IL, lVar.f23227Ilil, i, l11iIIi1, false, false, c3742il, false);
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi I1I(short s) {
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.I1I(s);
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi IL1Iii() {
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.IL1Iii();
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi ILL() {
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.ILL();
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    public IIi Ilil(short s, char[] cArr) {
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.Ilil(s, cArr);
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IIi mo2548IL(short s) {
        this.f2086lIiI = (this.f2087lLi1LL & 256) != 0;
        this.f2081ILl = true;
        this.f23183Lil = false;
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.mo2548IL(s);
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IIi mo2549IiL() {
        this.f2086lIiI = (this.f2087lLi1LL & 256) != 0;
        this.f2081ILl = true;
        this.f23183Lil = false;
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.mo2549IiL();
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IIi mo2550Ll1() {
        if ((this.f2087lLi1LL & 512) != 0) {
            this.f23183Lil = true;
        }
        this.f2086lIiI = false;
        this.f2081ILl = false;
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.mo2550Ll1();
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IIi mo2551iILLL1(int i) {
        this.f2086lIiI = (this.f2087lLi1LL & 64) != 0;
        this.f2081ILl = false;
        this.f23183Lil = false;
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.mo2551iILLL1(i);
    }

    @Override // LlILli11.l
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public IIi mo2552llL1ii(int i) {
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.mo2552llL1ii(i);
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IIi mo2553lLi1LL(boolean z, int i) {
        this.f2086lIiI = (this.f2087lLi1LL & 128) != 0;
        this.f2081ILl = false;
        this.f23183Lil = false;
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.mo2553lLi1LL(z, i);
    }

    @Override // LlILli11.l, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IIi mo2554il(boolean z, int i) {
        this.f2086lIiI = (this.f2087lLi1LL & 256) != 0;
        this.f2081ILl = true;
        this.f23183Lil = false;
        return this.f2088il ? LlLI1(this.f2198IL, this.f23227Ilil) : super.mo2554il(z, i);
    }

    public static L11I iIi1(C3742il c3742il) {
        return new IL1Iii(p046LIIi.ILil.m1973il('L', p046LIIi.ILil.Lil(c3742il.m14932iiIIi11(), IOUtils.DIR_SEPARATOR_UNIX), ';'));
    }

    public I11L(int i, C3742il c3742il) {
        this(i, iIi1(c3742il), false, false, c3742il, false);
    }

    public I11L(org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] llLI1Arr, long j, int i, int i2, L11I l11i, boolean z, boolean z2, C3742il c3742il, boolean z3) {
        super(llLI1Arr, j, i);
        this.f2087lLi1LL = i2;
        this.f23182ILL = l11i;
        this.f2085iILLL1 = z;
        this.f2082IiL = z2;
        this.f2083Ll1 = c3742il;
        this.f23183Lil = z3;
        this.f2084L11I = z3;
        this.f2088il = false;
    }

    public I11L(int i, L11I l11i, boolean z, boolean z2, C3742il c3742il, boolean z3) {
        super(null, 0L, 0);
        this.f23182ILL = l11i;
        this.f2087lLi1LL = i;
        this.f2085iILLL1 = z;
        this.f2082IiL = z2;
        this.f2088il = true;
        this.f2083Ll1 = c3742il;
        this.f23183Lil = z3;
        this.f2084L11I = z3;
    }
}
