package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LIIIiI extends IlILI {

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20561Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final List f20562lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34187ILL;

    static {
        iILLl iilll = new iILLl(LIIIiI.class, "expression", I.class, true, true);
        f20561Ll1 = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(LIIIiI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20562lIiI = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17369LlLiLL(int i) {
        return f20562lIiI;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17370I(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34187ILL;
        iILLl iilll = f20561Ll1;
        m17310L1l(i2, i, iilll);
        this.f34187ILL = i;
        m17323(i2, i, iilll);
    }

    public I iI() {
        if (this.f34187ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34187ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34187ILL = il11ll;
                        m17324LLlI1(il11ll, f20561Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f34187ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 53;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20561Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17370I((I) abstractC3824IiL);
        return null;
    }

    public LIIIiI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34187ILL = null;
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
        return m17369LlLiLL(i);
    }
}
