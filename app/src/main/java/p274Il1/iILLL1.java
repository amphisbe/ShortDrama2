package p274Il1;

import java.util.regex.Pattern;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.core.I11L;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import p046LIIi.ILil;
import p055LLiII.C1262il;
import p055LLiII.lLi1LL;
import p165lil.llI;
import p167liiLIL.IL;

/* JADX INFO: renamed from: 丨丨Il1丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f20399L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f20400LlIl = true;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f20401ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public I11L f20402;

    public abstract void I1I(char[] cArr);

    public iILLL1 ILil() {
        return this;
    }

    public abstract iILLL1 Ilil();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m17121IiL(char[] cArr, char[] cArr2) {
        if (cArr == null) {
            return true;
        }
        if (cArr2 != null) {
            int i = this.f20401ill;
            boolean z = (i & 8) != 0;
            int i2 = i & 391;
            boolean z2 = cArr.length == 0;
            if (z2 && (i & 1) != 0) {
                return true;
            }
            boolean z3 = cArr.length == cArr2.length;
            boolean z4 = cArr2.length >= cArr.length;
            boolean z5 = !z || z2 || (cArr2.length > 0 && cArr[0] == cArr2[0]);
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        if (!z) {
                            cArr = ILil.m1961iiIIi11(cArr);
                        }
                        return ILil.m1963ill(cArr, cArr2, z);
                    }
                    if (i2 == 4) {
                        return Pattern.matches(new String(cArr), new String(cArr2));
                    }
                    if (i2 != 128) {
                        return i2 == 256 && z5 && ILil.m1969lLi1LL(cArr, cArr2, true);
                    }
                    if (z5 && ILil.m1969lLi1LL(cArr, cArr2, false)) {
                        return true;
                    }
                    if (!z && z5 && ILil.m1970lliiI1(cArr, cArr2, false)) {
                        return true;
                    }
                } else if (z4 && z5) {
                    return ILil.m1970lliiI1(cArr, cArr2, z);
                }
            } else if (z3 && z5) {
                return ILil.llliI(cArr, cArr2, z);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public abstract p167liiLIL.ILil[] mo12868L11I(IL il2);

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract boolean mo12873iILLL1(iILLL1 iilll1);

    public abstract String toString();

    public void IL1Iii(String str, String str2, char c, iILLL1 iilll1, lLi1LL lli1ll, lLi1LL lli1ll2, ILil iLil, llI lli2) {
        if (!(iLil instanceof C1262il)) {
            StringBuffer stringBuffer = new StringBuffer(str2.length() + 1 + str.length());
            stringBuffer.append(str2);
            stringBuffer.append(c);
            stringBuffer.append(str);
            String string = stringBuffer.toString();
            if (iLil.IL1Iii(string) && !lli1ll.IL1Iii(string, iilll1, lli1ll2, null)) {
                throw new OperationCanceledException();
            }
            return;
        }
        I1I i1iILL = ((C1262il) iLil).ILL(str, str2);
        if (i1iILL != C1262il.f1544Ll1) {
            StringBuffer stringBuffer2 = new StringBuffer(str2.length() + 1 + str.length());
            stringBuffer2.append(str2);
            stringBuffer2.append(c);
            stringBuffer2.append(str);
            if (!lli1ll.IL1Iii(stringBuffer2.toString(), iilll1, lli1ll2, i1iILL)) {
                throw new OperationCanceledException();
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m17120IL(IL il2, lLi1LL lli1ll, lLi1LL lli1ll2, ILil iLil, llI lli2) {
        if (lli2 != null && lli2.isCanceled()) {
            throw new OperationCanceledException();
        }
        try {
            il2.m13290lIiI();
            iILLL1 iilll1ILil = ILil();
            p167liiLIL.ILil[] iLilArrMo12868L11I = iilll1ILil.mo12868L11I(il2);
            if (iLilArrMo12868L11I == null) {
                il2.m13285ILl();
                return;
            }
            iILLL1 iilll1Ilil = iilll1ILil.Ilil();
            String str = il2.f31372IL1Iii;
            char c = il2.f31371I1I;
            for (p167liiLIL.ILil iLil2 : iLilArrMo12868L11I) {
                if (lli2 != null && lli2.isCanceled()) {
                    throw new OperationCanceledException();
                }
                iilll1Ilil.I1I(iLil2.m13283IL());
                if (iilll1ILil.mo12873iILLL1(iilll1Ilil)) {
                    String[] strArrI1I = iLil2.I1I(il2);
                    int length = strArrI1I.length;
                    int i = 0;
                    while (i < length) {
                        int i2 = i;
                        int i3 = length;
                        IL1Iii(strArrI1I[i2], str, c, iilll1Ilil, lli1ll, lli1ll2, iLil, lli2);
                        i = i2 + 1;
                        length = i3;
                    }
                }
            }
            il2.m13285ILl();
        } catch (Throwable th) {
            il2.m13285ILl();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m17122lLi1LL() {
        return this.f20401ill;
    }

    public iILLL1(int i) {
        this.f20401ill = i;
        if ((i & 48) == 0) {
            this.f20401ill = i | 64;
        }
        if ((i & 128) != 0) {
            this.f20401ill &= -258;
        } else if ((i & 256) != 0) {
            this.f20401ill &= -2;
        }
    }
}
