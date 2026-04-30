package Il1iLLi;

import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: renamed from: Il1iLLi.Li1丨IL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Li1IL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f21603I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public char[] f21604IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f21605ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f21606Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f421IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f422lLi1LL;

    public Li1IL1(char[] cArr, boolean z) {
        this.f21604IL1Iii = cArr;
        this.f21605ILil = 0;
        this.f421IL = -1;
        this.f21603I1I = -1;
        this.f21606Ilil = z;
        if (z) {
            return;
        }
        Ilil();
    }

    public char[] I1I() {
        this.f21603I1I = p046LIIi.ILil.m1949L111(';', this.f21604IL1Iii, this.f21605ILil);
        int i = this.f421IL;
        int i2 = this.f21605ILil;
        if (i <= i2) {
            this.f421IL = p046LIIi.ILil.m1949L111(Typography.less, this.f21604IL1Iii, i2);
        }
        int iM1949L111 = p046LIIi.ILil.m1949L111(FilenameUtils.EXTENSION_SEPARATOR, this.f21604IL1Iii, this.f21605ILil);
        int i3 = this.f421IL;
        int i4 = this.f21605ILil;
        if (i3 > i4 && i3 < this.f21603I1I) {
            this.f21603I1I = i3;
        }
        if (iM1949L111 > i4 && iM1949L111 < this.f21603I1I) {
            this.f21603I1I = iM1949L111;
        }
        char[] cArr = this.f21604IL1Iii;
        int i5 = this.f21603I1I;
        this.f21605ILil = i5;
        return p046LIIi.ILil.iI(cArr, i4, i5);
    }

    public boolean IL1Iii() {
        int i = this.f21605ILil;
        return i < 0 || i >= this.f21604IL1Iii.length;
    }

    public int ILil() {
        int i;
        int i2 = this.f21605ILil;
        if (this.f422lLi1LL) {
            while (true) {
                char c = this.f21604IL1Iii[i2];
                if (c == '0' || c == '1' || c == '@') {
                    if (i2 == this.f21605ILil) {
                        break;
                    }
                    i2++;
                } else {
                    if (c != '[') {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            while (this.f21604IL1Iii[i2] == '[') {
                i2++;
            }
        }
        char[] cArr = this.f21604IL1Iii;
        char c2 = cArr[i2];
        if (c2 == 'L' || c2 == 'T') {
            this.f21603I1I = p046LIIi.ILil.m1949L111(';', cArr, this.f21605ILil);
            int i3 = this.f421IL;
            int i4 = this.f21605ILil;
            if (i3 <= i4) {
                this.f421IL = p046LIIi.ILil.m1949L111(Typography.less, this.f21604IL1Iii, i4);
            }
            int i5 = this.f421IL;
            if (i5 > this.f21605ILil && i5 < this.f21603I1I) {
                this.f21603I1I = i5;
            } else if (this.f21603I1I == -1) {
                this.f21603I1I = this.f21604IL1Iii.length + 1;
            }
        } else {
            this.f21603I1I = i2;
        }
        if (this.f21606Ilil || (i = this.f21603I1I) != this.f421IL) {
            this.f21605ILil = this.f21603I1I + 1;
        } else {
            this.f21605ILil = m671lLi1LL(i) + 1;
            this.f421IL = -1;
        }
        return this.f21603I1I;
    }

    public final void Ilil() {
        StringBuilder sb = new StringBuilder();
        int iM671lLi1LL = this.f21605ILil;
        if (this.f21604IL1Iii[0] == '<') {
            iM671lLi1LL++;
        }
        int i = 0;
        while (true) {
            char[] cArr = this.f21604IL1Iii;
            if (iM671lLi1LL >= cArr.length) {
                sb.append(cArr, i, iM671lLi1LL - i);
                char[] cArr2 = new char[sb.length()];
                this.f21604IL1Iii = cArr2;
                sb.getChars(0, cArr2.length, cArr2, 0);
                return;
            }
            if (cArr[iM671lLi1LL] == '<') {
                sb.append(cArr, i, iM671lLi1LL - i);
                iM671lLi1LL = m671lLi1LL(iM671lLi1LL);
                i = iM671lLi1LL;
            }
            iM671lLi1LL++;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[] m670IL() {
        int i = this.f21605ILil;
        int i2 = this.f421IL;
        int i3 = this.f21603I1I;
        int iM671lLi1LL = m671lLi1LL(ILil());
        this.f21605ILil = i;
        this.f421IL = i2;
        this.f21603I1I = i3;
        return p046LIIi.ILil.iI(this.f21604IL1Iii, i, iM671lLi1LL + 1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m671lLi1LL(int i) {
        char[] cArr = this.f21604IL1Iii;
        if (cArr[i] != '<') {
            return i;
        }
        int length = cArr.length;
        int i2 = i + 1;
        int i3 = 0;
        while (i2 < length) {
            char c = this.f21604IL1Iii[i2];
            if (c == '<') {
                i3++;
            } else if (c == '>' && i3 - 1 < 0) {
                return i2 + 1;
            }
            i2++;
        }
        return i2;
    }

    public String toString() {
        int i = this.f21605ILil;
        if (i >= 0) {
            char[] cArr = this.f21604IL1Iii;
            if (i <= cArr.length) {
                StringBuilder sb = new StringBuilder(new String(p046LIIi.ILil.iI(cArr, 0, i)));
                sb.append(" ^ ");
                char[] cArr2 = this.f21604IL1Iii;
                sb.append(new String(p046LIIi.ILil.iI(cArr2, this.f21605ILil, cArr2.length)));
                return sb.toString();
            }
        }
        return new String(this.f21604IL1Iii) + " @ " + this.f21605ILil;
    }

    public Li1IL1(char[] cArr) {
        this(cArr, true);
    }
}
