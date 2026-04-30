package p2841;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: 丨丨丨1.Lii1i丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Lii1ii extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final iILLl f34227ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20608Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LllL f20609il;

    static {
        iILLl iilll = new iILLl(Lii1ii.class, "type", LllL.class, true, true);
        f34227ILL = iilll;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(Lii1ii.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        f20608Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17413I(int i) {
        return f20608Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public LllL m17414LlLiLL() {
        if (this.f20609il == null) {
            synchronized (this) {
                try {
                    if (this.f20609il == null) {
                        m17316l1IIi1();
                        LIIlL lIIlLM17255lIII = this.f34162IL1Iii.m17255lIII(LIIlL.f20564Ll1);
                        this.f20609il = lIIlLM17255lIII;
                        m17324LLlI1(lIIlLM17255lIII, f34227ILL);
                    }
                } finally {
                }
            }
        }
        return this.f20609il;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17415iiIIi11(LllL lllL) {
        if (lllL == null) {
            throw new IllegalArgumentException();
        }
        LllL lllL2 = this.f20609il;
        iILLl iilll = f34227ILL;
        m17310L1l(lllL2, lllL, iilll);
        this.f20609il = lllL;
        m17323(lllL2, lllL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 57;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f34227ILL) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17414LlLiLL();
        }
        m17415iiIIi11((LllL) abstractC3824IiL);
        return null;
    }

    public Lii1ii(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20609il = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17414LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17413I(i);
    }
}
