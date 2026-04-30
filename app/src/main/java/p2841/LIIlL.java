package p2841;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: 丨丨丨1.LIIl丨丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LIIlL extends AbstractC3823ILl {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static final LilI f34188I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final Map f34189I11li1;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final IL1Iii f20563ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final IL1Iii f34190Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final IL1Iii f34191LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final IL1Iii f20564Ll1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final IL1Iii f34192iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final IL1Iii f34193iIlLiL;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final IL1Iii f20565lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final IL1Iii f20566lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static final List f34194llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final IL1Iii f20567llL1ii;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final L1l f20568lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static final List f20569l;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public IL1Iii f34195ILL;

    /* JADX INFO: renamed from: 丨丨丨1.LIIl丨丨L$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f34196IL1Iii;

        public String toString() {
            return this.f34196IL1Iii;
        }

        public IL1Iii(String str) {
            this.f34196IL1Iii = str;
        }
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static List m17371lIIiIlL(int i) {
        return (i == 2 || i == 3 || i == 4) ? f34194llliI : f20569l;
    }

    static {
        IL1Iii iL1Iii = new IL1Iii(m.w);
        f20564Ll1 = iL1Iii;
        IL1Iii iL1Iii2 = new IL1Iii("char");
        f20565lIiI = iL1Iii2;
        IL1Iii iL1Iii3 = new IL1Iii(TypedValues.Custom.S_BOOLEAN);
        f20563ILl = iL1Iii3;
        IL1Iii iL1Iii4 = new IL1Iii("short");
        f34190Lil = iL1Iii4;
        IL1Iii iL1Iii5 = new IL1Iii("long");
        f34191LlLI1 = iL1Iii5;
        IL1Iii iL1Iii6 = new IL1Iii(TypedValues.Custom.S_FLOAT);
        f20567llL1ii = iL1Iii6;
        IL1Iii iL1Iii7 = new IL1Iii("double");
        f20566lIlii = iL1Iii7;
        IL1Iii iL1Iii8 = new IL1Iii("byte");
        f34192iIi1 = iL1Iii8;
        IL1Iii iL1Iii9 = new IL1Iii("void");
        f34193iIlLiL = iL1Iii9;
        f34189I11li1 = new HashMap(20);
        IL1Iii[] iL1IiiArr = {iL1Iii, iL1Iii8, iL1Iii2, iL1Iii3, iL1Iii4, iL1Iii5, iL1Iii6, iL1Iii7, iL1Iii9};
        for (int i = 0; i < 9; i++) {
            f34189I11li1.put(iL1IiiArr[i].toString(), iL1IiiArr[i]);
        }
        L1l l1lI1IILIIL = AbstractC3823ILl.I1IILIIL(LIIlL.class);
        f20568lL = l1lI1IILIIL;
        LilI lilI = new LilI(LIIlL.class, "primitiveTypeCode", IL1Iii.class, true);
        f34188I11L = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(LIIlL.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f34194llliI = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(3);
        AbstractC3824IiL.ILL(LIIlL.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1lI1IILIIL, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList2);
        f20569l = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20568lL ? L1iI1() : super.I11L(l1l);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34188I11L) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return ill1LI1l();
        }
        m17372i11LL((IL1Iii) obj);
        return null;
    }

    public IL1Iii ill1LI1l() {
        return this.f34195ILL;
    }

    @Override // p2841.AbstractC3823ILl
    public final L1l l1Lll() {
        return f20568lL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 39;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m17372i11LL(IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            throw new IllegalArgumentException();
        }
        LilI lilI = f34188I11L;
        m17321iILLl(lilI);
        this.f34195ILL = iL1Iii;
        llI(lilI);
    }

    public LIIlL(p2841.IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34195ILL = f20564Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this) && this.f34162IL1Iii.f34137IL1Iii >= 8) {
            Ilil(abstractC3828Ll1, this.f20492il);
        }
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17371lIIiIlL(i);
    }
}
