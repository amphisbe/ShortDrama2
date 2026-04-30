package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.丨iI丨Ii丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIIi1 extends AbstractC3824IiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20887ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34432Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34433LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20888lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20889llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34434ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I11IIi f20890Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C1iIl f20891il;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17775iiIIi11(int i) {
        return i == 2 ? f34433LlLI1 : f20889llL1ii;
    }

    static {
        iILLl iilll = new iILLl(iIIi1.class, "javadoc", C1iIl.class, false, false);
        f20888lIiI = iilll;
        L1l l1l = new L1l(iIIi1.class, "annotations", AbstractC3826Lil.class, true);
        f20887ILl = l1l;
        iILLl iilll2 = new iILLl(iIIi1.class, "name", I11IIi.class, true, false);
        f34432Lil = iilll2;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(iIIi1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34433LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(iIIi1.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList2);
        f20889llL1ii = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public void I1(I11IIi i11IIi) {
        if (i11IIi == null) {
            throw new IllegalArgumentException();
        }
        I11IIi i11IIi2 = this.f20890Ll1;
        iILLl iilll = f34432Lil;
        m17310L1l(i11IIi2, i11IIi, iilll);
        this.f20890Ll1 = i11IIi;
        m17323(i11IIi2, i11IIi, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20887ILl ? iI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public I11IIi m17776I() {
        if (this.f20890Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20890Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20890Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34432Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20890Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public C1iIl m17777LlLiLL() {
        if (this.f34434ILL == null) {
            iIilII1();
        }
        return this.f20891il;
    }

    public List iI() {
        if (this.f34434ILL == null) {
            iIilII1();
        }
        return this.f34434ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17778iILilI(C1iIl c1iIl) {
        if (this.f34434ILL == null) {
            iIilII1();
        }
        C1iIl c1iIl2 = this.f20891il;
        iILLl iilll = f20888lIiI;
        m17310L1l(c1iIl2, c1iIl, iilll);
        this.f20891il = c1iIl;
        m17323(c1iIl2, c1iIl, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 35;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20888lIiI) {
            if (z) {
                return m17777LlLiLL();
            }
            m17778iILilI((C1iIl) abstractC3824IiL);
            return null;
        }
        if (iilll != f34432Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17776I();
        }
        I1((I11IIi) abstractC3824IiL);
        return null;
    }

    public iIIi1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20891il = null;
        this.f34434ILL = null;
        this.f20890Ll1 = null;
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f34434ILL = new AbstractC3824IiL.IL1Iii(f20887ILl);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                m17303IL(abstractC3828Ll1, m17777LlLiLL());
                Ilil(abstractC3828Ll1, this.f34434ILL);
            }
            m17303IL(abstractC3828Ll1, m17776I());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17775iiIIi11(i);
    }
}
