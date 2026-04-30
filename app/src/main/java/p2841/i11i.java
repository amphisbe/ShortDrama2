package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.丨i1丨1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i11i extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20880ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20881Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20882lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public iL11ll f34429ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I f20883il;

    static {
        iILLl iilll = new iILLl(i11i.class, "expression", I.class, true, true);
        f20881Ll1 = iilll;
        iILLl iilll2 = new iILLl(i11i.class, "name", iL11ll.class, true, false);
        f20882lIiI = iilll2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(i11i.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f20880ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17769iiIIi11(int i) {
        return f20880ILl;
    }

    public void I1(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iL11ll il11ll2 = this.f34429ILL;
        iILLl iilll = f20882lIiI;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f34429ILL = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public iL11ll m17770I() {
        if (this.f34429ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34429ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34429ILL = il11ll;
                        m17324LLlI1(il11ll, f20882lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34429ILL;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17771LlLiLL() {
        if (this.f20883il == null) {
            synchronized (this) {
                try {
                    if (this.f20883il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20883il = il11ll;
                        m17324LLlI1(il11ll, f20881Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f20883il;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17772iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20883il;
        iILLl iilll = f20881Ll1;
        m17310L1l(i2, i, iilll);
        this.f20883il = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 22;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20881Ll1) {
            if (z) {
                return m17771LlLiLL();
            }
            m17772iILilI((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f20882lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17770I();
        }
        I1((iL11ll) abstractC3824IiL);
        return null;
    }

    public i11i(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20883il = null;
        this.f34429ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17771LlLiLL());
            m17303IL(abstractC3828Ll1, m17770I());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17769iiIIi11(i);
    }
}
