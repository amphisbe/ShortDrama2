package Il1iLLi;

import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;

/* JADX INFO: renamed from: Il1iLLi.iIl1il丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iIl1il extends LL {

    /* JADX INFO: renamed from: I11IIL1, reason: collision with root package name */
    public lI11lLL[] f21623I11IIL1;

    /* JADX INFO: renamed from: IiLIl1I, reason: collision with root package name */
    public AbstractC3741ILl[] f21624IiLIl1I;

    /* JADX INFO: renamed from: LL11丨1l, reason: contains not printable characters */
    public int f444LL111l;

    /* JADX INFO: renamed from: ll1丨111i, reason: contains not printable characters */
    public LL f445ll1111i;

    /* JADX INFO: renamed from: 丨1L1il, reason: contains not printable characters */
    public lI11lLL[] f4461L1il;

    public iIl1il(char[][] cArr, IL il2, LL ll2) {
        super(cArr, ll2.f18399lll, il2);
        this.f21624IiLIl1I = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32408l1LIiIl;
        this.f444LL111l = -1;
        this.f18424ILlLl |= 2052;
        this.f445ll1111i = ll2;
    }

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public lI11lLL m760IlL(IIiI iIiI) {
        lI11lLL li11lll;
        lI11lLL li11lll2;
        if (!m638i1i()) {
            throw new IllegalStateException();
        }
        lI11lLL[] li11lllArr = this.f21623I11IIL1;
        if (li11lllArr == null) {
            li11lll = new lI11lLL(iIiI);
            this.f21623I11IIL1 = new lI11lLL[]{li11lll};
        } else {
            int length = li11lllArr.length;
            int i = length;
            loop0: while (true) {
                int i2 = i;
                do {
                    i--;
                    if (i < 0) {
                        lI11lLL[] li11lllArr2 = new lI11lLL[length + 1];
                        System.arraycopy(this.f21623I11IIL1, 0, li11lllArr2, 0, i2);
                        lI11lLL li11lll3 = new lI11lLL(iIiI);
                        li11lllArr2[i2] = li11lll3;
                        System.arraycopy(this.f21623I11IIL1, i2, li11lllArr2, 1 + i2, length - i2);
                        this.f21623I11IIL1 = li11lllArr2;
                        li11lll = li11lll3;
                        break loop0;
                    }
                    li11lll2 = this.f21623I11IIL1[i];
                    if (li11lll2.f21646l1 == iIiI) {
                        return li11lll2;
                    }
                } while (li11lll2.f21672Ll <= iIiI.f21672Ll);
            }
        }
        if (this.f419lilli.Li().f18243Lii) {
            mo761i1lil();
        }
        return li11lll;
    }

    /* JADX INFO: renamed from: i1丨l丨il, reason: contains not printable characters */
    public void mo761i1lil() {
    }

    public lI11lLL iIiII(AbstractC3741ILl abstractC3741ILl) {
        lI11lLL li11lll;
        if (!m638i1i()) {
            throw new IllegalStateException();
        }
        lI11lLL[] li11lllArr = this.f4461L1il;
        if (li11lllArr == null) {
            li11lll = new lI11lLL(abstractC3741ILl);
            this.f4461L1il = new lI11lLL[]{li11lll};
        } else {
            int length = li11lllArr.length;
            int i = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(mo764lliiI1(), abstractC3741ILl) ? 0 : length;
            lI11lLL[] li11lllArr2 = new lI11lLL[length + 1];
            System.arraycopy(this.f4461L1il, 0, li11lllArr2, i != 0 ? 0 : 1, length);
            li11lll = new lI11lLL(abstractC3741ILl);
            li11lllArr2[i] = li11lll;
            this.f4461L1il = li11lllArr2;
        }
        if (this.f419lilli.Li().f18243Lii) {
            mo761i1lil();
        }
        return li11lll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public AbstractC3741ILl mo764lliiI1() {
        return this.f445ll1111i;
    }

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public lI11lLL m759Il1Ll1(IIiI iIiI) {
        if (m638i1i()) {
            lI11lLL li11lllM760IlL = m760IlL(iIiI);
            if (li11lllM760IlL == null) {
                return null;
            }
            if (li11lllM760IlL.f21645iIL == null) {
                li11lllM760IlL.f21645iIL = m626L11Li(iIiI);
            }
            return li11lllM760IlL;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public int LLI() {
        int length;
        if (m638i1i()) {
            if (this.f444LL111l < 0) {
                this.f444LL111l = 0;
                lI11lLL[] li11lllArr = this.f21623I11IIL1;
                if (li11lllArr == null) {
                    length = 0;
                } else {
                    length = li11lllArr.length;
                }
                for (int i = 0; i < length; i++) {
                    int i2 = this.f21623I11IIL1[i].f473ILlLl.f18423lilIL;
                    if (i2 == 7 || i2 == 8) {
                        this.f444LL111l += 2;
                    } else {
                        this.f444LL111l++;
                    }
                }
            }
            return this.f444LL111l;
        }
        throw new IllegalStateException();
    }

    public lI11lLL iIL(IIiI iIiI) {
        lI11lLL li11lll;
        if (m638i1i()) {
            lI11lLL[] li11lllArr = this.f21623I11IIL1;
            if (li11lllArr == null) {
                return null;
            }
            int length = li11lllArr.length;
            do {
                length--;
                if (length < 0) {
                    return null;
                }
                li11lll = this.f21623I11IIL1[length];
            } while (li11lll.f21646l1 != iIiI);
            return li11lll;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: iL丨LILi丨, reason: contains not printable characters */
    public lI11lLL m762iLLILi(AbstractC3741ILl abstractC3741ILl, boolean z, boolean z2) {
        if (m638i1i()) {
            lI11lLL[] li11lllArr = this.f4461L1il;
            if (li11lllArr == null) {
                return null;
            }
            if (z2 && li11lllArr.length > 0 && org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(li11lllArr[0].f473ILlLl, abstractC3741ILl)) {
                lI11lLL li11lll = this.f4461L1il[0];
                if (li11lll.f21646l1 == null) {
                    return li11lll;
                }
            }
            int length = this.f4461L1il.length;
            while (true) {
                length--;
                if (length < 0) {
                    if (!z) {
                        int length2 = this.f4461L1il.length;
                        while (true) {
                            length2--;
                            if (length2 < 0) {
                                break;
                            }
                            lI11lLL li11lll2 = this.f4461L1il[length2];
                            if (li11lll2.f21646l1 == null && li11lll2.f473ILlLl.iIilII1(abstractC3741ILl) != null) {
                                return this.f4461L1il[length2];
                            }
                        }
                    }
                    return null;
                }
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this.f4461L1il[length].f473ILlLl, abstractC3741ILl)) {
                    lI11lLL li11lll3 = this.f4461L1il[length];
                    if (li11lll3.f21646l1 == null) {
                        return li11lll3;
                    }
                }
            }
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public int il() {
        if (m638i1i()) {
            lI11lLL[] li11lllArr = this.f4461L1il;
            if (li11lllArr == null) {
                return 0;
            }
            return li11lllArr.length;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public lI11lLL[] mo763iLl() {
        if (m638i1i()) {
            return this.f21623I11IIL1;
        }
        throw new IllegalStateException();
    }

    public lI11lLL l1(AbstractC3741ILl abstractC3741ILl) {
        if (m638i1i()) {
            lI11lLL li11lllIIiII = iIiII(abstractC3741ILl);
            if (li11lllIIiII == null) {
                return null;
            }
            if (li11lllIIiII.f21645iIL == null) {
                li11lllIIiII.f21645iIL = i11LI(abstractC3741ILl);
            }
            return li11lllIIiII;
        }
        throw new IllegalStateException();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public AbstractC3741ILl[] ll1i() {
        if (m638i1i()) {
            if (this.f21624IiLIl1I == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32408l1LIiIl) {
                lI11lLL[] li11lllArr = this.f4461L1il;
                if (li11lllArr == null) {
                    this.f21624IiLIl1I = null;
                } else {
                    int length = li11lllArr.length;
                    this.f21624IiLIl1I = new AbstractC3741ILl[length];
                    for (int i = 0; i < length; i++) {
                        this.f21624IiLIl1I[i] = (AbstractC3741ILl) this.f4461L1il[i].f473ILlLl;
                    }
                }
            }
            return this.f21624IiLIl1I;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: l丨ll, reason: contains not printable characters */
    public lI11lLL[] m765lll() {
        if (m638i1i()) {
            return this.f4461L1il;
        }
        throw new IllegalStateException();
    }

    public iIl1il(iIl1il iil1il) {
        super(iil1il);
        this.f21624IiLIl1I = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32408l1LIiIl;
        this.f444LL111l = -1;
        this.f445ll1111i = iil1il.f445ll1111i;
        this.f4461L1il = iil1il.f4461L1il;
        this.f21624IiLIl1I = iil1il.f21624IiLIl1I;
        this.f21623I11IIL1 = iil1il.f21623I11IIL1;
        this.f444LL111l = iil1il.f444LL111l;
    }
}
