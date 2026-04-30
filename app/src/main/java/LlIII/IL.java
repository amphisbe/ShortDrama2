package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IL implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2030L11 = 0;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2031LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public char[][] f2032ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int[] f2033;

    public final void I1I() {
        IL il2 = new IL(this.f2030L11 * 2);
        int length = this.f2032ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2032ill = il2.f2032ill;
                this.f2033 = il2.f2033;
                this.f2031LlIl = il2.f2031LlIl;
                return;
            } else {
                char[] cArr = this.f2032ill[length];
                if (cArr != null) {
                    il2.ILil(cArr, this.f2033[length]);
                }
            }
        }
    }

    public int IL1Iii(char[] cArr) {
        int length = this.f2032ill.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[] cArr2 = this.f2032ill[iM1966lIII];
            if (cArr2 == null) {
                return Integer.MIN_VALUE;
            }
            if (cArr2.length == length2 && p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return this.f2033[iM1966lIII];
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public int ILil(char[] cArr, int i) {
        int length = this.f2032ill.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[][] cArr2 = this.f2032ill;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f2033[iM1966lIII] = i;
                int i2 = this.f2030L11 + 1;
                this.f2030L11 = i2;
                if (i2 > this.f2031LlIl) {
                    I1I();
                }
                return i;
            }
            if (cArr3.length == length2 && p046LIIi.ILil.I11li1(cArr3, cArr)) {
                this.f2033[iM1966lIII] = i;
                return i;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public String toString() {
        int length = this.f2033.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            char[] cArr = this.f2032ill[i];
            if (cArr != null) {
                str = String.valueOf(str) + new String(cArr) + " -> " + this.f2033[i] + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }

    public IL(int i) {
        this.f2031LlIl = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f2032ill = new char[i2][];
        this.f2033 = new int[i2];
    }

    public Object clone() {
        IL il2 = (IL) super.clone();
        il2.f2030L11 = this.f2030L11;
        il2.f2031LlIl = this.f2031LlIl;
        int length = this.f2032ill.length;
        char[][] cArr = new char[length][];
        il2.f2032ill = cArr;
        System.arraycopy(this.f2032ill, 0, cArr, 0, length);
        int length2 = this.f2033.length;
        int[] iArr = new int[length2];
        il2.f2033 = iArr;
        System.arraycopy(this.f2033, 0, iArr, 0, length2);
        return il2;
    }
}
