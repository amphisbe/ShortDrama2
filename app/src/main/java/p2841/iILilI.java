package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.iI丨Li丨lI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILilI extends IlILI {

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final iILLl f20692Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final List f20693lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34289ILL;

    static {
        iILLl iilll = new iILLl(iILilI.class, "expression", I.class, true, true);
        f20692Ll1 = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(iILilI.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20693lIiI = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17617LlLiLL(int i) {
        return f20693lIiI;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17618I(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34289ILL;
        iILLl iilll = f20692Ll1;
        m17310L1l(i2, i, iilll);
        this.f34289ILL = i;
        m17323(i2, i, iilll);
    }

    public I iI() {
        if (this.f34289ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34289ILL == null) {
                        m17316l1IIi1();
                        C3830iLiLI c3830iLiLI = new C3830iLiLI(this.f34162IL1Iii);
                        this.f34289ILL = c3830iLiLI;
                        m17324LLlI1(c3830iLiLI, f20692Ll1);
                    }
                } finally {
                }
            }
        }
        return this.f34289ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 21;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20692Ll1) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return iI();
        }
        m17618I((I) abstractC3824IiL);
        return null;
    }

    public iILilI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34289ILL = null;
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
        return m17617LlLiLL(i);
    }
}
