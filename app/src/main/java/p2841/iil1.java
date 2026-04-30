package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.iil1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iil1 extends AbstractC3824IiL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20706ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20707Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20708lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34300ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public iL11ll f20709il;

    static {
        iILLl iilll = new iILLl(iil1.class, "name", iL11ll.class, true, false);
        f20707Ll1 = iilll;
        iILLl iilll2 = new iILLl(iil1.class, "value", I.class, true, true);
        f20708lIiI = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(iil1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20706ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17627I(int i) {
        return f20706ILl;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17628LlLiLL() {
        if (this.f34300ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34300ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34300ILL = il11ll;
                        m17324LLlI1(il11ll, f20708lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34300ILL;
    }

    public iL11ll iI() {
        if (this.f20709il == null) {
            synchronized (this) {
                try {
                    if (this.f20709il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20709il = il11ll;
                        m17324LLlI1(il11ll, f20707Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f20709il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17629iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34300ILL;
        iILLl iilll = f20708lIiI;
        m17310L1l(i2, i, iilll);
        this.f34300ILL = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17630iiIIi11(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f20709il;
        iILLl iilll = f20707Ll1;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20709il = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 80;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20707Ll1) {
            if (z) {
                return iI();
            }
            m17630iiIIi11((iL11ll) abstractC3824IiL);
            return null;
        }
        if (iilll != f20708lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17628LlLiLL();
        }
        m17629iILilI((I) abstractC3824IiL);
        return null;
    }

    public iil1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20709il = null;
        this.f34300ILL = null;
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
            m17303IL(abstractC3828Ll1, m17628LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17627I(i);
    }
}
