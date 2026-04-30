package p2841;

import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.l1L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C3836l1L extends IlILI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final iILLl f20776ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final L1l f34351Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final L1l f34352LlLI1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final List f20777lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final List f20778llL1ii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public I f34353ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20779Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20780lIiI;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static List m17695I(int i) {
        return i == 2 ? f20778llL1ii : f20777lIlii;
    }

    static {
        iILLl iilll = new iILLl(C3836l1L.class, "expression", I.class, false, true);
        f20776ILl = iilll;
        L1l l1l = new L1l(C3836l1L.class, "typeArguments", LllL.class, false);
        f34351Lil = l1l;
        L1l l1l2 = new L1l(C3836l1L.class, TJAdUnitConstants.String.ARGUMENTS, I.class, true);
        f34352LlLI1 = l1l2;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C3836l1L.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList);
        f20778llL1ii = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(4);
        AbstractC3824IiL.ILL(C3836l1L.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(iilll, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l2, arrayList2);
        f20777lIlii = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f34352LlLI1 ? iI() : l1l == f34351Lil ? m17697iILilI() : super.I11L(l1l);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I m17696LlLiLL() {
        return this.f34353ILL;
    }

    public List iI() {
        return this.f20780lIiI;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public List m17697iILilI() {
        if (this.f20779Ll1 == null) {
            iIilII1();
        }
        return this.f20779Ll1;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17698iiIIi11(I i) {
        I i2 = this.f34353ILL;
        iILLl iilll = f20776ILl;
        m17310L1l(i2, i, iilll);
        this.f34353ILL = i;
        m17323(i2, i, iilll);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 46;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: 丨l丨 */
    public final AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        if (iilll != f20776ILl) {
            return super.mo17206l(iilll, z, abstractC3824IiL);
        }
        if (z) {
            return m17696LlLiLL();
        }
        m17698iiIIi11((I) abstractC3824IiL);
        return null;
    }

    public C3836l1L(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34353ILL = null;
        this.f20779Ll1 = null;
        this.f20780lIiI = new AbstractC3824IiL.IL1Iii(f34352LlLI1);
        if (iL1Iii.f34137IL1Iii >= 3) {
            this.f20779Ll1 = new AbstractC3824IiL.IL1Iii(f34351Lil);
        }
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            m17303IL(abstractC3828Ll1, m17696LlLiLL());
            if (this.f34162IL1Iii.f34137IL1Iii >= 3) {
                Ilil(abstractC3828Ll1, this.f20779Ll1);
            }
            Ilil(abstractC3828Ll1, this.f20780lIiI);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17695I(i);
    }
}
