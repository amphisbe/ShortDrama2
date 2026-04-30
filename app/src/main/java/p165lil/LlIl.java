package p165lil;

import com.thinkup.core.common.n.mo;
import java.io.File;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: li丨l.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LlIl implements InterfaceC1101, Cloneable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final String[] f17205IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final LlIl f31339LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final boolean f17206LlIl;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final LlIl f17207lliiI1;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f17208L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f17209ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String[] f17210;

    public LlIl() {
        this.f17209ill = null;
    }

    @Override // p165lil.InterfaceC1101
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LlIl)) {
            return false;
        }
        LlIl llIl2 = (LlIl) obj;
        if ((this.f17208L11 & (-13)) != (llIl2.f17208L11 & (-13))) {
            return false;
        }
        String[] strArr = llIl2.f17210;
        int length = this.f17210.length;
        if (length != strArr.length) {
            return false;
        }
        do {
            length--;
            if (length < 0) {
                String str = this.f17209ill;
                String str2 = llIl2.f17209ill;
                return str == str2 || (str != null && str.equals(str2));
            }
        } while (this.f17210[length].equals(strArr[length]));
        return false;
    }

    static {
        f17206LlIl = File.separatorChar == '\\';
        f17205IIiI = new String[0];
        f17207lliiI1 = new LlIl("");
        f31339LLL = new LlIl("/");
    }

    public static boolean I11li1(String str, boolean z) {
        LlIl llIl2 = new LlIl(str, z);
        int iI1 = llIl2.i1();
        for (int i = 0; i < iI1; i++) {
            if (!m13213lL(llIl2.mo13227lIII(i), z)) {
                return false;
            }
        }
        return true;
    }

    public static InterfaceC1101 Lil(String str) {
        int iIndexOf = str.indexOf(58) + 1;
        String strSubstring = null;
        if (iIndexOf <= 0) {
            return new LlIl().m13229llL1ii(null, str, f17206LlIl);
        }
        int length = str.length();
        if (iIndexOf == length || str.charAt(iIndexOf) != ':') {
            strSubstring = str.substring(0, iIndexOf);
            str = str.substring(iIndexOf, length);
        }
        if (str.indexOf(58) == -1) {
            return new LlIl().m13229llL1ii(strSubstring, str, f17206LlIl);
        }
        char[] charArray = str.toCharArray();
        int length2 = charArray.length;
        int i = 0;
        int i2 = 0;
        while (i < length2 && (charArray[i] != ':' || (i = i + 1) < length2)) {
            charArray[i2] = charArray[i];
            i2++;
            i++;
        }
        return new LlIl().m13229llL1ii(strSubstring, new String(charArray, 0, i2), f17206LlIl);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static InterfaceC1101 m13212lIiI(String str) {
        return new LlIl(str);
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public InterfaceC1101 mo13214I1L11L(String str) {
        if (str != null) {
            LlLLL.m13237lLi1LL(str.indexOf(58) == str.length() - 1, "Last character should be the device separator");
        }
        String str2 = this.f17209ill;
        return (str == str2 || (str != null && str.equals(str2))) ? this : new LlIl(str, this.f17210, this.f17208L11);
    }

    public final boolean IL1Iii() {
        for (String str : this.f17210) {
            if (str.charAt(0) == '.' && (str.equals("..") || str.equals(mo.ono))) {
                ILil();
                if (this.f17210.length == 0) {
                    this.f17208L11 &= 3;
                }
                this.f17208L11 = (this.f17208L11 & 15) | (m13216IL() << 4);
                return true;
            }
        }
        return false;
    }

    @Override // p165lil.InterfaceC1101
    public boolean ILL() {
        return (this.f17208L11 & 1) != 0;
    }

    public final void ILil() {
        int i;
        int length = this.f17210.length;
        String[] strArr = new String[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = this.f17210[i3];
            if (str.equals("..")) {
                if (i2 == 0) {
                    if (!ILL()) {
                        i = i2 + 1;
                        strArr[i2] = str;
                        i2 = i;
                    }
                } else if ("..".equals(strArr[i2 - 1])) {
                    strArr[i2] = "..";
                    i2++;
                } else {
                    i2--;
                }
            } else if (!str.equals(mo.ono) || length == 1) {
                i = i2 + 1;
                strArr[i2] = str;
                i2 = i;
            }
        }
        if (i2 == length) {
            return;
        }
        String[] strArr2 = new String[i2];
        System.arraycopy(strArr, 0, strArr2, 0, i2);
        this.f17210 = strArr2;
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String mo13215ILl() {
        String[] strArr = this.f17210;
        int length = strArr.length;
        if (length == 0) {
            return null;
        }
        return strArr[length - 1];
    }

    public final int Ilil() {
        String str = this.f17209ill;
        int length = str != null ? str.length() : 0;
        int i = this.f17208L11;
        if ((i & 1) != 0) {
            length++;
        }
        if ((i & 2) != 0) {
            length++;
        }
        int length2 = this.f17210.length;
        if (length2 > 0) {
            for (int i2 = 0; i2 < length2; i2++) {
                length += this.f17210[i2].length();
            }
            length += length2 - 1;
        }
        return (this.f17208L11 & 4) != 0 ? length + 1 : length;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m13216IL() {
        String str = this.f17209ill;
        int iHashCode = str == null ? 17 : str.hashCode();
        int length = this.f17210.length;
        for (int i = 0; i < length; i++) {
            iHashCode = (iHashCode * 37) + this.f17210[i].hashCode();
        }
        return iHashCode;
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo13217IiL(String str) {
        return m13213lL(str, (this.f17208L11 & 8) != 0);
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String[] mo13218L11() {
        String[] strArr = this.f17210;
        String[] strArr2 = new String[strArr.length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    @Override // p165lil.InterfaceC1101
    public File L1iI1() {
        return new File(mo13234LLlI1());
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean mo13219LIl() {
        return this.f17209ill == null && (this.f17208L11 & 2) != 0;
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean mo13220LIll(String str) {
        return I11li1(str, (this.f17208L11 & 8) != 0);
    }

    @Override // p165lil.InterfaceC1101
    public boolean LlLI1(InterfaceC1101 interfaceC1101) {
        String str = this.f17209ill;
        if (str == null) {
            if (interfaceC1101.mo13222Ll1() != null) {
                return false;
            }
        } else if (!str.equalsIgnoreCase(interfaceC1101.mo13222Ll1())) {
            return false;
        }
        if (isEmpty() || (iIi1() && interfaceC1101.ILL())) {
            return true;
        }
        int length = this.f17210.length;
        if (length > interfaceC1101.i1()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!this.f17210[i].equals(interfaceC1101.mo13227lIII(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String mo13222Ll1() {
        return this.f17209ill;
    }

    public int hashCode() {
        return this.f17208L11 & (-13);
    }

    @Override // p165lil.InterfaceC1101
    public int i1() {
        return this.f17210.length;
    }

    public boolean iIi1() {
        return this == f31339LLL || (this.f17210.length == 0 && (this.f17208L11 & 7) == 1);
    }

    @Override // p165lil.InterfaceC1101
    public boolean iIilII1() {
        return (this.f17208L11 & 4) != 0;
    }

    @Override // p165lil.InterfaceC1101
    public InterfaceC1101 iIlLiL(int i) {
        if (i == 0) {
            return this;
        }
        if (i >= this.f17210.length) {
            return new LlIl(this.f17209ill, f17205IIiI, this.f17208L11 & 11);
        }
        LlLLL.IL1Iii(i > 0);
        String[] strArr = this.f17210;
        int length = strArr.length - i;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, length);
        return new LlIl(this.f17209ill, strArr2, this.f17208L11);
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public InterfaceC1101 mo13224iILLL1(String str) {
        if (str.indexOf(47) != -1 || str.indexOf(92) != -1 || str.indexOf(58) != -1) {
            return llI(new LlIl(str, (this.f17208L11 & 8) != 0));
        }
        int length = str.length();
        if (length < 3) {
            if (length == 0 || mo.ono.equals(str)) {
                return this;
            }
            if ("..".equals(str)) {
                return iIlLiL(1);
            }
        }
        String[] strArr = this.f17210;
        int length2 = strArr.length;
        String[] strArr2 = new String[length2 + 1];
        System.arraycopy(strArr, 0, strArr2, 0, length2);
        strArr2[length2] = str;
        return new LlIl(this.f17209ill, strArr2, this.f17208L11 & (-5));
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public InterfaceC1101 mo13226ill(int i) {
        if (i == 0) {
            return new LlIl(this.f17209ill, f17205IIiI, this.f17208L11 & 11);
        }
        if (i >= this.f17210.length) {
            return this;
        }
        LlLLL.m13237lLi1LL(i > 0, "Invalid parameter to Path.uptoSegment");
        String[] strArr = new String[i];
        System.arraycopy(this.f17210, 0, strArr, 0, i);
        return new LlIl(this.f17209ill, strArr, this.f17208L11);
    }

    @Override // p165lil.InterfaceC1101
    public boolean isEmpty() {
        return this.f17210.length == 0 && (this.f17208L11 & 7) != 1;
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public String mo13227lIII(int i) {
        String[] strArr = this.f17210;
        if (i >= strArr.length) {
            return null;
        }
        return strArr[i];
    }

    @Override // p165lil.InterfaceC1101
    public InterfaceC1101 llI(InterfaceC1101 interfaceC1101) {
        if (interfaceC1101 == null || interfaceC1101.i1() == 0) {
            return this;
        }
        if (isEmpty()) {
            if (((this.f17208L11 & 8) == 0) == interfaceC1101.mo13217IiL(":")) {
                return interfaceC1101.mo13214I1L11L(this.f17209ill).l1Lll().mo13225iILilI(mo13219LIl());
            }
        }
        if (iIi1()) {
            if (((this.f17208L11 & 8) == 0) == interfaceC1101.mo13217IiL(":")) {
                return interfaceC1101.mo13214I1L11L(this.f17209ill).mo132351().mo13225iILilI(mo13219LIl());
            }
        }
        int length = this.f17210.length;
        int iI1 = interfaceC1101.i1();
        String[] strArr = new String[length + iI1];
        System.arraycopy(this.f17210, 0, strArr, 0, length);
        for (int i = 0; i < iI1; i++) {
            strArr[length + i] = interfaceC1101.mo13227lIII(i);
        }
        LlIl llIl2 = new LlIl(this.f17209ill, strArr, (this.f17208L11 & 11) | (interfaceC1101.iIilII1() ? 4 : 0));
        String str = strArr[length];
        if (!str.equals("..") && !str.equals(mo.ono)) {
            return llIl2;
        }
        llIl2.IL1Iii();
        return llIl2;
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public InterfaceC1101 mo13232i11i(int i) {
        if (i == 0) {
            return this;
        }
        if (i >= this.f17210.length) {
            return new LlIl(this.f17209ill, f17205IIiI, this.f17208L11 & 8);
        }
        LlLLL.IL1Iii(i > 0);
        String[] strArr = this.f17210;
        int length = strArr.length - i;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, i, strArr2, 0, length);
        return new LlIl(this.f17209ill, strArr2, this.f17208L11 & 12);
    }

    public LlIl(String str) {
        this(str, f17206LlIl);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m13213lL(String str, boolean z) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '/') {
                return false;
            }
            if (z && (cCharAt == '\\' || cCharAt == ':')) {
                return false;
            }
        }
        return true;
    }

    public final String I1I(String str) {
        if (str.length() < 3 || str.indexOf("//", 1) == -1) {
            return str;
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        int i = 0;
        boolean z = false;
        for (int i2 = 0; i2 < charArray.length; i2++) {
            char c = charArray[i2];
            if (c == '/') {
                if (z) {
                    if (this.f17209ill == null && i2 == 1) {
                        cArr[i] = c;
                        i++;
                    }
                } else {
                    cArr[i] = c;
                    i++;
                    z = true;
                }
            } else {
                cArr[i] = c;
                i++;
                z = false;
            }
        }
        return new String(cArr, 0, i);
    }

    @Override // p165lil.InterfaceC1101
    public String LL1IL() {
        int iIlil = Ilil();
        if (iIlil <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(iIlil);
        String str = this.f17209ill;
        if (str != null) {
            sb.append(str);
        }
        if ((this.f17208L11 & 1) != 0) {
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        }
        if ((this.f17208L11 & 2) != 0) {
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        }
        int length = this.f17210.length;
        for (int i = 0; i < length; i++) {
            if (this.f17210[i].indexOf(58) >= 0) {
                m13233il(this.f17210[i], sb);
            } else {
                sb.append(this.f17210[i]);
            }
            if (i < length - 1 || (this.f17208L11 & 4) != 0) {
                sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            }
        }
        return sb.toString();
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public InterfaceC1101 mo13221LlIl(String str) {
        if (!iIi1() && !isEmpty() && !iIilII1()) {
            String[] strArr = this.f17210;
            int length = strArr.length;
            String[] strArr2 = new String[length];
            int i = length - 1;
            System.arraycopy(strArr, 0, strArr2, 0, i);
            strArr2[i] = String.valueOf(this.f17210[i]) + FilenameUtils.EXTENSION_SEPARATOR + str;
            return new LlIl(this.f17209ill, strArr2, this.f17208L11);
        }
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String[] m13223L11I(String str) {
        int i;
        int iM13230lLi1LL = m13230lLi1LL(str);
        if (iM13230lLi1LL == 0) {
            return f17205IIiI;
        }
        String[] strArr = new String[iM13230lLi1LL];
        int length = str.length();
        if (str.charAt(0) == '/') {
            i = 1;
        } else {
            i = 0;
        }
        if (i == 1 && length > 1 && str.charAt(1) == '/') {
            i = 2;
        }
        int i2 = length - 1;
        if (str.charAt(i2) == '/') {
            i2 = length - 2;
        }
        for (int i3 = 0; i3 < iM13230lLi1LL; i3++) {
            int iIndexOf = str.indexOf(47, i);
            if (iIndexOf == -1) {
                strArr[i3] = str.substring(i, i2 + 1);
            } else {
                strArr[i3] = str.substring(i, iIndexOf);
            }
            i = iIndexOf + 1;
        }
        return strArr;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public InterfaceC1101 mo13225iILilI(boolean z) {
        int i;
        String str;
        if (!(mo13219LIl() ^ z)) {
            return this;
        }
        int i2 = this.f17208L11;
        if (z) {
            i = i2 | 3;
        } else {
            i = i2 & 13;
        }
        if (z) {
            str = null;
        } else {
            str = this.f17209ill;
        }
        return new LlIl(str, this.f17210, i);
    }

    @Override // p165lil.InterfaceC1101
    public InterfaceC1101 l1Lll() {
        if (!ILL()) {
            return this;
        }
        return new LlIl(this.f17209ill, this.f17210, this.f17208L11 & 12);
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public InterfaceC1101 mo13228lIlii() {
        if (!iIilII1()) {
            return this;
        }
        return new LlIl(this.f17209ill, this.f17210, this.f17208L11 & 11);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final InterfaceC1101 m13229llL1ii(String str, String str2, boolean z) {
        int i;
        boolean z2;
        LlLLL.I1I(str2);
        this.f17209ill = str;
        String strI1I = I1I(str2);
        int length = strI1I.length();
        boolean z3 = false;
        if (length < 2) {
            if (length == 1 && strI1I.charAt(0) == '/') {
                this.f17208L11 = 1;
            } else {
                this.f17208L11 = 0;
            }
        } else {
            if (strI1I.charAt(0) == '/') {
                i = 1;
            } else {
                i = 0;
            }
            if (i != 0 && strI1I.charAt(1) == '/') {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((!z2 || length != 2) && strI1I.charAt(length - 1) == '/') {
                z3 = true;
            }
            this.f17208L11 = i;
            if (z2) {
                this.f17208L11 = i | 2;
            }
            if (z3) {
                this.f17208L11 |= 4;
            }
        }
        if (z) {
            this.f17208L11 |= 8;
        }
        this.f17210 = m13223L11I(strI1I);
        if (!IL1Iii()) {
            this.f17208L11 = (this.f17208L11 & 15) | (m13216IL() << 4);
        }
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m13230lLi1LL(String str) {
        int length = str.length();
        if (length == 0 || (length == 1 && str.charAt(0) == '/')) {
            return 0;
        }
        int i = 1;
        int i2 = -1;
        while (true) {
            int i3 = i2 + 1;
            int iIndexOf = str.indexOf(47, i3);
            if (iIndexOf == -1) {
                break;
            }
            if (iIndexOf != i3 && iIndexOf != length) {
                i++;
            }
            i2 = iIndexOf;
        }
        if (str.charAt(length - 1) == '/') {
            return i - 1;
        }
        return i;
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String mo13231li11() {
        String strMo13215ILl;
        int iLastIndexOf;
        if (iIilII1() || (strMo13215ILl = mo13215ILl()) == null || (iLastIndexOf = strMo13215ILl.lastIndexOf(46)) == -1) {
            return null;
        }
        return strMo13215ILl.substring(iLastIndexOf + 1);
    }

    @Override // p165lil.InterfaceC1101
    public String toString() {
        int length;
        int iIlil = Ilil();
        if (iIlil <= 0) {
            return "";
        }
        char[] cArr = new char[iIlil];
        String str = this.f17209ill;
        if (str != null) {
            length = str.length();
            this.f17209ill.getChars(0, length, cArr, 0);
        } else {
            length = 0;
        }
        int i = this.f17208L11;
        if ((i & 1) != 0) {
            cArr[length] = IOUtils.DIR_SEPARATOR_UNIX;
            length++;
        }
        if ((i & 2) != 0) {
            cArr[length] = IOUtils.DIR_SEPARATOR_UNIX;
            length++;
        }
        int length2 = this.f17210.length - 1;
        if (length2 >= 0) {
            int i2 = 0;
            while (i2 < length2) {
                int length3 = this.f17210[i2].length();
                this.f17210[i2].getChars(0, length3, cArr, length);
                int i3 = length + length3;
                cArr[i3] = IOUtils.DIR_SEPARATOR_UNIX;
                i2++;
                length = i3 + 1;
            }
            int length4 = this.f17210[length2].length();
            this.f17210[length2].getChars(0, length4, cArr, length);
            length += length4;
        }
        if ((this.f17208L11 & 4) != 0) {
            cArr[length] = IOUtils.DIR_SEPARATOR_UNIX;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m13233il(String str, StringBuilder sb) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            sb.append(cCharAt);
            if (cCharAt == ':') {
                sb.append(AbstractJsonLexerKt.COLON);
            }
        }
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public String mo13234LLlI1() {
        int length;
        int iIlil = Ilil();
        if (iIlil <= 0) {
            return "";
        }
        char c = File.separatorChar;
        char[] cArr = new char[iIlil];
        String str = this.f17209ill;
        if (str != null) {
            length = str.length();
            this.f17209ill.getChars(0, length, cArr, 0);
        } else {
            length = 0;
        }
        int i = this.f17208L11;
        if ((i & 1) != 0) {
            cArr[length] = c;
            length++;
        }
        if ((i & 2) != 0) {
            cArr[length] = c;
            length++;
        }
        int length2 = this.f17210.length - 1;
        if (length2 >= 0) {
            int i2 = 0;
            while (i2 < length2) {
                int length3 = this.f17210[i2].length();
                this.f17210[i2].getChars(0, length3, cArr, length);
                int i3 = length + length3;
                cArr[i3] = c;
                i2++;
                length = i3 + 1;
            }
            int length4 = this.f17210[length2].length();
            this.f17210[length2].getChars(0, length4, cArr, length);
            length += length4;
        }
        if ((this.f17208L11 & 4) != 0) {
            cArr[length] = c;
        }
        return new String(cArr);
    }

    @Override // p165lil.InterfaceC1101
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public InterfaceC1101 mo132351() {
        if (ILL()) {
            return this;
        }
        LlIl llIl2 = new LlIl(this.f17209ill, this.f17210, this.f17208L11 | 1);
        if (llIl2.i1() > 0) {
            String strMo13227lIII = llIl2.mo13227lIII(0);
            if (strMo13227lIII.equals("..") || strMo13227lIII.equals(mo.ono)) {
                llIl2.IL1Iii();
            }
        }
        return llIl2;
    }

    public LlIl(String str, boolean z) {
        String strSubstring = null;
        this.f17209ill = null;
        if (z) {
            str = str.indexOf(92) != -1 ? str.replace('\\', IOUtils.DIR_SEPARATOR_UNIX) : str;
            int iIndexOf = str.indexOf(58);
            if (iIndexOf != -1) {
                int i = iIndexOf + 1;
                strSubstring = str.substring(str.charAt(0) == '/' ? 1 : 0, i);
                str = str.substring(i, str.length());
            }
        }
        m13229llL1ii(strSubstring, str, z);
    }

    public LlIl(String str, String[] strArr, int i) {
        this.f17210 = strArr;
        this.f17209ill = str;
        this.f17208L11 = (m13216IL() << 4) | (i & 15);
    }
}
