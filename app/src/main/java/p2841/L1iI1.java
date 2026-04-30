package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class L1iI1 extends LL1IL {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final List f34172I11li1;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34173Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final LilI f34174LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final L1l f34175iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final List f34176iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final iILLl f20541lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final L1l f20542llL1ii;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20543ILl;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public LllL f20544lIiI;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static List m17346i11LL(int i) {
        return i == 2 ? f34176iIlLiL : f34172I11li1;
    }

    static {
        iILLl iilllM17390iiIIi11 = LL1IL.m17390iiIIi11(L1iI1.class);
        f34173Lil = iilllM17390iiIIi11;
        LilI lilIL1iI1 = LL1IL.L1iI1(L1iI1.class);
        f34174LlLI1 = lilIL1iI1;
        L1l l1lI1 = LL1IL.I1(L1iI1.class);
        f20542llL1ii = l1lI1;
        iILLl iilll = new iILLl(L1iI1.class, "type", LllL.class, true, false);
        f20541lIlii = iilll;
        L1l l1l = new L1l(L1iI1.class, "fragments", lIiILl1.class, true);
        f34175iIi1 = l1l;
        ArrayList arrayList = new ArrayList(5);
        AbstractC3824IiL.ILL(L1iI1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17390iiIIi11, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilIL1iI1, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f34176iIlLiL = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(5);
        AbstractC3824IiL.ILL(L1iI1.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilllM17390iiIIi11, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1lI1, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        f34172I11li1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20542llL1ii ? l1Lll() : l1l == f34175iIi1 ? ill1LI1l() : super.I11L(l1l);
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final iILLl mo17347I() {
        return f34173Lil;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m17348iIl1il(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20544lIiI;
        iILLl iilll = f20541lIlii;
        m17310L1l(lllL2, lllL, iilll);
        this.f20544lIiI = lllL;
        m17323(lllL2, lllL, iilll);
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final L1l mo17349iILilI() {
        return f20542llL1ii;
    }

    public List ill1LI1l() {
        return this.f20543ILl;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public LllL m17350lIIiIlL() {
        if (this.f20544lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20544lIiI == null) {
                        m17316l1IIi1();
                        LIIlL lIIlLM17255lIII = this.f34162IL1Iii.m17255lIII(LIIlL.f20564Ll1);
                        this.f20544lIiI = lIIlLM17255lIII;
                        m17324LLlI1(lIIlLM17255lIII, f20541lIlii);
                    }
                } finally {
                }
            }
        }
        return this.f20544lIiI;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 23;
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final LilI mo17351i11i() {
        return f34174LlLI1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34173Lil) {
            if (z) {
                return iI();
            }
            I1IILIIL((C1iIl) abstractC3824IiL);
            return null;
        }
        if (iilll != f20541lIlii) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17350lIIiIlL();
        }
        m17348iIl1il((LllL) abstractC3824IiL);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public final int mo173251(LilI lilI, boolean z, int i) {
        if (lilI != f34174LlLI1) {
            return super.mo173251(lilI, z, i);
        }
        if (z) {
            return m17391LlLiLL();
        }
        lL(i);
        return 0;
    }

    public L1iI1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20544lIiI = null;
        this.f20543ILl = new AbstractC3824IiL.IL1Iii(f34175iIi1);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f20585Ll1);
            }
            m17303IL(abstractC3828Ll1, m17350lIIiIlL());
            Ilil(abstractC3828Ll1, this.f20543ILl);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17346i11LL(i);
    }
}
