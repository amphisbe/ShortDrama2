package p2841;

import com.facebook.internal.FacebookRequestErrorClassification;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class IIi1II extends AbstractC3824IiL implements lIIiIlL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34126ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20461Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii f20462il;

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final IL1Iii f34127I1I;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public static final IL1Iii f34128ILL;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public static final IL1Iii f20463ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final Map f34129Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final IL1Iii f20464IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static final IL1Iii f20465IiL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public static final IL1Iii f34130Lil;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public static final IL1Iii f20466Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static final IL1Iii f20467L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final IL1Iii f20468iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public static final IL1Iii f20469lIiI;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final IL1Iii f20470lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public static final IL1Iii f20471il;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f34131IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f34132ILil;

        static {
            IL1Iii iL1Iii = new IL1Iii("abstract", 1024);
            f34127I1I = iL1Iii;
            IL1Iii iL1Iii2 = new IL1Iii("final", 16);
            f20464IL = iL1Iii2;
            IL1Iii iL1Iii3 = new IL1Iii("native", 256);
            f20470lLi1LL = iL1Iii3;
            IL1Iii iL1Iii4 = new IL1Iii("private", 2);
            f20468iILLL1 = iL1Iii4;
            IL1Iii iL1Iii5 = new IL1Iii("protected", 4);
            f20465IiL = iL1Iii5;
            IL1Iii iL1Iii6 = new IL1Iii("public", 1);
            f20467L11I = iL1Iii6;
            IL1Iii iL1Iii7 = new IL1Iii("static", 8);
            f20471il = iL1Iii7;
            IL1Iii iL1Iii8 = new IL1Iii("strictfp", 2048);
            f34128ILL = iL1Iii8;
            IL1Iii iL1Iii9 = new IL1Iii("synchronized", 32);
            f20466Ll1 = iL1Iii9;
            IL1Iii iL1Iii10 = new IL1Iii(FacebookRequestErrorClassification.KEY_TRANSIENT, 128);
            f20469lIiI = iL1Iii10;
            IL1Iii iL1Iii11 = new IL1Iii("volatile", 64);
            f20463ILl = iL1Iii11;
            IL1Iii iL1Iii12 = new IL1Iii("default", 65536);
            f34130Lil = iL1Iii12;
            f34129Ilil = new HashMap(20);
            IL1Iii[] iL1IiiArr = {iL1Iii6, iL1Iii5, iL1Iii4, iL1Iii7, iL1Iii, iL1Iii2, iL1Iii3, iL1Iii9, iL1Iii10, iL1Iii11, iL1Iii8, iL1Iii12};
            for (int i = 0; i < 12; i++) {
                f34129Ilil.put(iL1IiiArr[i].toString(), iL1IiiArr[i]);
            }
        }

        public int IL1Iii() {
            return this.f34131IL1Iii;
        }

        public String toString() {
            return this.f34132ILil;
        }

        public IL1Iii(String str, int i) {
            this.f34132ILil = str;
            this.f34131IL1Iii = i;
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static boolean m17228i11i(int i) {
        return (i & 1) != 0;
    }

    @Override // p2841.lIIiIlL
    public boolean IL1Iii() {
        return false;
    }

    static {
        LilI lilI = new LilI(IIi1II.class, "keyword", IL1Iii.class, true);
        f34126ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(IIi1II.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20461Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    public static boolean I1(int i) {
        return (i & 4) != 0;
    }

    public static boolean I1IILIIL(int i) {
        return (i & 128) != 0;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static boolean m17223I(int i) {
        return (i & 16) != 0;
    }

    public static boolean L1iI1(int i) {
        return (i & 8) != 0;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static boolean m17224LlLiLL(int i) {
        return (i & 1024) != 0;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static boolean m17225iILilI(int i) {
        return (i & 2) != 0;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static boolean m17226iiIIi11(int i) {
        return (i & 256) != 0;
    }

    public static boolean ill1LI1l(int i) {
        return (i & 64) != 0;
    }

    public static boolean l1Lll(int i) {
        return (i & 32) != 0;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static List m17227lIIiIlL(int i) {
        return f20461Ll1;
    }

    public static boolean lL(int i) {
        return (i & 2048) != 0;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34126ILL) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return iI();
        }
        m17230i11LL((IL1Iii) obj);
        return null;
    }

    public IL1Iii iI() {
        return this.f20462il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 83;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m17230i11LL(IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            throw new IllegalArgumentException();
        }
        LilI lilI = f34126ILL;
        m17321iILLl(lilI);
        this.f20462il = iL1Iii;
        llI(lilI);
    }

    public IIi1II(p2841.IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20462il = IL1Iii.f20467L11I;
        iIilII1();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17227lIIiIlL(i);
    }
}
