package p2841;

import com.smartdigimkt.x.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class llI extends AbstractC3824IiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20818ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20819Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20820lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public C3835l11 f34384ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LlLLL f20821il;

    static {
        iILLl iilll = new iILLl(llI.class, g.A, C3835l11.class, true, true);
        f20819Ll1 = iilll;
        iILLl iilll2 = new iILLl(llI.class, "body", LlLLL.class, true, true);
        f20820lIiI = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(llI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20818ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17729I(int i) {
        return f20818ILl;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public C3835l11 m17730LlLiLL() {
        if (this.f34384ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34384ILL == null) {
                        m17316l1IIi1();
                        C3835l11 c3835l11 = new C3835l11(this.f34162IL1Iii);
                        this.f34384ILL = c3835l11;
                        m17324LLlI1(c3835l11, f20819Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f34384ILL;
    }

    public LlLLL iI() {
        if (this.f20821il == null) {
            synchronized (this) {
                try {
                    if (this.f20821il == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20821il = llLLL;
                        m17324LLlI1(llLLL, f20820lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f20821il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17731iILilI(C3835l11 c3835l11) {
        if (c3835l11 == null) {
            throw new IllegalArgumentException();
        }
        C3835l11 c3835l112 = this.f34384ILL;
        iILLl iilll = f20819Ll1;
        m17310L1l(c3835l112, c3835l11, iilll);
        this.f34384ILL = c3835l11;
        m17323(c3835l112, c3835l11, iilll);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17732iiIIi11(LlLLL llLLL) {
        if (llLLL == null) {
            throw new IllegalArgumentException();
        }
        LlLLL llLLL2 = this.f20821il;
        iILLl iilll = f20820lIiI;
        m17310L1l(llLLL2, llLLL, iilll);
        this.f20821il = llLLL;
        m17323(llLLL2, llLLL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 12;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20819Ll1) {
            if (z) {
                return m17730LlLiLL();
            }
            m17731iILilI((C3835l11) abstractC3824IiL);
            return null;
        }
        if (iilll != f20820lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17732iiIIi11((LlLLL) abstractC3824IiL);
        return null;
    }

    public llI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20821il = null;
        this.f34384ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17730LlLiLL());
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17729I(i);
    }
}
