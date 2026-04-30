package com.bytedance.sdk.component.pFY.gb;

import com.thinkup.core.common.n.mo;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class Czi {
    private static final char[] gq = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> Czi;
    private final String LQ;
    private final List<String> Ofk;
    final int ax;
    private final String cHk;
    final String gb;
    private final String id;
    private final String jK;
    final String pFY;

    public static final class gb {
        List<String> Czi;
        String Ofk;
        final List<String> cHk;
        String gb;
        String gq;
        String pFY = "";
        String ax = "";
        int jK = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.pFY.gb.Czi$gb$gb, reason: collision with other inner class name */
        public enum EnumC0228gb {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        private boolean cHk(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private boolean jK(String str) {
            return str.equals(mo.ono) || str.equalsIgnoreCase("%2e");
        }

        public gb ax(String str) {
            if (str != null) {
                return gb(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public gb gb(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.gb = "http";
                return this;
            }
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            this.gb = "https";
            return this;
        }

        public gb gq(String str) {
            this.Czi = str != null ? Czi.pFY(Czi.gb(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public gb pFY(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strJK = jK(str, 0, str.length());
            if (strJK == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.gq = strJK;
            return this;
        }

        private static String jK(String str, int i, int i2) {
            return com.bytedance.sdk.component.pFY.gb.pFY.id.gb(Czi.gb(str, i, i2, false));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.gb);
            sb.append("://");
            if (!this.pFY.isEmpty() || !this.ax.isEmpty()) {
                sb.append(this.pFY);
                if (!this.ax.isEmpty()) {
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(this.ax);
                }
                sb.append('@');
            }
            if (this.gq.indexOf(58) != -1) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.gq);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else {
                sb.append(this.gq);
            }
            int iGb = gb();
            if (iGb != Czi.gb(this.gb)) {
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(iGb);
            }
            Czi.gb(sb, this.cHk);
            if (this.Czi != null) {
                sb.append('?');
                Czi.pFY(sb, this.Czi);
            }
            if (this.Ofk != null) {
                sb.append('#');
                sb.append(this.Ofk);
            }
            return sb.toString();
        }

        public gb() {
            ArrayList arrayList = new ArrayList();
            this.cHk = arrayList;
            arrayList.add("");
        }

        private void ax() {
            if (this.cHk.remove(r0.size() - 1).isEmpty() && !this.cHk.isEmpty()) {
                this.cHk.set(r0.size() - 1, "");
            } else {
                this.cHk.add("");
            }
        }

        private static int gq(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static int cHk(String str, int i, int i2) {
            int i3;
            try {
                i3 = Integer.parseInt(Czi.gb(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }

        public Czi pFY() {
            if (this.gb != null) {
                if (this.gq != null) {
                    return new Czi(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int ax(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public int gb() {
            int i = this.jK;
            return i != -1 ? i : Czi.gb(this.gb);
        }

        private gb gb(String str, boolean z) {
            boolean z2;
            gb gbVar;
            String str2;
            boolean z3;
            int i = 0;
            while (true) {
                int iGb = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str, i, str.length(), "/\\");
                if (iGb < str.length()) {
                    z2 = true;
                    str2 = str;
                    z3 = z;
                    gbVar = this;
                } else {
                    z2 = false;
                    gbVar = this;
                    str2 = str;
                    z3 = z;
                }
                gbVar.gb(str2, i, iGb, z2, z3);
                i = iGb + 1;
                if (i > str2.length()) {
                    return gbVar;
                }
                str = str2;
                z = z3;
            }
        }

        private static int pFY(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public gb gb(String str, String str2) {
            if (str != null) {
                if (this.Czi == null) {
                    this.Czi = new ArrayList();
                }
                this.Czi.add(Czi.gb(str, " \"'<>#&=", true, false, true, true));
                this.Czi.add(str2 != null ? Czi.gb(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public EnumC0228gb gb(Czi czi, String str) {
            int iGb;
            String str2;
            int i;
            String str3;
            String str4 = str;
            int iGb2 = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str4, 0, str4.length());
            int iPFY = com.bytedance.sdk.component.pFY.gb.pFY.id.pFY(str4, iGb2, str4.length());
            if (pFY(str4, iGb2, iPFY) != -1) {
                if (str4.regionMatches(true, iGb2, "https:", 0, 6)) {
                    this.gb = "https";
                    iGb2 += 6;
                    str4 = str;
                } else {
                    str4 = str;
                    if (str4.regionMatches(true, iGb2, "http:", 0, 5)) {
                        this.gb = "http";
                        iGb2 += 5;
                    } else {
                        return EnumC0228gb.UNSUPPORTED_SCHEME;
                    }
                }
            } else if (czi != null) {
                this.gb = czi.gb;
            } else {
                return EnumC0228gb.MISSING_SCHEME;
            }
            int iAx = ax(str4, iGb2, iPFY);
            char c = '#';
            if (iAx < 2 && czi != null && czi.gb.equals(this.gb)) {
                this.pFY = czi.pFY();
                this.ax = czi.ax();
                this.gq = czi.pFY;
                this.jK = czi.ax;
                this.cHk.clear();
                this.cHk.addAll(czi.gq());
                if (iGb2 == iPFY || str4.charAt(iGb2) == '#') {
                    gq(czi.jK());
                }
                str2 = str4;
            } else {
                int i2 = iGb2 + iAx;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iGb = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str4, i2, iPFY, "@/\\?#");
                    byte bCharAt = iGb != iPFY ? str4.charAt(iGb) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (!z) {
                            int iGb3 = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str4, i2, iGb, AbstractJsonLexerKt.COLON);
                            String strGb = Czi.gb(str, i2, iGb3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strGb = this.pFY + "%40" + strGb;
                            }
                            this.pFY = strGb;
                            if (iGb3 != iGb) {
                                i = iGb;
                                this.ax = Czi.gb(str, iGb3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            } else {
                                i = iGb;
                            }
                            str3 = str;
                            z2 = true;
                        } else {
                            i = iGb;
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.ax);
                            sb.append("%40");
                            str3 = str;
                            sb.append(Czi.gb(str3, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
                            this.ax = sb.toString();
                        }
                        i2 = i + 1;
                        str4 = str3;
                        c = '#';
                    }
                }
                str2 = str4;
                int i3 = i2;
                int iGq = gq(str2, i3, iGb);
                int i4 = iGq + 1;
                if (i4 < iGb) {
                    this.gq = jK(str2, i3, iGq);
                    int iCHk = cHk(str2, i4, iGb);
                    this.jK = iCHk;
                    if (iCHk == -1) {
                        return EnumC0228gb.INVALID_PORT;
                    }
                } else {
                    this.gq = jK(str2, i3, iGq);
                    this.jK = Czi.gb(this.gb);
                }
                if (this.gq == null) {
                    return EnumC0228gb.INVALID_HOST;
                }
                iGb2 = iGb;
            }
            int iGb4 = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str2, iGb2, iPFY, "?#");
            gb(str2, iGb2, iGb4);
            if (iGb4 < iPFY && str2.charAt(iGb4) == '?') {
                int iGb5 = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str2, iGb4, iPFY, '#');
                this.Czi = Czi.pFY(Czi.gb(str2, iGb4 + 1, iGb5, " \"'<>#", true, false, true, true, null));
                iGb4 = iGb5;
            }
            if (iGb4 < iPFY && str2.charAt(iGb4) == '#') {
                this.Ofk = Czi.gb(str2, iGb4 + 1, iPFY, "", true, false, false, false, null);
            }
            return EnumC0228gb.SUCCESS;
        }

        private void gb(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.cHk;
                list.set(list.size() - 1, "");
            } else {
                this.cHk.clear();
                this.cHk.add("");
                i++;
            }
            int i3 = i;
            while (i3 < i2) {
                int iGb = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str, i3, i2, "/\\");
                boolean z = iGb < i2;
                String str2 = str;
                gb(str2, i3, iGb, z, true);
                if (z) {
                    iGb++;
                }
                i3 = iGb;
                str = str2;
            }
        }

        private void gb(String str, int i, int i2, boolean z, boolean z2) {
            String strGb = Czi.gb(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (jK(strGb)) {
                return;
            }
            if (cHk(strGb)) {
                ax();
                return;
            }
            if (this.cHk.get(r11.size() - 1).isEmpty()) {
                this.cHk.set(r11.size() - 1, strGb);
            } else {
                this.cHk.add(strGb);
            }
            if (z) {
                this.cHk.add("");
            }
        }
    }

    public String ax() {
        if (this.cHk.isEmpty()) {
            return "";
        }
        return this.LQ.substring(this.LQ.indexOf(58, this.gb.length() + 3) + 1, this.LQ.indexOf(64));
    }

    public URL gb() {
        try {
            return new URL(this.LQ);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String pFY() {
        if (this.jK.isEmpty()) {
            return "";
        }
        int length = this.gb.length() + 3;
        String str = this.LQ;
        return this.LQ.substring(length, com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str, length, str.length(), ":@"));
    }

    public boolean equals(Object obj) {
        return (obj instanceof Czi) && ((Czi) obj).LQ.equals(this.LQ);
    }

    public List<String> gq() {
        int iIndexOf = this.LQ.indexOf(47, this.gb.length() + 3);
        String str = this.LQ;
        int iGb = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iGb) {
            int i = iIndexOf + 1;
            int iGb2 = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(this.LQ, i, iGb, IOUtils.DIR_SEPARATOR_UNIX);
            arrayList.add(this.LQ.substring(i, iGb2));
            iIndexOf = iGb2;
        }
        return arrayList;
    }

    public int hashCode() {
        return this.LQ.hashCode();
    }

    public String jK() {
        if (this.Ofk == null) {
            return null;
        }
        int iIndexOf = this.LQ.indexOf(63) + 1;
        String str = this.LQ;
        return this.LQ.substring(iIndexOf, com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str, iIndexOf, str.length(), '#'));
    }

    public String toString() {
        return this.LQ;
    }

    public Czi(gb gbVar) {
        List<String> listGb;
        this.gb = gbVar.gb;
        this.jK = gb(gbVar.pFY, false);
        this.cHk = gb(gbVar.ax, false);
        this.pFY = gbVar.gq;
        this.ax = gbVar.gb();
        this.Czi = gb(gbVar.cHk, false);
        List<String> list = gbVar.Czi;
        if (list != null) {
            listGb = gb(list, true);
        } else {
            listGb = null;
        }
        this.Ofk = listGb;
        String str = gbVar.Ofk;
        this.id = str != null ? gb(str, false) : null;
        this.LQ = gbVar.toString();
    }

    public static int gb(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static Czi ax(String str) {
        gb gbVar = new gb();
        if (gbVar.gb((Czi) null, str) == gb.EnumC0228gb.SUCCESS) {
            return gbVar.pFY();
        }
        return null;
    }

    public static void gb(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(list.get(i));
        }
    }

    public static void pFY(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static String gb(String str, boolean z) {
        return gb(str, 0, str.length(), z);
    }

    private List<String> gb(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? gb(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> pFY(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static String gb(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                com.bytedance.sdk.component.pFY.gb.pFY.gb gbVar = new com.bytedance.sdk.component.pFY.gb.pFY.gb();
                gbVar.gb(str, i, i3);
                gb(gbVar, str, i3, i2, z);
                return gbVar.ax();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void gb(com.bytedance.sdk.component.pFY.gb.pFY.gb r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(r2)
            char r3 = r6.charAt(r1)
            int r3 = com.bytedance.sdk.component.pFY.gb.pFY.id.gb(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.pFY(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.pFY(r1)
            goto L3c
        L39:
            r5.gb(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.pFY.gb.Czi.gb(com.bytedance.sdk.component.pFY.gb.pFY.gb, java.lang.String, int, int, boolean):void");
    }

    public static boolean gb(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.pFY.gb.pFY.id.gb(str.charAt(i3)) != -1;
    }

    public static String gb(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || gb(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                com.bytedance.sdk.component.pFY.gb.pFY.gb gbVar = new com.bytedance.sdk.component.pFY.gb.pFY.gb();
                gbVar.gb(str, i, iCharCount);
                gb(gbVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return gbVar.ax();
            }
        }
        return str.substring(i, i2);
    }

    public static void gb(com.bytedance.sdk.component.pFY.gb.pFY.gb gbVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.pFY.gb.pFY.gb gbVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    gbVar.gb(z ? "+" : "%2B");
                } else if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && (iCodePointAt != 37 || (z && (!z2 || gb(str, i, i2)))))) {
                    gbVar.gb(iCodePointAt);
                } else {
                    if (gbVar2 == null) {
                        gbVar2 = new com.bytedance.sdk.component.pFY.gb.pFY.gb();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.pFY.gb.pFY.id.gb)) {
                        gbVar2.gb(str, i, Character.charCount(iCodePointAt) + i, charset);
                    } else {
                        gbVar2.gb(iCodePointAt);
                    }
                    while (!gbVar2.gb()) {
                        byte bPFY = gbVar2.pFY();
                        gbVar.pFY(37);
                        char[] cArr = gq;
                        gbVar.pFY((int) cArr[((bPFY & 255) >> 4) & 15]);
                        gbVar.pFY((int) cArr[bPFY & 15]);
                    }
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static String gb(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return gb(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
