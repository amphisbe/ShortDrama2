package ll;

import com.vungle.ads.internal.protos.Sdk;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import p165lil.L1l;
import p165lil.li11;
import p259llii.L111;

/* JADX INFO: renamed from: ll.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LlLLL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final L111 f31393IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f31394ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m13297ILl(int i) {
        while (m13303lIiI(false) != i) {
        }
    }

    public static L1l IL1Iii(int i, String str, Throwable th) {
        return new li11(4, "org.greenrobot.eclipse.jdt.core", i, str, th);
    }

    public static boolean ILL(int i) {
        return i == 1002 || i == 1003 || i == 1001;
    }

    public int ILil() {
        return this.f31393IL1Iii.LlLI1() + 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m13298IL() {
        return this.f31393IL1Iii.iIi1();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public L111 m13299IiL() {
        return this.f31393IL1Iii;
    }

    public void LlLI1(int i) {
        this.f31393IL1Iii.L1iI1(i, this.f31394ILil);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m13303lIiI(boolean z) throws CoreException {
        int iMo16582l1IIi1;
        do {
            try {
                iMo16582l1IIi1 = this.f31393IL1Iii.mo16582l1IIi1();
                if (iMo16582l1IIi1 == 62) {
                    throw new CoreException(IL1Iii(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, "End Of File", null));
                }
                if (!z) {
                    break;
                }
            } catch (InvalidInputException e) {
                throw new CoreException(IL1Iii(20002, e.getMessage(), e));
            }
        } while (ILL(iMo16582l1IIi1));
        return iMo16582l1IIi1;
    }

    public LlLLL(L111 l111) {
        this.f31393IL1Iii = l111;
        this.f31394ILil = l111.m16565LIll().length - 1;
    }

    public int I1I() {
        return ILil() - m13298IL();
    }

    public int Ilil(int i, boolean z) {
        m13300Ll1(i, z);
        return ILil();
    }

    public void Lil(int i, int i2) {
        LlLI1(i2);
        m13297ILl(i);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m13300Ll1(int i, boolean z) {
        LlLI1(i);
        return m13303lIiI(z);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m13301L11I(int i, int i2) {
        Lil(i, i2);
        return ILil();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m13302iILLL1(int i, int i2) throws CoreException {
        LlLI1(i2);
        int iM13303lIiI = m13303lIiI(false);
        while (iM13303lIiI != i) {
            i2 = ILil();
            iM13303lIiI = m13303lIiI(false);
        }
        return i2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m13304lLi1LL(int i, boolean z) {
        m13300Ll1(i, z);
        return m13298IL();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m13305il(int i, int i2) {
        Lil(i, i2);
        return m13298IL();
    }
}
