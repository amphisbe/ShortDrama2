package p135ii1LI1;

import LlIII.InterfaceC0066;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p165lil.InterfaceC1101;
import p259llii.L111;

/* JADX INFO: renamed from: i丨i1丨LI1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lLi1LL extends lIiI {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public L111 f16106IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m11036iILLL1() throws InvalidInputException {
        int iM16594i11LL = this.f16106IL.m16594i11LL();
        return iM16594i11LL == 22 || iM16594i11LL == 72 || iM16594i11LL == 78;
    }

    public lLi1LL(InterfaceC1101 interfaceC1101, C3408il c3408il) {
        super(interfaceC1101, c3408il);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m11035IiL(String str) {
        int length = str.length();
        char[] cArr = InterfaceC0066.f23175ILil;
        if (str.substring(0, length - cArr.length).equals(new String(IiL.f30735llliI))) {
            return true;
        }
        char[] charArray = str.toCharArray();
        if (this.f16106IL == null) {
            this.f16106IL = new L111(false, true, false, 3342336L, null, null, true);
        }
        this.f16106IL.m16580i1I1I1l(charArray);
        this.f16106IL.f20084Ll1 = charArray.length - cArr.length;
        try {
            if (m11036iILLL1()) {
                do {
                    L111 l111 = this.f16106IL;
                    if (l111.f20084Ll1 <= l111.f20104il) {
                        return true;
                    }
                    if (l111.m16598l() != 47) {
                        break;
                    }
                    L111 l1112 = this.f16106IL;
                    if (l1112.f20084Ll1 <= l1112.f20104il) {
                        break;
                    }
                } while (m11036iILLL1());
            }
        } catch (InvalidInputException unused) {
        }
        return false;
    }
}
