package p2841;

import LlIII.llI;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class i1iL1 extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34247ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20631Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f20632il;

    static {
        LilI lilI = new LilI(i1iL1.class, "escapedValue", String.class, true);
        f34247ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(i1iL1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20631Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17438iILilI(int i) {
        return f20631Ll1;
    }

    public void I1(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Token cannot be null");
        }
        L111 l111 = this.f34162IL1Iii.f34138ILL;
        char[] charArray = str.toCharArray();
        l111.m16580i1I1I1l(charArray);
        l111.L1iI1(0, charArray.length);
        try {
            if (l111.mo16582l1IIi1() != 47) {
                throw new IllegalArgumentException("Invalid string literal : >" + str + "<");
            }
            LilI lilI = f34247ILL;
            m17321iILLl(lilI);
            this.f20632il = str;
            llI(lilI);
        } catch (InvalidInputException unused) {
            throw new IllegalArgumentException("Invalid string literal : >" + str + "<");
        }
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String m17440LlLiLL() {
        return this.f20632il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34247ILL) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return m17440LlLiLL();
        }
        I1((String) obj);
        return null;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m17441iiIIi11(String str) {
        LilI lilI = f34247ILL;
        m17321iILLl(lilI);
        this.f20632il = str;
        llI(lilI);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 45;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m17442i11i(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 2);
        stringBuffer.append("\"");
        for (int i = 0; i < length; i++) {
            llI.IL1Iii(stringBuffer, str.charAt(i), true);
        }
        stringBuffer.append("\"");
        I1(stringBuffer.toString());
    }

    public i1iL1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20632il = "\"\"";
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String m17439I() {
        String strM17440LlLiLL = m17440LlLiLL();
        int length = strM17440LlLiLL.length();
        if (length >= 2 && strM17440LlLiLL.charAt(0) == '\"' && strM17440LlLiLL.charAt(length - 1) == '\"') {
            L111 l111 = this.f34162IL1Iii.f34138ILL;
            char[] charArray = strM17440LlLiLL.toCharArray();
            l111.m16580i1I1I1l(charArray);
            l111.L1iI1(0, charArray.length);
            try {
                if (l111.mo16582l1IIi1() == 47) {
                    return l111.m16557ILl();
                }
                throw new IllegalArgumentException();
            } catch (InvalidInputException unused) {
                throw new IllegalArgumentException();
            }
        }
        throw new IllegalArgumentException();
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17438iILilI(i);
    }
}
