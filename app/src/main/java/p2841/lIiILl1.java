package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.lIiILl丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lIiILl1 extends L11LlL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20796ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final LilI f34366Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34367LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34368iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20797lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final iILLl f20798llL1ii;

    static {
        iILLl iilllM17330lIIiIlL = L11LlL.m17330lIIiIlL(lIiILl1.class);
        f20796ILl = iilllM17330lIIiIlL;
        LilI lilILL = L11LlL.lL(lIiILl1.class);
        f34366Lil = lilILL;
        L1l l1lM17331i11i = L11LlL.m17331i11i(lIiILl1.class);
        f34367LlLI1 = l1lM17331i11i;
        iILLl iilllI1IILIIL = L11LlL.I1IILIIL(lIiILl1.class);
        f20798llL1ii = iilllI1IILIIL;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(lIiILl1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17330lIIiIlL, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilILL, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllI1IILIIL, arrayList);
        f20797lIlii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(lIiILl1.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilllM17330lIIiIlL, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1lM17331i11i, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilllI1IILIIL, arrayList2);
        f34368iIi1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public static List LL(int i) {
        return i >= 8 ? f34368iIi1 : f20797lIlii;
    }

    @Override // p2841.L11LlL
    public final L1l I1() {
        return f34367LlLI1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34367LlLI1 ? iI() : super.I11L(l1l);
    }

    @Override // p2841.L11LlL
    public final LilI L1iI1() {
        return f34366Lil;
    }

    @Override // p2841.L11LlL
    public final iILLl ill1LI1l() {
        return f20796ILl;
    }

    @Override // p2841.L11LlL
    public final iILLl l1Lll() {
        return f20798llL1ii;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 59;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20796ILl) {
            if (z) {
                return m17335iILilI();
            }
            Liil1L1l((iL11ll) abstractC3824IiL);
            return null;
        }
        if (iilll != f20798llL1ii) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17336iiIIi11();
        }
        LiL1((I) abstractC3824IiL);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public final int mo173251(LilI lilI, boolean z, int i) {
        if (lilI != f34366Lil) {
            return super.mo173251(lilI, z, i);
        }
        if (z) {
            return m17333LlLiLL();
        }
        m17337i11LL(i);
        return 0;
    }

    public lIiILl1(IL1Iii iL1Iii) {
        super(iL1Iii);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17335iILilI());
            if (this.f34162IL1Iii.f34137IL1Iii >= 8) {
                Ilil(abstractC3828Ll1, this.f20532Ll1);
            }
            m17303IL(abstractC3828Ll1, m17336iiIIi11());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return LL(i);
    }
}
