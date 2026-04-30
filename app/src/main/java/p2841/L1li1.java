package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class L1li1 extends AbstractC3824IiL {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34177Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34178LlLI1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final L1l f34179iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final List f34180iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final iILLl f20545lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final LilI f20546llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34181ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20547ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f20548Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public I11IIi f20549lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C1iIl f20550il;

    static {
        iILLl iilll = new iILLl(L1li1.class, "javadoc", C1iIl.class, false, false);
        f34177Lil = iilll;
        L1l l1l = new L1l(L1li1.class, "annotations", AbstractC3826Lil.class, false);
        f34178LlLI1 = l1l;
        LilI lilI = new LilI(L1li1.class, "open", Boolean.TYPE, true);
        f20546llL1ii = lilI;
        iILLl iilll2 = new iILLl(L1li1.class, "name", I11IIi.class, true, false);
        f20545lIlii = iilll2;
        L1l l1l2 = new L1l(L1li1.class, "moduleDirectives", IL11L.class, false);
        f34179iIi1 = l1l2;
        ArrayList arrayList = new ArrayList(6);
        AbstractC3824IiL.ILL(L1li1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f34180iIlLiL = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static List I1(int i) {
        return f34180iIlLiL;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34178LlLI1 ? iI() : l1l == f34179iIi1 ? m17354iILilI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public I11IIi m17352I() {
        if (this.f20549lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20549lIiI == null) {
                        m17316l1IIi1();
                        C3842L c3842lLL1IL = this.f34162IL1Iii.LL1IL(new iL11ll(this.f34162IL1Iii), new iL11ll(this.f34162IL1Iii));
                        this.f20549lIiI = c3842lLL1IL;
                        m17324LLlI1(c3842lLL1IL, f20545lIlii);
                    }
                } finally {
                }
            }
        }
        return this.f20549lIiI;
    }

    public void L1iI1(C1iIl c1iIl) {
        iILLl iilll = f34177Lil;
        C1iIl c1iIl2 = this.f20550il;
        m17310L1l(c1iIl2, c1iIl, iilll);
        this.f20550il = c1iIl;
        m17323(c1iIl2, c1iIl, iilll);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public C1iIl m17353LlLiLL() {
        return this.f20550il;
    }

    public List iI() {
        return this.f34181ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public List m17354iILilI() {
        return this.f20547ILl;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean m17355iiIIi11() {
        return this.f20548Ll1;
    }

    public void l1Lll(boolean z) {
        LilI lilI = f20546llL1ii;
        m17321iILLl(lilI);
        this.f20548Ll1 = z;
        llI(lilI);
    }

    public void lL(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f20549lIiI;
        iILLl iilll = f20545lIlii;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20549lIiI = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI != f20546llL1ii) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return m17355iiIIi11();
        }
        l1Lll(z2);
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo17205llL1ii() {
        return 93;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public LI11 m17356i11i() {
        return this.f34162IL1Iii.m17258lLi1LL().mo17469lIiI(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34177Lil) {
            if (z) {
                return m17353LlLiLL();
            }
            L1iI1((C1iIl) abstractC3824IiL);
            return null;
        }
        if (iilll != f20545lIlii) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17352I();
        }
        lL((I11IIi) abstractC3824IiL);
        return null;
    }

    public L1li1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20550il = null;
        this.f34181ILL = new AbstractC3824IiL.IL1Iii(f34178LlLI1);
        this.f20548Ll1 = false;
        this.f20549lIiI = null;
        this.f20547ILl = new AbstractC3824IiL.IL1Iii(f34179iIi1);
        m17320li11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17353LlLiLL());
            Ilil(abstractC3828Ll1, this.f34181ILL);
            m17303IL(abstractC3828Ll1, m17352I());
            Ilil(abstractC3828Ll1, this.f20547ILl);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return I1(i);
    }
}
