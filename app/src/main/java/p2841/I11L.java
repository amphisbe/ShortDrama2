package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I11L extends LllL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20442ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34107Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34108LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20443Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20444lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34109ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LllL f20445il;

    public I11L(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20445il = null;
        this.f34109ILL = null;
        if (iL1Iii.f34137IL1Iii >= 8) {
            this.f34109ILL = new AbstractC3824IiL.IL1Iii(f20442ILl);
            L1iI1().add(this.f34162IL1Iii.iIi1());
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static List m17201i11LL(int i) {
        return (i == 2 || i == 3 || i == 4) ? f34107Lil : f34108LlLI1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int mo17205llL1ii() {
        return 5;
    }

    static {
        iILLl iilll = new iILLl(I11L.class, "componentType", LllL.class, true, true);
        f20443Ll1 = iilll;
        iILLl iilll2 = new iILLl(I11L.class, "elementType", LllL.class, true, true);
        f20444lIiI = iilll2;
        L1l l1l = new L1l(I11L.class, "dimensions", ILLIi.class, true);
        f20442ILl = l1l;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(I11L.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f34107Lil = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(3);
        AbstractC3824IiL.ILL(I11L.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        f34108LlLI1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20442ILl ? L1iI1() : super.I11L(l1l);
    }

    public LllL I1IILIIL() {
        if (this.f34162IL1Iii.IL1Iii() >= 8) {
            return ill1LI1l(f20444lIiI);
        }
        LllL lllLLL = lL();
        while (lllLLL.iI()) {
            lllLLL = ((I11L) lllLLL).lL();
        }
        return lllLLL;
    }

    public List L1iI1() {
        if (this.f34109ILL == null) {
            m17314ili11();
        }
        return this.f34109ILL;
    }

    public final LllL ill1LI1l(iILLl iilll) {
        if (this.f20445il == null) {
            synchronized (this) {
                try {
                    if (this.f20445il == null) {
                        m17316l1IIi1();
                        iIli1 iili1 = new iIli1(this.f34162IL1Iii);
                        this.f20445il = iili1;
                        m17324LLlI1(iili1, iilll);
                    }
                } finally {
                }
            }
        }
        return this.f20445il;
    }

    public int l1Lll() {
        if (this.f34162IL1Iii.IL1Iii() >= 8) {
            return L1iI1().size();
        }
        int i = 1;
        for (LllL lllLLL = lL(); lllLLL.iI(); lllLLL = ((I11L) lllLLL).lL()) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final void m17203lIIiIlL(LllL lllL, iILLl iilll) {
        LllL lllL2 = this.f20445il;
        m17310L1l(lllL2, lllL, iilll);
        this.f20445il = lllL;
        m17323(lllL2, lllL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20443Ll1) {
            if (z) {
                return lL();
            }
            m17202iIl1il((LllL) abstractC3824IiL);
            return null;
        }
        if (iilll != f20444lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return I1IILIIL();
        }
        LI11((LllL) abstractC3824IiL);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii < 8) {
                m17303IL(abstractC3828Ll1, lL());
            } else {
                m17303IL(abstractC3828Ll1, I1IILIIL());
                Ilil(abstractC3828Ll1, this.f34109ILL);
            }
        }
        abstractC3828Ll1.endVisit(this);
    }

    public void LI11(LllL lllL) {
        m17314ili11();
        if (lllL != null && !(lllL instanceof I11L)) {
            m17203lIIiIlL(lllL, f20444lIiI);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m17202iIl1il(LllL lllL) {
        m17299I1L11L();
        if (lllL != null) {
            m17203lIIiIlL(lllL, f20443Ll1);
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final List mo17204lIII(int i) {
        return m17201i11LL(i);
    }

    public LllL lL() {
        m17299I1L11L();
        return ill1LI1l(f20443Ll1);
    }

    public I11L(IL1Iii iL1Iii, int i) {
        super(iL1Iii);
        this.f20445il = null;
        this.f34109ILL = null;
        m17314ili11();
        this.f34109ILL = new AbstractC3824IiL.IL1Iii(f20442ILl);
        for (int i2 = 0; i2 < i; i2++) {
            L1iI1().add(this.f34162IL1Iii.iIi1());
        }
    }
}
