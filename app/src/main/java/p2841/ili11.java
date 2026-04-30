package p2841;

import com.google.android.gms.ads.mediation.MediationConfiguration;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.ili丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ili11 extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20724ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34310Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final iILLl f34311LlLI1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20725llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public C3835l11 f34312ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I f20726Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IlILI f20727lIiI;

    static {
        iILLl iilll = new iILLl(ili11.class, MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, C3835l11.class, true, true);
        f20724ILl = iilll;
        iILLl iilll2 = new iILLl(ili11.class, "expression", I.class, true, true);
        f34310Lil = iilll2;
        iILLl iilll3 = new iILLl(ili11.class, "body", IlILI.class, true, true);
        f34311LlLI1 = iilll3;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(ili11.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll3, arrayList);
        f20725llL1ii = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17646iiIIi11(int i) {
        return f20725llL1ii;
    }

    public void I1(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20726Ll1;
        iILLl iilll = f34310Lil;
        m17310L1l(i2, i, iilll);
        this.f20726Ll1 = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public C3835l11 m17647I() {
        if (this.f34312ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34312ILL == null) {
                        m17316l1IIi1();
                        C3835l11 c3835l11M17265 = this.f34162IL1Iii.m17265();
                        this.f34312ILL = c3835l11M17265;
                        m17324LLlI1(c3835l11M17265, f20724ILl);
                    }
                } finally {
                }
            }
        }
        return this.f34312ILL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17648LlLiLL() {
        if (this.f20726Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20726Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20726Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34310Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20726Ll1;
    }

    public IlILI iI() {
        if (this.f20727lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20727lIiI == null) {
                        m17316l1IIi1();
                        LlLLL llLLL = new LlLLL(this.f34162IL1Iii);
                        this.f20727lIiI = llLLL;
                        m17324LLlI1(llLLL, f34311LlLI1);
                    }
                } finally {
                }
            }
        }
        return this.f20727lIiI;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17649iILilI(IlILI ilILI) {
        if (ilILI == null) {
            throw new IllegalArgumentException();
        }
        IlILI ilILI2 = this.f20727lIiI;
        iILLl iilll = f34311LlLI1;
        m17310L1l(ilILI2, ilILI, iilll);
        this.f20727lIiI = ilILI;
        m17323(ilILI2, ilILI, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 70;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17650i11i(C3835l11 c3835l11) {
        if (c3835l11 == null) {
            throw new IllegalArgumentException();
        }
        C3835l11 c3835l112 = this.f34312ILL;
        iILLl iilll = f20724ILl;
        m17310L1l(c3835l112, c3835l11, iilll);
        this.f34312ILL = c3835l11;
        m17323(c3835l112, c3835l11, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20724ILl) {
            if (z) {
                return m17647I();
            }
            m17650i11i((C3835l11) abstractC3824IiL);
            return null;
        }
        if (iilll == f34310Lil) {
            if (z) {
                return m17648LlLiLL();
            }
            I1((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f34311LlLI1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17649iILilI((IlILI) abstractC3824IiL);
        return null;
    }

    public ili11(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34312ILL = null;
        this.f20726Ll1 = null;
        this.f20727lIiI = null;
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17647I());
            m17303IL(abstractC3828Ll1, m17648LlLiLL());
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17646iiIIi11(i);
    }
}
