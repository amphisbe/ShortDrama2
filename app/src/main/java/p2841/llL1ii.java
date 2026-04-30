package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class llL1ii extends lIiI {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34387Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34388LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final List f34389iIi1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final L1l f20825lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final iILLl f20826llL1ii;

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: 丨i1丨1i */
    public final LilI mo17351i11i() {
        return null;
    }

    static {
        iILLl iilllM17390iiIIi11 = LL1IL.m17390iiIIi11(llL1ii.class);
        f34387Lil = iilllM17390iiIIi11;
        L1l l1lI1 = LL1IL.I1(llL1ii.class);
        f34388LlLI1 = l1lI1;
        iILLl iilllLiL1 = lIiI.LiL1(llL1ii.class);
        f20826llL1ii = iilllLiL1;
        L1l l1lM17716i11LL = lIiI.m17716i11LL(llL1ii.class);
        f20825lIlii = l1lM17716i11LL;
        ArrayList arrayList = new ArrayList(5);
        AbstractC3824IiL.ILL(llL1ii.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17390iiIIi11, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lI1, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllLiL1, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1lM17716i11LL, arrayList);
        f34389iIi1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static List m17737iI1LI(int i) {
        return f34389iIi1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34388LlLI1 ? l1Lll() : l1l == f20825lIlii ? ill1LI1l() : super.I11L(l1l);
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: I丨 */
    public final iILLl mo17347I() {
        return f34387Lil;
    }

    @Override // p2841.lIiI
    public final iILLl LI11() {
        return f20826llL1ii;
    }

    @Override // p2841.lIiI
    public LiL1 Liil1L1l() {
        return this.f34162IL1Iii.m17258lLi1LL().mo17461ILl(this);
    }

    @Override // p2841.lIiI
    /* JADX INFO: renamed from: iIl1il丨 */
    public final L1l mo17444iIl1il() {
        return f20825lIlii;
    }

    @Override // p2841.LL1IL
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public final L1l mo17349iILilI() {
        return f34388LlLI1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 81;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34387Lil) {
            if (z) {
                return iI();
            }
            I1IILIIL((C1iIl) abstractC3824IiL);
            return null;
        }
        if (iilll != f20826llL1ii) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17718lIIiIlL();
        }
        m17717i1I1I1l((iL11ll) abstractC3824IiL);
        return null;
    }

    public llL1ii(IL1Iii iL1Iii) {
        super(iL1Iii);
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            Ilil(abstractC3828Ll1, this.f20585Ll1);
            m17303IL(abstractC3828Ll1, m17718lIIiIlL());
            Ilil(abstractC3828Ll1, this.f20799ILl);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17737iI1LI(i);
    }
}
