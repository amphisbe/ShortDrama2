package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.丨L1l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3843L1l extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20875ILl;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20876lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f34424ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I f20877Ll1;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17765I(int i) {
        return m17766iiIIi11(i, false);
    }

    static {
        iILLl iilll = new iILLl(C3843L1l.class, "expression", I.class, true, false);
        f20876lIiI = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(C3843L1l.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20875ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17766iiIIi11(int i, boolean z) {
        if (i == 13 && z) {
            return f20875ILl;
        }
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 101;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20876lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17768iILilI((I) abstractC3824IiL);
        return null;
    }

    public C3843L1l(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34424ILL = false;
        this.f20877Ll1 = null;
        LLL();
        m17306LIl();
    }

    public void I1(boolean z) {
        LLL();
        this.f34424ILL = z;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this) && this.f34162IL1Iii.f34137IL1Iii >= 13) {
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    public final List LL1IL(int i, boolean z) {
        return m17766iiIIi11(i, z);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean m17767LlLiLL() {
        LLL();
        return this.f34424ILL;
    }

    public I iI() {
        LLL();
        return this.f20877Ll1;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17768iILilI(I i) {
        LLL();
        I i2 = this.f20877Ll1;
        iILLl iilll = f20876lIiI;
        m17310L1l(i2, i, iilll);
        this.f20877Ll1 = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17765I(i);
    }
}
