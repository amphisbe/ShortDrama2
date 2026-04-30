package LlILli11;

import Il1iLLi.Li1IL1;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IIi;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: renamed from: LlILli11.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Map f23201I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f23202IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f23203ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Map f23204Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Map f2128IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public L11I f2129iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I f2130lLi1LL;

    /* JADX INFO: renamed from: LlILli11.Ll丨1$I1I */
    public abstract class I1I implements IIi {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public char[] f23205I1I;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f23206Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Li1IL1 f2131IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public C3742il f2132IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f2134iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f2135lLi1LL;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: IL丨丨l */
        public org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[] mo2547ILl(int i, boolean z) {
            char c;
            int i2 = this.f23206Ilil;
            if (i2 != -1) {
                char[] cArr = this.f23205I1I;
                if (i2 < cArr.length - 2 && ((c = cArr[i2]) == '*' || c == '+' || c == '-' || c == 'L' || c == 'T' || c == '[')) {
                    char c2 = cArr[i2 + 1];
                    if (c2 == '0') {
                        return new org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[]{Ll1.this.f2130lLi1LL};
                    }
                    if (c2 == '1') {
                        return new org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[]{Ll1.this.f2129iILLL1};
                    }
                }
            }
            return IIi.f32383IL1Iii;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public IIi mo2593L11I() {
            return this;
        }

        public I1I(char[] cArr, int i, C3742il c3742il) {
            this.f23205I1I = cArr;
            this.f23206Ilil = i;
            this.f2132IiL = c3742il;
            Ll1.this.Ilil(c3742il);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi Ilil(short s, char[] cArr) {
            return IIi.f32384ILil;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: I丨L */
        public IIi mo2548IL(short s) {
            return IIi.f32384ILil;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: I丨iL */
        public IIi mo2549IiL() {
            char[] cArr = this.f23205I1I;
            int i = this.f23206Ilil;
            char c = cArr[i];
            if (c != '+' && c != '-') {
                return IIi.f32384ILil;
            }
            return Ll1.this.new IiL(this.f23205I1I, LlLI1(i + 1), this.f2132IiL);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi Lil() {
            return IIi.f32384ILil;
        }

        public int LlLI1(int i) {
            char c;
            char[] cArr = this.f23205I1I;
            return (i < cArr.length && ((c = cArr[i]) == '0' || c == '1')) ? i + 1 : i;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: Ll丨1 */
        public IIi mo2550Ll1() {
            char[] cArr = this.f23205I1I;
            int i = this.f23206Ilil;
            if (cArr[i] != '[') {
                return IIi.f32384ILil;
            }
            return Ll1.this.new IiL(this.f23205I1I, LlLI1(i + 1), this.f2132IiL);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: iI丨LLL1 */
        public IIi mo2551iILLL1(int i) {
            int iLlLI1;
            if (i == 0) {
                int iM1949L111 = p046LIIi.ILil.m1949L111(Typography.less, this.f23205I1I, this.f23206Ilil) + 1;
                this.f2135lLi1LL = iM1949L111;
                return Ll1.this.new IiL(this.f23205I1I, iM1949L111, this.f2132IiL);
            }
            int iLlLI12 = this.f2135lLi1LL;
            char c = this.f23205I1I[iLlLI12];
            if (c != '*') {
                if (c == '+' || c == '-') {
                    iLlLI12 = LlLI1(iLlLI12 + 1);
                }
                iLlLI1 = m2594llL1ii(iLlLI12).ILil() + 1;
            } else {
                iLlLI1 = LlLI1(iLlLI12 + 1);
            }
            this.f2135lLi1LL = iLlLI1;
            return Ll1.this.new IiL(this.f23205I1I, iLlLI1, this.f2132IiL);
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public Li1IL1 m2594llL1ii(int i) {
            if (this.f2131IL == null) {
                this.f2131IL = new Li1IL1(this.f23205I1I);
            }
            Li1IL1 li1IL1 = this.f2131IL;
            li1IL1.f21605ILil = i;
            li1IL1.f421IL = -1;
            return li1IL1;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: l丨Li1LL */
        public IIi mo2553lLi1LL(boolean z, int i) {
            return IIi.f32384ILil;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: 丨il */
        public IIi mo2554il(boolean z, int i) {
            return IIi.f32384ILil;
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$IL1Iii */
    public class IL1Iii extends L11I {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ C3742il f2136L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Ll1 f2137;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(Ll1 ll1, Ll1 ll12, C3742il c3742il) {
            super();
            this.f2137 = ll12;
            this.f2136L11 = c3742il;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        public char[] getTypeName() {
            return IL1Iii(this.f2136L11.L1iI1());
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$ILL */
    public class ILL extends I1I {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public int f23207ILL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public int[] f2139il;

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: IL丨丨l */
        public org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[] mo2547ILl(int i, boolean z) {
            int i2 = this.f23206Ilil;
            if (i2 != -1) {
                char[] cArr = this.f23205I1I;
                if (i2 < cArr.length - 1) {
                    char c = cArr[i2];
                    if (c == '0') {
                        return new org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[]{Ll1.this.f2130lLi1LL};
                    }
                    if (c == '1') {
                        return new org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[]{Ll1.this.f2129iILLL1};
                    }
                }
            }
            return super.mo2547ILl(i, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x007b A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public ILL(char[] r7, int r8, int r9, int[] r10, org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il r11) {
            /*
                r5 = this;
                LlILli11.Ll1.this = r6
                r5.<init>(r7, r8, r11)
                r5.f23207ILL = r9
                if (r10 == 0) goto Lc
                r5.f2139il = r10
                return
            Lc:
                int r6 = r7.length
                int[] r7 = new int[r6]
                r9 = 0
                r10 = 1
                r11 = r9
                r1 = r11
                r0 = r10
            L14:
                if (r8 < r6) goto L17
                goto L2b
            L17:
                char[] r2 = r5.f23205I1I
                char r3 = r2[r8]
                switch(r3) {
                    case 58: goto L44;
                    case 59: goto L36;
                    case 60: goto L33;
                    case 61: goto L1e;
                    case 62: goto L27;
                    default: goto L1e;
                }
            L1e:
                if (r0 == 0) goto L80
                int r0 = r1 + 1
                r7[r1] = r8
                r1 = r0
                r0 = r9
                goto L80
            L27:
                int r11 = r11 + (-1)
                if (r11 >= 0) goto L80
            L2b:
                int[] r6 = new int[r1]
                r5.f2139il = r6
                java.lang.System.arraycopy(r7, r9, r6, r9, r1)
                return
            L33:
                int r11 = r11 + 1
                goto L80
            L36:
                if (r11 != 0) goto L80
                int r3 = r8 + 1
                if (r3 >= r6) goto L80
                char r2 = r2[r3]
                r3 = 58
                if (r2 == r3) goto L80
                r0 = r10
                goto L80
            L44:
                if (r11 != 0) goto L47
                r0 = r10
            L47:
                int r8 = r8 + 1
                if (r8 >= r6) goto L53
                char[] r2 = r5.f23205I1I
                char r2 = r2[r8]
                r3 = 91
                if (r2 == r3) goto L47
            L53:
                if (r8 >= r6) goto L7e
                char[] r2 = r5.f23205I1I
                char r2 = r2[r8]
                r3 = 76
                if (r2 != r3) goto L7e
                r2 = r11
            L5e:
                if (r8 >= r6) goto L7e
                if (r2 != r11) goto L6b
                char[] r3 = r5.f23205I1I
                char r3 = r3[r8]
                r4 = 59
                if (r3 != r4) goto L6b
                goto L7e
            L6b:
                char[] r3 = r5.f23205I1I
                char r3 = r3[r8]
                r4 = 60
                if (r3 != r4) goto L75
                int r2 = r2 + 1
            L75:
                r4 = 62
                if (r3 != r4) goto L7b
                int r2 = r2 + (-1)
            L7b:
                int r8 = r8 + 1
                goto L5e
            L7e:
                int r8 = r8 + (-1)
            L80:
                int r8 = r8 + r10
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: LlILli11.Ll1.ILL.<init>(LlILli11.Ll丨1, char[], int, int, int[], org.greenrobot.eclipse.jdt.internal.compiler.lookup.丨il):void");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi I1I(short s) {
            throw new UnsupportedOperationException("Cannot navigate to method parameter");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi IL1Iii() {
            throw new UnsupportedOperationException("Cannot navigate to method return");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILL() {
            throw new UnsupportedOperationException("Cannot navigate to fields");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILil(int i) {
            throw new UnsupportedOperationException("Cannot navigate to throws");
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: I丨L */
        public IIi mo2548IL(short s) {
            int iILil = this.f23206Ilil;
            int i = this.f2134iILLL1;
            while (true) {
                int iM1949L111 = p046LIIi.ILil.m1949L111(AbstractJsonLexerKt.COLON, this.f23205I1I, iILil);
                if (iM1949L111 != -1) {
                    iILil = iM1949L111 + 1;
                }
                i++;
                if (i > s) {
                    this.f23206Ilil = iILil;
                    this.f2134iILLL1 = s;
                    return this;
                }
                iILil = m2594llL1ii(iILil).ILil() + 1;
            }
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: l丨Li1LL */
        public IIi mo2553lLi1LL(boolean z, int i) {
            if (i == this.f23207ILL) {
                return this;
            }
            int[] iArr = this.f2139il;
            return i < iArr.length ? new ILL(Ll1.this, this.f23205I1I, iArr[i], i, iArr, this.f2132IiL) : IIi.f32384ILil;
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: 丨il */
        public IIi mo2554il(boolean z, int i) {
            Ll1 ll1 = Ll1.this;
            char[] cArr = this.f23205I1I;
            int[] iArr = this.f2139il;
            return new ILL(ll1, cArr, iArr[i], i, iArr, this.f2132IiL);
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public /* bridge */ /* synthetic */ IIi Ilil(short s, char[] cArr) {
            return super.Ilil(s, cArr);
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: I丨iL */
        public /* bridge */ /* synthetic */ IIi mo2549IiL() {
            return super.mo2549IiL();
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public /* bridge */ /* synthetic */ IIi Lil() {
            return super.Lil();
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: Ll丨1 */
        public /* bridge */ /* synthetic */ IIi mo2550Ll1() {
            return super.mo2550Ll1();
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public /* bridge */ /* synthetic */ IIi mo2593L11I() {
            return super.mo2593L11I();
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: iI丨LLL1 */
        public /* bridge */ /* synthetic */ IIi mo2551iILLL1(int i) {
            return super.mo2551iILLL1(i);
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$ILil */
    public class ILil extends L11I {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ C3742il f2140L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Ll1 f2141;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(Ll1 ll1, Ll1 ll12, C3742il c3742il) {
            super();
            this.f2141 = ll12;
            this.f2140L11 = c3742il;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        public char[] getTypeName() {
            return IL1Iii(this.f2140L11.m14932iiIIi11());
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$I丨L, reason: invalid class name */
    public class IL implements IIi {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public C3742il f23208I1I;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILL f2142IL;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi I1I(short s) {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi IL1Iii() {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILL() {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILil(int i) {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: I丨L */
        public IIi mo2548IL(short s) {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: I丨iL */
        public IIi mo2549IiL() {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi Lil() {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: Ll丨1 */
        public IIi mo2550Ll1() {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public IIi mo2593L11I() {
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: iI丨LLL1 */
        public IIi mo2551iILLL1(int i) {
            return this;
        }

        public IL(C3742il c3742il) {
            this.f23208I1I = c3742il;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: IL丨丨l */
        public org.greenrobot.eclipse.jdt.internal.compiler.env.L11I[] mo2547ILl(int i, boolean z) {
            return IIi.f32383IL1Iii;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi Ilil(short s, char[] cArr) {
            String str;
            Map map = Ll1.this.f23201I1I;
            return (map == null || (str = (String) map.get(String.valueOf(cArr))) == null) ? this : Ll1.this.new C1296il(str.toCharArray(), this.f23208I1I);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: l丨Li1LL */
        public IIi mo2553lLi1LL(boolean z, int i) {
            Ll1 ll1 = Ll1.this;
            String str = ll1.f23203ILil;
            if (str == null) {
                return this;
            }
            if (this.f2142IL == null) {
                this.f2142IL = new ILL(ll1, str.toCharArray(), 0, 0, null, this.f23208I1I);
            }
            return this.f2142IL.mo2553lLi1LL(z, i);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: 丨il */
        public IIi mo2554il(boolean z, int i) {
            ILL ill = this.f2142IL;
            return ill != null ? ill.mo2554il(z, i) : this;
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$I丨iL, reason: invalid class name */
    public class IiL extends I1I implements iILLL1 {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public ILL f23210ILL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public int f2144il;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILil(int i) {
            return this;
        }

        public IiL(char[] cArr, int i, C3742il c3742il) {
            super(cArr, i, c3742il);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi I1I(short s) {
            if (s == 0) {
                int iLL1IL = p046LIIi.ILil.LL1IL('(', this.f23205I1I) + 1;
                this.f2144il = iLL1IL;
                this.f23206Ilil = iLL1IL;
                return this;
            }
            int iM2596lIlii = m2596lIlii(this.f2144il) + 1;
            this.f2144il = iM2596lIlii;
            this.f23206Ilil = iM2596lIlii;
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi IL1Iii() {
            int iLL1IL = p046LIIi.ILil.LL1IL(')', this.f23205I1I);
            if (iLL1IL == -1) {
                return IIi.f32384ILil;
            }
            this.f23206Ilil = iLL1IL + 1;
            return this;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILL() {
            throw new UnsupportedOperationException("Methods have no fields");
        }

        @Override // LlILli11.Ll1.iILLL1
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public int mo2595lIiI() {
            int iLL1IL = p046LIIi.ILil.LL1IL('(', this.f23205I1I) + 1;
            int i = 0;
            while (true) {
                char[] cArr = this.f23205I1I;
                if (iLL1IL >= cArr.length || cArr[iLL1IL] == ')') {
                    break;
                }
                iLL1IL = m2596lIlii(iLL1IL) + 1;
                i++;
            }
            return i;
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public int m2596lIlii(int i) {
            while (this.f23205I1I[i] == '[') {
                i = LlLI1(i + 1);
            }
            Li1IL1 li1IL1M2594llL1ii = m2594llL1ii(i);
            return li1IL1M2594llL1ii.m671lLi1LL(li1IL1M2594llL1ii.ILil());
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: l丨Li1LL */
        public IIi mo2553lLi1LL(boolean z, int i) {
            char[] cArr = this.f23205I1I;
            if (cArr[0] != '<') {
                return IIi.f32384ILil;
            }
            ILL ill = this.f23210ILL;
            if (ill != null) {
                return ill.mo2553lLi1LL(z, i);
            }
            ILL ill2 = new ILL(Ll1.this, cArr, this.f23206Ilil + 1, i, null, this.f2132IiL);
            this.f23210ILL = ill2;
            return ill2;
        }

        @Override // LlILli11.Ll1.I1I, org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        /* JADX INFO: renamed from: 丨il */
        public IIi mo2554il(boolean z, int i) {
            ILL ill = this.f23210ILL;
            return ill != null ? ill.mo2554il(z, i) : IIi.f32384ILil;
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$L丨1丨1丨I, reason: invalid class name */
    public abstract class L11I implements org.greenrobot.eclipse.jdt.internal.compiler.env.L11I {
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        /* JADX INFO: renamed from: Ll丨1 */
        public /* synthetic */ boolean mo2556Ll1() {
            return org.greenrobot.eclipse.jdt.internal.compiler.env.IiL.IL1Iii(this);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        public boolean iIlLiL() {
            return true;
        }

        public L11I() {
        }

        public char[] IL1Iii(char[][] cArr) {
            return p046LIIi.ILil.m1973il('L', p046LIIi.ILil.Lil(cArr, IOUtils.DIR_SEPARATOR_UNIX), ';');
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.L11I
        /* JADX INFO: renamed from: I丨iL */
        public InterfaceC3739il[] mo2555IiL() {
            return C1297il.f23219I1I;
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$iI丨LLL1, reason: invalid class name */
    public interface iILLL1 extends IIi {
        /* JADX INFO: renamed from: lIi丨I */
        int mo2595lIiI();
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends I1I {
        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILL() {
            return this;
        }

        public lLi1LL(char[] cArr, int i, C3742il c3742il) {
            super(cArr, i, c3742il);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi I1I(short s) {
            throw new UnsupportedOperationException("Field has no method parameter");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi IL1Iii() {
            throw new UnsupportedOperationException("Field has no method return");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILil(int i) {
            throw new UnsupportedOperationException("Field has no throws");
        }
    }

    /* JADX INFO: renamed from: LlILli11.Ll丨1$丨il, reason: invalid class name and case insensitive filesystem */
    public class C1296il extends I1I {
        public C1296il(char[] cArr, C3742il c3742il) {
            super(cArr, 0, c3742il);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi I1I(short s) {
            throw new UnsupportedOperationException("Supertype has no method parameter");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi IL1Iii() {
            throw new UnsupportedOperationException("Supertype has no method return");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILL() {
            throw new UnsupportedOperationException("Supertype has no field annotations");
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IIi
        public IIi ILil(int i) {
            throw new UnsupportedOperationException("Supertype has no throws");
        }
    }

    public static void IL1Iii(String str, String str2) throws IOException {
        if (str == null || !str.startsWith("class ")) {
            throw new IOException("missing class header in annotation file for " + str2);
        }
        String strSubstring = str.substring(6);
        if (m2590iILLL1(strSubstring).equals(str2)) {
            return;
        }
        throw new IOException("mismatching class name in annotation file, expected " + str2 + ", but header said " + strSubstring);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m2590iILLL1(String str) {
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf(9);
        }
        return iIndexOf != -1 ? str.substring(0, iIndexOf) : str;
    }

    public IIi I1I(char[] cArr, char[] cArr2, C3742il c3742il) {
        String str;
        Map map = this.f2128IL;
        return (map == null || (str = (String) map.get(String.valueOf(p046LIIi.ILil.m1954Ll1(cArr, cArr2)))) == null) ? IIi.f32384ILil : new IiL(str.toCharArray(), 0, c3742il);
    }

    public IIi ILil(char[] cArr, char[] cArr2, C3742il c3742il) {
        String str;
        Map map = this.f23204Ilil;
        return (map == null || (str = (String) map.get(String.valueOf(p046LIIi.ILil.m1965lIiI(cArr, cArr2, AbstractJsonLexerKt.COLON)))) == null) ? IIi.f32384ILil : new lLi1LL(str.toCharArray(), 0, c3742il);
    }

    public void Ilil(C3742il c3742il) {
        if (this.f2130lLi1LL == null) {
            this.f2130lLi1LL = new IL1Iii(this, this, c3742il);
        }
        if (this.f2129iILLL1 == null) {
            this.f2129iILLL1 = new ILil(this, this, c3742il);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IIi m2591IL(C3742il c3742il) {
        return (this.f23203ILil == null && this.f23201I1I == null) ? IIi.f32384ILil : new IL(c3742il);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0135, code lost:
    
        if (r8 != (-1)) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0137, code lost:
    
        r8 = r2.getLineNumber();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013b, code lost:
    
        r0 = new java.lang.StringBuilder("Illegal format in annotation file for ");
        r0.append(r11.f23202IL1Iii);
        r1 = " at line ";
        r0.append(" at line ");
        r0.append(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0158, code lost:
    
        throw new java.io.IOException(r0.toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2592lLi1LL(java.io.InputStream r12) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LlILli11.Ll1.m2592lLi1LL(java.io.InputStream):void");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("External Annotations for ");
        sb.append(this.f23202IL1Iii);
        sb.append('\n');
        sb.append("Methods:\n");
        Map map = this.f2128IL;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                sb.append('\t');
                sb.append((String) entry.getKey());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    public Ll1(InputStream inputStream, String str) {
        this.f23202IL1Iii = str;
        m2592lLi1LL(inputStream);
    }
}
