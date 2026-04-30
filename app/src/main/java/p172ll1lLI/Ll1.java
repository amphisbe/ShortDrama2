package p172ll1lLI;

import p046LIIi.ILil;

/* JADX INFO: renamed from: ll丨1lL丨I.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31630I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[][] f31631IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31632ILil = 0;

    public final void I1I() {
        Ll1 ll1 = new Ll1(this.f31632ILil * 2);
        int length = this.f31631IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31631IL1Iii = ll1.f31631IL1Iii;
                this.f31632ILil = ll1.f31632ILil;
                this.f31630I1I = ll1.f31630I1I;
                return;
            } else {
                char[] cArr = this.f31631IL1Iii[length];
                if (cArr != null) {
                    ll1.IL1Iii(cArr);
                }
            }
        }
    }

    public char[] IL1Iii(char[] cArr) {
        int length = this.f31631IL1Iii.length;
        int iM1966lIII = ILil.m1966lIII(cArr) % length;
        while (true) {
            char[][] cArr2 = this.f31631IL1Iii;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                int i = this.f31632ILil + 1;
                this.f31632ILil = i;
                if (i > this.f31630I1I) {
                    I1I();
                }
                return cArr;
            }
            if (ILil.I11li1(cArr3, cArr)) {
                return cArr3;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public boolean ILil(char[] cArr) {
        int length = this.f31631IL1Iii.length;
        int iM1966lIII = ILil.m1966lIII(cArr) % length;
        while (true) {
            char[] cArr2 = this.f31631IL1Iii[iM1966lIII];
            if (cArr2 == null) {
                return false;
            }
            if (ILil.I11li1(cArr2, cArr)) {
                return true;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public Ll1(int i) {
        this.f31630I1I = i;
        int i2 = (int) (i * 1.5f);
        this.f31631IL1Iii = new char[i == i2 ? i2 + 1 : i2][];
    }
}
