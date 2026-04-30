package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class L11 extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20535ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34168Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34169LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20536lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34170ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I f20537Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I f20538il;

    static {
        iILLl iilll = new iILLl(L11.class, "expression", I.class, true, true);
        f20536lIiI = iilll;
        iILLl iilll2 = new iILLl(L11.class, "thenExpression", I.class, true, true);
        f20535ILl = iilll2;
        iILLl iilll3 = new iILLl(L11.class, "elseExpression", I.class, true, true);
        f34168Lil = iilll3;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(L11.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll3, arrayList);
        f34169LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17338iILilI(int i) {
        return f34169LlLI1;
    }

    public void I1(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20537Ll1;
        iILLl iilll = f34168Lil;
        m17310L1l(i2, i, iilll);
        this.f20537Ll1 = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public I m17339I() {
        if (this.f20538il == null) {
            synchronized (this) {
                try {
                    if (this.f20538il == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20538il = il11ll;
                        m17324LLlI1(il11ll, f20536lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f20538il;
    }

    public void L1iI1(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34170ILL;
        iILLl iilll = f20535ILl;
        m17310L1l(i2, i, iilll);
        this.f34170ILL = i;
        m17323(i2, i, iilll);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17340LlLiLL() {
        if (this.f20537Ll1 == null) {
            synchronized (this) {
                try {
                    if (this.f20537Ll1 == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20537Ll1 = il11ll;
                        m17324LLlI1(il11ll, f34168Lil);
                    }
                } finally {
                }
            }
        }
        return this.f20537Ll1;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public I m17341iiIIi11() {
        if (this.f34170ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34170ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34170ILL = il11ll;
                        m17324LLlI1(il11ll, f20535ILl);
                    }
                } finally {
                }
            }
        }
        return this.f34170ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 16;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17342i11i(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f20538il;
        iILLl iilll = f20536lIiI;
        m17310L1l(i2, i, iilll);
        this.f20538il = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20536lIiI) {
            if (z) {
                return m17339I();
            }
            m17342i11i((I) abstractC3824IiL);
            return null;
        }
        if (iilll == f20535ILl) {
            if (z) {
                return m17341iiIIi11();
            }
            L1iI1((I) abstractC3824IiL);
            return null;
        }
        if (iilll != f34168Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17340LlLiLL();
        }
        I1((I) abstractC3824IiL);
        return null;
    }

    public L11(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20538il = null;
        this.f34170ILL = null;
        this.f20537Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17339I());
            m17303IL(abstractC3828Ll1, m17341iiIIi11());
            m17303IL(abstractC3828Ll1, m17340LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17338iILilI(i);
    }
}
