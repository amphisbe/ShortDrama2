package IllIli1;

import androidx.webkit.ProxyConfig;
import freemarker.template.MalformedTemplateNameException;
import li1.IIi;

/* JADX INFO: renamed from: IllIli1.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final l f21848IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final l f21849ILil;

    /* JADX INFO: renamed from: IllIli1.丨l丨$I1I */
    public static final class I1I extends l {
        public I1I() {
            super();
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final String m1084Ll1(String str, String str2) throws MalformedTemplateNameException {
            boolean z;
            int i = 0;
            while (true) {
                int iIndexOf = str.indexOf("..", i);
                if (iIndexOf < 0) {
                    return str;
                }
                if (iIndexOf == 0) {
                    throw l.m1080IL(str2);
                }
                if (str.charAt(iIndexOf - 1) == '/') {
                    int i2 = iIndexOf + 2;
                    if (i2 == str.length()) {
                        z = false;
                    } else if (str.charAt(i2) == '/') {
                        z = true;
                    }
                    int i3 = iIndexOf - 2;
                    boolean z2 = false;
                    while (i3 != -1) {
                        int iLastIndexOf = str.lastIndexOf(47, i3);
                        if (iLastIndexOf == -1) {
                            if (i3 == 0 && str.charAt(0) == '*') {
                                throw l.m1080IL(str2);
                            }
                        } else if (str.charAt(iLastIndexOf + 1) == '*' && str.charAt(iLastIndexOf + 2) == '/') {
                            i3 = iLastIndexOf - 1;
                            z2 = true;
                        }
                        StringBuilder sb = new StringBuilder();
                        int i4 = iLastIndexOf + 1;
                        sb.append(str.substring(0, i4));
                        sb.append(z2 ? "*/" : "");
                        sb.append(str.substring(iIndexOf + (z ? 3 : 2)));
                        str = sb.toString();
                        i = i4;
                    }
                    throw l.m1080IL(str2);
                }
                i = iIndexOf + 3;
            }
        }

        public final String ILL(String str) {
            int i;
            String str2;
            while (true) {
                int iIndexOf = str.indexOf("*/*");
                if (iIndexOf == -1) {
                    break;
                }
                if ((iIndexOf == 0 || str.charAt(iIndexOf - 1) == '/') && ((i = iIndexOf + 3) == str.length() || str.charAt(i) == '/')) {
                    str2 = str.substring(0, iIndexOf) + str.substring(iIndexOf + 2);
                } else {
                    str2 = str;
                }
                if (str == str2) {
                    str = str2;
                    break;
                }
                str = str2;
            }
            return str.startsWith(ProxyConfig.MATCH_ALL_SCHEMES) ? str.length() == 1 ? "" : str.charAt(1) == '/' ? str.substring(2) : str : str;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final int m1083IiL(String str) {
            int iIndexOf = str.indexOf(":");
            if (iIndexOf == -1 || str.lastIndexOf(47, iIndexOf - 1) != -1) {
                return 0;
            }
            int i = iIndexOf + 2;
            return (i < str.length() && str.charAt(iIndexOf + 1) == '/' && str.charAt(i) == '/') ? iIndexOf + 3 : iIndexOf + 1;
        }

        public String toString() {
            return "TemplateNameFormat.DEFAULT_2_4_0";
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final String m1086il(String str) {
            String strM13052lliiI1;
            while (true) {
                strM13052lliiI1 = IIi.m13052lliiI1(str, "//", "/");
                if (str == strM13052lliiI1) {
                    break;
                }
                str = strM13052lliiI1;
            }
            return strM13052lliiI1.startsWith("/") ? strM13052lliiI1.substring(1) : strM13052lliiI1;
        }

        @Override // IllIli1.l
        public String Ilil(String str) throws MalformedTemplateNameException {
            String strSubstring;
            String strSubstring2;
            l.I1I(str);
            if (str.indexOf(92) == -1) {
                int iM1083IiL = m1083IiL(str);
                if (iM1083IiL == 0) {
                    strSubstring = null;
                    strSubstring2 = str;
                } else {
                    strSubstring = str.substring(0, iM1083IiL);
                    strSubstring2 = str.substring(iM1083IiL);
                }
                if (strSubstring2.indexOf(58) == -1) {
                    String strILL = ILL(m1084Ll1(m1085L11I(m1086il(strSubstring2)), str));
                    if (strSubstring == null) {
                        return strILL;
                    }
                    return strSubstring + strILL;
                }
                throw new MalformedTemplateNameException(str, "The ':' character can only be used after the scheme name (if there's any), not in the path part");
            }
            throw new MalformedTemplateNameException(str, "Backslash (\"\\\") is not allowed in template names. Use slash (\"/\") instead.");
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final String m1085L11I(String str) {
            int length = str.length() - 1;
            while (true) {
                int iLastIndexOf = str.lastIndexOf(46, length);
                if (iLastIndexOf < 0) {
                    return str;
                }
                int i = iLastIndexOf - 1;
                if (iLastIndexOf == 0 || str.charAt(i) == '/') {
                    int i2 = iLastIndexOf + 1;
                    if (i2 == str.length()) {
                        str = str.substring(0, str.length() - 1);
                    } else if (str.charAt(i2) == '/') {
                        str = str.substring(0, iLastIndexOf) + str.substring(iLastIndexOf + 2);
                    }
                }
                length = i;
            }
        }

        @Override // IllIli1.l
        /* JADX INFO: renamed from: iI丨LLL1 */
        public String mo1081iILLL1(String str, String str2) {
            if (m1083IiL(str2) != 0) {
                return str2;
            }
            if (str2.startsWith("/")) {
                String strSubstring = str2.substring(1);
                int iM1083IiL = m1083IiL(str);
                if (iM1083IiL == 0) {
                    return strSubstring;
                }
                return str.substring(0, iM1083IiL) + strSubstring;
            }
            if (!str.endsWith("/")) {
                int iLastIndexOf = str.lastIndexOf("/") + 1;
                if (iLastIndexOf == 0) {
                    iLastIndexOf = m1083IiL(str);
                }
                str = str.substring(0, iLastIndexOf);
            }
            return str + str2;
        }

        @Override // IllIli1.l
        /* JADX INFO: renamed from: l丨Li1LL */
        public String mo1082lLi1LL(String str) {
            if (m1083IiL(str) == 0 && !str.startsWith("/")) {
                return "/" + str;
            }
            return str;
        }
    }

    /* JADX INFO: renamed from: IllIli1.丨l丨$ILil */
    public static final class ILil extends l {
        public ILil() {
            super();
        }

        @Override // IllIli1.l
        /* JADX INFO: renamed from: iI丨LLL1 */
        public String mo1081iILLL1(String str, String str2) {
            if (str2.indexOf("://") > 0) {
                return str2;
            }
            if (!str2.startsWith("/")) {
                if (!str.endsWith("/")) {
                    str = str.substring(0, str.lastIndexOf("/") + 1);
                }
                return str + str2;
            }
            int iIndexOf = str.indexOf("://");
            if (iIndexOf <= 0) {
                return str2.substring(1);
            }
            return str.substring(0, iIndexOf + 2) + str2;
        }

        @Override // IllIli1.l
        /* JADX INFO: renamed from: l丨Li1LL */
        public String mo1082lLi1LL(String str) {
            if (str.indexOf("://") > 0 || str.startsWith("/")) {
                return str;
            }
            return "/" + str;
        }

        public String toString() {
            return "TemplateNameFormat.DEFAULT_2_3_0";
        }

        @Override // IllIli1.l
        public String Ilil(String str) throws MalformedTemplateNameException {
            l.I1I(str);
            String strSubstring = str;
            while (true) {
                int iIndexOf = strSubstring.indexOf("/../");
                if (iIndexOf != 0) {
                    if (iIndexOf == -1) {
                        if (!strSubstring.startsWith("../")) {
                            while (true) {
                                int iIndexOf2 = strSubstring.indexOf("/./");
                                if (iIndexOf2 == -1) {
                                    break;
                                }
                                strSubstring = strSubstring.substring(0, iIndexOf2) + strSubstring.substring(iIndexOf2 + 2);
                            }
                            if (strSubstring.startsWith("./")) {
                                strSubstring = strSubstring.substring(2);
                            }
                            if (strSubstring.length() > 1 && strSubstring.charAt(0) == '/') {
                                return strSubstring.substring(1);
                            }
                            return strSubstring;
                        }
                        throw l.m1080IL(str);
                    }
                    strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(47, iIndexOf - 1) + 1) + strSubstring.substring(iIndexOf + 4);
                } else {
                    throw l.m1080IL(str);
                }
            }
        }
    }

    public static void I1I(String str) throws MalformedTemplateNameException {
        if (str.indexOf(0) != -1) {
            throw new MalformedTemplateNameException(str, "Null character (\\u0000) in the name; possible attack attempt");
        }
    }

    public abstract String Ilil(String str);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract String mo1081iILLL1(String str, String str2);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract String mo1082lLi1LL(String str);

    static {
        f21848IL1Iii = new ILil();
        f21849ILil = new I1I();
    }

    public l() {
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static MalformedTemplateNameException m1080IL(String str) {
        return new MalformedTemplateNameException(str, "Backing out from the root directory is not allowed");
    }
}
