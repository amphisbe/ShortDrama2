package li1;

import com.tapjoy.TJAdUnitConstants;
import freemarker.template.Version;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.Locale;
import java.util.StringTokenizer;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: li1.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f31178IL1Iii = I11li1();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final char[] f31179ILil = {Typography.amp, 'l', 't', ';'};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[] f31177I1I = {Typography.amp, 'g', 't', ';'};

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char[] f17004IL = {Typography.amp, 'a', 'm', 'p', ';'};

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final char[] f31180Ilil = {Typography.amp, 'q', AbstractJsonLexerKt.UNICODE_ESC, 'o', 't', ';'};

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final char[] f17006lLi1LL = {Typography.amp, '#', '3', '9', ';'};

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final char[] f17005iILLL1 = {Typography.amp, 'a', 'p', 'o', 's', ';'};

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static boolean m13023IIiI(String str, int i) {
        if (i == 0) {
            return true;
        }
        if (str.charAt(i - 1) != ']') {
            return false;
        }
        return i == 1 || str.charAt(i + (-2)) == ']';
    }

    public static String ILil(String str, char c) {
        return I1I(str, c, false);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m13025ILl(String str) {
        return m13050llL1ii(str, true, true, null);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static boolean m13031L111(char[] cArr, int i) {
        return m13059LLlI1(cArr, i, cArr.length);
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static String m13032LIl(int i, char c) {
        int i2 = 1;
        if (i < 1) {
            throw new IllegalArgumentException("Can't convert 0 or negative numbers to latin-number: " + i);
        }
        int i3 = 1;
        while (true) {
            int i4 = i2 * 26;
            int i5 = i3 + i4;
            if (i5 > i) {
                break;
            }
            i2 = i4;
            i3 = i5;
        }
        StringBuilder sb = new StringBuilder();
        while (i2 != 0) {
            int i6 = (i - i3) / i2;
            sb.append((char) (c + i6));
            i3 += i6 * i2;
            i2 /= 26;
        }
        return sb.toString();
    }

    public static boolean LL1IL(char[] cArr) {
        return m13059LLlI1(cArr, 0, cArr.length);
    }

    public static String Lil(String str) {
        return m13050llL1ii(str, false, false, null);
    }

    public static String LlLI1(String str) {
        return m13050llL1ii(str, false, true, null);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m13036Ll1(String str) {
        return m13050llL1ii(str, true, true, f17005iILLL1);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m13038L11I(String str, String str2) {
        return m13029IiL(str, str2, true);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static boolean m13039LlLLL(char c) {
        return c < 170 ? (c >= 'a' && c <= 'z') || (c >= '@' && c <= 'Z') || c == '$' || c == '_' : c < 43000 ? c < 11631 ? c < 8488 ? c < 8336 ? c < 216 ? c < 186 ? c == 170 || c == 181 : c == 186 || (c >= 192 && c <= 214) : c < 8305 ? (c >= 216 && c <= 246) || (c >= 248 && c <= 8191) : c == 8305 || c == 8319 : c < 8469 ? c < 8455 ? (c >= 8336 && c <= 8348) || c == 8450 : c == 8455 || (c >= 8458 && c <= 8467) : c < 8484 ? c == 8469 || (c >= 8473 && c <= 8477) : c == 8484 || c == 8486 : c < 11312 ? c < 8517 ? c < 8495 ? c == 8488 || (c >= 8490 && c <= 8493) : (c >= 8495 && c <= 8505) || (c >= 8508 && c <= 8511) : c < 8579 ? (c >= 8517 && c <= 8521) || c == 8526 : (c >= 8579 && c <= 8580) || (c >= 11264 && c <= 11310) : c < 11520 ? c < 11499 ? (c >= 11312 && c <= 11358) || (c >= 11360 && c <= 11492) : (c >= 11499 && c <= 11502) || (c >= 11506 && c <= 11507) : c < 11565 ? (c >= 11520 && c <= 11557) || c == 11559 : c == 11565 || (c >= 11568 && c <= 11623) : c < 12784 ? c < 11728 ? c < 11696 ? c < 11680 ? c == 11631 || (c >= 11648 && c <= 11670) : (c >= 11680 && c <= 11686) || (c >= 11688 && c <= 11694) : c < 11712 ? (c >= 11696 && c <= 11702) || (c >= 11704 && c <= 11710) : (c >= 11712 && c <= 11718) || (c >= 11720 && c <= 11726) : c < 12337 ? c < 11823 ? (c >= 11728 && c <= 11734) || (c >= 11736 && c <= 11742) : c == 11823 || (c >= 12293 && c <= 12294) : c < 12352 ? (c >= 12337 && c <= 12341) || (c >= 12347 && c <= 12348) : (c >= 12352 && c <= 12687) || (c >= 12704 && c <= 12730) : c < 42623 ? c < 42192 ? c < 13312 ? (c >= 12784 && c <= 12799) || (c >= 13056 && c <= 13183) : (c >= 13312 && c <= 19893) || (c >= 19968 && c <= 42124) : c < 42512 ? (c >= 42192 && c <= 42237) || (c >= 42240 && c <= 42508) : (c >= 42512 && c <= 42539) || (c >= 42560 && c <= 42606) : c < 42891 ? c < 42775 ? (c >= 42623 && c <= 42647) || (c >= 42656 && c <= 42725) : (c >= 42775 && c <= 42783) || (c >= 42786 && c <= 42888) : c < 42912 ? (c >= 42891 && c <= 42894) || (c >= 42896 && c <= 42899) : c >= 42912 && c <= 42922 : c < 43808 ? c < 43588 ? c < 43259 ? c < 43072 ? c < 43015 ? (c >= 43000 && c <= 43009) || (c >= 43011 && c <= 43013) : (c >= 43015 && c <= 43018) || (c >= 43020 && c <= 43042) : c < 43216 ? (c >= 43072 && c <= 43123) || (c >= 43138 && c <= 43187) : (c >= 43216 && c <= 43225) || (c >= 43250 && c <= 43255) : c < 43396 ? c < 43312 ? c == 43259 || (c >= 43264 && c <= 43301) : (c >= 43312 && c <= 43334) || (c >= 43360 && c <= 43388) : c < 43520 ? (c >= 43396 && c <= 43442) || (c >= 43471 && c <= 43481) : (c >= 43520 && c <= 43560) || (c >= 43584 && c <= 43586) : c < 43712 ? c < 43648 ? c < 43616 ? (c >= 43588 && c <= 43595) || (c >= 43600 && c <= 43609) : (c >= 43616 && c <= 43638) || c == 43642 : c < 43701 ? (c >= 43648 && c <= 43695) || c == 43697 : (c >= 43701 && c <= 43702) || (c >= 43705 && c <= 43709) : c < 43762 ? c < 43739 ? c == 43712 || c == 43714 : (c >= 43739 && c <= 43741) || (c >= 43744 && c <= 43754) : c < 43785 ? (c >= 43762 && c <= 43764) || (c >= 43777 && c <= 43782) : (c >= 43785 && c <= 43790) || (c >= 43793 && c <= 43798) : c < 64326 ? c < 64275 ? c < 44032 ? c < 43968 ? (c >= 43808 && c <= 43814) || (c >= 43816 && c <= 43822) : (c >= 43968 && c <= 44002) || (c >= 44016 && c <= 44025) : c < 55243 ? (c >= 44032 && c <= 55203) || (c >= 55216 && c <= 55238) : (c >= 55243 && c <= 55291) || (c >= 63744 && c <= 64262) : c < 64312 ? c < 64287 ? (c >= 64275 && c <= 64279) || c == 64285 : (c >= 64287 && c <= 64296) || (c >= 64298 && c <= 64310) : c < 64320 ? (c >= 64312 && c <= 64316) || c == 64318 : (c >= 64320 && c <= 64321) || (c >= 64323 && c <= 64324) : c < 65313 ? c < 65008 ? c < 64848 ? (c >= 64326 && c <= 64433) || (c >= 64467 && c <= 64829) : (c >= 64848 && c <= 64911) || (c >= 64914 && c <= 64967) : c < 65142 ? (c >= 65008 && c <= 65019) || (c >= 65136 && c <= 65140) : (c >= 65142 && c <= 65276) || (c >= 65296 && c <= 65305) : c < 65482 ? c < 65382 ? (c >= 65313 && c <= 65338) || (c >= 65345 && c <= 65370) : (c >= 65382 && c <= 65470) || (c >= 65474 && c <= 65479) : c < 65498 ? (c >= 65482 && c <= 65487) || (c >= 65490 && c <= 65495) : c >= 65498 && c <= 65500;
    }

    public static int iIilII1(char[] cArr, char[] cArr2, int i) {
        int length = cArr.length;
        int i2 = 0;
        while (i2 < length) {
            cArr2[i] = cArr[i2];
            i2++;
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m13041iILLL1(String str, String str2) {
        return m13029IiL(str, str2, false);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static String m13045ill(String str) {
        return m13033LIll(str, true);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static String m13052lliiI1(String str, String str2, String str3) {
        return LLL(str, str2, str3, false, false);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static String m13054iILLl(String str) {
        return m13033LIll(str, false);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m13055il(String str) {
        return m13050llL1ii(str, true, true, f17006lLi1LL);
    }

    public static char[] I11li1() {
        char[] cArr = new char[93];
        for (int i = 0; i < 32; i++) {
            cArr[i] = 1;
        }
        cArr[92] = '\\';
        cArr[39] = '\'';
        cArr[34] = '\"';
        cArr[60] = 'l';
        cArr[62] = 'g';
        cArr[38] = 'a';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[12] = 'f';
        cArr[13] = 'r';
        return cArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String IL1Iii(java.lang.String r13) throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: li1.IIi.IL1Iii(java.lang.String):java.lang.String");
    }

    public static void ILL(String str, Writer writer) throws IOException {
        m13049lIlii(str, f17006lLi1LL, writer);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static String m13026I(int i) {
        return m13032LIl(i, 'A');
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0132  */
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m13033LIll(java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: li1.IIi.m13033LIll(java.lang.String, boolean):java.lang.String");
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static String m13035LlLiLL(int i) {
        return m13032LIl(i, 'a');
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static String m13037L1l(String str) {
        if (str == null) {
            return AbstractJsonLexerKt.NULL;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 4);
        sb.append('\"');
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '<') {
                sb.append("\\u003C");
            } else if (cCharAt >= ' ') {
                sb.append(cCharAt);
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\b') {
                sb.append("\\b");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else {
                sb.append("\\u00");
                sb.append(iI(cCharAt / 16));
                sb.append(iI(cCharAt & 15));
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static char iI(int i) {
        return (char) (i < 10 ? i + 48 : i + 55);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static String m13040iI1iI(String str, int i) {
        return m13022I1L11L(str, i, ' ');
    }

    public static String iIi1(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, " \t\r\n", true);
        StringBuilder sb = new StringBuilder(str.length());
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            sb.append(strNextToken.substring(0, 1).toUpperCase());
            sb.append(strNextToken.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    public static String iIlLiL(String str) {
        return str.endsWith(IOUtils.LINE_SEPARATOR_WINDOWS) ? str.substring(0, str.length() - 2) : (str.endsWith("\r") || str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) ? str.substring(0, str.length() - 1) : str;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static int m13042iILilI(String str) {
        return new Version(str).intValue();
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static String m13043iiIIi11(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.toString();
        } catch (Throwable th) {
            return I11L(obj, th);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static String m13046l1IIi1(Object obj) {
        return m13037L1l(obj != null ? obj.toString() : null);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m13047lIiI(String str, Writer writer) throws IOException {
        m13049lIlii(str, f17005iILLL1, writer);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static boolean m13048lIII(char c) {
        return c == '$' || c == '#';
    }

    public static String llI(String str) {
        if (str == null) {
            return AbstractJsonLexerKt.NULL;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 4);
        sb.append('\"');
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt >= ' ') {
                sb.append(cCharAt);
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\b') {
                sb.append("\\b");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else {
                sb.append("\\u00");
                sb.append(iI(cCharAt / 16));
                sb.append(iI(cCharAt & 15));
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static String llliI(String str) {
        char c = '\"';
        if (str.indexOf(34) != -1 && str.indexOf(39) == -1) {
            c = '\'';
        }
        return I1I(str, c, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m13050llL1ii(java.lang.String r14, boolean r15, boolean r16, char[] r17) {
        /*
            r0 = r17
            int r1 = r14.length()
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
            r7 = r6
        Lc:
            r8 = 39
            r9 = 38
            r10 = 62
            r11 = 60
            r12 = 34
            if (r4 >= r1) goto L52
            char r13 = r14.charAt(r4)
            if (r13 == r12) goto L44
            if (r13 == r11) goto L40
            if (r13 == r10) goto L33
            if (r13 == r9) goto L2f
            if (r13 == r8) goto L27
            goto L4f
        L27:
            if (r0 != 0) goto L2a
            goto L4f
        L2a:
            int r7 = r0.length
        L2b:
            int r7 = r7 + (-1)
            int r6 = r6 + r7
            goto L4b
        L2f:
            char[] r7 = li1.IIi.f17004IL
            int r7 = r7.length
            goto L2b
        L33:
            if (r15 != 0) goto L3c
            boolean r8 = m13023IIiI(r14, r4)
            if (r8 != 0) goto L3c
            goto L4f
        L3c:
            char[] r7 = li1.IIi.f31177I1I
            int r7 = r7.length
            goto L2b
        L40:
            char[] r7 = li1.IIi.f31179ILil
            int r7 = r7.length
            goto L2b
        L44:
            if (r16 != 0) goto L47
            goto L4f
        L47:
            char[] r7 = li1.IIi.f31180Ilil
            int r7 = r7.length
            goto L2b
        L4b:
            if (r5 != r2) goto L4e
            r5 = r4
        L4e:
            r7 = r4
        L4f:
            int r4 = r4 + 1
            goto Lc
        L52:
            if (r5 != r2) goto L55
            return r14
        L55:
            int r6 = r6 + r1
            char[] r2 = new char[r6]
            if (r5 == 0) goto L5d
            r14.getChars(r3, r5, r2, r3)
        L5d:
            r3 = r5
        L5e:
            if (r5 > r7) goto La6
            char r4 = r14.charAt(r5)
            if (r4 == r12) goto L95
            if (r4 == r11) goto L8e
            if (r4 == r10) goto L7e
            if (r4 == r9) goto L77
            if (r4 == r8) goto L6f
            goto L97
        L6f:
            if (r0 != 0) goto L72
            goto L97
        L72:
            int r3 = iIilII1(r0, r2, r3)
            goto La3
        L77:
            char[] r4 = li1.IIi.f17004IL
            int r3 = iIilII1(r4, r2, r3)
            goto La3
        L7e:
            if (r15 != 0) goto L87
            boolean r6 = m13023IIiI(r14, r5)
            if (r6 != 0) goto L87
            goto L97
        L87:
            char[] r4 = li1.IIi.f31177I1I
            int r3 = iIilII1(r4, r2, r3)
            goto La3
        L8e:
            char[] r4 = li1.IIi.f31179ILil
            int r3 = iIilII1(r4, r2, r3)
            goto La3
        L95:
            if (r16 != 0) goto L9d
        L97:
            int r6 = r3 + 1
            r2[r3] = r4
            r3 = r6
            goto La3
        L9d:
            char[] r4 = li1.IIi.f31180Ilil
            int r3 = iIilII1(r4, r2, r3)
        La3:
            int r5 = r5 + 1
            goto L5e
        La6:
            int r0 = r1 + (-1)
            if (r7 == r0) goto Laf
            int r7 = r7 + 1
            r14.getChars(r7, r1, r2, r3)
        Laf:
            java.lang.String r14 = java.lang.String.valueOf(r2)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: li1.IIi.m13050llL1ii(java.lang.String, boolean, boolean, char[]):java.lang.String");
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static boolean m13053li11(char c, boolean z) {
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        if ((c >= '0' && c <= '9') || c == '_' || c == '-' || c == '.' || c == '!' || c == '~') {
            return true;
        }
        if (c < '\'' || c > '*') {
            return z && c == '/';
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static Locale m13056lL(String str) {
        if (str == null) {
            return null;
        }
        Locale.getDefault();
        if (str.length() > 0 && str.charAt(0) == '\"') {
            str = str.substring(1, str.length() - 1);
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",_ ");
        String strNextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "";
        String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "";
        return !stringTokenizer.hasMoreTokens() ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, stringTokenizer.nextToken());
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m13057l(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1, str.length() - 1);
        }
        if (str.equalsIgnoreCase("n") || str.equalsIgnoreCase("no") || str.equalsIgnoreCase("f") || str.equalsIgnoreCase(TJAdUnitConstants.String.FALSE)) {
            return false;
        }
        if (str.equalsIgnoreCase("y") || str.equalsIgnoreCase("yes") || str.equalsIgnoreCase("t") || str.equalsIgnoreCase("true")) {
            return true;
        }
        throw new IllegalArgumentException("Illegal boolean value: " + str);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static String m13058(Object obj) {
        return llI(obj != null ? obj.toString() : null);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static boolean m13059LLlI1(char[] cArr, int i, int i2) {
        while (i < i2) {
            if (cArr[i] > ' ') {
                return false;
            }
            i++;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static String m13061(String str, int i) {
        return m13030L11(str, i, ' ');
    }

    public static String I11L(Object obj, Throwable th) {
        String strM13073L11I;
        try {
            strM13073L11I = th.toString();
        } catch (Throwable unused) {
            strM13073L11I = lL.m13073L11I(th);
        }
        return "[" + lL.m13073L11I(obj) + ".toString() failed: " + strM13073L11I + "]";
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String I1I(java.lang.String r10, char r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: li1.IIi.I1I(java.lang.String, char, boolean):java.lang.String");
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static String m13022I1L11L(String str, int i, char c) {
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        int i2 = i - length;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(c);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static String m13024ILLIi(String str, int i, String str2) {
        int i2;
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        int i3 = i - length;
        int length2 = str2.length();
        if (length2 != 0) {
            int i4 = length % length2;
            if (length2 - i4 <= i3) {
                i2 = length2;
            } else {
                i2 = i4 + i3;
            }
            for (int i5 = i4; i5 < i2; i5++) {
                sb.append(str2.charAt(i5));
            }
            int i6 = i3 - (i2 - i4);
            int i7 = i6 / length2;
            for (int i8 = 0; i8 < i7; i8++) {
                sb.append(str2);
            }
            int i9 = i6 % length2;
            for (int i10 = 0; i10 < i9; i10++) {
                sb.append(str2.charAt(i10));
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("The \"filling\" argument can't be 0 length string.");
    }

    public static String Ilil(String str) {
        int length = str.length();
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '{' || cCharAt == '}' || cCharAt == '\\') {
                if (i == -1) {
                    i = i4;
                }
                i2++;
                i3 = i4;
            }
        }
        if (i == -1) {
            return str;
        }
        char[] cArr = new char[i2 + length];
        if (i != 0) {
            str.getChars(0, i, cArr, 0);
        }
        int i5 = i;
        while (i <= i3) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == '{' || cCharAt2 == '}' || cCharAt2 == '\\') {
                cArr[i5] = '\\';
                i5++;
            }
            cArr[i5] = cCharAt2;
            i++;
            i5++;
        }
        if (i3 != length - 1) {
            str.getChars(i3 + 1, length, cArr, i5);
        }
        return String.valueOf(cArr);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static String m13027IIi(String str) {
        int i;
        int i2;
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt >= ' ') {
                i3++;
            } else {
                StringBuilder sb = new StringBuilder(length + 4);
                sb.append(str.substring(0, i3));
                while (true) {
                    if (cCharAt == '\"') {
                        sb.append("\\\"");
                    } else if (cCharAt == '\\') {
                        sb.append("\\\\");
                    } else if (cCharAt < ' ') {
                        if (cCharAt == '\n') {
                            sb.append("\\n");
                        } else if (cCharAt == '\r') {
                            sb.append("\\r");
                        } else if (cCharAt == '\f') {
                            sb.append("\\f");
                        } else if (cCharAt == '\b') {
                            sb.append("\\b");
                        } else if (cCharAt == '\t') {
                            sb.append("\\t");
                        } else {
                            sb.append("\\u00");
                            int i4 = cCharAt / 16;
                            if (i4 < 10) {
                                i = i4 + 48;
                            } else {
                                i = i4 + 87;
                            }
                            sb.append((char) i);
                            int i5 = cCharAt & 15;
                            if (i5 < 10) {
                                i2 = i5 + 48;
                            } else {
                                i2 = i5 + 87;
                            }
                            sb.append((char) i2);
                        }
                    } else {
                        sb.append(cCharAt);
                    }
                    i3++;
                    if (i3 >= length) {
                        return sb.toString();
                    }
                    cCharAt = str.charAt(i3);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m13028IL(String str) {
        return m13025ILl(str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m13029IiL(String str, String str2, boolean z) throws UnsupportedEncodingException {
        int i;
        int i2;
        int i3;
        int i4;
        int length = str.length();
        int i5 = 0;
        while (i5 < length && m13053li11(str.charAt(i5), z)) {
            i5++;
        }
        if (i5 == length) {
            return str;
        }
        StringBuilder sb = new StringBuilder((length / 3) + length + 2);
        sb.append(str.substring(0, i5));
        int i6 = i5 + 1;
        while (i6 < length) {
            char cCharAt = str.charAt(i6);
            if (m13053li11(cCharAt, z)) {
                if (i5 != -1) {
                    for (byte b : str.substring(i5, i6).getBytes(str2)) {
                        sb.append('%');
                        int i7 = b & 15;
                        int i8 = (b >> 4) & 15;
                        if (i8 < 10) {
                            i3 = i8 + 48;
                        } else {
                            i3 = i8 + 55;
                        }
                        sb.append((char) i3);
                        if (i7 < 10) {
                            i4 = i7 + 48;
                        } else {
                            i4 = i7 + 55;
                        }
                        sb.append((char) i4);
                    }
                    i5 = -1;
                }
                sb.append(cCharAt);
            } else if (i5 == -1) {
                i5 = i6;
            }
            i6++;
        }
        if (i5 != -1) {
            for (byte b2 : str.substring(i5, i6).getBytes(str2)) {
                sb.append('%');
                int i9 = b2 & 15;
                int i10 = (b2 >> 4) & 15;
                if (i10 < 10) {
                    i = i10 + 48;
                } else {
                    i = i10 + 55;
                }
                sb.append((char) i);
                if (i9 < 10) {
                    i2 = i9 + 48;
                } else {
                    i2 = i9 + 55;
                }
                sb.append((char) i2);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static String m13030L11(String str, int i, char c) {
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        int i2 = i - length;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(c);
        }
        sb.append(str);
        return sb.toString();
    }

    public static String LLL(String str, String str2, String str3, boolean z, boolean z2) {
        String lowerCase;
        int length = str2.length();
        int i = 0;
        if (length == 0) {
            int length2 = str3.length();
            if (length2 != 0) {
                if (z2) {
                    return str3 + str;
                }
                int length3 = str.length();
                StringBuilder sb = new StringBuilder(((length3 + 1) * length2) + length3);
                sb.append(str3);
                while (i < length3) {
                    sb.append(str.charAt(i));
                    sb.append(str3);
                    i++;
                }
                return sb.toString();
            }
        } else {
            if (z) {
                str2 = str2.toLowerCase();
            }
            if (z) {
                lowerCase = str.toLowerCase();
            } else {
                lowerCase = str;
            }
            int iIndexOf = lowerCase.indexOf(str2);
            if (iIndexOf != -1) {
                StringBuilder sb2 = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * 3));
                do {
                    sb2.append(str.substring(i, iIndexOf));
                    sb2.append(str3);
                    i = iIndexOf + length;
                    iIndexOf = lowerCase.indexOf(str2, i);
                    if (iIndexOf == -1) {
                        break;
                    }
                } while (!z2);
                sb2.append(str.substring(i));
                return sb2.toString();
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static String m13034LlIl(String str, int i, String str2) {
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        int i2 = i - length;
        int length2 = str2.length();
        if (length2 != 0) {
            int i3 = i2 / length2;
            for (int i4 = 0; i4 < i3; i4++) {
                sb.append(str2);
            }
            int i5 = i2 % length2;
            for (int i6 = 0; i6 < i5; i6++) {
                sb.append(str2.charAt(i6));
            }
            sb.append(str);
            return sb.toString();
        }
        throw new IllegalArgumentException("The \"filling\" argument can't be 0 length string.");
    }

    public static String[] i1(String str, char c) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            int iIndexOf = str.indexOf(c, i2);
            if (iIndexOf == -1) {
                break;
            }
            i3++;
            i2 = iIndexOf + 1;
        }
        String[] strArr = new String[i3];
        int i4 = 0;
        while (i <= length) {
            int iIndexOf2 = str.indexOf(c, i);
            if (iIndexOf2 == -1) {
                iIndexOf2 = length;
            }
            strArr[i4] = str.substring(i, iIndexOf2);
            i = iIndexOf2 + 1;
            i4++;
        }
        return strArr;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static String[] m13044ili11(String str, String str2, boolean z) {
        String lowerCase;
        int length = str2.length();
        if (z) {
            lowerCase = str.toLowerCase();
        } else {
            lowerCase = str;
        }
        int length2 = str.length();
        int i = 0;
        if (length == 0) {
            String[] strArr = new String[length2];
            while (i < length2) {
                strArr[i] = String.valueOf(str.charAt(i));
                i++;
            }
            return strArr;
        }
        if (z) {
            str2 = str2.toLowerCase();
        }
        int i2 = 1;
        int i3 = 0;
        while (true) {
            int iIndexOf = lowerCase.indexOf(str2, i3);
            if (iIndexOf == -1) {
                break;
            }
            i2++;
            i3 = iIndexOf + length;
        }
        String[] strArr2 = new String[i2];
        int i4 = 0;
        while (i <= length2) {
            int iIndexOf2 = lowerCase.indexOf(str2, i);
            if (iIndexOf2 == -1) {
                iIndexOf2 = length2;
            }
            strArr2[i4] = str.substring(i, iIndexOf2);
            i = iIndexOf2 + length;
            i4++;
        }
        return strArr2;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static void m13049lIlii(String str, char[] cArr, Writer writer) throws IOException {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '<' || cCharAt == '>' || cCharAt == '&' || cCharAt == '\"' || cCharAt == '\'') {
                int i3 = i2 - i;
                if (i3 != 0) {
                    writer.write(str, i, i3);
                }
                i = i2 + 1;
                if (cCharAt != '\"') {
                    if (cCharAt != '&') {
                        if (cCharAt != '<') {
                            if (cCharAt != '>') {
                                writer.write(cArr);
                            } else {
                                writer.write(f31177I1I);
                            }
                        } else {
                            writer.write(f31179ILil);
                        }
                    } else {
                        writer.write(f17004IL);
                    }
                } else {
                    writer.write(f31180Ilil);
                }
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m13051lLi1LL(String str, Writer writer) throws IOException {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '{' || cCharAt == '}' || cCharAt == '\\') {
                int i3 = i2 - i;
                if (i3 != 0) {
                    writer.write(str, i, i3);
                }
                writer.write(92);
                i = i2;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static boolean m130601(char c) {
        if (!m13039LlLLL(c)) {
            if (c < '0' || c > '9') {
                return false;
            }
            return true;
        }
        return true;
    }
}
