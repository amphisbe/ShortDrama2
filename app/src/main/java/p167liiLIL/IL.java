package p167liiLIL;

import LlIII.C1;
import LlIII.IiL;
import java.io.File;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;
import p046LIIi.ILil;
import p135ii1LI1.Lil;

/* JADX INFO: renamed from: li丨丨iLIL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final char f17235lLi1LL = "|".charAt(0);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public char f31371I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f31372IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Lil f31373ILil = new Lil();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public IiL f31374Ilil = new IiL();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii f17236IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m13284iILLL1(char[] cArr, char[] cArr2, int i) {
        if (cArr == null) {
            return true;
        }
        int length = cArr.length;
        int length2 = cArr2.length;
        if (length == 0) {
            return i != 0;
        }
        if (length2 == 0) {
            return (i & 2) != 0 && length == 1 && cArr[0] == '*';
        }
        int i2 = i & 399;
        if (i2 == 0) {
            return length == length2 && ILil.llliI(cArr, cArr2, false);
        }
        if (i2 == 1) {
            return length <= length2 && ILil.m1970lliiI1(cArr, cArr2, false);
        }
        if (i2 == 2) {
            return ILil.m1963ill(cArr, cArr2, false);
        }
        if (i2 == 4) {
            return Pattern.compile(new String(cArr)).matcher(new String(cArr2)).matches();
        }
        if (i2 != 128) {
            if (i2 != 136) {
                if (i2 != 256) {
                    if (i2 != 264) {
                        switch (i2) {
                            case 8:
                                if (cArr[0] != cArr2[0] || length != length2 || !ILil.I11li1(cArr, cArr2)) {
                                }
                                break;
                            case 9:
                                if (cArr[0] != cArr2[0] || length > length2 || !ILil.m1941IIiI(cArr, cArr2)) {
                                }
                                break;
                        }
                        return true;
                    }
                }
            }
            return cArr[0] == cArr2[0] && ILil.m1969lLi1LL(cArr, cArr2, false);
        }
        if (ILil.m1969lLi1LL(cArr, cArr2, false)) {
            return true;
        }
        return length <= length2 && ILil.m1970lliiI1(cArr, cArr2, false);
    }

    public File I1I() {
        IL1Iii iL1Iii = this.f17236IL;
        if (iL1Iii == null) {
            return null;
        }
        return iL1Iii.f31360IL1Iii.mo13259IiL();
    }

    public void IL1Iii(char[] cArr, char[] cArr2, String str) {
        this.f31374Ilil.ILil(cArr, cArr2, str);
    }

    public void ILL() {
        this.f31374Ilil = new IiL();
        IL1Iii iL1Iii = new IL1Iii(this.f17236IL.f31360IL1Iii);
        this.f17236IL = iL1Iii;
        iL1Iii.m13271iILLL1(false);
    }

    public String ILil(String str) {
        int iIndexOf = str.indexOf("|");
        if (iIndexOf != -1 || str.length() > (iIndexOf = this.f31372IL1Iii.length())) {
            return str.substring(iIndexOf + 1);
        }
        throw new IllegalArgumentException("Document path " + str + " must be relative to " + this.f31372IL1Iii);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m13285ILl() {
        IL1Iii iL1Iii = this.f17236IL;
        if (iL1Iii != null) {
            iL1Iii.I11L();
        }
    }

    public boolean Ilil() {
        return this.f31374Ilil.m13293IL();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL m13286IL() {
        IL1Iii iL1Iii = this.f17236IL;
        if (iL1Iii == null) {
            return null;
        }
        return iL1Iii.f31360IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILil[] m13287IiL(char[][] cArr, char[] cArr2, int i) {
        if (this.f31374Ilil.m13294lLi1LL() && this.f31373ILil.m10999IL()) {
            try {
                m13288Ll1();
            } finally {
                this.f31373ILil.m11000lLi1LL();
            }
        }
        int i2 = i & 399;
        IiL iiLI1I = this.f31374Ilil.m13293IL() ? this.f31374Ilil.I1I(cArr, cArr2, i2, this.f17236IL.I1I(cArr, cArr2, i2, this.f31374Ilil)) : this.f17236IL.I1I(cArr, cArr2, i2, null);
        if (iiLI1I == null) {
            return null;
        }
        ILil[] iLilArr = new ILil[iiLI1I.f2034L11];
        int i3 = 0;
        for (Object obj : iiLI1I.f2037) {
            ILil iLil = (ILil) obj;
            if (iLil != null) {
                iLilArr[i3] = iLil;
                i3++;
            }
        }
        return iLilArr;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String[] m13289L11I(String str) {
        C1 c1IL1Iii;
        if (this.f31374Ilil.m13293IL()) {
            c1IL1Iii = this.f17236IL.IL1Iii(str, this.f31374Ilil);
            this.f31374Ilil.IL1Iii(str, c1IL1Iii);
        } else {
            c1IL1Iii = this.f17236IL.IL1Iii(str, null);
        }
        int i = c1IL1Iii.f2076;
        if (i == 0) {
            return null;
        }
        String[] strArr = new String[i];
        int i2 = 0;
        for (Object obj : c1IL1Iii.f2075ill) {
            if (obj != null) {
                strArr[i2] = (String) obj;
                i2++;
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m13290lIiI() {
        IL1Iii iL1Iii = this.f17236IL;
        if (iL1Iii != null) {
            iL1Iii.m13278lL();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m13291lLi1LL() {
        return this.f31371I1I == f17235lLi1LL;
    }

    public String toString() {
        return "Index for " + this.f31372IL1Iii;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m13292il(String str) {
        this.f31374Ilil.Ilil(str);
    }

    public IL(lLi1LL lli1ll, String str, boolean z) {
        this.f31371I1I = IOUtils.DIR_SEPARATOR_UNIX;
        this.f31372IL1Iii = str;
        IL1Iii iL1Iii = new IL1Iii(lli1ll);
        this.f17236IL = iL1Iii;
        iL1Iii.m13271iILLL1(z);
        if (z) {
            this.f31371I1I = this.f17236IL.f17231lIlii;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m13288Ll1() {
        if (!Ilil()) {
            return;
        }
        IL1Iii iL1Iii = this.f17236IL;
        iL1Iii.f17231lIlii = this.f31371I1I;
        this.f17236IL = iL1Iii.ILL(this.f31374Ilil);
        this.f31374Ilil = new IiL();
    }
}
