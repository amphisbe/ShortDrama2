package p2841;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.L111;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: 丨丨丨1.丨1丨iIl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1iIl extends LIll {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final L1l f20852ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34408Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34409LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final LilI f20853lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public String f34410ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public AbstractC3824IiL.IL1Iii f20854Ll1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17749iiIIi11(int i) {
        return i == 2 ? f34408Lil : f34409LlLI1;
    }

    static {
        LilI lilI = new LilI(C1iIl.class, "comment", String.class, true);
        f20853lIiI = lilI;
        L1l l1l = new L1l(C1iIl.class, "tags", IlILil.class, true);
        f20852ILl = l1l;
        ArrayList arrayList = new ArrayList(3);
        AbstractC3824IiL.ILL(C1iIl.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList);
        f34408Lil = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(2);
        AbstractC3824IiL.ILL(C1iIl.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(l1l, arrayList2);
        f34409LlLI1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public List I1() {
        return this.f20854Ll1;
    }

    @Override // p2841.AbstractC3824IiL
    public final List I11L(L1l l1l) {
        return l1l == f20852ILl ? I1() : super.I11L(l1l);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f20853lIiI) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return m17750I();
        }
        m17751iILilI((String) obj);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 29;
    }

    public C1iIl(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34410ILL = "/** */";
        this.f20854Ll1 = new AbstractC3824IiL.IL1Iii(f20852ILl);
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1.visit(this)) {
            Ilil(abstractC3828Ll1, this.f20854Ll1);
        }
        abstractC3828Ll1.endVisit(this);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String m17750I() {
        m17312iI1iI();
        return this.f34410ILL;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17751iILilI(String str) {
        m17312iI1iI();
        if (str != null) {
            char[] charArray = str.toCharArray();
            L111 l111 = this.f34162IL1Iii.f34138ILL;
            l111.L1iI1(0, charArray.length);
            l111.m16580i1I1I1l(charArray);
            while (true) {
                boolean z = false;
                while (true) {
                    try {
                        int iMo16582l1IIi1 = l111.mo16582l1IIi1();
                        if (iMo16582l1IIi1 == 62) {
                            if (z) {
                                LilI lilI = f20853lIiI;
                                m17321iILLl(lilI);
                                this.f34410ILL = str;
                                llI(lilI);
                                return;
                            }
                            throw new IllegalArgumentException();
                        }
                        if (iMo16582l1IIi1 != 1003) {
                            break;
                        } else if (!z) {
                            z = true;
                        } else {
                            throw new IllegalArgumentException();
                        }
                    } catch (InvalidInputException e) {
                        throw new IllegalArgumentException(e);
                    }
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17749iiIIi11(i);
    }
}
