package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1 extends AbstractC3826Lil {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20474ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20475Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20476lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34134ILL;

    static {
        iILLl iilllM17416iiIIi11 = AbstractC3826Lil.m17416iiIIi11(IL1.class);
        f20475Ll1 = iilllM17416iiIIi11;
        L1l l1l = new L1l(IL1.class, "values", iil1.class, true);
        f20476lIiI = l1l;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(IL1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17416iiIIi11, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20474ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static List m17233i11i(int i) {
        return f20474ILl;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20476lIiI ? L1iI1() : super.I11L(l1l);
    }

    @Override // p2841.AbstractC3826Lil
    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final iILLl mo17234I() {
        return f20475Ll1;
    }

    public List L1iI1() {
        return this.f34134ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 77;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20475Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17417LlLiLL();
        }
        I1((I11IIi) abstractC3824IiL);
        return null;
    }

    public IL1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34134ILL = new AbstractC3824IiL.IL1Iii(f20476lIiI);
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17417LlLiLL());
            Ilil(abstractC3828Ll1, this.f34134ILL);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17233i11i(i);
    }
}
