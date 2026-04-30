package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.i丨ILiiLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iILiiLl extends LL1IL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20755ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final LilI f34331Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34332LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34333iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20756lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final iILLl f20757llL1ii;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public LlLLL f20758lIiI;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static List m17674lIIiIlL(int i) {
        return i == 2 ? f20756lIlii : f34333iIi1;
    }

    static {
        iILLl iilllM17390iiIIi11 = LL1IL.m17390iiIIi11(iILiiLl.class);
        f20755ILl = iilllM17390iiIIi11;
        LilI lilIL1iI1 = LL1IL.L1iI1(iILiiLl.class);
        f34331Lil = lilIL1iI1;
        L1l l1lI1 = LL1IL.I1(iILiiLl.class);
        f34332LlLI1 = l1lI1;
        iILLl iilll = new iILLl(iILiiLl.class, "body", LlLLL.class, true, true);
        f20757llL1ii = iilll;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(iILiiLl.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17390iiIIi11, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilIL1iI1, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20756lIlii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(iILiiLl.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilllM17390iiIIi11, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1lI1, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        f34333iIi1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34332LlLI1 ? l1Lll() : super.I11L(l1l);
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: I丨 */
    public final iILLl mo17347I() {
        return f20755ILl;
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public final L1l mo17349iILilI() {
        return f34332LlLI1;
    }

    public LlLLL ill1LI1l() {
        if (this.f20758lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20758lIiI == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20758lIiI = llLLL;
                        m17324LLlI1(llLLL, f20757llL1ii);
                    }
                } finally {
                }
            }
        }
        return this.f20758lIiI;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 28;
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: 丨i1丨1i */
    public final LilI mo17351i11i() {
        return f34331Lil;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m17675i11LL(LlLLL llLLL) {
        if (llLLL == null) {
            throw new IllegalArgumentException();
        }
        LlLLL llLLL2 = this.f20758lIiI;
        iILLl iilll = f20757llL1ii;
        m17310L1l(llLLL2, llLLL, iilll);
        this.f20758lIiI = llLLL;
        m17323(llLLL2, llLLL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20755ILl) {
            if (z) {
                return iI();
            }
            I1IILIIL((C1iIl) abstractC3824IiL);
            return null;
        }
        if (iilll != f20757llL1ii) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return ill1LI1l();
        }
        m17675i11LL((LlLLL) abstractC3824IiL);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public final int mo173251(LilI lilI, boolean z, int i) {
        if (lilI != f34331Lil) {
            return super.mo173251(lilI, z, i);
        }
        if (z) {
            return m17391LlLiLL();
        }
        lL(i);
        return 0;
    }

    public iILiiLl(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20758lIiI = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f20585Ll1);
            }
            m17303IL(abstractC3828Ll1, ill1LI1l());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17674lIIiIlL(i);
    }
}
