package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IliI extends AbstractC3826Lil {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20504ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20505Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20506lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34151ILL;

    static {
        iILLl iilllM17416iiIIi11 = AbstractC3826Lil.m17416iiIIi11(IliI.class);
        f20505Ll1 = iilllM17416iiIIi11;
        iILLl iilll = new iILLl(IliI.class, "value", I.class, true, true);
        f20506lIiI = iilll;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(IliI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilllM17416iiIIi11, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20504ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List L1iI1(int i) {
        return f20504ILl;
    }

    @Override // p2841.AbstractC3826Lil
    /* JADX INFO: renamed from: I丨 */
    public final iILLl mo17234I() {
        return f20505Ll1;
    }

    public void lL(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34151ILL;
        iILLl iilll = f20506lIiI;
        m17310L1l(i2, i, iilll);
        this.f34151ILL = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 79;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public I m17284i11i() {
        if (this.f34151ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34151ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34151ILL = il11ll;
                        m17324LLlI1(il11ll, f20506lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34151ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20505Ll1) {
            if (z) {
                return m17417LlLiLL();
            }
            I1((I11IIi) abstractC3824IiL);
            return null;
        }
        if (iilll != f20506lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17284i11i();
        }
        lL((I) abstractC3824IiL);
        return null;
    }

    public IliI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34151ILL = null;
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17417LlLiLL());
            m17303IL(abstractC3828Ll1, m17284i11i());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return L1iI1(i);
    }
}
