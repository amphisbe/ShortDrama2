package p2841;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LIiiILi extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34197ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20570Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f20571il;

    static {
        LilI lilI = new LilI(LIiiILi.class, BidResponsed.KEY_TOKEN, String.class, true);
        f34197ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(LIiiILi.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20570Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17373iiIIi11(int i) {
        return f20570Ll1;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17374I(String str) {
        LilI lilI = f34197ILL;
        m17321iILLl(lilI);
        this.f20571il = str;
        llI(lilI);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String m17375LlLiLL() {
        return this.f20571il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34197ILL) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return m17375LlLiLL();
        }
        m17376iILilI((String) obj);
        return null;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17376iILilI(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException();
        }
        L111 l111 = this.f34162IL1Iii.f34138ILL;
        char[] charArray = str.toCharArray();
        l111.m16580i1I1I1l(charArray);
        l111.L1iI1(0, charArray.length);
        l111.f20073ILl = false;
        l111.f33813Lil = false;
        try {
            try {
                int iMo16582l1IIi1 = l111.mo16582l1IIi1();
                if (iMo16582l1IIi1 != 5) {
                    switch (iMo16582l1IIi1) {
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid number literal : >" + str + "<");
                    }
                } else {
                    switch (l111.mo16582l1IIi1()) {
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid number literal : >" + str + "<");
                    }
                }
                l111.f20073ILl = true;
                l111.f33813Lil = true;
                LilI lilI = f34197ILL;
                m17321iILLl(lilI);
                this.f20571il = str;
                llI(lilI);
            } catch (InvalidInputException unused) {
                throw new IllegalArgumentException();
            }
        } catch (Throwable th) {
            l111.f20073ILl = true;
            l111.f33813Lil = true;
            throw th;
        }
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 34;
    }

    public LIiiILi(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20571il = "0";
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17373iiIIi11(i);
    }
}
