package p2841;

import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class lIiI extends LL1IL {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20799ILl;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public iL11ll f20800lIiI;

    public abstract iILLl LI11();

    public abstract LiL1 Liil1L1l();

    /* JADX INFO: renamed from: iIl1il丨 */
    public abstract L1l mo17444iIl1il();

    public static final iILLl LiL1(Class cls) {
        return new iILLl(cls, "name", iL11ll.class, true, false);
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static final L1l m17716i11LL(Class cls) {
        return new L1l(cls, "bodyDeclarations", LL1IL.class, true);
    }

    public List ill1LI1l() {
        return this.f20799ILl;
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m17717i1I1I1l(iL11ll il11ll) {
        if (il11ll == null) {
            throw new IllegalArgumentException();
        }
        iILLl iilllLI11 = LI11();
        iL11ll il11ll2 = this.f20800lIiI;
        m17310L1l(il11ll2, il11ll, iilllLI11);
        this.f20800lIiI = il11ll;
        m17323(il11ll2, il11ll, iilllLI11);
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public iL11ll m17718lIIiIlL() {
        if (this.f20800lIiI == null) {
            synchronized (this) {
                try {
                    if (this.f20800lIiI == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f20800lIiI = il11ll;
                        m17324LLlI1(il11ll, LI11());
                    }
                } finally {
                }
            }
        }
        return this.f20800lIiI;
    }

    public lIiI(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20800lIiI = null;
        this.f20799ILl = new AbstractC3824IiL.IL1Iii(mo17444iIl1il());
    }

    public final LiL1 LL() {
        return Liil1L1l();
    }
}
