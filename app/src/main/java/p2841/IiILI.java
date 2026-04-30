package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.I丨丨iILI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IiILI extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20529ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34165Lil;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20530lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34166ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20531Ll1;

    static {
        iILLl iilll = new iILLl(IiILI.class, "expression", I.class, true, true);
        f20530lIiI = iilll;
        L1l l1l = new L1l(IiILI.class, "statements", IlILI.class, true);
        f20529ILl = l1l;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(IiILI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f34165Lil = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17327LlLiLL(int i) {
        return f34165Lil;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20529ILl ? m17329iiIIi11() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17328I(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34166ILL;
        iILLl iilll = f20530lIiI;
        m17310L1l(i2, i, iilll);
        this.f34166ILL = i;
        m17323(i2, i, iilll);
    }

    public I iI() {
        if (this.f34166ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34166ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34166ILL = il11ll;
                        m17324LLlI1(il11ll, f20530lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34166ILL;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public List m17329iiIIi11() {
        return this.f20531Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 50;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20530lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17328I((I) abstractC3824IiL);
        return null;
    }

    public IiILI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34166ILL = null;
        this.f20531Ll1 = new AbstractC3824IiL.IL1Iii(f20529ILl);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            Ilil(abstractC3828Ll1, this.f20531Ll1);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17327LlLiLL(i);
    }
}
