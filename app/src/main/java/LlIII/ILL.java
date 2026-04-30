package LlIII;

import Il1iLLi.LiL1;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f23142I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[][] f23143IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public LiL1[] f23144ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f2026IL;

    public ILL() {
        this(3);
    }

    public ILL(int i) {
        this.f23142I1I = 0;
        this.f2026IL = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f23143IL1Iii = new char[i2][];
        this.f23144ILil = new LiL1[i2];
    }

    public final void I1I() {
        ILL ill = new ILL(this.f23142I1I * 2);
        int length = this.f23143IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f23143IL1Iii = ill.f23143IL1Iii;
                this.f23144ILil = ill.f23144ILil;
                this.f2026IL = ill.f2026IL;
                return;
            } else {
                char[] cArr = this.f23143IL1Iii[length];
                if (cArr != null) {
                    ill.ILil(cArr, this.f23144ILil[length]);
                }
            }
        }
    }

    public LiL1 IL1Iii(char[] cArr) {
        int length = this.f23143IL1Iii.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[] cArr2 = this.f23143IL1Iii[iM1966lIII];
            if (cArr2 == null) {
                return null;
            }
            if (cArr2.length == length2 && p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return this.f23144ILil[iM1966lIII];
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public LiL1 ILil(char[] cArr, LiL1 liL1) {
        int length = this.f23143IL1Iii.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[][] cArr2 = this.f23143IL1Iii;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f23144ILil[iM1966lIII] = liL1;
                int i = this.f23142I1I + 1;
                this.f23142I1I = i;
                if (i > this.f2026IL) {
                    I1I();
                }
                return liL1;
            }
            if (cArr3.length == length2 && p046LIIi.ILil.I11li1(cArr3, cArr)) {
                this.f23144ILil[iM1966lIII] = liL1;
                return liL1;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public String toString() {
        int length = this.f23144ILil.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            LiL1 liL1 = this.f23144ILil[i];
            if (liL1 != null) {
                str = String.valueOf(str) + liL1.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }
}
