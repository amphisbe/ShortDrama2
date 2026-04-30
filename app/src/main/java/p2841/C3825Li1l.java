package p2841;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: 丨丨丨1.Li1l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class C3825Li1l extends AbstractC3824IiL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34219ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20600Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL1Iii f20601il;

    /* JADX INFO: renamed from: 丨丨丨1.Li1l$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final IL1Iii f34220I1I;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final Map f34221Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final IL1Iii f20602IL;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f34222IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f34223ILil;

        static {
            IL1Iii iL1Iii = new IL1Iii("static", 64);
            f34220I1I = iL1Iii;
            IL1Iii iL1Iii2 = new IL1Iii("transitive", 128);
            f20602IL = iL1Iii2;
            f34221Ilil = new HashMap(2);
            IL1Iii[] iL1IiiArr = {iL1Iii, iL1Iii2};
            for (int i = 0; i < 2; i++) {
                f34221Ilil.put(iL1IiiArr[i].toString(), iL1IiiArr[i]);
            }
        }

        public String toString() {
            return this.f34223ILil;
        }

        public IL1Iii(String str, int i) {
            this.f34223ILil = str;
            this.f34222IL1Iii = i;
        }
    }

    static {
        LilI lilI = new LilI(C3825Li1l.class, "keyword", IL1Iii.class, true);
        f34219ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(C3825Li1l.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20600Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static List m17405LlLiLL(int i) {
        return f20600Ll1;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17406I(IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            throw new IllegalArgumentException();
        }
        LilI lilI = f34219ILL;
        m17321iILLl(lilI);
        this.f20601il = iL1Iii;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34219ILL) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return iI();
        }
        m17406I((IL1Iii) obj);
        return null;
    }

    public IL1Iii iI() {
        return this.f20601il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 99;
    }

    public C3825Li1l(p2841.IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20601il = IL1Iii.f34220I1I;
        m17320li11();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17405LlLiLL(i);
    }
}
