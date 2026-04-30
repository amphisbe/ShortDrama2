package p2841;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: 丨丨丨1.丨IlL1ll1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IlL1ll1 extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20867ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final LilI f20868Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20869lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34418ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii f20870il;

    /* JADX INFO: renamed from: 丨丨丨1.丨IlL1ll1$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final IL1Iii f34419I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final IL1Iii f34420ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final Map f20871IL;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f34421IL1Iii;

        static {
            IL1Iii iL1Iii = new IL1Iii("++");
            f34420ILil = iL1Iii;
            IL1Iii iL1Iii2 = new IL1Iii("--");
            f34419I1I = iL1Iii2;
            f20871IL = new HashMap(20);
            IL1Iii[] iL1IiiArr = {iL1Iii, iL1Iii2};
            for (int i = 0; i < 2; i++) {
                f20871IL.put(iL1IiiArr[i].toString(), iL1IiiArr[i]);
            }
        }

        public String toString() {
            return this.f34421IL1Iii;
        }

        public IL1Iii(String str) {
            this.f34421IL1Iii = str;
        }
    }

    static {
        LilI lilI = new LilI(IlL1ll1.class, "operator", IL1Iii.class, true);
        f20868Ll1 = lilI;
        iILLl iilll = new iILLl(IlL1ll1.class, "operand", I.class, true, true);
        f20869lIiI = iilll;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(IlL1ll1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20867ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17760iiIIi11(int i) {
        return f20867ILl;
    }

    public void I1(IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            throw new IllegalArgumentException();
        }
        LilI lilI = f20868Ll1;
        m17321iILLl(lilI);
        this.f20870il = iL1Iii;
        llI(lilI);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IL1Iii m17761I() {
        return this.f20870il;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17762LlLiLL() {
        if (this.f34418ILL == null) {
            synchronized (this) {
                try {
                    if (this.f34418ILL == null) {
                        m17316l1IIi1();
                        iL11ll il11ll = new iL11ll(this.f34162IL1Iii);
                        this.f34418ILL = il11ll;
                        m17324LLlI1(il11ll, f20869lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f34418ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f20868Ll1) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return m17761I();
        }
        I1((IL1Iii) obj);
        return null;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17763iILilI(I i) {
        if (i == null) {
            throw new IllegalArgumentException();
        }
        I i2 = this.f34418ILL;
        iILLl iilll = f20869lIiI;
        m17310L1l(i2, i, iilll);
        this.f34418ILL = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 37;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20869lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17762LlLiLL();
        }
        m17763iILilI((I) abstractC3824IiL);
        return null;
    }

    public IlL1ll1(p2841.IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20870il = IL1Iii.f34420ILil;
        this.f34418ILL = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17762LlLiLL());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17760iiIIi11(i);
    }
}
