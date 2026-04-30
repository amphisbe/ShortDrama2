package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class LlLLL implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2043L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public char[][] f2044ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f2045;

    public LlLLL() {
        this(13);
    }

    public LlLLL(int i) {
        i = i < 3 ? 3 : i;
        this.f2045 = 0;
        this.f2043L11 = i + 1;
        this.f2044ill = new char[(i * 2) + 1][];
    }

    public char[] I1I(char[] cArr) {
        int length = this.f2044ill.length;
        int iM1966lIII = (p046LIIi.ILil.m1966lIII(cArr) & Integer.MAX_VALUE) % length;
        while (true) {
            char[][] cArr2 = this.f2044ill;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                int i = this.f2045 + 1;
                this.f2045 = i;
                if (i > this.f2043L11) {
                    Ilil();
                }
                return cArr;
            }
            if (p046LIIi.ILil.I11li1(cArr3, cArr)) {
                return cArr3;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public Object IL1Iii(char[] cArr) {
        int length = this.f2044ill.length;
        int iM1966lIII = (p046LIIi.ILil.m1966lIII(cArr) & Integer.MAX_VALUE) % length;
        while (true) {
            char[][] cArr2 = this.f2044ill;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                int i = this.f2045 + 1;
                this.f2045 = i;
                if (i > this.f2043L11) {
                    Ilil();
                }
                return cArr;
            }
            if (p046LIIi.ILil.I11li1(cArr3, cArr)) {
                this.f2044ill[iM1966lIII] = cArr;
                return cArr;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public void ILil(Object[] objArr) {
        int i = this.f2045;
        if (i != objArr.length) {
            throw new IllegalArgumentException();
        }
        int length = this.f2044ill.length;
        for (int i2 = 0; i2 < length && i > 0; i2++) {
            char[] cArr = this.f2044ill[i2];
            if (cArr != null) {
                i--;
                objArr[i] = cArr;
            }
        }
    }

    public final void Ilil() {
        LlLLL llLLL = new LlLLL(this.f2045 * 2);
        int length = this.f2044ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2044ill = llLLL.f2044ill;
                this.f2045 = llLLL.f2045;
                this.f2043L11 = llLLL.f2043L11;
                return;
            } else {
                char[] cArr = this.f2044ill[length];
                if (cArr != null) {
                    llLLL.IL1Iii(cArr);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m2489IL(char[] cArr) {
        int length = this.f2044ill.length;
        int iM1966lIII = (p046LIIi.ILil.m1966lIII(cArr) & Integer.MAX_VALUE) % length;
        while (true) {
            char[] cArr2 = this.f2044ill[iM1966lIII];
            if (cArr2 == null) {
                return false;
            }
            if (p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return true;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public String toString() {
        int length = this.f2044ill.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            char[] cArr = this.f2044ill[i];
            if (cArr != null) {
                str = String.valueOf(str) + new String(cArr) + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }

    public Object clone() {
        LlLLL llLLL = (LlLLL) super.clone();
        llLLL.f2045 = this.f2045;
        llLLL.f2043L11 = this.f2043L11;
        int length = this.f2044ill.length;
        char[][] cArr = new char[length][];
        llLLL.f2044ill = cArr;
        System.arraycopy(this.f2044ill, 0, cArr, 0, length);
        return llLLL;
    }
}
