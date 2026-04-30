package org.htmlcleaner;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* JADX INFO: renamed from: org.htmlcleaner.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String f32924IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Pattern f32925ILil = Pattern.compile("\\p{Print}");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static Pattern f32923I1I = Pattern.compile("^([x|X][\\p{XDigit}]+)(;?)");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Pattern f18998IL = Pattern.compile("^0*([x|X][\\p{XDigit}]+)(;?)");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static Pattern f32926Ilil = Pattern.compile("^([\\p{Digit}]+)(;?)");

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m15481iILLL1(Object obj) {
        return obj == null || m15480IL(obj.toString(), true, false, false, false, false, false, false).replace(Typography.nbsp, ' ').trim().length() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String I1I(java.lang.String r12, boolean r13) {
        /*
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>(r12)
            org.htmlcleaner.iIi1 r12 = org.htmlcleaner.iIi1.f18952lLi1LL
            int r1 = r12.ILil()
            int r2 = r0.length()
            r3 = -1
            r4 = 0
            r6 = r3
            r5 = r4
            r7 = r5
        L14:
            r8 = r7
        L15:
            if (r5 >= r2) goto Lae
            char r9 = r0.charAt(r5)
            r10 = 38
            if (r9 != r10) goto L26
            int r6 = r5 + 1
            r7 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L14
        L26:
            if (r6 == r3) goto Laa
            char r9 = r0.charAt(r5)
            r10 = 59
            if (r9 != r10) goto L86
            if (r7 == 0) goto L57
            if (r8 == 0) goto L36
            r9 = 3
            goto L37
        L36:
            r9 = 2
        L37:
            int r9 = r9 + r6
            java.lang.String r9 = r0.substring(r9, r5)     // Catch: java.lang.NumberFormatException -> L48
            if (r8 == 0) goto L41
            r10 = 16
            goto L43
        L41:
            r10 = 10
        L43:
            int r9 = java.lang.Integer.parseInt(r9, r10)     // Catch: java.lang.NumberFormatException -> L48
            goto L49
        L48:
            r9 = r3
        L49:
            org.htmlcleaner.iIlLiL r10 = r12.m15410IL(r9)
            if (r10 == 0) goto L54
            int r9 = r10.m15412IiL()
            goto L69
        L54:
            if (r13 != 0) goto L69
            goto L68
        L57:
            int r9 = r6 + 1
            java.lang.String r9 = r0.substring(r9, r5)
            org.htmlcleaner.iIlLiL r9 = r12.I1I(r9)
            if (r9 == 0) goto L68
            int r9 = r9.m15412IiL()
            goto L69
        L68:
            r9 = r3
        L69:
            if (r9 < 0) goto L82
            char[] r2 = java.lang.Character.toChars(r9)
            int r5 = r5 + 1
            java.lang.String r9 = new java.lang.String
            r9.<init>(r2)
            r0.replace(r6, r5, r9)
            int r5 = r0.length()
            int r2 = r2.length
            int r6 = r6 + r2
            r2 = r5
            r5 = r6
            goto L84
        L82:
            int r5 = r5 + 1
        L84:
            r6 = r3
            goto L15
        L86:
            int r9 = r6 + 1
            r10 = 1
            if (r5 != r9) goto L95
            char r9 = r0.charAt(r5)
            r11 = 35
            if (r9 != r11) goto L95
            r7 = r10
            goto Laa
        L95:
            int r9 = r6 + 2
            if (r5 != r9) goto La5
            if (r7 == 0) goto La5
            char r9 = r0.charAt(r5)
            r11 = 120(0x78, float:1.68E-43)
            if (r9 != r11) goto La5
            r8 = r10
            goto Laa
        La5:
            int r9 = r5 - r6
            if (r9 <= r1) goto Laa
            r6 = r3
        Laa:
            int r5 = r5 + 1
            goto L15
        Lae:
            java.lang.String r12 = r0.toString()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.htmlcleaner.l.I1I(java.lang.String, boolean):java.lang.String");
    }

    public static int IL1Iii(String str, boolean z, boolean z2, boolean z3, StringBuilder sb, int i) {
        StringBuilder sb2 = new StringBuilder();
        int iIlil = Ilil(str, i, true, sb2);
        if (sb2.length() <= 0) {
            sb.append("&amp;");
            return iIlil;
        }
        try {
            boolean zEquals = sb2.substring(0, 1).equals("x");
            int i2 = zEquals ? Integer.parseInt(sb2.substring(1), 16) : Integer.parseInt(sb2.toString());
            char[] chars = Character.toChars(i2);
            iIlLiL iillilM15410IL = iIi1.f18952lLi1LL.m15410IL(i2);
            if (chars.length == 1 && chars[0] == 0) {
                sb.append("&amp;");
                return iIlil;
            }
            if (iillilM15410IL != null && (!iillilM15410IL.m15413L11I() || !z2)) {
                sb.append(z ? iillilM15410IL.m15415lLi1LL() : z3 ? zEquals ? iillilM15410IL.Ilil() : iillilM15410IL.IL1Iii() : iillilM15410IL.m15411IL());
                return iIlil;
            }
            if (z2) {
                sb.append(String.valueOf(chars));
                return iIlil;
            }
            if (f32925ILil.matcher(new String(chars)).find()) {
                sb.append(String.valueOf(chars));
                return iIlil;
            }
            sb.append("&#");
            sb.append((CharSequence) sb2);
            sb.append(";");
            return iIlil;
        } catch (NumberFormatException unused) {
            sb.append("&amp;#");
            sb.append((CharSequence) sb2);
            sb.append(";");
            return iIlil;
        } catch (IllegalArgumentException unused2) {
            sb.append("&amp;#");
            sb.append((CharSequence) sb2);
            sb.append(";");
            return iIlil;
        }
    }

    public static int ILil(String str, boolean z, boolean z2, boolean z3, StringBuilder sb, int i) {
        int i2;
        char[] chars;
        StringBuilder sb2 = new StringBuilder();
        int iIlil = Ilil(str, i, true, sb2);
        if (sb2.length() <= 0) {
            sb.append("&amp;");
            return iIlil;
        }
        try {
            boolean zEquals = sb2.substring(0, 1).equals("x");
            if (zEquals) {
                i2 = Integer.parseInt(sb2.substring(1), 16);
                chars = Character.toChars(i2);
            } else {
                i2 = Integer.parseInt(sb2.toString());
                chars = Character.toChars(i2);
            }
            iIlLiL iillilM15410IL = iIi1.f18952lLi1LL.m15410IL(i2);
            if (chars.length == 1 && chars[0] == 0) {
                sb.append("&amp;");
                return iIlil;
            }
            if (iillilM15410IL != null) {
                if (iillilM15410IL.m15413L11I()) {
                    sb.append(z ? iillilM15410IL.m15415lLi1LL() : iillilM15410IL.I1I());
                    return iIlil;
                }
                String strIlil = (!z && z3) ? zEquals ? iillilM15410IL.Ilil() : iillilM15410IL.IL1Iii() : iillilM15410IL.m15415lLi1LL();
                sb.append(strIlil);
                return iIlil;
            }
            if (z2) {
                sb.append(String.valueOf(chars));
                return iIlil;
            }
            if (f32925ILil.matcher(new String(chars)).find()) {
                sb.append(String.valueOf(chars));
                return iIlil;
            }
            sb.append("&#");
            sb.append((CharSequence) sb2);
            sb.append(";");
            return iIlil;
        } catch (NumberFormatException unused) {
            sb.append("&amp;#");
            sb.append((CharSequence) sb2);
            sb.append(";");
            return iIlil;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m15480IL(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        iIlLiL iillilI1I;
        String strILil;
        int length;
        if (str == null) {
            return null;
        }
        int length2 = str.length();
        StringBuilder sb = new StringBuilder(length2);
        int iIL1Iii = 0;
        while (iIL1Iii < length2) {
            char cCharAt = str.charAt(iIL1Iii);
            if (cCharAt != '&') {
                iIlLiL iillilM15410IL = iIi1.f18952lLi1LL.m15410IL(cCharAt);
                if (iillilM15410IL == null) {
                    sb.append(cCharAt);
                } else if (!z7) {
                    sb.append(z5 ? iillilM15410IL.IL1Iii() : iillilM15410IL.ILil(z4));
                } else if ("apos".equals(iillilM15410IL.m15414iILLL1())) {
                    sb.append(cCharAt);
                } else {
                    sb.append(z4 ? iillilM15410IL.m15415lLi1LL() : iillilM15410IL.I1I());
                }
            } else if ((z || z2) && iIL1Iii < length2 - 1 && str.charAt(iIL1Iii + 1) == '#') {
                iIL1Iii = IL1Iii(str, z4, z2, z6, sb, iIL1Iii + 2);
            } else {
                if ((z3 || z) && (iillilI1I = iIi1.f18952lLi1LL.I1I(str.substring(iIL1Iii, Math.min(10, length2 - iIL1Iii) + iIL1Iii))) != null) {
                    if (z3 && iillilI1I.m15413L11I()) {
                        if (z2) {
                            sb.append((char) iillilI1I.m15412IiL());
                        } else {
                            sb.append(iillilI1I.IL1Iii());
                        }
                        length = iillilI1I.m15414iILLL1().length();
                    } else if (z) {
                        if (z5) {
                            strILil = iillilI1I.IL1Iii();
                        } else {
                            strILil = iillilI1I.ILil(z7 || z4);
                        }
                        sb.append(strILil);
                        length = iillilI1I.m15414iILLL1().length();
                    } else {
                        sb.append(z5 ? m15482lLi1LL() : "&amp;");
                    }
                    iIL1Iii += length + 1;
                } else if (z7) {
                    iIlLiL iillilI1I2 = iIi1.f18952lLi1LL.I1I(str.substring(iIL1Iii, Math.min(10, length2 - iIL1Iii) + iIL1Iii));
                    if (iillilI1I2 != null) {
                        sb.append(iillilI1I2.I1I());
                        length = iillilI1I2.m15414iILLL1().length();
                        iIL1Iii += length + 1;
                    } else if (iIL1Iii >= length2 - 1 || str.charAt(iIL1Iii + 1) != '#') {
                        sb.append(z5 ? m15482lLi1LL() : "&amp;");
                    } else {
                        iIL1Iii = ILil(str, false, false, false, sb, iIL1Iii + 2);
                    }
                } else {
                    sb.append(z5 ? m15482lLi1LL() : "&amp;");
                }
            }
            iIL1Iii++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m15482lLi1LL() {
        if (f32924IL1Iii == null) {
            f32924IL1Iii = iIi1.f18952lLi1LL.m15410IL(38).IL1Iii();
        }
        return f32924IL1Iii;
    }

    public static int Ilil(String str, int i, boolean z, StringBuilder sb) {
        Matcher matcher;
        CharSequence charSequenceSubSequence = str.subSequence(i, Math.min(str.length(), i + 15));
        if (z) {
            matcher = f18998IL.matcher(charSequenceSubSequence);
        } else {
            matcher = f32923I1I.matcher(charSequenceSubSequence);
        }
        if (!matcher.find()) {
            matcher = f32926Ilil.matcher(charSequenceSubSequence);
            if (!matcher.find()) {
                return i;
            }
        }
        int iEnd = i + (matcher.end() - 1);
        sb.append(matcher.group(1));
        return iEnd;
    }
}
