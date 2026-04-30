package p2841;

import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class LL1IL extends AbstractC3824IiL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f34207ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20585Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C1iIl f20586il;

    /* JADX INFO: renamed from: I丨 */
    public abstract iILLl mo17347I();

    /* JADX INFO: renamed from: iI丨Li丨lI */
    public abstract L1l mo17349iILilI();

    /* JADX INFO: renamed from: 丨i1丨1i */
    public abstract LilI mo17351i11i();

    public static final L1l I1(Class cls) {
        return new L1l(cls, "modifiers", lIIiIlL.class, true);
    }

    public static final LilI L1iI1(Class cls) {
        return new LilI(cls, "modifiers", Integer.TYPE, true);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final iILLl m17390iiIIi11(Class cls) {
        return new iILLl(cls, "javadoc", C1iIl.class, false, false);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int m17391LlLiLL() {
        if (this.f20585Ll1 == null) {
            return this.f34207ILL;
        }
        int iIL1Iii = 0;
        for (Object obj : l1Lll()) {
            if (obj instanceof IIi1II) {
                iIL1Iii |= ((IIi1II) obj).iI().IL1Iii();
            }
        }
        return iIL1Iii;
    }

    public C1iIl iI() {
        return this.f20586il;
    }

    public List l1Lll() {
        if (this.f20585Ll1 == null) {
            iIilII1();
        }
        return this.f20585Ll1;
    }

    public final void lL(int i) {
        if (this.f20585Ll1 != null) {
            m17312iI1iI();
        }
        LilI lilIMo17351i11i = mo17351i11i();
        m17321iILLl(lilIMo17351i11i);
        this.f34207ILL = i;
        llI(lilIMo17351i11i);
    }

    public LL1IL(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20586il = null;
        this.f34207ILL = 0;
        this.f20585Ll1 = null;
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f20585Ll1 = new AbstractC3824IiL.IL1Iii(mo17349iILilI());
        }
    }

    public void I1IILIIL(C1iIl c1iIl) {
        iILLl iilllMo17347I = mo17347I();
        C1iIl c1iIl2 = this.f20586il;
        m17310L1l(c1iIl2, c1iIl, iilllMo17347I);
        this.f20586il = c1iIl;
        m17323(c1iIl2, c1iIl, iilllMo17347I);
    }
}
