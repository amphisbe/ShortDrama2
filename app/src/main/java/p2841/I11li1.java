package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class I11li1 extends I {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20446ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final iILLl f34110Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34111LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final iILLl f20447lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34112ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public C3847lL f20448Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I11L f20449il;

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 3;
    }

    static {
        iILLl iilll = new iILLl(I11li1.class, "type", I11L.class, true, false);
        f20447lIiI = iilll;
        L1l l1l = new L1l(I11li1.class, "dimensions", I.class, true);
        f20446ILl = l1l;
        iILLl iilll2 = new iILLl(I11li1.class, "initializer", C3847lL.class, false, true);
        f34110Lil = iilll2;
        ArrayList arrayList = new ArrayList(4);
        AbstractC3824IiL.ILL(I11li1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll2, arrayList);
        f34111LlLI1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17207iILilI(int i) {
        return f34111LlLI1;
    }

    public void I1(C3847lL c3847lL) {
        C3847lL c3847lL2 = this.f20448Ll1;
        iILLl iilll = f34110Lil;
        m17310L1l(c3847lL2, c3847lL, iilll);
        this.f20448Ll1 = c3847lL;
        m17323(c3847lL2, c3847lL, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20446ILl ? m17209LlLiLL() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public C3847lL m17208I() {
        return this.f20448Ll1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List m17209LlLiLL() {
        return this.f34112ILL;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public I11L m17210iiIIi11() {
        if (this.f20449il == null) {
            synchronized (this) {
                try {
                    if (this.f20449il == null) {
                        m17316l1IIi1();
                        IL1Iii iL1Iii = this.f34162IL1Iii;
                        I11L i11lLil = iL1Iii.Lil(iL1Iii.m17255lIII(LIIlL.f20564Ll1));
                        this.f20449il = i11lLil;
                        m17324LLlI1(i11lLil, f20447lIiI);
                    }
                } finally {
                }
            }
        }
        return this.f20449il;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17211i11i(I11L i11l) {
        if (i11l == null) {
            throw new IllegalArgumentException();
        }
        I11L i11l2 = this.f20449il;
        iILLl iilll = f20447lIiI;
        m17310L1l(i11l2, i11l, iilll);
        this.f20449il = i11l;
        m17323(i11l2, i11l, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll == f34110Lil) {
            if (z) {
                return m17208I();
            }
            I1((C3847lL) abstractC3824IiL);
            return null;
        }
        if (iilll != f20447lIiI) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17210iiIIi11();
        }
        m17211i11i((I11L) abstractC3824IiL);
        return null;
    }

    public I11li1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20449il = null;
        this.f34112ILL = new AbstractC3824IiL.IL1Iii(f20446ILl);
        this.f20448Ll1 = null;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17210iiIIi11());
            Ilil(abstractC3828Ll1, this.f34112ILL);
            m17303IL(abstractC3828Ll1, m17208I());
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17207iILilI(i);
    }
}
