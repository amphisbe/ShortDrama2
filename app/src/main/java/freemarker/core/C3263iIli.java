package freemarker.core;

import com.safedk.android.analytics.brandsafety.m;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.iIli, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C3263iIli {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final HashMap f14719lLi1LL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final DecimalFormatSymbols f29573I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f29574IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29575ILil = 0;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Integer f29576Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public RoundingMode f14720IL;

    /* JADX INFO: renamed from: freemarker.core.iIli$ILL */
    public static class ILL implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            ll11IIi ll11iii = iLiIi.f29584ILil;
            if (ll11iii == null) {
                throw new Lil("For setting the exponent separator you need Java 6 or later.");
            }
            ll11iii.ILil(c3263iIli.f29573I1I, str);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$Lil */
    public static class Lil extends Exception {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14721ill;

        public Lil(String str) {
            this.f14721ill = str;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$LlLI1 */
    public interface LlLI1 {
        void IL1Iii(C3263iIli c3263iIli, String str) throws Lil;
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            RoundingMode roundingMode;
            if (str.equals("up")) {
                roundingMode = RoundingMode.UP;
            } else if (str.equals("down")) {
                roundingMode = RoundingMode.DOWN;
            } else if (str.equals("ceiling")) {
                roundingMode = RoundingMode.CEILING;
            } else if (str.equals("floor")) {
                roundingMode = RoundingMode.FLOOR;
            } else if (str.equals("halfDown")) {
                roundingMode = RoundingMode.HALF_DOWN;
            } else if (str.equals("halfEven")) {
                roundingMode = RoundingMode.HALF_EVEN;
            } else if (str.equals("halfUp")) {
                roundingMode = RoundingMode.HALF_UP;
            } else {
                if (!str.equals("unnecessary")) {
                    throw new Lil("Should be one of: up, down, ceiling, floor, halfDown, halfEven, unnecessary");
                }
                roundingMode = RoundingMode.UNNECESSARY;
            }
            if (iLiIi.f29584ILil == null) {
                throw new Lil("For setting the rounding mode you need Java 6 or later.");
            }
            c3263iIli.f14720IL = roundingMode;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m9560IiL(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n' || c == 160;
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$I1I */
    public static class I1I implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            if (str.length() == 1) {
                c3263iIli.f29573I1I.setZeroDigit(str.charAt(0));
                return;
            }
            throw new Lil("Must contain exactly 1 character.");
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$IL1Iii */
    public static class IL1Iii implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            if (str.length() == 1) {
                c3263iIli.f29573I1I.setPercent(str.charAt(0));
                return;
            }
            throw new Lil("Must contain exactly 1 character.");
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$ILil */
    public static class ILil implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            if (str.length() == 1) {
                c3263iIli.f29573I1I.setPerMill(str.charAt(0));
                return;
            }
            throw new Lil("Must contain exactly 1 character.");
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static class C3264ILl implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) {
            c3263iIli.f29573I1I.setNaN(str);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$I丨L, reason: invalid class name */
    public static class IL implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            try {
                c3263iIli.f29573I1I.setCurrency(Currency.getInstance(str));
            } catch (IllegalArgumentException unused) {
                throw new Lil("Not a known ISO 4217 code.");
            }
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$I丨iL, reason: invalid class name */
    public static class IiL implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            if (str.length() == 1) {
                c3263iIli.f29573I1I.setDecimalSeparator(str.charAt(0));
                return;
            }
            throw new Lil("Must contain exactly 1 character.");
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$Ll丨1, reason: invalid class name */
    public static class Ll1 implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            if (str.length() == 1) {
                c3263iIli.f29573I1I.setMinusSign(str.charAt(0));
                return;
            }
            throw new Lil("Must contain exactly 1 character.");
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$L丨1丨1丨I, reason: invalid class name */
    public static class L11I implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            if (str.length() == 1) {
                c3263iIli.f29573I1I.setMonetaryDecimalSeparator(str.charAt(0));
                return;
            }
            throw new Lil("Must contain exactly 1 character.");
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            try {
                c3263iIli.f29576Ilil = Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                throw new Lil("Malformed integer.");
            }
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$lIi丨I, reason: invalid class name */
    public static class lIiI implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) {
            c3263iIli.f29573I1I.setInfinity(str);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iIli$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C3265il implements LlLI1 {
        @Override // freemarker.core.C3263iIli.LlLI1
        public void IL1Iii(C3263iIli c3263iIli, String str) throws Lil {
            if (str.length() == 1) {
                c3263iIli.f29573I1I.setGroupingSeparator(str.charAt(0));
                return;
            }
            throw new Lil("Must contain exactly 1 character.");
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("roundingMode", new lLi1LL());
        iILLL1 iilll1 = new iILLL1();
        map.put("multiplier", iilll1);
        map.put("multipier", iilll1);
        map.put("decimalSeparator", new IiL());
        map.put("monetaryDecimalSeparator", new L11I());
        map.put("groupingSeparator", new C3265il());
        map.put("exponentSeparator", new ILL());
        map.put("minusSign", new Ll1());
        map.put("infinity", new lIiI());
        map.put("nan", new C3264ILl());
        map.put("percent", new IL1Iii());
        map.put("perMill", new ILil());
        map.put("zeroDigit", new I1I());
        map.put("currencyCode", new IL());
        f14719lLi1LL = map;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static DecimalFormat m9557lIiI(String str, Locale locale) {
        return new C3263iIli(str, locale).m9561Ll1();
    }

    public final java.text.ParseException ILL(String str, int i) {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Unsupported parameter name, ");
        sb.append(IIi.llI(str));
        sb.append(". The supported names are: ");
        Set setKeySet = f14719lLi1LL.keySet();
        String[] strArr = (String[]) setKeySet.toArray(new String[setKeySet.size()]);
        Arrays.sort(strArr);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (i2 != 0) {
                sb.append(", ");
            }
            sb.append(strArr[i2]);
        }
        return new java.text.ParseException(sb.toString(), i);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m9558ILl() throws java.text.ParseException {
        int length = this.f29574IL1Iii.length();
        if (this.f29575ILil == length) {
            return;
        }
        String str = null;
        while (true) {
            int i = this.f29575ILil;
            String strIlil = Ilil();
            if (strIlil == null) {
                throw m9562L11I("name");
            }
            Lil();
            if (!m9559IL('=')) {
                throw m9562L11I("\"=\"");
            }
            Lil();
            int i2 = this.f29575ILil;
            String strM9563iILLL1 = m9563iILLL1();
            if (strM9563iILLL1 == null) {
                throw m9562L11I("value");
            }
            int i3 = this.f29575ILil;
            LlLI1 llLI1 = (LlLI1) f14719lLi1LL.get(strIlil);
            if (llLI1 != null) {
                try {
                    llLI1.IL1Iii(this, strM9563iILLL1);
                } catch (Lil e) {
                    throw m9565il(strIlil, strM9563iILLL1, i2, e);
                }
            } else {
                if (!strIlil.equals("currencySymbol")) {
                    throw ILL(strIlil, i);
                }
                str = strM9563iILLL1;
            }
            Lil();
            if (m9559IL(AbstractJsonLexerKt.COMMA)) {
                Lil();
            } else {
                int i4 = this.f29575ILil;
                if (i4 == length) {
                    if (str != null) {
                        this.f29573I1I.setCurrencySymbol(str);
                        return;
                    }
                    return;
                } else if (i4 == i3) {
                    throw m9562L11I("parameter separator whitespace or comma");
                }
            }
        }
    }

    public final String Ilil() {
        int length = this.f29574IL1Iii.length();
        int i = this.f29575ILil;
        boolean z = true;
        while (true) {
            int i2 = this.f29575ILil;
            if (i2 >= length) {
                break;
            }
            char cCharAt = this.f29574IL1Iii.charAt(i2);
            if (z) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    break;
                }
                z = false;
                this.f29575ILil++;
            } else {
                if (!Character.isJavaIdentifierPart(cCharAt)) {
                    break;
                }
                this.f29575ILil++;
            }
        }
        if (z) {
            return null;
        }
        return this.f29574IL1Iii.substring(i, this.f29575ILil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m9559IL(char c) {
        if (this.f29575ILil >= this.f29574IL1Iii.length() || this.f29574IL1Iii.charAt(this.f29575ILil) != c) {
            return false;
        }
        this.f29575ILil++;
        return true;
    }

    public final void Lil() {
        int length = this.f29574IL1Iii.length();
        while (true) {
            int i = this.f29575ILil;
            if (i >= length || !m9560IiL(this.f29574IL1Iii.charAt(i))) {
                return;
            } else {
                this.f29575ILil++;
            }
        }
    }

    public final String LlLI1(String str, char c) {
        String str2;
        String str3;
        if (c == '\'') {
            str2 = "''";
            str3 = "'";
        } else {
            str2 = "\"\"";
            str3 = "\"";
        }
        return IIi.m13052lliiI1(str, str2, str3);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final java.text.ParseException m9562L11I(String str) {
        String strSubstring;
        String str2;
        int length = this.f29574IL1Iii.length() - 1;
        while (length >= 0 && Character.isWhitespace(this.f29574IL1Iii.charAt(length))) {
            length--;
        }
        int i = length + 1;
        int i2 = this.f29575ILil;
        if (i2 >= i) {
            strSubstring = null;
        } else if (i2 + 10 >= i) {
            strSubstring = this.f29574IL1Iii.substring(i2, i);
        } else {
            strSubstring = this.f29574IL1Iii.substring(this.f29575ILil, i2 + 5) + m.af;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Expected a(n) ");
        sb.append(str);
        sb.append(" at position ");
        sb.append(this.f29575ILil);
        sb.append(" (0-based), but ");
        if (strSubstring == null) {
            str2 = "reached the end of the input.";
        } else {
            str2 = "found: " + strSubstring;
        }
        sb.append(str2);
        return new java.text.ParseException(sb.toString(), this.f29575ILil);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r2 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        r0 = r8.f29575ILil;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        if (r1 != r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        return r8.f29574IL1Iii.substring(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ab, code lost:
    
        throw new java.text.ParseException("The " + r2 + " quotation wasn't closed when the end of the source was reached.", r8.f29575ILil);
     */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m9563iILLL1() throws java.text.ParseException {
        /*
            r8 = this;
            java.lang.String r0 = r8.f29574IL1Iii
            int r0 = r0.length()
            int r1 = r8.f29575ILil
            r2 = 0
            r3 = r2
        La:
            int r4 = r8.f29575ILil
            java.lang.String r5 = "The "
            if (r4 >= r0) goto L81
            java.lang.String r6 = r8.f29574IL1Iii
            char r4 = r6.charAt(r4)
            r6 = 39
            r7 = 1
            if (r4 == r6) goto L29
            r6 = 34
            if (r4 != r6) goto L20
            goto L29
        L20:
            if (r2 != 0) goto L7b
            boolean r4 = java.lang.Character.isJavaIdentifierPart(r4)
            if (r4 != 0) goto L7b
            goto L81
        L29:
            if (r2 != 0) goto L4d
            int r2 = r8.f29575ILil
            if (r1 != r2) goto L31
            r2 = r4
            goto L7b
        L31:
            java.text.ParseException r0 = new java.text.ParseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r4)
            java.lang.String r2 = " character can only be used for quoting values, but it was in the middle of an non-quoted value."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r2 = r8.f29575ILil
            r0.<init>(r1, r2)
            throw r0
        L4d:
            if (r4 != r2) goto L7b
            int r4 = r8.f29575ILil
            int r5 = r4 + 1
            if (r5 >= r0) goto L66
            java.lang.String r5 = r8.f29574IL1Iii
            int r4 = r4 + 1
            char r4 = r5.charAt(r4)
            if (r4 != r2) goto L66
            int r3 = r8.f29575ILil
            int r3 = r3 + r7
            r8.f29575ILil = r3
            r3 = r7
            goto L7b
        L66:
            java.lang.String r0 = r8.f29574IL1Iii
            int r1 = r1 + r7
            int r4 = r8.f29575ILil
            java.lang.String r0 = r0.substring(r1, r4)
            int r1 = r8.f29575ILil
            int r1 = r1 + r7
            r8.f29575ILil = r1
            if (r3 == 0) goto L7a
            java.lang.String r0 = r8.LlLI1(r0, r2)
        L7a:
            return r0
        L7b:
            int r4 = r8.f29575ILil
            int r4 = r4 + r7
            r8.f29575ILil = r4
            goto La
        L81:
            if (r2 != 0) goto L90
            int r0 = r8.f29575ILil
            if (r1 != r0) goto L89
            r0 = 0
            return r0
        L89:
            java.lang.String r2 = r8.f29574IL1Iii
            java.lang.String r0 = r2.substring(r1, r0)
            return r0
        L90:
            java.text.ParseException r0 = new java.text.ParseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            r1.append(r2)
            java.lang.String r2 = " quotation wasn't closed when the end of the source was reached."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r2 = r8.f29575ILil
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.C3263iIli.m9563iILLL1():java.lang.String");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m9564lLi1LL() {
        String strSubstring;
        int i = this.f29575ILil;
        int length = this.f29574IL1Iii.length();
        boolean z = false;
        int i2 = 0;
        while (i < length) {
            char cCharAt = this.f29574IL1Iii.charAt(i);
            if (cCharAt == ';' && !z) {
                i2++;
                if (i2 == 2) {
                    break;
                }
            } else if (cCharAt == '\'') {
                if (z) {
                    int i3 = i + 1;
                    if (i3 >= length || this.f29574IL1Iii.charAt(i3) != '\'') {
                        z = false;
                    } else {
                        i = i3;
                    }
                } else {
                    z = true;
                }
            }
            i++;
        }
        if (i2 < 2) {
            strSubstring = this.f29574IL1Iii;
        } else {
            strSubstring = this.f29574IL1Iii.substring(0, this.f29574IL1Iii.charAt(i + (-1)) == ';' ? i - 1 : i);
        }
        if (i < length) {
            i++;
        }
        this.f29575ILil = i;
        return strSubstring;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final java.text.ParseException m9565il(String str, String str2, int i, Lil lil) {
        return new java.text.ParseException(IIi.llI(str2) + " is an invalid value for the \"" + str + "\" parameter: " + lil.f14721ill, i);
    }

    public C3263iIli(String str, Locale locale) {
        this.f29574IL1Iii = str;
        this.f29573I1I = new DecimalFormatSymbols(locale);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final DecimalFormat m9561Ll1() throws java.text.ParseException {
        String strM9564lLi1LL = m9564lLi1LL();
        Lil();
        m9558ILl();
        try {
            DecimalFormat decimalFormat = new DecimalFormat(strM9564lLi1LL, this.f29573I1I);
            RoundingMode roundingMode = this.f14720IL;
            if (roundingMode != null) {
                ll11IIi ll11iii = iLiIi.f29584ILil;
                if (ll11iii != null) {
                    ll11iii.IL1Iii(decimalFormat, roundingMode);
                } else {
                    throw new java.text.ParseException("Setting rounding mode needs Java 6 or later", 0);
                }
            }
            Integer num = this.f29576Ilil;
            if (num != null) {
                decimalFormat.setMultiplier(num.intValue());
            }
            return decimalFormat;
        } catch (IllegalArgumentException e) {
            java.text.ParseException parseException = new java.text.ParseException(e.getMessage(), 0);
            if (e.getCause() != null) {
                try {
                    e.initCause(e.getCause());
                    throw parseException;
                } catch (Exception unused) {
                    throw parseException;
                }
            }
            throw parseException;
        }
    }
}
