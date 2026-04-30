package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l1ILIl extends IlILI {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final List f34345I11li1;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34346Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34347LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final iILLl f34348iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final List f34349iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final L1l f20770lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final iILLl f20771llL1ii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final List f20772lL;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34350ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public LlLLL f20773ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LlLLL f20774Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20775lIiI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17690iiIIi11(int i) {
        return (i == 2 || i == 3) ? f34349iIlLiL : (i == 4 || i == 8) ? f34345I11li1 : f20772lL;
    }

    static {
        L1l l1l = new L1l(l1ILIl.class, "resources", lILi1lLl.class, true);
        f34346Lil = l1l;
        L1l l1l2 = new L1l(l1ILIl.class, "resources", I.class, true);
        f34347LlLI1 = l1l2;
        iILLl iilll = new iILLl(l1ILIl.class, "body", LlLLL.class, true, true);
        f20771llL1ii = iilll;
        L1l l1l3 = new L1l(l1ILIl.class, "catchClauses", llI.class, true);
        f20770lIlii = l1l3;
        iILLl iilll2 = new iILLl(l1ILIl.class, "finally", LlLLL.class, false, true);
        f34348iIi1 = iilll2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(l1ILIl.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l3, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34349iIlLiL = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(5);
        AbstractC3824IiL.ILL(l1ILIl.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l3, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        f34345I11li1 = AbstractC3824IiL.m17295IIi(arrayList2);
        ArrayList arrayList3 = new ArrayList(5);
        AbstractC3824IiL.ILL(l1ILIl.class, arrayList3);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList3);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList3);
        AbstractC3824IiL.m17297lLi1LL(l1l3, arrayList3);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList3);
        f20772lL = AbstractC3824IiL.m17295IIi(arrayList3);
    }

    public void I1(LlLLL llLLL) {
        if (llLLL == null) {
            throw new IllegalArgumentException();
        }
        LlLLL llLLL2 = this.f20774Ll1;
        iILLl iilll = f20771llL1ii;
        m17310L1l(llLLL2, llLLL, iilll);
        this.f20774Ll1 = llLLL;
        m17323(llLLL2, llLLL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return (l1l == f34346Lil || l1l == f34347LlLI1) ? m17693iILilI() : l1l == f20770lIlii ? iI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public LlLLL m17691I() {
        return this.f20773ILl;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public LlLLL m17692LlLiLL() {
        if (this.f20774Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20774Ll1 == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20774Ll1 = llLLL;
                        m17324LLlI1(llLLL, f20771llL1ii);
                    }
                } finally {
                }
            }
        }
        return this.f20774Ll1;
    }

    public List iI() {
        return this.f20775lIiI;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public List m17693iILilI() {
        if (this.f34350ILL == null) {
            i1();
        }
        return this.f34350ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 54;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17694i11i(LlLLL llLLL) {
        LlLLL llLLL2 = this.f20773ILl;
        iILLl iilll = f34348iIi1;
        m17310L1l(llLLL2, llLLL, iilll);
        this.f20773ILl = llLLL;
        m17323(llLLL2, llLLL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20771llL1ii) {
            if (z) {
                return m17692LlLiLL();
            }
            I1((LlLLL) abstractC3824IiL);
            return null;
        }
        if (iilll != f34348iIi1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17691I();
        }
        m17694i11i((LlLLL) abstractC3824IiL);
        return null;
    }

    public l1ILIl(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34350ILL = null;
        this.f20774Ll1 = null;
        this.f20775lIiI = new AbstractC3824IiL.IL1Iii(f20770lIlii);
        this.f20773ILl = null;
        int i = iL1Iii.f34137IL1Iii;
        if (i >= 9) {
            this.f34350ILL = new AbstractC3824IiL.IL1Iii(f34347LlLI1);
        } else if (i >= 4) {
            this.f34350ILL = new AbstractC3824IiL.IL1Iii(f34346Lil);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 4) {
                Ilil(abstractC3828Ll1, this.f34350ILL);
            }
            m17303IL(abstractC3828Ll1, m17692LlLiLL());
            Ilil(abstractC3828Ll1, this.f20775lIiI);
            m17303IL(abstractC3828Ll1, m17691I());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17690iiIIi11(i);
    }
}
