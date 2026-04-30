package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IIiI extends IlILI {

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20472Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final List f20473lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public iL11ll f34133ILL;

    static {
        iILLl iilll = new iILLl(IIiI.class, "label", iL11ll.class, false, false);
        f20472Ll1 = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(IIiI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20473lIiI = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17231LlLiLL(int i) {
        return f20473lIiI;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17232I(iL11ll il11ll) {
        iL11ll il11ll2 = this.f34133ILL;
        iILLl iilll = f20472Ll1;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f34133ILL = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    public iL11ll iI() {
        return this.f34133ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 18;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20472Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17232I((iL11ll) abstractC3824IiL);
        return null;
    }

    public IIiI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34133ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17231LlLiLL(i);
    }
}
