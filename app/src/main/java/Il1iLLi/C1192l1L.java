package Il1iLLi;

import LlIII.l;
import java.util.HashMap;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: renamed from: Il1iLLi.丨丨l丨1L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C1192l1L {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f21708IL1Iii;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public C3742il f21710Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public l f520IL = new l(16);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] f21709ILil = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[256][];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL1Iii f21707I1I = new IL1Iii();

    /* JADX INFO: renamed from: Il1iLLi.丨丨l丨1L$IL1Iii */
    public final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public HashMap f21711IL1Iii = new HashMap(256);

        /* JADX INFO: renamed from: Il1iLLi.丨丨l丨1L$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public final class C0017IL1Iii extends AbstractC3741ILl {

            /* JADX INFO: renamed from: II丨L, reason: contains not printable characters */
            public AbstractC3741ILl f521IIL;

            /* JADX INFO: renamed from: 丨Li丨lil, reason: contains not printable characters */
            public AbstractC3741ILl f523Lilil;

            /* JADX INFO: renamed from: 丨LlI丨1, reason: contains not printable characters */
            public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] f524LlI1;

            public C0017IL1Iii(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2, C3742il c3742il) {
                this.f521IIL = abstractC3741ILl;
                this.f524LlI1 = lilArr;
                this.f523Lilil = abstractC3741ILl2;
                if (c3742il != null) {
                    if (abstractC3741ILl instanceof IlL1ll1) {
                        ((IlL1ll1) abstractC3741ILl).m8391ILLL1(this, c3742il);
                    }
                    if (lilArr != null) {
                        int length = lilArr.length;
                        for (int i = 0; i < length; i++) {
                            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i];
                            if (lil instanceof IlL1ll1) {
                                ((IlL1ll1) lil).m8391ILLL1(this, c3742il);
                            }
                            if (lilArr[i].I1()) {
                                this.f18424ILlLl |= 1048576;
                            }
                        }
                    }
                }
            }

            public boolean equals(Object obj) {
                C0017IL1Iii c0017IL1Iii = (C0017IL1Iii) obj;
                return this.f521IIL == c0017IL1Iii.f521IIL && this.f523Lilil == c0017IL1Iii.f523Lilil && LlIII.llI.m2505IiL(this.f524LlI1, c0017IL1Iii.f524LlI1);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
            public int hashCode() {
                int iM9551ILLL1 = m9551ILLL1(this.f521IIL) + 1;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f524LlI1;
                int length = lilArr == null ? 0 : lilArr.length;
                for (int i = 0; i < length; i++) {
                    iM9551ILLL1 = (iM9551ILLL1 * 31) + m9551ILLL1(this.f524LlI1[i]);
                }
                return iM9551ILLL1;
            }

            /* JADX INFO: renamed from: 丨1ILLL1, reason: contains not printable characters */
            public final int m9551ILLL1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
                return ((lil instanceof IliLL1i) || (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) || lil.getClass() == lIiI.class) ? System.identityHashCode(lil) : lil.hashCode();
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
            /* JADX INFO: renamed from: 丨丨Li丨i */
            public void mo599Lii(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl, C3742il c3742il) {
                if (this.f521IIL == ilL1ll1) {
                    this.f521IIL = abstractC3741ILl;
                    AbstractC3741ILl abstractC3741ILlMo764lliiI1 = abstractC3741ILl.mo764lliiI1();
                    if (abstractC3741ILlMo764lliiI1 != null) {
                        if (!abstractC3741ILl.mo14788llI11I()) {
                            abstractC3741ILlMo764lliiI1 = (AbstractC3741ILl) c3742il.iIlLiL(abstractC3741ILlMo764lliiI1);
                        }
                        this.f523Lilil = abstractC3741ILlMo764lliiI1;
                    }
                }
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f524LlI1;
                if (lilArr != null) {
                    int length = lilArr.length;
                    for (int i = 0; i < length; i++) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = this.f524LlI1;
                        if (lilArr2[i] == ilL1ll1) {
                            lilArr2[i] = c3742il.iIlLiL(abstractC3741ILl);
                        }
                    }
                }
            }
        }

        public IL1Iii() {
        }

        public lIiI IL1Iii(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2, ILil[] iLilArr) {
            AbstractC3741ILl abstractC3741ILl3;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2;
            AbstractC3741ILl abstractC3741ILl4;
            AbstractC3741ILl abstractC3741ILl5 = (AbstractC3741ILl) C1192l1L.this.iIi1(abstractC3741ILl);
            int length = lilArr == null ? 0 : lilArr.length;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr == null ? null : new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
            for (int i = 0; i < length; i++) {
                lilArr3[i] = C1192l1L.this.iIi1(lilArr[i]);
            }
            AbstractC3741ILl abstractC3741ILl6 = abstractC3741ILl2 == null ? null : (AbstractC3741ILl) C1192l1L.this.iIi1(abstractC3741ILl2);
            C0017IL1Iii c0017IL1Iii = new C0017IL1Iii(abstractC3741ILl5, lilArr3, abstractC3741ILl6, null);
            if (C1192l1L.this instanceof Il1iLLi.IL1Iii) {
                lilArr2 = lilArr;
                abstractC3741ILl4 = abstractC3741ILl2;
                abstractC3741ILl3 = abstractC3741ILl;
            } else {
                abstractC3741ILl3 = abstractC3741ILl5;
                lilArr2 = lilArr3;
                abstractC3741ILl4 = abstractC3741ILl6;
            }
            lIiI[] liiiArr = (lIiI[]) this.f21711IL1Iii.get(c0017IL1Iii);
            int length2 = liiiArr == null ? 0 : liiiArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                lIiI liii = liiiArr[i2];
                if (liii.llliI() == abstractC3741ILl3 && liii.f18583LL1L11 == abstractC3741ILl4 && LlIII.llI.m2505IiL(liii.mo14858ii1(), lilArr2)) {
                    if (LlIII.llI.m2505IiL(iLilArr, liii.m14856iILilI())) {
                        return liii;
                    }
                }
            }
            return null;
        }

        public void ILil(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2, lIiI liii) {
            lIiI[] liiiArr;
            AbstractC3741ILl abstractC3741ILl3 = (AbstractC3741ILl) C1192l1L.this.iIi1(abstractC3741ILl);
            int i = 0;
            int length = lilArr == null ? 0 : lilArr.length;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = lilArr == null ? null : new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
            int i2 = 0;
            while (i2 < length) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr2;
                lilArr3[i2] = C1192l1L.this.iIi1(lilArr[i2]);
                i2++;
                abstractC3741ILl3 = abstractC3741ILl3;
                lilArr2 = lilArr3;
            }
            C0017IL1Iii c0017IL1Iii = new C0017IL1Iii(abstractC3741ILl3, lilArr2, abstractC3741ILl2 != null ? (AbstractC3741ILl) C1192l1L.this.iIi1(abstractC3741ILl2) : null, C1192l1L.this.f21710Ilil);
            lIiI[] liiiArr2 = (lIiI[]) this.f21711IL1Iii.get(c0017IL1Iii);
            if (liiiArr2 == null) {
                liiiArr = new lIiI[1];
            } else {
                int length2 = liiiArr2.length;
                lIiI[] liiiArr3 = new lIiI[length2 + 1];
                System.arraycopy(liiiArr2, 0, liiiArr3, 0, length2);
                i = length2;
                liiiArr = liiiArr3;
            }
            liiiArr[i] = liii;
            this.f21711IL1Iii.put(c0017IL1Iii, liiiArr);
        }
    }

    public void I1I(int i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2;
        if (i == -1 || i >= this.f21708IL1Iii || (lilArr = this.f21709ILil) == null || (lilArr2 = lilArr[i]) == null) {
            return;
        }
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArr2) {
            if (lil instanceof LL) {
                ((LL) lil).f419lilli = null;
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l */
    public AbstractC3741ILl mo537ILl(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        return abstractC3741ILl;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m954lIiI(AbstractC3741ILl[] abstractC3741ILlArr) {
        int length = abstractC3741ILlArr == null ? 0 : abstractC3741ILlArr.length;
        if (length == 0) {
            return null;
        }
        AbstractC3741ILl abstractC3741ILl = abstractC3741ILlArr[0];
        if (abstractC3741ILl == null || length == 1) {
            return abstractC3741ILl;
        }
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : m953Ll1(abstractC3741ILl)) {
            if (lil == null) {
                break;
            }
            if (lil.LIlLi()) {
                AbstractC3741ILl[] abstractC3741ILlArrII = lil.iI();
                if (abstractC3741ILlArrII.length == length) {
                    for (int i = 0; i < length; i++) {
                        if (abstractC3741ILlArr[i] != abstractC3741ILlArrII[i]) {
                            break;
                        }
                    }
                    return lil;
                }
                continue;
            }
        }
        return IL1Iii(abstractC3741ILl, new C0018(abstractC3741ILlArr, this.f21710Ilil));
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo544lLi1LL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, ILil[][] iLilArr) {
        return lil;
    }

    /* JADX INFO: renamed from: 丨lL */
    public boolean mo546lL() {
        return false;
    }

    public void I11L() {
        this.f520IL = new l(16);
        this.f21708IL1Iii = 128;
        this.f21709ILil = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[256][];
        this.f21707I1I = new IL1Iii();
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        int i;
        if (lil == null || lil2 == null || (i = lil.f18423lilIL) == Integer.MAX_VALUE) {
            throw new IllegalStateException();
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f21709ILil[i];
        int length = lilArr.length;
        int i2 = length / 2;
        int i3 = length;
        int i4 = 0;
        do {
            if (lilArr[i2] != null) {
                i4 = i2 + 1;
            } else {
                if (i2 == i4 || (i2 > 0 && lilArr[i2 - 1] != null)) {
                    break;
                }
                i3 = i2 - 1;
            }
            i2 = (i4 + i3) / 2;
            if (i2 >= length) {
                break;
            }
        } while (i4 <= i3);
        if (i2 == length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length * 2];
            System.arraycopy(lilArr, 0, lilArr2, 0, length);
            this.f21709ILil[lil.f18423lilIL] = lilArr2;
            lilArr = lilArr2;
        }
        lilArr[i2] = lil2;
        return lil2;
    }

    public void Ilil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr;
        int i = lil.f18423lilIL;
        if (i == Integer.MAX_VALUE || (lilArr = this.f21709ILil[i]) == null) {
            throw new IllegalStateException("Type was not yet registered as expected: " + lil);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo598 = lilArr[0];
        if (lilMo598 == lil) {
            lilMo598 = lil.mo598(null);
            lilArr[0] = lilMo598;
        }
        IL1Iii(lilMo598, lil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m951IL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I i1i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr;
        int i = llLI1.f18423lilIL;
        if (i >= this.f21708IL1Iii || (lilArr = this.f21709ILil[i]) == null) {
            llLI1.f18426IIL = i1i;
            return;
        }
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArr) {
            if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) {
                ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) lil).f18426IIL = i1i;
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ILil m952IiL(AbstractC3741ILl abstractC3741ILl, boolean z) {
        ILil iLil = (ILil) this.f520IL.ILil(abstractC3741ILl);
        if (iLil == null) {
            iLil = z ? new ILil(abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18368I1IlL) : new LLil(abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18368I1IlL, this.f21710Ilil);
            this.f520IL.Ilil(abstractC3741ILl, iLil);
        }
        if (z) {
            iLil.mo566IiL();
        }
        return iLil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii mo538L11I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i) {
        if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) {
            i += lil.mo14733L11();
            lil = lil.IL1();
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIi1 = iIi1(lil);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f21709ILil[lilIIi1.f18423lilIL];
        int length = lilArr.length;
        int i2 = 0;
        while (i2 < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr[i2];
            if (lil2 == null) {
                break;
            }
            if (lil2.I1IILIIL() && !lil2.m14866i11i() && lil2.IL1() == lilIIi1 && lil2.mo14733L11() == i) {
                return (org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) lil2;
            }
            i2++;
        }
        if (i2 == length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length * 2];
            System.arraycopy(lilArr, 0, lilArr2, 0, length);
            this.f21709ILil[lilIIi1.f18423lilIL] = lilArr2;
            lilArr = lilArr2;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii(lilIIi1, i, this.f21710Ilil);
        lilArr[i2] = iL1Iii;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr3 = this.f21709ILil;
        int length2 = lilArr3.length;
        if (this.f21708IL1Iii == length2) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr4 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2 * 2][];
            this.f21709ILil = lilArr4;
            System.arraycopy(lilArr3, 0, lilArr4, 0, length2);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr5 = this.f21709ILil;
        int i3 = this.f21708IL1Iii;
        lilArr5[i3] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{iL1Iii};
        this.f21708IL1Iii = i3 + 1;
        iL1Iii.f18423lilIL = i3;
        return iL1Iii;
    }

    public IliLL1i iIlLiL(AbstractC3741ILl abstractC3741ILl, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i2) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2;
        if (abstractC3741ILl == null) {
            abstractC3741ILl = AbstractC3741ILl.f18394I;
        }
        AbstractC3741ILl abstractC3741ILl2 = (AbstractC3741ILl) iIi1(abstractC3741ILl);
        int length = lilArr == null ? 0 : lilArr.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr3 = lilArr == null ? null : new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
        for (int i3 = 0; i3 < length; i3++) {
            lilArr3[i3] = iIi1(lilArr[i3]);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIi1 = lil != null ? iIi1(lil) : null;
        boolean z = (lilIIi1 instanceof org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) || ((lilIIi1 instanceof lIiI) && !(lilIIi1 instanceof iil1));
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr4 = this.f21709ILil[z ? lilIIi1.f18423lilIL : abstractC3741ILl2.f18423lilIL];
        int length2 = lilArr4.length;
        int i4 = 0;
        while (i4 < length2) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = lilArr4[i4];
            if (lil2 == null) {
                break;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = lilIIi1;
            if (lil2.mo574LllI11() && lil2.llliI() == abstractC3741ILl2 && !lil2.m14866i11i() && lil2.mo588IlL1ll1() == i && lil2.mo585lIII() == i2 && lil2.mo576LlLLL() == lil3 && LlIII.llI.m2505IiL(lil2.mo596l(), lilArr3)) {
                return (IliLL1i) lil2;
            }
            i4++;
            lilIIi1 = lil3;
        }
        if (i4 == length2) {
            lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2 * 2];
            System.arraycopy(lilArr4, 0, lilArr2, 0, length2);
            this.f21709ILil[z ? lilIIi1.f18423lilIL : abstractC3741ILl2.f18423lilIL] = lilArr2;
        } else {
            lilArr2 = lilArr4;
        }
        IliLL1i iliLL1i = new IliLL1i(abstractC3741ILl2, i, lilIIi1, lilArr3, i2, this.f21710Ilil);
        lilArr2[i4] = iliLL1i;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr5 = this.f21709ILil;
        int length3 = lilArr5.length;
        if (this.f21708IL1Iii == length3) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr6 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length3 * 2][];
            this.f21709ILil = lilArr6;
            System.arraycopy(lilArr5, 0, lilArr6, 0, length3);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr7 = this.f21709ILil;
        int i5 = this.f21708IL1Iii;
        lilArr7[i5] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{iliLL1i};
        this.f21708IL1Iii = i5 + 1;
        iliLL1i.f18423lilIL = i5;
        return iliLL1i;
    }

    /* JADX INFO: renamed from: iI丨LLL1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] mo540iILLL1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li;
    }

    public void llliI(IlL1ll1 ilL1ll1, AbstractC3741ILl abstractC3741ILl) {
        int i = ilL1ll1.f18423lilIL;
        int i2 = abstractC3741ILl.f18423lilIL;
        if (i2 != Integer.MAX_VALUE) {
            ilL1ll1.f18423lilIL = i2;
        }
        if (i != Integer.MAX_VALUE) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f21709ILil[i];
            int length = lilArr == null ? 0 : lilArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i3];
                if (lil == null) {
                    break;
                }
                if (lil == ilL1ll1) {
                    if (abstractC3741ILl.f18423lilIL == Integer.MAX_VALUE) {
                        abstractC3741ILl.f18423lilIL = i;
                    }
                    lilArr[i3] = abstractC3741ILl;
                }
            }
        }
        if (this.f520IL.ILil(ilL1ll1) != null) {
            Object[] objArr = this.f520IL.f2071ill;
            int length2 = objArr.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (objArr[i4] == ilL1ll1) {
                    objArr[i4] = abstractC3741ILl;
                    return;
                }
            }
        }
    }

    public C1192l1L(C3742il c3742il) {
        this.f21708IL1Iii = 128;
        this.f21710Ilil = c3742il;
        this.f21708IL1Iii = 128;
    }

    public IliLL1i I11li1(AbstractC3741ILl abstractC3741ILl, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i2, ILil[] iLilArr) {
        return iIlLiL(abstractC3741ILl, i, lil, lilArr, i2);
    }

    public final iIi1 ILL(IliLL1i iliLL1i, AbstractC3741ILl abstractC3741ILl, int i, int i2, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii, int i3) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii iL1Iii2;
        IliLL1i iliLL1i2 = (IliLL1i) iIi1(iliLL1i);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f21709ILil[iliLL1i2.f18423lilIL];
        int length = lilArr.length;
        int i4 = length - 1;
        int i5 = length;
        while (i4 >= -1) {
            if (i4 == -1) {
                iL1Iii2 = iL1Iii;
            } else {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i4];
                if (lil == null) {
                    i5 = i4;
                } else if (lil.LI11()) {
                    iIi1 iii1 = (iIi1) lil;
                    iL1Iii2 = iL1Iii;
                    if (iii1.f440ii1 == iL1Iii2) {
                        if (iii1.f437ilI1ILI == abstractC3741ILl) {
                            if (iii1.f436LLllil == i) {
                                if (iii1.f21621lii1 == i2) {
                                    return iii1;
                                }
                            }
                        }
                    }
                }
                i4--;
            }
            i4 = i5;
        }
        iL1Iii2 = iL1Iii;
        if (i4 == length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length * 2];
            System.arraycopy(lilArr, 0, lilArr2, 0, length);
            this.f21709ILil[iliLL1i2.f18423lilIL] = lilArr2;
            lilArr = lilArr2;
        }
        iIi1 iii12 = new iIi1(iliLL1i, abstractC3741ILl, i, i2, iL1Iii2, i3);
        lilArr[i4] = iii12;
        return iii12;
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil ILil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3) {
        IL1Iii(lil, lil3);
        if (lil2.f18423lilIL != lil.f18423lilIL) {
            IL1Iii(lil2, lil3);
        }
        return lil3;
    }

    public lIiI Lil(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2) {
        int length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2;
        AbstractC3741ILl abstractC3741ILl3 = (AbstractC3741ILl) iIi1(abstractC3741ILl);
        if (abstractC3741ILl2 == null && (abstractC3741ILl instanceof IlL1ll1) && !(abstractC3741ILl3 instanceof IlL1ll1)) {
            abstractC3741ILl2 = abstractC3741ILl3.mo764lliiI1();
        }
        if (lilArr == null) {
            length = 0;
        } else {
            length = lilArr.length;
        }
        AbstractC3741ILl abstractC3741ILl4 = null;
        if (lilArr == null) {
            lilArr2 = null;
        } else {
            lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
        }
        for (int i = 0; i < length; i++) {
            lilArr2[i] = iIi1(lilArr[i]);
        }
        if (abstractC3741ILl2 != null) {
            abstractC3741ILl4 = (AbstractC3741ILl) iIi1(abstractC3741ILl2);
        }
        lIiI liiiIL1Iii = this.f21707I1I.IL1Iii(abstractC3741ILl3, lilArr2, abstractC3741ILl4, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill);
        if (liiiIL1Iii != null) {
            return liiiIL1Iii;
        }
        lIiI liii = new lIiI(abstractC3741ILl3, lilArr2, abstractC3741ILl4, this.f21710Ilil);
        IL1Iii(abstractC3741ILl3, liii);
        this.f21707I1I.ILil(abstractC3741ILl, lilArr, abstractC3741ILl2, liii);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr3 = this.f21709ILil;
        int length2 = lilArr3.length;
        if (this.f21708IL1Iii == length2) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr4 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2 * 2][];
            this.f21709ILil = lilArr4;
            System.arraycopy(lilArr3, 0, lilArr4, 0, length2);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr5 = this.f21709ILil;
        int i2 = this.f21708IL1Iii;
        lilArr5[i2] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{liii};
        this.f21708IL1Iii = i2 + 1;
        liii.f18423lilIL = i2;
        return liii;
    }

    public lIiI LlLI1(AbstractC3741ILl abstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, AbstractC3741ILl abstractC3741ILl2, ILil[] iLilArr) {
        return Lil(abstractC3741ILl, lilArr, abstractC3741ILl2);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] m953Ll1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return this.f21709ILil[iIi1(lil).f18423lilIL];
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iIi1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        IlL1ll1 ilL1ll1;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = null;
        if (lil.mo837iLI()) {
            ilL1ll1 = (IlL1ll1) lil;
            AbstractC3741ILl abstractC3741ILl = ilL1ll1.f478IIL;
            if (abstractC3741ILl != null) {
                lil = abstractC3741ILl;
            }
        } else {
            ilL1ll1 = null;
        }
        try {
            int i = lil.f18423lilIL;
            if (i == Integer.MAX_VALUE) {
                if (!lil.m14866i11i()) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr = this.f21709ILil;
                    int length = lilArr.length;
                    if (this.f21708IL1Iii == length) {
                        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length * 2][];
                        this.f21709ILil = lilArr2;
                        System.arraycopy(lilArr, 0, lilArr2, 0, length);
                    }
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr3 = this.f21709ILil;
                    int i2 = this.f21708IL1Iii;
                    this.f21708IL1Iii = i2 + 1;
                    lil.f18423lilIL = i2;
                    lilArr3[i2] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[4];
                } else {
                    throw new IllegalStateException();
                }
            } else {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr4 = this.f21709ILil[i];
                if (lilArr4 != null) {
                    lil2 = lilArr4[0];
                }
                if (lil.m14866i11i() && lil2 == null) {
                    throw new IllegalStateException();
                }
                if (lil2 != null) {
                    if (ilL1ll1 != null && ilL1ll1.f18423lilIL == Integer.MAX_VALUE) {
                        ilL1ll1.f18423lilIL = lil.f18423lilIL;
                    }
                    return lil2;
                }
                this.f21709ILil[lil.f18423lilIL] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[4];
            }
            if (ilL1ll1 != null && ilL1ll1.f18423lilIL == Integer.MAX_VALUE) {
                ilL1ll1.f18423lilIL = lil.f18423lilIL;
            }
            this.f21709ILil[lil.f18423lilIL][0] = lil;
            return lil;
        } catch (Throwable th) {
            if (ilL1ll1 != null && ilL1ll1.f18423lilIL == Integer.MAX_VALUE) {
                ilL1ll1.f18423lilIL = lil.f18423lilIL;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: lI丨lii */
    public iil1 mo542lIlii(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, ILil[] iLilArr) {
        return mo543llL1ii(abstractC3741ILl, abstractC3741ILl2);
    }

    /* JADX INFO: renamed from: ll丨L1ii */
    public iil1 mo543llL1ii(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2) {
        AbstractC3741ILl abstractC3741ILl3;
        if (!abstractC3741ILl.m14772LI1l() && abstractC3741ILl2 != null) {
            abstractC3741ILl2 = (AbstractC3741ILl) abstractC3741ILl2.m14868l1L();
        }
        AbstractC3741ILl abstractC3741ILl4 = (AbstractC3741ILl) iIi1(abstractC3741ILl);
        if (abstractC3741ILl2 == null) {
            abstractC3741ILl3 = null;
        } else {
            abstractC3741ILl3 = (AbstractC3741ILl) iIi1(abstractC3741ILl2);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = this.f21709ILil[abstractC3741ILl4.f18423lilIL];
        int length = lilArr.length;
        int i = 0;
        while (i < length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilArr[i];
            if (lil == null) {
                break;
            }
            if (lil.m14851IL11L() && lil.llliI() == abstractC3741ILl4 && !lil.m14866i11i() && lil.mo764lliiI1() == abstractC3741ILl3) {
                return (iil1) lil;
            }
            i++;
        }
        if (i == length) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length * 2];
            System.arraycopy(lilArr, 0, lilArr2, 0, length);
            this.f21709ILil[abstractC3741ILl4.f18423lilIL] = lilArr2;
            lilArr = lilArr2;
        }
        iil1 iil1Var = new iil1(abstractC3741ILl4, abstractC3741ILl3, this.f21710Ilil);
        lilArr[i] = iil1Var;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr3 = this.f21709ILil;
        int length2 = lilArr3.length;
        if (this.f21708IL1Iii == length2) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr4 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length2 * 2][];
            this.f21709ILil = lilArr4;
            System.arraycopy(lilArr3, 0, lilArr4, 0, length2);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[][] lilArr5 = this.f21709ILil;
        int i2 = this.f21708IL1Iii;
        lilArr5[i2] = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{iil1Var};
        this.f21708IL1Iii = i2 + 1;
        iil1Var.f18423lilIL = i2;
        return iil1Var;
    }

    /* JADX INFO: renamed from: 丨il */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii mo545il(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, ILil[] iLilArr) {
        return mo538L11I(lil, i);
    }
}
