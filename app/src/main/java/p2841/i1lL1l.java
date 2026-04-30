package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.i丨1lL1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i1lL1l extends AbstractC3823ILl {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20750ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34328Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34329LlLI1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20751lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20752llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f34330ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LllL f20753Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public iL11ll f20754lIiI;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static List m17671i11LL(int i) {
        return (i == 2 || i == 3 || i == 4) ? f20752llL1ii : f20751lIlii;
    }

    static {
        iILLl iilll = new iILLl(i1lL1l.class, "qualifier", LllL.class, true, true);
        f20750ILl = iilll;
        L1l l1lI1IILIIL = AbstractC3823ILl.I1IILIIL(i1lL1l.class);
        f34328Lil = l1lI1IILIIL;
        iILLl iilll2 = new iILLl(i1lL1l.class, "name", iL11ll.class, true, false);
        f34329LlLI1 = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(i1lL1l.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20752llL1ii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(i1lL1l.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1lI1IILIIL, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        f20751lIlii = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34328Lil ? L1iI1() : super.I11L(l1l);
    }

    public void LI11(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20753Ll1;
        iILLl iilll = f20750ILl;
        m17310L1l(lllL2, lllL, iilll);
        this.f20753Ll1 = lllL;
        m17323(lllL2, lllL, iilll);
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m17672iIl1il(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20754lIiI;
        iILLl iilll = f34329LlLI1;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20754lIiI = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    public iL11ll ill1LI1l() {
        if (this.f20754lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20754lIiI == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20754lIiI = il11ll;
                        m17324LLlI1(il11ll, f34329LlLI1);
                    }
                } finally {
                }
            }
        }
        return this.f20754lIiI;
    }

    @Override // p2841.AbstractC3823ILl
    public final L1l l1Lll() {
        return f34328Lil;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public LllL m17673lIIiIlL() {
        if (this.f20753Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20753Ll1 == null) {
                        m17316l1IIi1();
                        iIli1 iili1 = new iIli1(this.f34162IL1Iii);
                        this.f20753Ll1 = iili1;
                        m17324LLlI1(iili1, f20750ILl);
                    }
                } finally {
                }
            }
        }
        return this.f20753Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 75;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20750ILl) {
            if (z) {
                return m17673lIIiIlL();
            }
            LI11((LllL) abstractC3824IiL);
            return null;
        }
        if (iilll != f34329LlLI1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return ill1LI1l();
        }
        m17672iIl1il((iL11ll) abstractC3824IiL);
        return null;
    }

    public i1lL1l(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20753Ll1 = null;
        this.f20754lIiI = null;
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17673lIIiIlL());
            if (this.f34162IL1Iii.f34137IL1Iii >= 8) {
                Ilil(abstractC3828Ll1, this.f20492il);
            }
            m17303IL(abstractC3828Ll1, ill1LI1l());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17671i11LL(i);
    }
}
