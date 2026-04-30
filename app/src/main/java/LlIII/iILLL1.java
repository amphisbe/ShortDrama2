package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f23159I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[][] f23160IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] f23161ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f2047IL;

    public iILLL1() {
        this(3);
    }

    public iILLL1(int i) {
        this.f23159I1I = 0;
        this.f2047IL = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f23160IL1Iii = new char[i2][];
        this.f23161ILil = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[i2];
    }

    public final void I1I() {
        iILLL1 iilll1 = new iILLL1(this.f23159I1I * 2);
        int length = this.f23160IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f23160IL1Iii = iilll1.f23160IL1Iii;
                this.f23161ILil = iilll1.f23161ILil;
                this.f2047IL = iilll1.f2047IL;
                return;
            } else {
                char[] cArr = this.f23160IL1Iii[length];
                if (cArr != null) {
                    iilll1.ILil(cArr, this.f23161ILil[length]);
                }
            }
        }
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL IL1Iii(char[] cArr) {
        int length = this.f23160IL1Iii.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[] cArr2 = this.f23160IL1Iii[iM1966lIII];
            if (cArr2 == null) {
                return null;
            }
            if (cArr2.length == length2 && p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return this.f23161ILil[iM1966lIII];
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ILil(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        int length = this.f23160IL1Iii.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[][] cArr2 = this.f23160IL1Iii;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f23161ILil[iM1966lIII] = ill;
                int i = this.f23159I1I + 1;
                this.f23159I1I = i;
                if (i > this.f2047IL) {
                    I1I();
                }
                return ill;
            }
            if (cArr3.length == length2 && p046LIIi.ILil.I11li1(cArr3, cArr)) {
                this.f23161ILil[iM1966lIII] = ill;
                return ill;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public String toString() {
        int length = this.f23161ILil.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill = this.f23161ILil[i];
            if (ill != null) {
                str = String.valueOf(str) + ill.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }
}
