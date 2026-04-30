package p2841;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p259llii.L111;

/* JADX INFO: renamed from: 丨丨丨1.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l1IIi1 extends I {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final LilI f34344ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final List f20768Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f20769il;

    static {
        LilI lilI = new LilI(l1IIi1.class, "escapedValue", String.class, true);
        f34344ILL = lilI;
        ArrayList arrayList = new ArrayList(2);
        AbstractC3824IiL.ILL(l1IIi1.class, arrayList);
        AbstractC3824IiL.m17297lLi1LL(lilI, arrayList);
        f20768Ll1 = AbstractC3824IiL.m17295IIi(arrayList);
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static List m17686iiIIi11(int i) {
        return f20768Ll1;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m17687I(String str) {
        LilI lilI = f34344ILL;
        m17321iILLl(lilI);
        this.f20769il = str;
        llI(lilI);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String m17688LlLiLL() {
        return this.f20769il;
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: L丨lLLL */
    public final Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        if (lilI != f34344ILL) {
            return super.mo17229LlLLL(lilI, z, obj);
        }
        if (z) {
            return m17688LlLiLL();
        }
        m17689iILilI((String) obj);
        return null;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m17689iILilI(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        L111 l111 = this.f34162IL1Iii.f34138ILL;
        char[] charArray = str.toCharArray();
        l111.m16580i1I1I1l(charArray);
        l111.L1iI1(0, charArray.length);
        try {
            if (l111.mo16582l1IIi1() != 46) {
                throw new IllegalArgumentException();
            }
            LilI lilI = f34344ILL;
            m17321iILLl(lilI);
            this.f20769il = str;
            llI(lilI);
        } catch (InvalidInputException unused) {
            throw new IllegalArgumentException();
        }
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo17205llL1ii() {
        return 13;
    }

    public l1IIi1(IL1Iii iL1Iii) {
        super(iL1Iii);
        this.f20769il = "'X'";
    }

    @Override // p2841.AbstractC3824IiL
    public void I1I(AbstractC3828Ll1 abstractC3828Ll1) {
        abstractC3828Ll1.visit(this);
        abstractC3828Ll1.endVisit(this);
    }

    @Override // p2841.AbstractC3824IiL
    /* JADX INFO: renamed from: lI丨II */
    public final List mo17204lIII(int i) {
        return m17686iiIIi11(i);
    }
}
