package p028IILLI;

import com.google.gson.internal.bind.ILil;
import com.google.gson.internal.lLi1LL;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import com.tapjoy.TJAdUnitConstants;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f705I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f707ILLIi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int[] f709LIl;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int[] f21897iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String[] f712ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Reader f713ill;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f715li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f716 = false;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final char[] f708L11 = new char[1024];

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f710LlIl = 0;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f706IIiI = 0;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f714lliiI1 = 0;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f21895LLL = 0;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f711iI1iI = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f21896i1 = 1;

    /* JADX INFO: renamed from: I丨ILLI.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0022IL1Iii extends lLi1LL {
        @Override // com.google.gson.internal.lLi1LL
        public void IL1Iii(IL1Iii iL1Iii) throws IOException {
            if (iL1Iii instanceof ILil) {
                ((ILil) iL1Iii).m6914LIl();
                return;
            }
            int iM1126lLi1LL = iL1Iii.f711iI1iI;
            if (iM1126lLi1LL == 0) {
                iM1126lLi1LL = iL1Iii.m1126lLi1LL();
            }
            if (iM1126lLi1LL == 13) {
                iL1Iii.f711iI1iI = 9;
                return;
            }
            if (iM1126lLi1LL == 12) {
                iL1Iii.f711iI1iI = 8;
                return;
            }
            if (iM1126lLi1LL == 14) {
                iL1Iii.f711iI1iI = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + iL1Iii.llI() + iL1Iii.iIi1());
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String mo1112ILl() {
        return m1109Ll1(true);
    }

    public final void Ilil() throws IOException {
        m1124lIII(true);
        int i = this.f710LlIl;
        this.f710LlIl = i - 1;
        if (i + 4 <= this.f706IIiI || ILL(5)) {
            int i2 = this.f710LlIl;
            char[] cArr = this.f708L11;
            if (cArr[i2] == ')' && cArr[i2 + 1] == ']' && cArr[i2 + 2] == '}' && cArr[i2 + 3] == '\'' && cArr[i2 + 4] == '\n') {
                this.f710LlIl = i2 + 5;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void LLL() throws IOException {
        int i = 0;
        do {
            int iM1126lLi1LL = this.f711iI1iI;
            if (iM1126lLi1LL == 0) {
                iM1126lLi1LL = m1126lLi1LL();
            }
            switch (iM1126lLi1LL) {
                case 1:
                    m1118LIll(3);
                    i++;
                    this.f711iI1iI = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.f712ili11[this.f21896i1 - 1] = null;
                    }
                    this.f21896i1--;
                    i--;
                    this.f711iI1iI = 0;
                    break;
                case 3:
                    m1118LIll(1);
                    i++;
                    this.f711iI1iI = 0;
                    break;
                case 4:
                    this.f21896i1--;
                    i--;
                    this.f711iI1iI = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f711iI1iI = 0;
                    break;
                case 8:
                    m1116L11('\'');
                    this.f711iI1iI = 0;
                    break;
                case 9:
                    m1116L11('\"');
                    this.f711iI1iI = 0;
                    break;
                case 10:
                    m1127lliiI1();
                    this.f711iI1iI = 0;
                    break;
                case 12:
                    m1116L11('\'');
                    if (i == 0) {
                        this.f712ili11[this.f21896i1 - 1] = "<skipped>";
                    }
                    this.f711iI1iI = 0;
                    break;
                case 13:
                    m1116L11('\"');
                    if (i == 0) {
                        this.f712ili11[this.f21896i1 - 1] = "<skipped>";
                    }
                    this.f711iI1iI = 0;
                    break;
                case 14:
                    m1127lliiI1();
                    if (i == 0) {
                        this.f712ili11[this.f21896i1 - 1] = "<skipped>";
                    }
                    this.f711iI1iI = 0;
                    break;
                case 16:
                    this.f710LlIl += this.f707ILLIi;
                    this.f711iI1iI = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.f709LIl;
        int i2 = this.f21896i1 - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f711iI1iI = 0;
        this.f21897iIilII1[0] = 8;
        this.f21896i1 = 1;
        this.f713ill.close();
    }

    public String getPath() {
        return m1109Ll1(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        m1114IL();
     */
    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1127lliiI1() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f710LlIl
            int r2 = r1 + r0
            int r3 = r4.f706IIiI
            if (r2 >= r3) goto L51
            char[] r2 = r4.f708L11
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.m1114IL()
        L4b:
            int r1 = r4.f710LlIl
            int r1 = r1 + r0
            r4.f710LlIl = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f710LlIl = r1
            r0 = 1
            boolean r0 = r4.ILL(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p028IILLI.IL1Iii.m1127lliiI1():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        m1114IL();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m1129() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r6.f710LlIl
            int r4 = r3 + r2
            int r5 = r6.f706IIiI
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f708L11
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.m1114IL()
            goto L5c
        L4e:
            char[] r3 = r6.f708L11
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.ILL(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f708L11
            int r4 = r6.f710LlIl
            r0.append(r3, r4, r2)
            int r3 = r6.f710LlIl
            int r3 = r3 + r2
            r6.f710LlIl = r3
            r2 = 1
            boolean r2 = r6.ILL(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f708L11
            int r3 = r6.f710LlIl
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f708L11
            int r3 = r6.f710LlIl
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f710LlIl
            int r2 = r2 + r1
            r6.f710LlIl = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p028IILLI.IL1Iii.m1129():java.lang.String");
    }

    static {
        lLi1LL.f27442IL1Iii = new C0022IL1Iii();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    private String m1109Ll1(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = 0;
        while (true) {
            int i2 = this.f21896i1;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.f21897iIilII1[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.f709LIl[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(i4);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                String str = this.f712ili11[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public double I11li1() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 15) {
            this.f711iI1iI = 0;
            int[] iArr = this.f709LIl;
            int i = this.f21896i1 - 1;
            iArr[i] = iArr[i] + 1;
            return this.f705I1L11L;
        }
        if (iM1126lLi1LL == 16) {
            this.f715li11 = new String(this.f708L11, this.f710LlIl, this.f707ILLIi);
            this.f710LlIl += this.f707ILLIi;
        } else if (iM1126lLi1LL == 8 || iM1126lLi1LL == 9) {
            this.f715li11 = m1117L111(iM1126lLi1LL == 8 ? '\'' : '\"');
        } else if (iM1126lLi1LL == 10) {
            this.f715li11 = m1129();
        } else if (iM1126lLi1LL != 11) {
            throw new IllegalStateException("Expected a double but was " + llI() + iIi1());
        }
        this.f711iI1iI = 11;
        double d = Double.parseDouble(this.f715li11);
        if (!this.f716 && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + iIi1());
        }
        this.f715li11 = null;
        this.f711iI1iI = 0;
        int[] iArr2 = this.f709LIl;
        int i2 = this.f21896i1 - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public void I1I() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 1) {
            m1118LIll(3);
            this.f711iI1iI = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + llI() + iIi1());
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final IOException m1110I1L11L(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str + iIi1());
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m1111IIiI() {
        char c;
        do {
            if (this.f710LlIl >= this.f706IIiI && !ILL(1)) {
                return;
            }
            char[] cArr = this.f708L11;
            int i = this.f710LlIl;
            int i2 = i + 1;
            this.f710LlIl = i2;
            c = cArr[i];
            if (c == '\n') {
                this.f714lliiI1++;
                this.f21895LLL = i2;
                return;
            }
        } while (c != '\r');
    }

    public final boolean ILL(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.f708L11;
        int i4 = this.f21895LLL;
        int i5 = this.f710LlIl;
        this.f21895LLL = i4 - i5;
        int i6 = this.f706IIiI;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f706IIiI = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f706IIiI = 0;
        }
        this.f710LlIl = 0;
        do {
            Reader reader = this.f713ill;
            int i8 = this.f706IIiI;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.f706IIiI + i9;
            this.f706IIiI = i2;
            if (this.f714lliiI1 == 0 && (i3 = this.f21895LLL) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f710LlIl++;
                this.f21895LLL = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public void ILil() {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 3) {
            m1118LIll(1);
            this.f709LIl[this.f21896i1 - 1] = 0;
            this.f711iI1iI = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + llI() + iIi1());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
    
        if (m1125lIlii(r14) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
    
        if (r9 != 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0097, code lost:
    
        if (r10 == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009d, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x009f, code lost:
    
        if (r13 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a3, code lost:
    
        if (r11 != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a5, code lost:
    
        if (r13 != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a7, code lost:
    
        if (r13 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00aa, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ab, code lost:
    
        r19.f705I1L11L = r11;
        r19.f710LlIl += r8;
        r19.f711iI1iI = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b6, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00b7, code lost:
    
        if (r9 == 2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ba, code lost:
    
        if (r9 == 4) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bd, code lost:
    
        if (r9 != 7) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c0, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c1, code lost:
    
        r19.f707ILLIi = r8;
        r19.f711iI1iI = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c7, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c8, code lost:
    
        return r18;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e1  */
    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1113IIi() {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p028IILLI.IL1Iii.m1113IIi():int");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1114IL() throws IOException {
        if (!this.f716) {
            throw m1110I1L11L("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo1115IiL() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + llI() + iIi1());
        }
        int i = this.f21896i1;
        int i2 = i - 1;
        this.f21896i1 = i2;
        this.f712ili11[i2] = null;
        int[] iArr = this.f709LIl;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.f711iI1iI = 0;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m1116L11(char c) throws IOException {
        char[] cArr = this.f708L11;
        do {
            int i = this.f710LlIl;
            int i2 = this.f706IIiI;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.f710LlIl = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.f710LlIl = i3;
                    m1123ill();
                    i = this.f710LlIl;
                    i2 = this.f706IIiI;
                } else {
                    if (c2 == '\n') {
                        this.f714lliiI1++;
                        this.f21895LLL = i3;
                    }
                    i = i3;
                }
            }
            this.f710LlIl = i;
        } while (ILL(1));
        throw m1110I1L11L("Unterminated string");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.f710LlIl = r2;
     */
    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m1117L111(char r10) throws java.io.IOException {
        /*
            r9 = this;
            char[] r0 = r9.f708L11
            r1 = 0
        L3:
            int r2 = r9.f710LlIl
            int r3 = r9.f706IIiI
        L7:
            r4 = r3
            r3 = r2
        L9:
            r5 = 16
            r6 = 1
            if (r2 >= r4) goto L5a
            int r7 = r2 + 1
            char r2 = r0[r2]
            if (r2 != r10) goto L28
            r9.f710LlIl = r7
            int r7 = r7 - r3
            int r7 = r7 - r6
            if (r1 != 0) goto L20
            java.lang.String r10 = new java.lang.String
            r10.<init>(r0, r3, r7)
            return r10
        L20:
            r1.append(r0, r3, r7)
            java.lang.String r10 = r1.toString()
            return r10
        L28:
            r8 = 92
            if (r2 != r8) goto L4d
            r9.f710LlIl = r7
            int r7 = r7 - r3
            int r2 = r7 + (-1)
            if (r1 != 0) goto L3e
            int r7 = r7 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r7, r5)
            r1.<init>(r4)
        L3e:
            r1.append(r0, r3, r2)
            char r2 = r9.m1123ill()
            r1.append(r2)
            int r2 = r9.f710LlIl
            int r3 = r9.f706IIiI
            goto L7
        L4d:
            r5 = 10
            if (r2 != r5) goto L58
            int r2 = r9.f714lliiI1
            int r2 = r2 + r6
            r9.f714lliiI1 = r2
            r9.f21895LLL = r7
        L58:
            r2 = r7
            goto L9
        L5a:
            if (r1 != 0) goto L6a
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6a:
            int r4 = r2 - r3
            r1.append(r0, r3, r4)
            r9.f710LlIl = r2
            boolean r2 = r9.ILL(r6)
            if (r2 == 0) goto L78
            goto L3
        L78:
            java.lang.String r10 = "Unterminated string"
            java.io.IOException r10 = r9.m1110I1L11L(r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p028IILLI.IL1Iii.m1117L111(char):java.lang.String");
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m1118LIll(int i) {
        int i2 = this.f21896i1;
        int[] iArr = this.f21897iIilII1;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.f21897iIilII1 = Arrays.copyOf(iArr, i3);
            this.f709LIl = Arrays.copyOf(this.f709LIl, i3);
            this.f712ili11 = (String[]) Arrays.copyOf(this.f712ili11, i3);
        }
        int[] iArr2 = this.f21897iIilII1;
        int i4 = this.f21896i1;
        this.f21896i1 = i4 + 1;
        iArr2[i4] = i;
    }

    public void LL1IL() {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 7) {
            this.f711iI1iI = 0;
            int[] iArr = this.f709LIl;
            int i = this.f21896i1 - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + llI() + iIi1());
    }

    public boolean Lil() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        return (iM1126lLi1LL == 2 || iM1126lLi1LL == 4 || iM1126lLi1LL == 17) ? false : true;
    }

    public final boolean LlLI1() {
        return this.f716;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final int m1120L1l() {
        String str;
        String str2;
        int i;
        char c = this.f708L11[this.f710LlIl];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = TJAdUnitConstants.String.FALSE;
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = AbstractJsonLexerKt.NULL;
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.f710LlIl + i2 >= this.f706IIiI && !ILL(i2 + 1)) {
                return 0;
            }
            char c2 = this.f708L11[this.f710LlIl + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.f710LlIl + length < this.f706IIiI || ILL(length + 1)) && m1125lIlii(this.f708L11[this.f710LlIl + length])) {
            return 0;
        }
        this.f710LlIl += length;
        this.f711iI1iI = i;
        return i;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public String mo1121LlLLL() throws IOException {
        String strM1117L111;
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 14) {
            strM1117L111 = m1129();
        } else if (iM1126lLi1LL == 12) {
            strM1117L111 = m1117L111('\'');
        } else {
            if (iM1126lLi1LL != 13) {
                throw new IllegalStateException("Expected a name but was " + llI() + iIi1());
            }
            strM1117L111 = m1117L111('\"');
        }
        this.f711iI1iI = 0;
        this.f712ili11[this.f21896i1 - 1] = strM1117L111;
        return strM1117L111;
    }

    public String iIi1() {
        return " at line " + (this.f714lliiI1 + 1) + " column " + ((this.f710LlIl - this.f21895LLL) + 1) + " path " + getPath();
    }

    public boolean iIlLiL() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 5) {
            this.f711iI1iI = 0;
            int[] iArr = this.f709LIl;
            int i = this.f21896i1 - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iM1126lLi1LL == 6) {
            this.f711iI1iI = 0;
            int[] iArr2 = this.f709LIl;
            int i2 = this.f21896i1 - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + llI() + iIi1());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void mo1122iILLL1() {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + llI() + iIi1());
        }
        int i = this.f21896i1;
        this.f21896i1 = i - 1;
        int[] iArr = this.f709LIl;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.f711iI1iI = 0;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final char m1123ill() throws IOException {
        int i;
        if (this.f710LlIl == this.f706IIiI && !ILL(1)) {
            throw m1110I1L11L("Unterminated escape sequence");
        }
        char[] cArr = this.f708L11;
        int i2 = this.f710LlIl;
        int i3 = i2 + 1;
        this.f710LlIl = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.f714lliiI1++;
            this.f21895LLL = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            throw m1110I1L11L("Invalid escape sequence");
        }
        if (i2 + 5 > this.f706IIiI && !ILL(4)) {
            throw m1110I1L11L("Unterminated escape sequence");
        }
        int i4 = this.f710LlIl;
        int i5 = i4 + 4;
        char c2 = 0;
        while (i4 < i5) {
            char c3 = this.f708L11[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f708L11, this.f710LlIl, 4));
                }
                i = c3 - '7';
            }
            c2 = (char) (c4 + i);
            i4++;
        }
        this.f710LlIl += 4;
        return c2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        return r5;
     */
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1124lIII(boolean r9) throws java.io.IOException {
        /*
            r8 = this;
            char[] r0 = r8.f708L11
            int r1 = r8.f710LlIl
            int r2 = r8.f706IIiI
        L6:
            r3 = 1
            if (r1 != r2) goto L34
            r8.f710LlIl = r1
            boolean r1 = r8.ILL(r3)
            if (r1 != 0) goto L30
            if (r9 != 0) goto L15
            r9 = -1
            return r9
        L15:
            java.io.EOFException r9 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r1 = r8.iIi1()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L30:
            int r1 = r8.f710LlIl
            int r2 = r8.f706IIiI
        L34:
            int r4 = r1 + 1
            char r5 = r0[r1]
            r6 = 10
            if (r5 != r6) goto L45
            int r1 = r8.f714lliiI1
            int r1 = r1 + r3
            r8.f714lliiI1 = r1
            r8.f21895LLL = r4
            goto Lb2
        L45:
            r6 = 32
            if (r5 == r6) goto Lb2
            r6 = 13
            if (r5 == r6) goto Lb2
            r6 = 9
            if (r5 != r6) goto L52
            goto Lb2
        L52:
            r6 = 47
            if (r5 != r6) goto L9d
            r8.f710LlIl = r4
            r7 = 2
            if (r4 != r2) goto L69
            r8.f710LlIl = r1
            boolean r1 = r8.ILL(r7)
            int r2 = r8.f710LlIl
            int r2 = r2 + r3
            r8.f710LlIl = r2
            if (r1 != 0) goto L69
            goto L76
        L69:
            r8.m1114IL()
            int r1 = r8.f710LlIl
            char r2 = r0[r1]
            r3 = 42
            if (r2 == r3) goto L83
            if (r2 == r6) goto L77
        L76:
            return r5
        L77:
            int r1 = r1 + 1
            r8.f710LlIl = r1
            r8.m1111IIiI()
            int r1 = r8.f710LlIl
            int r2 = r8.f706IIiI
            goto L6
        L83:
            int r1 = r1 + 1
            r8.f710LlIl = r1
        */
        //  java.lang.String r1 = "*/"
        /*
            boolean r1 = r8.m1119LlIl(r1)
            if (r1 == 0) goto L96
            int r1 = r8.f710LlIl
            int r1 = r1 + r7
            int r2 = r8.f706IIiI
            goto L6
        L96:
            java.lang.String r9 = "Unterminated comment"
            java.io.IOException r9 = r8.m1110I1L11L(r9)
            throw r9
        L9d:
            r1 = 35
            if (r5 != r1) goto Laf
            r8.f710LlIl = r4
            r8.m1114IL()
            r8.m1111IIiI()
            int r1 = r8.f710LlIl
            int r2 = r8.f706IIiI
            goto L6
        Laf:
            r8.f710LlIl = r4
            return r5
        Lb2:
            r1 = r4
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: p028IILLI.IL1Iii.m1124lIII(boolean):int");
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m1125lIlii(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m1114IL();
        return false;
    }

    public JsonToken llI() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        switch (iM1126lLi1LL) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1126lLi1LL() throws IOException {
        int iM1124lIII;
        int[] iArr = this.f21897iIilII1;
        int i = this.f21896i1;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iM1124lIII2 = m1124lIII(true);
            if (iM1124lIII2 != 44) {
                if (iM1124lIII2 != 59) {
                    if (iM1124lIII2 != 93) {
                        throw m1110I1L11L("Unterminated array");
                    }
                    this.f711iI1iI = 4;
                    return 4;
                }
                m1114IL();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5 && (iM1124lIII = m1124lIII(true)) != 44) {
                    if (iM1124lIII != 59) {
                        if (iM1124lIII != 125) {
                            throw m1110I1L11L("Unterminated object");
                        }
                        this.f711iI1iI = 2;
                        return 2;
                    }
                    m1114IL();
                }
                int iM1124lIII3 = m1124lIII(true);
                if (iM1124lIII3 == 34) {
                    this.f711iI1iI = 13;
                    return 13;
                }
                if (iM1124lIII3 == 39) {
                    m1114IL();
                    this.f711iI1iI = 12;
                    return 12;
                }
                if (iM1124lIII3 == 125) {
                    if (i2 == 5) {
                        throw m1110I1L11L("Expected name");
                    }
                    this.f711iI1iI = 2;
                    return 2;
                }
                m1114IL();
                this.f710LlIl--;
                if (!m1125lIlii((char) iM1124lIII3)) {
                    throw m1110I1L11L("Expected name");
                }
                this.f711iI1iI = 14;
                return 14;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iM1124lIII4 = m1124lIII(true);
                if (iM1124lIII4 != 58) {
                    if (iM1124lIII4 != 61) {
                        throw m1110I1L11L("Expected ':'");
                    }
                    m1114IL();
                    if (this.f710LlIl < this.f706IIiI || ILL(1)) {
                        char[] cArr = this.f708L11;
                        int i3 = this.f710LlIl;
                        if (cArr[i3] == '>') {
                            this.f710LlIl = i3 + 1;
                        }
                    }
                }
            } else if (i2 == 6) {
                if (this.f716) {
                    Ilil();
                }
                this.f21897iIilII1[this.f21896i1 - 1] = 7;
            } else if (i2 == 7) {
                if (m1124lIII(false) == -1) {
                    this.f711iI1iI = 17;
                    return 17;
                }
                m1114IL();
                this.f710LlIl--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM1124lIII5 = m1124lIII(true);
        if (iM1124lIII5 == 34) {
            this.f711iI1iI = 9;
            return 9;
        }
        if (iM1124lIII5 == 39) {
            m1114IL();
            this.f711iI1iI = 8;
            return 8;
        }
        if (iM1124lIII5 != 44 && iM1124lIII5 != 59) {
            if (iM1124lIII5 == 91) {
                this.f711iI1iI = 3;
                return 3;
            }
            if (iM1124lIII5 != 93) {
                if (iM1124lIII5 == 123) {
                    this.f711iI1iI = 1;
                    return 1;
                }
                this.f710LlIl--;
                int iM1120L1l = m1120L1l();
                if (iM1120L1l != 0) {
                    return iM1120L1l;
                }
                int iM1113IIi = m1113IIi();
                if (iM1113IIi != 0) {
                    return iM1113IIi;
                }
                if (!m1125lIlii(this.f708L11[this.f710LlIl])) {
                    throw m1110I1L11L("Expected value");
                }
                m1114IL();
                this.f711iI1iI = 10;
                return 10;
            }
            if (i2 == 1) {
                this.f711iI1iI = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw m1110I1L11L("Unexpected value");
        }
        m1114IL();
        this.f710LlIl--;
        this.f711iI1iI = 7;
        return 7;
    }

    public String toString() {
        return getClass().getSimpleName() + iIi1();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int mo1128l() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 15) {
            long j = this.f705I1L11L;
            int i = (int) j;
            if (j == i) {
                this.f711iI1iI = 0;
                int[] iArr = this.f709LIl;
                int i2 = this.f21896i1 - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.f705I1L11L + iIi1());
        }
        if (iM1126lLi1LL == 16) {
            this.f715li11 = new String(this.f708L11, this.f710LlIl, this.f707ILLIi);
            this.f710LlIl += this.f707ILLIi;
        } else {
            if (iM1126lLi1LL != 8 && iM1126lLi1LL != 9 && iM1126lLi1LL != 10) {
                throw new IllegalStateException("Expected an int but was " + llI() + iIi1());
            }
            if (iM1126lLi1LL == 10) {
                this.f715li11 = m1129();
            } else {
                this.f715li11 = m1117L111(iM1126lLi1LL == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.f715li11);
                this.f711iI1iI = 0;
                int[] iArr2 = this.f709LIl;
                int i4 = this.f21896i1 - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.f711iI1iI = 11;
        double d = Double.parseDouble(this.f715li11);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.f715li11 + iIi1());
        }
        this.f715li11 = null;
        this.f711iI1iI = 0;
        int[] iArr3 = this.f709LIl;
        int i6 = this.f21896i1 - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public String mo1130LLlI1() throws IOException {
        String str;
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 10) {
            str = m1129();
        } else if (iM1126lLi1LL == 8) {
            str = m1117L111('\'');
        } else if (iM1126lLi1LL == 9) {
            str = m1117L111('\"');
        } else if (iM1126lLi1LL == 11) {
            str = this.f715li11;
            this.f715li11 = null;
        } else if (iM1126lLi1LL == 15) {
            str = Long.toString(this.f705I1L11L);
        } else {
            if (iM1126lLi1LL != 16) {
                throw new IllegalStateException("Expected a string but was " + llI() + iIi1());
            }
            str = new String(this.f708L11, this.f710LlIl, this.f707ILLIi);
            this.f710LlIl += this.f707ILLIi;
        }
        this.f711iI1iI = 0;
        int[] iArr = this.f709LIl;
        int i = this.f21896i1 - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public long mo11311() throws IOException {
        int iM1126lLi1LL = this.f711iI1iI;
        if (iM1126lLi1LL == 0) {
            iM1126lLi1LL = m1126lLi1LL();
        }
        if (iM1126lLi1LL == 15) {
            this.f711iI1iI = 0;
            int[] iArr = this.f709LIl;
            int i = this.f21896i1 - 1;
            iArr[i] = iArr[i] + 1;
            return this.f705I1L11L;
        }
        if (iM1126lLi1LL == 16) {
            this.f715li11 = new String(this.f708L11, this.f710LlIl, this.f707ILLIi);
            this.f710LlIl += this.f707ILLIi;
        } else {
            if (iM1126lLi1LL != 8 && iM1126lLi1LL != 9 && iM1126lLi1LL != 10) {
                throw new IllegalStateException("Expected a long but was " + llI() + iIi1());
            }
            if (iM1126lLi1LL == 10) {
                this.f715li11 = m1129();
            } else {
                this.f715li11 = m1117L111(iM1126lLi1LL == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.f715li11);
                this.f711iI1iI = 0;
                int[] iArr2 = this.f709LIl;
                int i2 = this.f21896i1 - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.f711iI1iI = 11;
        double d = Double.parseDouble(this.f715li11);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.f715li11 + iIi1());
        }
        this.f715li11 = null;
        this.f711iI1iI = 0;
        int[] iArr3 = this.f709LIl;
        int i3 = this.f21896i1 - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m1132(boolean z) {
        this.f716 = z;
    }

    public IL1Iii(Reader reader) {
        int[] iArr = new int[32];
        this.f21897iIilII1 = iArr;
        iArr[0] = 6;
        this.f712ili11 = new String[32];
        this.f709LIl = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f713ill = reader;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean m1119LlIl(String str) {
        int length = str.length();
        while (true) {
            if (this.f710LlIl + length > this.f706IIiI && !ILL(length)) {
                return false;
            }
            char[] cArr = this.f708L11;
            int i = this.f710LlIl;
            if (cArr[i] == '\n') {
                this.f714lliiI1++;
                this.f21895LLL = i + 1;
            } else {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.f708L11[this.f710LlIl + i2] != str.charAt(i2)) {
                        break;
                    }
                }
                return true;
            }
            this.f710LlIl++;
        }
    }
}
