package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.丨丨Ii丨L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3850IiL extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20928ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34460Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20929lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34461ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LlLLL f20930Ll1;

    static {
        iILLl iilll = new iILLl(C3850IiL.class, "expression", I.class, true, true);
        f20929lIiI = iilll;
        iILLl iilll2 = new iILLl(C3850IiL.class, "body", LlLLL.class, true, true);
        f20928ILl = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C3850IiL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34460Lil = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17804I(int i) {
        return f34460Lil;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17805LlLiLL() {
        if (this.f34461ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34461ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34461ILL = il11ll;
                        m17324LLlI1(il11ll, f20929lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34461ILL;
    }

    public LlLLL iI() {
        if (this.f20930Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20930Ll1 == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20930Ll1 = llLLL;
                        m17324LLlI1(llLLL, f20928ILl);
                    }
                } finally {
                }
            }
        }
        return this.f20930Ll1;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17806iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34461ILL;
        iILLl iilll = f20929lIiI;
        m17310L1l(i2, i, iilll);
        this.f34461ILL = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17807iiIIi11(LlLLL llLLL) {
        if (llLLL == null) {
            throw new IllegalArgumentException();
        }
        LlLLL llLLL2 = this.f20930Ll1;
        iILLl iilll = f20928ILl;
        m17310L1l(llLLL2, llLLL, iilll);
        this.f20930Ll1 = llLLL;
        m17323(llLLL2, llLLL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 51;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20929lIiI) {
            if (z) {
                return m17805LlLiLL();
            }
            m17806iILilI((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20928ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17807iiIIi11((LlLLL) abstractC3824IiL);
        return null;
    }

    public C3850IiL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34461ILL = null;
        this.f20930Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17805LlLiLL());
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17804I(i);
    }
}
