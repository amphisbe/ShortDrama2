package p2841;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.L111;

/* JADX INFO: renamed from: 丨丨丨1.iL1丨1ll, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iL11ll extends I11IIi {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final LilI f20694ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final List f34290Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final List f34291LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final LilI f20695lIiI;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public String f34292ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f20696Ll1;

    static {
        LilI lilI = new LilI(iL11ll.class, "identifier", String.class, true);
        f20695lIiI = lilI;
        LilI lilI2 = new LilI(iL11ll.class, "var", Boolean.TYPE, true);
        f20694ILl = lilI2;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(iL11ll.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f34290Lil = AbstractC3824IiL.m17295IIi(arrayList);
        ArrayList arrayList2 = new ArrayList(3);
        AbstractC3824IiL.ILL(iL11ll.class, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList2);
        AbstractC3824IiL.m17297lLi1LL(lilI2, arrayList2);
        f34291LlLI1 = AbstractC3824IiL.m17295IIi(arrayList2);
    }

    public static List lL(int i) {
        return i < 10 ? f34290Lil : f34291LlLI1;
    }

    public String I1() {
        return this.f34292ILL;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f20695lIiI) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return I1();
        }
        l1Lll((String) obj);
        return null;
    }

    public void l1Lll(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        L111 l111 = this.f34162IL1Iii.f34138ILL;
        long j = l111.f33806IL1Iii;
        long j2 = l111.f33808ILil;
        try {
            l111.f33806IL1Iii = 3080192L;
            l111.f33808ILil = 3211264L;
            char[] charArray = str.toCharArray();
            l111.m16580i1I1I1l(charArray);
            int length = charArray.length;
            l111.L1iI1(0, length - 1);
            try {
                if (l111.m16594i11LL() != 22) {
                    throw new IllegalArgumentException("Invalid identifier : >" + str + "<");
                }
                if (l111.f20104il != length) {
                    throw new IllegalArgumentException("Invalid identifier : >" + str + "<");
                }
                L111 l1112 = this.f34162IL1Iii.f34138ILL;
                l1112.f33806IL1Iii = j;
                l1112.f33808ILil = j2;
                LilI lilI = f20695lIiI;
                m17321iILLl(lilI);
                this.f34292ILL = str;
                llI(lilI);
            } catch (InvalidInputException e) {
                throw new IllegalArgumentException("Invalid identifier : >" + str + "<", e);
            }
        } catch (Throwable th) {
            L111 l1113 = this.f34162IL1Iii.f34138ILL;
            l1113.f33806IL1Iii = j;
            l1113.f33808ILil = j2;
            throw th;
        }
    }

    @Override // p2841.AbstractC3824IiL
    public final boolean llliI(LilI lilI, boolean z, boolean z2) {
        if (lilI != f20694ILl) {
            return super.llliI(lilI, z, z2);
        }
        if (z) {
            return L1iI1();
        }
        if (Long.compare(this.f34162IL1Iii.f34138ILL.f33808ILil, 3538944L) < 0) {
            I1IILIIL(false);
        } else {
            I1IILIIL(z2);
        }
        return false;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 42;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17619i11i(String str) {
        LilI lilI = f20695lIiI;
        m17321iILLl(lilI);
        this.f34292ILL = str;
        llI(lilI);
    }

    public iL11ll(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f34292ILL = "MISSING";
        this.f20696Ll1 = false;
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    public void I1IILIIL(boolean z) {
        m17301ILLIi();
        LilI lilI = f20694ILl;
        m17321iILLl(lilI);
        this.f20696Ll1 = z;
        llI(lilI);
    }

    public boolean L1iI1() {
        m17301ILLIi();
        return this.f20696Ll1;
    }

    @Override // p2841.I11IIi
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public void mo17198LlLiLL(StringBuffer stringBuffer) {
        stringBuffer.append(I1());
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return lL(i);
    }
}
