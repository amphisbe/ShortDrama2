package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.ii丨丨LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iiLL extends IlILI {

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20714Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final List f20715lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34302ILL;

    static {
        iILLl iilll = new iILLl(iiLL.class, "expression", I.class, false, true);
        f20714Ll1 = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(iiLL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20715lIiI = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17634LlLiLL(int i) {
        return f20715lIiI;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17635I(I i) {
        I i2 = this.f34302ILL;
        iILLl iilll = f20714Ll1;
        m17310L1l(i2, i, iilll);
        this.f34302ILL = i;
        m17323(i2, i, iilll);
    }

    public I iI() {
        return this.f34302ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 41;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20714Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17635I((I) abstractC3824IiL);
        return null;
    }

    public iiLL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34302ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, iI());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17634LlLiLL(i);
    }
}
