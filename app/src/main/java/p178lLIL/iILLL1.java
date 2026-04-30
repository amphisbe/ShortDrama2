package p178lLIL;

import p046LIIi.ILil;

/* JADX INFO: renamed from: l丨LIL.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31894I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[][] f31895IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[] f31896ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17726IL;

    public iILLL1() {
        this(9);
    }

    public iILLL1(int i) {
        this.f31894I1I = 0;
        this.f17726IL = (i * 2) / 3;
        this.f31895IL1Iii = new char[i][];
        this.f31896ILil = new int[i];
    }

    public final int I1I(char[] cArr, int i) {
        int length = this.f31895IL1Iii.length;
        int iM1966lIII = ILil.m1966lIII(cArr) % length;
        while (true) {
            char[][] cArr2 = this.f31895IL1Iii;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f31896ILil[iM1966lIII] = i;
                int i2 = this.f31894I1I + 1;
                this.f31894I1I = i2;
                if (i2 > this.f17726IL) {
                    Ilil();
                }
                return i;
            }
            if (ILil.I11li1(cArr3, cArr)) {
                this.f31896ILil[iM1966lIII] = i;
                return i;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public void IL1Iii() {
        int length = this.f31895IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31894I1I = 0;
                return;
            } else {
                this.f31895IL1Iii[length] = null;
                this.f31896ILil[length] = 0;
            }
        }
    }

    public int ILil(char[] cArr) {
        int length = this.f31895IL1Iii.length;
        int iM1966lIII = ILil.m1966lIII(cArr) % length;
        while (true) {
            char[] cArr2 = this.f31895IL1Iii[iM1966lIII];
            if (cArr2 == null) {
                return -1;
            }
            if (ILil.I11li1(cArr2, cArr)) {
                return this.f31896ILil[iM1966lIII];
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public final void Ilil() {
        iILLL1 iilll1 = new iILLL1(this.f31895IL1Iii.length * 2);
        int length = this.f31895IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31895IL1Iii = iilll1.f31895IL1Iii;
                this.f31896ILil = iilll1.f31896ILil;
                this.f17726IL = iilll1.f17726IL;
                return;
            } else {
                char[] cArr = this.f31895IL1Iii[length];
                if (cArr != null) {
                    iilll1.I1I(cArr, this.f31896ILil[length]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m13918IL(char[] cArr, int i) {
        int length = this.f31895IL1Iii.length;
        int iM1966lIII = ILil.m1966lIII(cArr) % length;
        while (true) {
            char[][] cArr2 = this.f31895IL1Iii;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f31896ILil[iM1966lIII] = i;
                int i2 = this.f31894I1I + 1;
                this.f31894I1I = i2;
                if (i2 > this.f17726IL) {
                    Ilil();
                }
                return -i;
            }
            if (ILil.I11li1(cArr3, cArr)) {
                return this.f31896ILil[iM1966lIII];
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m13919iILLL1() {
        return this.f31894I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13920lLi1LL(char[] cArr) {
        int length = this.f31895IL1Iii.length;
        int iM1966lIII = ILil.m1966lIII(cArr) % length;
        while (true) {
            char[] cArr2 = this.f31895IL1Iii[iM1966lIII];
            if (cArr2 == null) {
                return;
            }
            if (ILil.I11li1(cArr2, cArr)) {
                this.f31896ILil[iM1966lIII] = 0;
                this.f31895IL1Iii[iM1966lIII] = null;
                return;
            } else {
                iM1966lIII++;
                if (iM1966lIII == length) {
                    iM1966lIII = 0;
                }
            }
        }
    }

    public String toString() {
        int iM13919iILLL1 = m13919iILLL1();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        for (int i = 0; i < iM13919iILLL1; i++) {
            char[] cArr = this.f31895IL1Iii[i];
            if (cArr != null) {
                stringBuffer.append(cArr);
                stringBuffer.append("->");
                stringBuffer.append(this.f31896ILil[i]);
            }
            if (i < iM13919iILLL1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}
