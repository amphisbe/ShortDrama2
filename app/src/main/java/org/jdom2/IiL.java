package org.jdom2;

import com.smartdigimkt.sdk.basead.ui.BaseATView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: renamed from: org.jdom2.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final byte[] f32930IL1Iii = {0, 1, 0, 1, 0, 1, 65, 1, 65, 73, 65, 89, 65, 1, 65, 1, 65, 79, 1, 77, 1, 79, 1, 65, 1, 9, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 9, 1, 41, 1, 41, 1, 15, 9, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 15, 1, 15, 1, 9, 15, 41, 1, 25, 1, 41, 15, 1, 15, 1, 15, 1, 15, 1, 15, 41, 15, 41, 1, 41, 1, 25, 1, 41, 1, 15, 1, 41, 15, 41, 1, 41, 1, 15, 41, 1, 25, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 15, 41, 1, 25, 15, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 15, 1, 25, 41, 15, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 15, 41, 1, 41, 1, 41, 1, 15, 1, 25, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 15, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 15, 1, 25, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 25, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 25, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 15, 1, 25, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 25, 1, 15, 1, 15, 41, 15, 41, 1, 15, 9, 41, 1, 25, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 41, 15, 41, 1, 41, 15, 1, 15, 1, 9, 1, 41, 1, 25, 1, 41, 1, 25, 1, 41, 1, 41, 1, 41, 1, 41, 15, 1, 15, 1, 41, 1, 41, 1, 41, 1, 41, 1, 41, 1, 41, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 15, 1, 41, 1, 41, 1, 15, 1, 15, 1, 15, 1, 15, 1, 9, 1, 15, 1, 15, 41, 1, 9, 1, 15, 1, 41, 1, 9, 1, 15, 1, 9, 1, 15, 1, 15, 1, 15, 1, 0, 1, 0};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int[] f32931ILil = {9, 2, 2, 1, 18, 1, 1, 2, 9, 2, 1, 10, 1, 2, 1, 1, 2, 26, 4, 1, 1, 26, 3, 1, 56, 1, 8, 23, 1, 31, 1, 58, 2, 11, 2, 8, 1, 53, 1, 68, 9, 36, 3, 2, 4, 30, 56, 89, 18, 7, 14, 2, 46, 70, 26, 2, 36, 1, 1, 3, 1, 1, 1, 20, 1, 44, 1, 7, 3, 1, 1, 1, 1, 1, 1, 1, 1, 18, 13, 12, 1, 66, 1, 12, 1, 36, 1, 4, 9, 53, 2, 2, 2, 2, 3, 28, 2, 8, 2, 2, 55, 38, 2, 1, 7, 38, 10, 17, 1, 23, 1, 3, 1, 1, 1, 2, 1, 1, 11, 27, 5, 3, 46, 26, 5, 1, 10, 8, 13, 10, 6, 1, 71, 2, 5, 1, 15, 1, 4, 1, 1, 15, 2, 2, 1, 4, 2, 10, 519, 3, 1, 53, 2, 1, 1, 16, 3, 4, 3, 10, 2, 2, 10, 17, 3, 1, 8, 2, 2, 2, 22, 1, 7, 1, 1, 3, 4, 2, 1, 1, 7, 2, 2, 2, 3, 9, 1, 4, 2, 1, 3, 2, 2, 10, 2, 16, 1, 2, 6, 4, 2, 2, 22, 1, 7, 1, 2, 1, 2, 1, 2, 2, 1, 1, 5, 4, 2, 2, 3, 11, 4, 1, 1, 7, 10, 2, 3, 12, 3, 1, 7, 1, 1, 1, 3, 1, 22, 1, 7, 1, 2, 1, 5, 2, 1, 1, 8, 1, 3, 1, 3, 18, 1, 5, 10, 17, 3, 1, 8, 2, 2, 2, 22, 1, 7, 1, 2, 2, 4, 2, 1, 1, 6, 3, 2, 2, 3, 8, 2, 4, 2, 1, 3, 4, 10, 18, 2, 1, 6, 3, 3, 1, 4, 3, 2, 1, 1, 1, 2, 3, 2, 3, 3, 3, 8, 1, 3, 4, 5, 3, 3, 1, 4, 9, 1, 15, 9, 17, 3, 1, 8, 1, 3, 1, 23, 1, 10, 1, 5, 4, 7, 1, 3, 1, 4, 7, 2, 9, 2, 4, 10, 18, 2, 1, 8, 1, 3, 1, 23, 1, 10, 1, 5, 4, 7, 1, 3, 1, 4, 7, 2, 7, 1, 1, 2, 4, 10, 18, 2, 1, 8, 1, 3, 1, 23, 1, 16, 4, 6, 2, 3, 1, 4, 9, 1, 8, 2, 4, 10, 145, 46, 1, 1, 1, 2, 7, 5, 6, 1, 8, 1, 10, 39, 2, 1, 1, 2, 2, 1, 1, 2, 1, 6, 4, 1, 7, 1, 3, 1, 1, 1, 1, 2, 2, 1, 2, 1, 1, 1, 2, 6, 1, 2, 1, 2, 5, 1, 1, 1, 6, 2, 10, 62, 2, 6, 10, 11, 1, 1, 1, 1, 1, 4, 2, 8, 1, 33, 7, 20, 1, 6, 4, 6, 1, 1, 1, 21, 3, 7, 1, 1, 230, 38, 10, 39, 9, 1, 1, 2, 1, 3, 1, 1, 1, 2, 1, 5, 41, 1, 1, 1, 1, 1, 11, 1, 1, 1, 1, 1, 3, 2, 3, 1, 5, 3, 1, 1, 1, 1, 1, 1, 1, 1, 3, 2, 3, 2, 1, 1, 40, 1, 9, 1, 2, 1, 2, 2, 7, 2, 1, 1, 1, 7, 40, 1, 4, 1, 8, 1, 3078, 156, 4, 90, 6, 22, 2, 6, 2, 38, 2, 6, 2, 8, 1, 1, 1, 1, 1, 1, 1, 31, 2, 53, 1, 7, 1, 1, 3, 3, 1, 7, 3, 4, 2, 6, 4, 13, 5, 3, 1, 7, BaseATView.g.J, 13, 4, 1, 68, 1, 3, 2, 2, 1, 81, 3, 3714, 1, 1, 1, 25, 9, 6, 1, 5, 11, 84, 4, 2, 2, 2, 2, 90, 1, 3, 6, 40, 7379, 20902, 3162, 11172, 92, 2048, 8190, 2};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final byte[] f32929I1I = IL1Iii();

    public static int I11L(char c, char c2) {
        return ((c - 55296) * 1024) + 65536 + (c2 - CharCompanionObject.MIN_LOW_SURROGATE);
    }

    public static String ILL(Namespace namespace, List list, int i) {
        String strM15517Ll1 = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        int i2 = -1;
        while (strM15517Ll1 == null && it.hasNext()) {
            Object next = it.next();
            i2++;
            if (next instanceof Attribute) {
                if (i2 != i) {
                    strM15517Ll1 = m15517Ll1(namespace, (Attribute) next);
                }
            } else if (next instanceof Element) {
                strM15517Ll1 = m15521lIiI(namespace, (Element) next);
            } else if ((next instanceof Namespace) && (strM15517Ll1 = Lil(namespace, (Namespace) next)) != null) {
                strM15517Ll1 = strM15517Ll1 + " with an additional namespace declared by the element";
            }
        }
        return strM15517Ll1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m15514IL(String str) {
        if (str == null) {
            return "A null is not a legal XML value";
        }
        int length = str.length();
        int i = 0;
        while (i < length) {
            while (f32929I1I[str.charAt(i)] != 0) {
                i++;
                if (i == length) {
                    return null;
                }
            }
            if (!llliI(str.charAt(i))) {
                return String.format("0x%04x is not a legal XML character", Integer.valueOf(str.charAt(i)));
            }
            int i2 = i + 1;
            if (i2 >= length) {
                return String.format("Truncated Surrogate Pair 0x%04x????", Integer.valueOf(str.charAt(i)));
            }
            if (!m15528l(str.charAt(i2))) {
                return String.format("Illegal Surrogate Pair 0x%04x%04x", Integer.valueOf(str.charAt(i)), Integer.valueOf(str.charAt(i2)));
            }
            if (!m155291(I11L(str.charAt(i), str.charAt(i2)))) {
                return String.format("0x%06x is not a legal XML character", Integer.valueOf(I11L(str.charAt(i), str.charAt(i2))));
            }
            i += 2;
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m15515IiL(Attribute attribute, Element element) {
        return m15518L11I(attribute, element, -1);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static boolean m15516L111(char c) {
        return c == ' ' || c == '\n' || c == '\t' || c == '\r';
    }

    public static boolean LL1IL(char c) {
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        if (c < '?' || c > 'Z') {
            return (c >= '\'' && c <= ';') || c == ' ' || c == '!' || c == '=' || c == '#' || c == '$' || c == '_' || c == '%' || c == '\n' || c == '\r' || c == '\t';
        }
        return true;
    }

    public static String LlLI1(String str) {
        if (str != null && !str.equals("")) {
            if (m15520iILLL1(str) != null) {
                return m15520iILLL1(str);
            }
            if (str.length() >= 3 && ((str.charAt(0) == 'x' || str.charAt(0) == 'X') && ((str.charAt(1) == 'm' || str.charAt(1) == 'M') && (str.charAt(2) == 'l' || str.charAt(2) == 'L')))) {
                return "Namespace prefixes cannot begin with \"xml\" in any combination of case";
            }
        }
        return null;
    }

    public static String iIlLiL(String str) {
        if (str == null) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!LL1IL(cCharAt)) {
                return cCharAt + " is not a legal character in public IDs";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m15521lIiI(Namespace namespace, Element element) {
        return m15513ILl(namespace, element, -1);
    }

    public static boolean llliI(char c) {
        return 54 == (c >>> '\n');
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String m15524llL1ii(String str) {
        if (str != null && !str.equals("")) {
            char cCharAt = str.charAt(0);
            if (Character.isDigit(cCharAt)) {
                return "Namespace URIs cannot begin with a number";
            }
            if (cCharAt == '$') {
                return "Namespace URIs cannot begin with a dollar sign ($)";
            }
            if (cCharAt == '-') {
                return "Namespace URIs cannot begin with a hyphen (-)";
            }
            if (m15516L111(cCharAt)) {
                return "Namespace URIs cannot begin with white-space";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m15526il(Namespace namespace, List list) {
        return ILL(namespace, list, -1);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m15528l(char c) {
        return 55 == (c >>> '\n');
    }

    public static String I11li1(String str) {
        if (str == null) {
            return null;
        }
        return (str.indexOf(39) == -1 || str.indexOf(34) == -1) ? m15514IL(str) : "System literals cannot simultaneously contain both single and double quotes.";
    }

    public static final byte[] IL1Iii() {
        byte[] bArr = new byte[65536];
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f32930IL1Iii;
            if (i >= bArr2.length) {
                return bArr;
            }
            byte b = bArr2[i];
            int i3 = f32931ILil[i];
            while (true) {
                i3--;
                if (i3 >= 0) {
                    bArr[i2] = b;
                    i2++;
                }
            }
            i++;
        }
    }

    public static String ILil(String str) {
        return "xmlns".equals(str) ? "An Attribute name may not be \"xmlns\"; use the Namespace class to manage namespaces" : m15520iILLL1(str);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static boolean m15519LlLLL(char c) {
        return ((byte) (f32929I1I[c] & 8)) != 0 || c == ':';
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final String m15520iILLL1(String str) {
        if (str == null) {
            return "XML names cannot be null";
        }
        if (str.length() == 0) {
            return "XML names cannot be empty";
        }
        if ((f32929I1I[str.charAt(0)] & 4) == 0) {
            return "XML name '" + str + "' cannot begin with the character \"" + str.charAt(0) + "\"";
        }
        for (int length = str.length() - 1; length >= 1; length--) {
            if (((byte) (f32929I1I[str.charAt(length)] & 8)) == 0) {
                return "XML name '" + str + "' cannot contain the character \"" + str.charAt(length) + "\"";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static boolean m15522lIII(char c) {
        return ((byte) (f32929I1I[c] & 4)) != 0 || c == ':';
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static String m15527lL(String str) {
        if (str == null) {
            return "XML names cannot be null";
        }
        int length = str.length();
        if (length == 0) {
            return "XML names cannot be empty";
        }
        if (!m15522lIII(str.charAt(0))) {
            return "XML names cannot begin with the character \"" + str.charAt(0) + "\"";
        }
        for (int i = 1; i < length; i++) {
            if (!m15519LlLLL(str.charAt(i))) {
                return "XML names cannot contain the character \"" + str.charAt(i) + "\"";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static boolean m155291(int i) {
        return i >= 65536 ? i <= 1114111 : ((byte) (f32929I1I[i] & 1)) != 0;
    }

    public static String I1I(String str) {
        String strM15514IL = m15514IL(str);
        if (strM15514IL != null) {
            return strM15514IL;
        }
        if (str.indexOf("]]>") != -1) {
            return "CDATA cannot internally contain a CDATA ending delimiter (]]>)";
        }
        return null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m15513ILl(Namespace namespace, Element element, int i) {
        String strILL;
        String strM15526il;
        String strLil = Lil(namespace, element.getNamespace());
        if (strLil != null) {
            return strLil + " with the element namespace prefix";
        }
        if (element.hasAdditionalNamespaces() && (strM15526il = m15526il(namespace, element.getAdditionalNamespaces())) != null) {
            return strM15526il;
        }
        if (element.hasAttributes() && (strILL = ILL(namespace, element.getAttributes(), i)) != null) {
            return strILL;
        }
        return null;
    }

    public static String Ilil(String str) {
        String strM15514IL = m15514IL(str);
        if (strM15514IL != null) {
            return strM15514IL;
        }
        if (str.indexOf("--") != -1) {
            return "Comments cannot contain double hyphens (--)";
        }
        if (str.endsWith("-")) {
            return "Comment data cannot end with a hyphen.";
        }
        return null;
    }

    public static String Lil(Namespace namespace, Namespace namespace2) {
        String prefix = namespace.getPrefix();
        String uri = namespace.getURI();
        String prefix2 = namespace2.getPrefix();
        String uri2 = namespace2.getURI();
        if (prefix.equals(prefix2) && !uri.equals(uri2)) {
            return "The namespace prefix \"" + prefix + "\" collides";
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m15517Ll1(Namespace namespace, Attribute attribute) {
        if (!attribute.getNamespace().equals(Namespace.NO_NAMESPACE)) {
            String strLil = Lil(namespace, attribute.getNamespace());
            if (strLil != null) {
                return strLil + " with an attribute namespace prefix on the element";
            }
            return strLil;
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m15518L11I(Attribute attribute, Element element, int i) {
        Namespace namespace = attribute.getNamespace();
        if ("".equals(namespace.getPrefix())) {
            return null;
        }
        return m15513ILl(namespace, element, i);
    }

    public static String iIi1(String str) {
        String strM15527lL = m15527lL(str);
        if (strM15527lL != null) {
            return strM15527lL;
        }
        if (str.indexOf(":") != -1) {
            return "Processing instruction targets cannot contain colons";
        }
        if (str.equalsIgnoreCase("xml")) {
            return "Processing instructions cannot have a target of \"xml\" in any combination of case. (Note that the \"<?xml ... ?>\" declaration at the beginning of a document is not a processing instruction and should not be added as one; it is written automatically during output, e.g. by XMLOutputter.)";
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String m15523lIlii(String str) {
        String strM15514IL = m15514IL(str);
        if (strM15514IL == null && str.indexOf("?>") >= 0) {
            return "Processing instructions cannot contain the string \"?>\"";
        }
        return strM15514IL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m15525lLi1LL(String str) {
        return m15520iILLL1(str);
    }
}
