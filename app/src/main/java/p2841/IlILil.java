package p2841;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.IlIL丨il, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IlILil extends AbstractC3824IiL implements ill1LI1l {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final List f20498ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final LilI f20499Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l f20500lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public AbstractC3824IiL.IL1Iii f34147ILL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f20501il;

    static {
        LilI lilI = new LilI(IlILil.class, "tagName", String.class, false);
        f20499Ll1 = lilI;
        L1l l1l = new L1l(IlILil.class, "fragments", ill1LI1l.class, true);
        f20500lIiI = l1l;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(IlILil.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f20498ILl = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17277iiIIi11(int i) {
        return f20498ILl;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20500lIiI ? iI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String m17279LlLiLL() {
        return this.f20501il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f20499Ll1) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return m17279LlLiLL();
        }
        m17280iILilI((String) obj);
        return null;
    }

    public List iI() {
        return this.f34147ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17280iILilI(String str) {
        LilI lilI = f20499Ll1;
        m17321iILLl(lilI);
        this.f20501il = str;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 65;
    }

    public IlILil(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20501il = null;
        this.f34147ILL = new AbstractC3824IiL.IL1Iii(f20500lIiI);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f34147ILL);
        }
        abstractC3828Ll1.endVisit(this);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m17278I() {
        return m17318lIlii() instanceof IlILil;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17277iiIIi11(i);
    }
}
