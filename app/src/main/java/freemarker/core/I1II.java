package freemarker.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.safedk.android.analytics.brandsafety.m;
import com.thinkup.core.common.n.mo;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1II extends I11IIL1 {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final I1II f29491ILL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IilL f14581L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final I1II f14582il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f29492I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LIll f29493IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29494ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Integer f29495Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final LL1L11 f14583IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f14584IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final double f14585iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f14586lLi1LL;

    public enum IL1Iii {
        CHAR_BOUNDARY,
        WORD_BOUNDARY,
        AUTO
    }

    public I1II(String str, LL1L11 ll1l11, boolean z) {
        this(str, null, null, ll1l11, null, null, z, null);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m9442IiL(String str) {
        int i;
        char cCharAt = str.charAt(1);
        int i2 = 0;
        boolean z = cCharAt == 'x' || cCharAt == 'X';
        for (int i3 = z ? 2 : 1; i3 < str.length(); i3++) {
            char cCharAt2 = str.charAt(i3);
            int i4 = i2 * (z ? 16 : 10);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i = cCharAt2 - '0';
            } else if (z && cCharAt2 >= 'a' && cCharAt2 <= 'f') {
                i = cCharAt2 - 'W';
            } else {
                if (!z || cCharAt2 < 'A' || cCharAt2 > 'F') {
                    return -1;
                }
                i = cCharAt2 - '7';
            }
            i2 = i4 + i;
        }
        return i2;
    }

    public static boolean Lil(char c) {
        return c == '.' || c == 8230;
    }

    public final boolean iIi1(String str, int i) {
        int i2 = i + 1;
        return i2 >= str.length() || Character.isWhitespace(str.charAt(i2));
    }

    static {
        try {
            IilL iilL = (IilL) LillIL.f29722IL1Iii.mo9544iILLL1("<span class='truncateTerminator'>[&#8230;]</span>");
            f14581L11I = iilL;
            f14582il = new I1II(m.af, iilL, true);
            f29491ILL = new I1II("[…]", iilL, true);
        } catch (TemplateModelException e) {
            throw new IllegalStateException(e);
        }
    }

    public I1II(String str, Integer num, Boolean bool, LL1L11 ll1l11, Integer num2, Boolean bool2, boolean z, Double d) {
        NullArgumentException.check("defaultTerminator", str);
        this.f29493IL1Iii = new SimpleScalar(str);
        try {
            this.f29494ILil = num != null ? num.intValue() : str.length();
            this.f29492I1I = bool != null ? bool.booleanValue() : m9446ILl(str);
            this.f14583IL = ll1l11;
            if (ll1l11 != null) {
                try {
                    this.f29495Ilil = Integer.valueOf(num2 != null ? num2.intValue() : m9450il(ll1l11));
                    this.f14586lLi1LL = bool2 != null ? bool2.booleanValue() : ILL(ll1l11);
                } catch (TemplateModelException e) {
                    throw new IllegalArgumentException("Failed to examine defaultMTerminator", e);
                }
            } else {
                this.f29495Ilil = null;
                this.f14586lLi1LL = false;
            }
            if (d == null) {
                d = Double.valueOf(0.75d);
            } else if (d.doubleValue() < 0.0d || d.doubleValue() > 1.0d) {
                throw new IllegalArgumentException("wordBoundaryMinLength must be between 0.0 and 1.0 (inclusive)");
            }
            this.f14585iILLL1 = d.doubleValue();
            this.f14584IiL = z;
        } catch (TemplateModelException e2) {
            throw new IllegalArgumentException("Failed to examine defaultTerminator", e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        r8 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0114 A[PHI: r9
  0x0114: PHI (r9v4 java.lang.Boolean) = (r9v3 java.lang.Boolean), (r9v6 java.lang.Boolean), (r9v3 java.lang.Boolean) binds: [B:68:0x00ee, B:76:0x0108, B:72:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.StringBuilder I11L(java.lang.String r19, int r20, freemarker.template.L111 r21, int r22, java.lang.Boolean r23, freemarker.core.I1II.IL1Iii r24) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.I1II.I11L(java.lang.String, int, freemarker.template.L11丨丨丨1, int, java.lang.Boolean, freemarker.core.I1II$IL1Iii):java.lang.StringBuilder");
    }

    public final int I11li1(String str, int i) {
        while (i >= 0 && Character.isWhitespace(str.charAt(i))) {
            i--;
        }
        return i;
    }

    @Override // freemarker.core.I11IIL1
    public L111 I1I(String str, int i, L111 l111, Integer num, Environment environment) {
        return m9451lL(str, i, l111, num, IL1Iii.CHAR_BOUNDARY, true);
    }

    @Override // freemarker.core.I11IIL1
    public LIll IL1Iii(String str, int i, LIll lIll, Integer num, Environment environment) {
        return (LIll) m9451lL(str, i, lIll, num, IL1Iii.AUTO, false);
    }

    @Override // freemarker.core.I11IIL1
    public LIll ILil(String str, int i, LIll lIll, Integer num, Environment environment) {
        return (LIll) m9451lL(str, i, lIll, num, IL1Iii.CHAR_BOUNDARY, false);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m9446ILl(String str) {
        return str.startsWith(mo.ono) || str.startsWith("…");
    }

    @Override // freemarker.core.I11IIL1
    public LIll Ilil(String str, int i, LIll lIll, Integer num, Environment environment) {
        return (LIll) m9451lL(str, i, lIll, num, IL1Iii.WORD_BOUNDARY, false);
    }

    @Override // freemarker.core.I11IIL1
    /* JADX INFO: renamed from: I丨L */
    public L111 mo9414IL(String str, int i, L111 l111, Integer num, Environment environment) {
        return m9451lL(str, i, l111, num, IL1Iii.AUTO, true);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int m9447Ll1(L111 l111) {
        return l111 instanceof LIll ? ((LIll) l111).getAsString().length() : m9450il((LL1L11) l111);
    }

    public final int iIlLiL(String str, int i) {
        while (i >= 0 && Lil(str.charAt(i))) {
            i--;
        }
        return i;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m9448lIiI(L111 l111) {
        return l111 instanceof LIll ? m9446ILl(((LIll) l111).getAsString()) : ILL((LL1L11) l111);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m9449lIlii(i1IlIiLI i1iliili) {
        return (i1iliili instanceof LillIL) || (i1iliili instanceof lL1lLI);
    }

    @Override // freemarker.core.I11IIL1
    /* JADX INFO: renamed from: l丨Li1LL */
    public L111 mo9415lLi1LL(String str, int i, L111 l111, Integer num, Environment environment) {
        return m9451lL(str, i, l111, num, IL1Iii.WORD_BOUNDARY, true);
    }

    public static boolean LlLI1(String str) {
        if (str.length() > 2 && str.charAt(0) == '#') {
            int iM9442IiL = m9442IiL(str);
            if (iM9442IiL == 8230 || iM9442IiL == 46) {
                return true;
            }
            return false;
        }
        if (str.equals("hellip") || str.equals(TypedValues.CycleType.S_WAVE_PERIOD)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m9443L11I(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt == '<') {
                if (str.startsWith("!--", i4)) {
                    int i5 = i2 + 4;
                    while (true) {
                        int i6 = i5 + 2;
                        if (i6 >= length || (str.charAt(i5) == '-' && str.charAt(i5 + 1) == '-' && str.charAt(i6) == '>')) {
                            break;
                        }
                        i5++;
                    }
                    i2 = i5 + 3;
                    if (i2 >= length) {
                        break;
                    }
                } else if (str.startsWith("![CDATA[", i4)) {
                    int i7 = i2 + 9;
                    while (i7 < length && (str.charAt(i7) != ']' || (i = i7 + 2) >= length || str.charAt(i7 + 1) != ']' || str.charAt(i) != '>')) {
                        i3++;
                        i7++;
                    }
                    i2 = i7 + 3;
                    if (i2 >= length) {
                        return i3;
                    }
                } else {
                    while (i4 < length && str.charAt(i4) != '>') {
                        i4++;
                    }
                    i4++;
                    if (i4 >= length) {
                        break;
                    }
                }
            } else if (cCharAt == '&') {
                while (i4 < length && str.charAt(i4) != ';') {
                    i4++;
                }
                i4++;
                i3++;
                if (i4 >= length) {
                    return i3;
                }
            } else {
                i3++;
            }
            i2 = i4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m9444iILLL1(String str) {
        char cCharAt;
        int i;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 == '<') {
                if (str.startsWith("!--", i3)) {
                    int i4 = i2 + 4;
                    while (true) {
                        int i5 = i4 + 2;
                        if (i5 >= length || (str.charAt(i4) == '-' && str.charAt(i4 + 1) == '-' && str.charAt(i5) == '>')) {
                            break;
                        }
                        i4++;
                    }
                    i2 = i4 + 3;
                    if (i2 >= length) {
                        break;
                    }
                } else if (str.startsWith("![CDATA[", i3)) {
                    int i6 = i2 + 9;
                    if (i6 < length && ((cCharAt = str.charAt(i6)) != ']' || (i = i2 + 11) >= length || str.charAt(i2 + 10) != ']' || str.charAt(i) != '>')) {
                        return Lil(cCharAt);
                    }
                    i2 += 12;
                    if (i2 >= length) {
                        break;
                    }
                } else {
                    while (i3 < length && str.charAt(i3) != '>') {
                        i3++;
                    }
                    int i7 = i3 + 1;
                    if (i7 >= length) {
                        break;
                    }
                    i2 = i7;
                }
            } else {
                if (cCharAt2 == '&') {
                    int i8 = i3;
                    while (i8 < length && str.charAt(i8) != ';') {
                        i8++;
                    }
                    return LlLI1(str.substring(i3, i8));
                }
                return Lil(cCharAt2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m9445llL1ii(char c) {
        if (!Lil(c) && !Character.isWhitespace(c)) {
            return false;
        }
        return true;
    }

    public boolean ILL(LL1L11 ll1l11) {
        if (m9449lIlii(ll1l11.mo9468lLi1LL())) {
            return m9444iILLL1(ll1l11.mo9468lLi1LL().mo9543L11I(ll1l11));
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m9450il(LL1L11 ll1l11) {
        i1IlIiLI i1iliiliMo9468lLi1LL = ll1l11.mo9468lLi1LL();
        if (m9449lIlii(i1iliiliMo9468lLi1LL)) {
            return m9443L11I(i1iliiliMo9468lLi1LL.mo9543L11I(ll1l11));
        }
        return 3;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final L111 m9451lL(String str, int i, L111 l111, Integer num, IL1Iii iL1Iii, boolean z) {
        Boolean boolValueOf;
        if (str.length() <= i) {
            return new SimpleScalar(str);
        }
        if (i >= 0) {
            if (l111 == null) {
                if (z && (l111 = this.f14583IL) != null) {
                    num = this.f29495Ilil;
                    boolValueOf = Boolean.valueOf(this.f14586lLi1LL);
                } else {
                    l111 = this.f29493IL1Iii;
                    num = Integer.valueOf(this.f29494ILil);
                    boolValueOf = Boolean.valueOf(this.f29492I1I);
                }
            } else {
                if (num != null) {
                    if (num.intValue() < 0) {
                        throw new IllegalArgumentException("terminatorLength can't be negative");
                    }
                } else {
                    num = Integer.valueOf(m9447Ll1(l111));
                }
                boolValueOf = null;
            }
            L111 l1112 = l111;
            StringBuilder sbI11L = I11L(str, i, l1112, num.intValue(), boolValueOf, iL1Iii);
            if (sbI11L != null && sbI11L.length() != 0) {
                if (l1112 instanceof LIll) {
                    sbI11L.append(((LIll) l1112).getAsString());
                    return new SimpleScalar(sbI11L.toString());
                }
                if (l1112 instanceof LL1L11) {
                    LL1L11 ll1l11 = (LL1L11) l1112;
                    i1IlIiLI i1iliiliMo9468lLi1LL = ll1l11.mo9468lLi1LL();
                    return i1iliiliMo9468lLi1LL.Ilil(i1iliiliMo9468lLi1LL.mo9541IiL(sbI11L.toString()), ll1l11);
                }
                throw new IllegalArgumentException("Unsupported terminator type: " + li1.lL.Ilil(l1112));
            }
            return l1112;
        }
        throw new IllegalArgumentException("maxLength can't be negative");
    }
}
