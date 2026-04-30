package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.丨丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C38491 extends AbstractC3823ILl {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20924ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final LilI f34457Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34458LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20925lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20926llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public LllL f34459ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f20927Ll1;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static List m17801i11LL(int i) {
        return (i == 2 || i == 3 || i == 4) ? f34458LlLI1 : f20926llL1ii;
    }

    static {
        L1l l1lI1IILIIL = AbstractC3823ILl.I1IILIIL(C38491.class);
        f20925lIiI = l1lI1IILIIL;
        iILLl iilll = new iILLl(C38491.class, "bound", LllL.class, false, true);
        f20924ILl = iilll;
        LilI lilI = new LilI(C38491.class, "upperBound", Boolean.TYPE, true);
        f34457Lil = lilI;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C38491.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f34458LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(C38491.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1lI1IILIIL, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList2);
        f20926llL1ii = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20925lIiI ? L1iI1() : super.I11L(l1l);
    }

    public void LiL1(boolean z) {
        LilI lilI = f34457Lil;
        m17321iILLl(lilI);
        this.f20927Ll1 = z;
        llI(lilI);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m17802iIl1il(LllL lllL) {
        LllL lllL2 = this.f34459ILL;
        iILLl iilll = f20924ILl;
        m17310L1l(lllL2, lllL, iilll);
        this.f34459ILL = lllL;
        m17323(lllL2, lllL, iilll);
    }

    public LllL ill1LI1l() {
        return this.f34459ILL;
    }

    @Override // p2841.AbstractC3823ILl
    public final L1l l1Lll() {
        return f20925lIiI;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean m17803lIIiIlL() {
        return this.f20927Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI != f34457Lil) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return m17803lIIiIlL();
        }
        LiL1(z2);
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 76;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20924ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return ill1LI1l();
        }
        m17802iIl1il((LllL) abstractC3824IiL);
        return null;
    }

    public C38491(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34459ILL = null;
        this.f20927Ll1 = true;
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 8) {
                Ilil(abstractC3828Ll1, this.f20492il);
            }
            m17303IL(abstractC3828Ll1, ill1LI1l());
        }
        abstractC3828Ll1.endVisit(this);
    }

    public void LI11(LllL lllL, boolean z) {
        m17802iIl1il(lllL);
        LiL1(z);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17801i11LL(i);
    }
}
