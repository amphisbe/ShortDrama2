package p028IILLI;

import com.tapjoy.TJAdUnitConstants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil implements Closeable, Flushable, AutoCloseable {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final String[] f21898iIilII1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f719I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f720IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f21899LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f722LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f723iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Writer f724ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f725lliiI1;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final Pattern f717ILLIi = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final String[] f718li11 = new String[128];

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int[] f726 = new int[32];

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f721L11 = 0;

    static {
        for (int i = 0; i <= 31; i++) {
            f718li11[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f718li11;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f21898iIilII1 = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILil mo1136IiL() {
        return m1146lLi1LL(3, 5, AbstractJsonLexerKt.END_OBJ);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILil mo1142iILLL1() {
        return m1146lLi1LL(1, 2, AbstractJsonLexerKt.END_LIST);
    }

    public static boolean Lil(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    public final int I11li1() {
        int i = this.f721L11;
        if (i != 0) {
            return this.f726[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final boolean ILL() {
        return this.f719I1L11L;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m1133ILl() {
        return this.f725lliiI1;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public ILil mo1134IIi(Number number) throws IOException {
        if (number == null) {
            return iIi1();
        }
        m1151();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!Lil(cls) && !f717ILLIi.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f725lliiI1) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        I1I();
        this.f724ill.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m1137L111(boolean z) {
        this.f719I1L11L = z;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public ILil mo1138LIll(String str) throws IOException {
        if (str == null) {
            return iIi1();
        }
        m1151();
        I1I();
        m1149LLlI1(str);
        return this;
    }

    public final void LL1IL(boolean z) {
        this.f725lliiI1 = z;
    }

    public ILil LlLI1(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f723iI1iI != null) {
            throw new IllegalStateException();
        }
        if (this.f721L11 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f723iI1iI = str;
        return this;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m1139Ll1() {
        return this.f21899LLL;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public ILil mo1140L1l(Boolean bool) throws IOException {
        if (bool == null) {
            return iIi1();
        }
        m1151();
        I1I();
        this.f724ill.write(bool.booleanValue() ? "true" : TJAdUnitConstants.String.FALSE);
        return this;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m1141LlLLL(boolean z) {
        this.f21899LLL = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f724ill.close();
        int i = this.f721L11;
        if (i > 1 || (i == 1 && this.f726[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f721L11 = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f721L11 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f724ill.flush();
    }

    public ILil iIi1() throws IOException {
        if (this.f723iI1iI != null) {
            if (!this.f719I1L11L) {
                this.f723iI1iI = null;
                return this;
            }
            m1151();
        }
        I1I();
        this.f724ill.write(AbstractJsonLexerKt.NULL);
        return this;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m1145lIlii() throws IOException {
        if (this.f722LlIl == null) {
            return;
        }
        this.f724ill.write(10);
        int i = this.f721L11;
        for (int i2 = 1; i2 < i; i2++) {
            this.f724ill.write(this.f722LlIl);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m1147l(int i) {
        int i2 = this.f721L11;
        int[] iArr = this.f726;
        if (i2 == iArr.length) {
            this.f726 = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.f726;
        int i3 = this.f721L11;
        this.f721L11 = i3 + 1;
        iArr2[i3] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1149LLlI1(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f21899LLL
            if (r0 == 0) goto L7
            java.lang.String[] r0 = p028IILLI.ILil.f21898iIilII1
            goto L9
        L7:
            java.lang.String[] r0 = p028IILLI.ILil.f718li11
        L9:
            java.io.Writer r1 = r8.f724ill
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f724ill
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f724ill
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f724ill
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f724ill
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p028IILLI.ILil.m1149LLlI1(java.lang.String):void");
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m11501(int i) {
        this.f726[this.f721L11 - 1] = i;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m1151() throws IOException {
        if (this.f723iI1iI != null) {
            ILil();
            m1149LLlI1(this.f723iI1iI);
            this.f723iI1iI = null;
        }
    }

    public ILil(Writer writer) {
        m1147l(6);
        this.f720IIiI = ":";
        this.f719I1L11L = true;
        Objects.requireNonNull(writer, "out == null");
        this.f724ill = writer;
    }

    public final void I1I() throws IOException {
        int iI11li1 = I11li1();
        if (iI11li1 != 1) {
            if (iI11li1 != 2) {
                if (iI11li1 != 4) {
                    if (iI11li1 != 6) {
                        if (iI11li1 == 7) {
                            if (!this.f725lliiI1) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    m11501(7);
                    return;
                }
                this.f724ill.append((CharSequence) this.f720IIiI);
                m11501(5);
                return;
            }
            this.f724ill.append(AbstractJsonLexerKt.COMMA);
            m1145lIlii();
            return;
        }
        m11501(2);
        m1145lIlii();
    }

    public final void ILil() throws IOException {
        int iI11li1 = I11li1();
        if (iI11li1 == 5) {
            this.f724ill.write(44);
        } else if (iI11li1 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m1145lIlii();
        m11501(4);
    }

    public ILil Ilil() throws IOException {
        m1151();
        return iIlLiL(3, AbstractJsonLexerKt.BEGIN_OBJ);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILil mo1135IL() throws IOException {
        m1151();
        return iIlLiL(1, AbstractJsonLexerKt.BEGIN_LIST);
    }

    public final ILil iIlLiL(int i, char c) throws IOException {
        I1I();
        m1147l(i);
        this.f724ill.write(c);
        return this;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil mo1143ill(boolean z) throws IOException {
        String str;
        m1151();
        I1I();
        Writer writer = this.f724ill;
        if (z) {
            str = "true";
        } else {
            str = TJAdUnitConstants.String.FALSE;
        }
        writer.write(str);
        return this;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m1144lIII(String str) {
        if (str.length() == 0) {
            this.f722LlIl = null;
            this.f720IIiI = ":";
        } else {
            this.f722LlIl = str;
            this.f720IIiI = ": ";
        }
    }

    public ILil llI(long j) throws IOException {
        m1151();
        I1I();
        this.f724ill.write(Long.toString(j));
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ILil m1146lLi1LL(int i, int i2, char c) throws IOException {
        int iI11li1 = I11li1();
        if (iI11li1 != i2 && iI11li1 != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f723iI1iI == null) {
            this.f721L11--;
            if (iI11li1 == i2) {
                m1145lIlii();
            }
            this.f724ill.write(c);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f723iI1iI);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public ILil mo1148(double d) throws IOException {
        m1151();
        if (!this.f725lliiI1 && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        I1I();
        this.f724ill.append((CharSequence) Double.toString(d));
        return this;
    }
}
