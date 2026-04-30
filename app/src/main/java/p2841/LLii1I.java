package p2841;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LLii1I extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34211ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20590Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f20591il;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17395iiIIi11(int i) {
        return m17394iILilI(i, false);
    }

    static {
        LilI lilI = new LilI(LLii1I.class, "escapedValue", String.class, true);
        f34211ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(LLii1I.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20590Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static List m17394iILilI(int i, boolean z) {
        if (i == 13 && z) {
            return f20590Ll1;
        }
        return null;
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
            if (l111.mo16582l1IIi1() != 48) {
                throw new IllegalArgumentException("Invalid Text Block : >" + str + "<");
            }
            LilI lilI = f34211ILL;
            m17321iILLl(lilI);
            this.f20591il = str;
            llI(lilI);
        } catch (InvalidInputException unused) {
            throw new IllegalArgumentException("Invalid Text Block : >" + str + "<");
        }
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17396I(String str) {
        LilI lilI = f34211ILL;
        m17321iILLl(lilI);
        this.f20591il = str;
        llI(lilI);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String m17397LlLiLL() {
        return this.f20591il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34211ILL) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return m17397LlLiLL();
        }
        I1((String) obj);
        return null;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 102;
    }

    public LLii1I(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20591il = "\"\"";
        LLL();
        m17306LIl();
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    public final List LL1IL(int i, boolean z) {
        return m17394iILilI(i, z);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17395iiIIi11(i);
    }
}
