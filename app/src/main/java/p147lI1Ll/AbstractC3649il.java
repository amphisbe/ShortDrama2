package p147lI1Ll;

import androidx.webkit.ProxyConfig;
import java.util.regex.Pattern;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import p046LIIi.ILil;
import p135ii1LI1.IiL;
import p274Il1.iILLL1;

/* JADX INFO: renamed from: lI1丨Ll.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class AbstractC3649il extends I1I {

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public static char[][] f31040L1iI1 = {IiL.f30732LlLI1};

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public static IL1Iii f31041lL = new IL1Iii(1001);

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f31042I1;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f16904I;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public char[][] f16905LIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public Pattern[] f16906LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public char[] f31043i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f31044iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public char[] f31045iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public char f16907iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public char[][] f16908iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public char[][] f16909ili11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f16910i11i;

    /* JADX INFO: renamed from: lI1丨Ll.丨il$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f31046I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public char[][] f31047IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f31048ILil = 0;

        public char[] IL1Iii(char[] cArr) {
            int length = this.f31047IL1Iii.length;
            int iM1966lIII = ILil.m1966lIII(cArr) % length;
            while (true) {
                char[][] cArr2 = this.f31047IL1Iii;
                char[] cArr3 = cArr2[iM1966lIII];
                if (cArr3 == null) {
                    cArr2[iM1966lIII] = cArr;
                    int i = this.f31048ILil + 1;
                    this.f31048ILil = i;
                    if (i > this.f31046I1I) {
                        ILil();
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

        public void ILil() {
            IL1Iii iL1Iii = new IL1Iii(this.f31048ILil * 2);
            int length = this.f31047IL1Iii.length;
            while (true) {
                length--;
                if (length < 0) {
                    this.f31047IL1Iii = iL1Iii.f31047IL1Iii;
                    this.f31048ILil = iL1Iii.f31048ILil;
                    this.f31046I1I = iL1Iii.f31046I1I;
                    return;
                } else {
                    char[] cArr = this.f31047IL1Iii[length];
                    if (cArr != null) {
                        iL1Iii.IL1Iii(cArr);
                    }
                }
            }
        }

        public IL1Iii(int i) {
            this.f31046I1I = i;
            int i2 = (int) (i * 1.5f);
            this.f31047IL1Iii = new char[i == i2 ? i2 + 1 : i2][];
        }
    }

    public AbstractC3649il(char[] cArr, char[] cArr2, char[][] cArr3, char[] cArr4, char c, int i) {
        this(i);
        m12874llL1ii(cArr);
        this.f31043i1 = this.f16894IIiI ? cArr2 : ILil.m1961iiIIi11(cArr2);
        if (this.f16894IIiI || cArr3 == null) {
            this.f16909ili11 = cArr3;
        } else {
            int length = cArr3.length;
            this.f16909ili11 = new char[length][];
            for (int i2 = 0; i2 < length; i2++) {
                this.f16909ili11[i2] = ILil.m1961iiIIi11(cArr3[i2]);
            }
        }
        if (!this.f16894IIiI && !this.f16897lliiI1) {
            cArr4 = ILil.m1961iiIIi11(cArr4);
        }
        this.f31045iIilII1 = cArr4;
        this.f16907iILilI = c;
        this.f20400LlIl = ((this.f31043i1 == null || this.f16909ili11 == null) && c == 0) ? false : true;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static char[] m12872lIlii(int i, char[] cArr, char[] cArr2, char[][] cArr3, boolean z) {
        int length;
        int length2 = cArr == null ? 0 : cArr.length;
        int length3 = cArr2 == null ? 0 : cArr2.length;
        if (cArr3 != null) {
            int length4 = cArr3.length;
            int i2 = 0;
            length = 0;
            while (i2 < length4) {
                length += cArr3[i2].length;
                i2++;
                if (i2 < length4) {
                    length++;
                }
            }
        } else {
            length = 0;
        }
        int i3 = length2 + length3 + length;
        int i4 = i3 + 5;
        if (z) {
            i4 = i3 + 7;
        }
        char[] cArr4 = new char[i4];
        if (length2 > 0) {
            System.arraycopy(cArr, 0, cArr4, 0, length2);
        } else {
            length2 = 0;
        }
        int i5 = length2 + 1;
        cArr4[length2] = IOUtils.DIR_SEPARATOR_UNIX;
        if (length3 > 0) {
            System.arraycopy(cArr2, 0, cArr4, i5, length3);
            i5 += length3;
        }
        int i6 = i5 + 1;
        cArr4[i5] = IOUtils.DIR_SEPARATOR_UNIX;
        if (cArr3 != null && length > 0) {
            int length5 = cArr3.length;
            int i7 = 0;
            while (i7 < length5) {
                char[] cArr5 = cArr3[i7];
                int length6 = cArr5.length;
                System.arraycopy(cArr5, 0, cArr4, i6, length6);
                i6 += length6;
                i7++;
                if (i7 < length5) {
                    cArr4[i6] = FilenameUtils.EXTENSION_SEPARATOR;
                    i6++;
                }
            }
        }
        cArr4[i6] = IOUtils.DIR_SEPARATOR_UNIX;
        cArr4[i6 + 1] = (char) i;
        cArr4[i6 + 2] = (char) (i >> 16);
        if (z) {
            cArr4[i6 + 3] = IOUtils.DIR_SEPARATOR_UNIX;
            cArr4[i6 + 4] = 'S';
        }
        return cArr4;
    }

    @Override // p274Il1.iILLL1
    public void I1I(char[] cArr) {
        int iM1949L111 = ILil.m1949L111(IOUtils.DIR_SEPARATOR_UNIX, cArr, 0);
        this.f31045iIilII1 = ILil.iI(cArr, 0, iM1949L111);
        int i = iM1949L111 + 1;
        if (cArr[i] == '/') {
            this.f31043i1 = ILil.f22451IL1Iii;
        } else {
            int iM1949L1112 = ILil.m1949L111(IOUtils.DIR_SEPARATOR_UNIX, cArr, i);
            this.f31043i1 = f31041lL.IL1Iii(ILil.iI(cArr, i, iM1949L1112));
            i = iM1949L1112;
        }
        int length = cArr.length;
        int i2 = length - 1;
        boolean z = cArr[i2] == 'S';
        this.f16910i11i = z;
        if (z) {
            i2 = length - 3;
        }
        this.f31042I1 = cArr[i2 - 1] + (cArr[i2] << 16);
        iIi1();
        int i3 = i + 1;
        int i4 = i2 - 2;
        if (i3 == i4) {
            this.f16909ili11 = ILil.f22452ILil;
        } else if (i4 == i + 2 && cArr[i3] == '0') {
            this.f16909ili11 = IiL.f16073L111;
        } else {
            this.f16909ili11 = ILil.m1950LIl(FilenameUtils.EXTENSION_SEPARATOR, cArr, i3, i4);
        }
    }

    @Override // p147lI1Ll.I1I
    public StringBuffer LlLI1(StringBuffer stringBuffer) {
        char c = this.f16907iILilI;
        if (c == 'A') {
            stringBuffer.append("AnnotationTypeDeclarationPattern: pkg<");
        } else if (c == 'C') {
            stringBuffer.append("ClassDeclarationPattern: pkg<");
        } else if (c == 'E') {
            stringBuffer.append("EnumDeclarationPattern: pkg<");
        } else if (c != 'I') {
            switch (c) {
                case '\t':
                    stringBuffer.append("ClassAndEnumDeclarationPattern: pkg<");
                    break;
                case '\n':
                    stringBuffer.append("ClassAndInterfaceDeclarationPattern: pkg<");
                    break;
                case 11:
                    stringBuffer.append("InterfaceAndAnnotationDeclarationPattern: pkg<");
                    break;
                default:
                    stringBuffer.append("TypeDeclarationPattern: pkg<");
                    break;
            }
        } else {
            stringBuffer.append("InterfaceDeclarationPattern: pkg<");
        }
        char[] cArr = this.f31043i1;
        if (cArr != null) {
            stringBuffer.append(cArr);
        } else {
            stringBuffer.append(ProxyConfig.MATCH_ALL_SCHEMES);
        }
        stringBuffer.append(">, enclosing<");
        if (this.f16909ili11 != null) {
            int i = 0;
            while (true) {
                char[][] cArr2 = this.f16909ili11;
                if (i < cArr2.length) {
                    stringBuffer.append(cArr2[i]);
                    if (i < this.f16909ili11.length - 1) {
                        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    }
                    i++;
                }
            }
        } else {
            stringBuffer.append(ProxyConfig.MATCH_ALL_SCHEMES);
        }
        stringBuffer.append(">, type<");
        char[] cArr3 = this.f31045iIilII1;
        if (cArr3 != null) {
            stringBuffer.append(cArr3);
        } else {
            stringBuffer.append(ProxyConfig.MATCH_ALL_SCHEMES);
        }
        stringBuffer.append(">");
        return super.LlLI1(stringBuffer);
    }

    public void iIi1() {
        int i = this.f31042I1 & 25088;
        if (i == 512) {
            this.f16907iILilI = 'I';
            return;
        }
        if (i == 8192 || i == 8704) {
            this.f16907iILilI = 'A';
        } else if (i != 16384) {
            this.f16907iILilI = 'C';
        } else {
            this.f16907iILilI = 'E';
        }
    }

    @Override // p274Il1.iILLL1
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean mo12873iILLL1(iILLL1 iilll1) {
        AbstractC3649il abstractC3649il = (AbstractC3649il) iilll1;
        char c = this.f16907iILilI;
        char c2 = abstractC3649il.f16907iILilI;
        if ((c != c2 && c != 0 && !Lil(c, c2)) || !m17121IiL(this.f31045iIilII1, abstractC3649il.f31045iIilII1)) {
            return false;
        }
        char[] cArr = this.f31043i1;
        if (cArr != null && !ILil.llliI(cArr, abstractC3649il.f31043i1, m12861ILl())) {
            return false;
        }
        char[][] cArr2 = this.f16909ili11;
        if (cArr2 == null) {
            return true;
        }
        if (cArr2.length == 0) {
            return abstractC3649il.f16909ili11.length == 0;
        }
        if (cArr2.length == 1) {
            char[][] cArr3 = abstractC3649il.f16909ili11;
            if (cArr3.length == 1) {
                return ILil.llliI(cArr2[0], cArr3[0], m12861ILl());
            }
        }
        char[][] cArr4 = abstractC3649il.f16909ili11;
        if (cArr4 == IiL.f16073L111) {
            return true;
        }
        return ILil.m19781(cArr2, cArr4, m12861ILl());
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m12874llL1ii(char[] cArr) {
        String str;
        if (cArr == null) {
            return;
        }
        String str2 = new String(p274Il1.IL1Iii.f20398LIll);
        String[] strArrSplit = new String(cArr).split(String.valueOf(ILil.f22453Ilil));
        int length = strArrSplit.length;
        if (!this.f31044iI || length <= 0 || (str = strArrSplit[0]) == null || str.length() <= 0 || strArrSplit[0].charAt(0) != '0') {
            for (int i = 0; i < length; i++) {
                String strTrim = strArrSplit[i].trim();
                strArrSplit[i] = strTrim;
                if (str2.equals(strTrim)) {
                    strArrSplit[i] = "";
                }
            }
        } else {
            strArrSplit[0] = strArrSplit[0].substring(1);
            this.f16906LlLiLL = new Pattern[length];
            for (int i2 = 0; i2 < length; i2++) {
                this.f16906LlLiLL[i2] = Pattern.compile(strArrSplit[i2]);
            }
        }
        this.f16905LIl = new char[length][];
        for (int i3 = 0; i3 < length; i3++) {
            String str3 = strArrSplit[i3];
            this.f16905LIl[i3] = str3 != null ? str3.toCharArray() : ILil.f22451IL1Iii;
        }
    }

    public AbstractC3649il(char[] cArr, char[][] cArr2, char[] cArr3, char c, int i) {
        this(null, cArr, cArr2, cArr3, c, i);
    }

    public AbstractC3649il(int i) {
        super(8, i);
        this.f16905LIl = null;
        this.f31044iI = false;
        this.f16906LlLiLL = null;
        this.f16904I = false;
        this.f16908iiIIi11 = null;
        this.f16910i11i = false;
    }
}
