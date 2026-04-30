package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class llliI extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20822ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34385Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20823lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34386ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I f20824Ll1;

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 6;
    }

    static {
        iILLl iilll = new iILLl(llliI.class, "expression", I.class, true, true);
        f20823lIiI = iilll;
        iILLl iilll2 = new iILLl(llliI.class, "message", I.class, false, true);
        f20822ILl = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(llliI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34385Lil = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17733I(int i) {
        return f34385Lil;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17734LlLiLL() {
        return this.f20824Ll1;
    }

    public I iI() {
        if (this.f34386ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34386ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34386ILL = il11ll;
                        m17324LLlI1(il11ll, f20823lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34386ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17735iILilI(I i) {
        I i2 = this.f20824Ll1;
        iILLl iilll = f20822ILl;
        m17310L1l(i2, i, iilll);
        this.f20824Ll1 = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17736iiIIi11(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34386ILL;
        iILLl iilll = f20823lIiI;
        m17310L1l(i2, i, iilll);
        this.f34386ILL = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20823lIiI) {
            if (z) {
                return iI();
            }
            m17736iiIIi11((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20822ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17734LlLiLL();
        }
        m17735iILilI((I) abstractC3824IiL);
        return null;
    }

    public llliI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34386ILL = null;
        this.f20824Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            m17303IL(abstractC3828Ll1, m17734LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17733I(i);
    }
}
