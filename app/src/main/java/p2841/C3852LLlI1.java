package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3852LLlI1 extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20941ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34471Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34472LlLI1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f34473ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public iL11ll f20942Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public I f20943lIiI;

    static {
        iILLl iilll = new iILLl(C3852LLlI1.class, "label", iL11ll.class, false, false);
        f20941ILl = iilll;
        f34471Lil = new iILLl(C3852LLlI1.class, "expression", I.class, false, false);
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(C3852LLlI1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f34472LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17815I(int i) {
        return f34472LlLI1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public iL11ll m17816LlLiLL() {
        return this.f20942Ll1;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17817iILilI(iL11ll il11ll) {
        iL11ll il11ll2 = this.f20942Ll1;
        iILLl iilll = f20941ILl;
        m17310L1l(il11ll2, il11ll, iilll);
        this.f20942Ll1 = il11ll;
        m17323(il11ll2, il11ll, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 10;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f20941ILl) {
            if (z) {
                return m17816LlLiLL();
            }
            m17817iILilI((iL11ll) abstractC3824IiL);
            return null;
        }
        if (iilll != f34471Lil) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17818iiIIi11((I) abstractC3824IiL);
        return null;
    }

    public C3852LLlI1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34473ILL = false;
        this.f20942Ll1 = null;
        this.f20943lIiI = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17816LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    public I iI() {
        m17319lliiI1();
        return this.f20943lIiI;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17818iiIIi11(I i) {
        m17319lliiI1();
        I i2 = this.f20943lIiI;
        iILLl iilll = f34471Lil;
        m17310L1l(i2, i, iilll);
        this.f20943lIiI = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17815I(i);
    }
}
