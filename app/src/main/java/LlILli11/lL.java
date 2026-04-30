package LlILli11;

import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.C1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI;

/* JADX INFO: renamed from: LlILli11.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lL extends L11I implements lIiI {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f2174I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f2175IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public char[] f2176ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public long f2177I;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public char[][] f2178LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f23222LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2179LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public LlILli11.IL1Iii[] f2180LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ILil[] f23223i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public l.I1I[] f23224iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f2181iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public IL1Iii[] f23225iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ILil[] f2182ili11;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f2183lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public char[] f2184li11;

    /* JADX INFO: renamed from: LlILli11.丨lL$I1I */
    public class I1I implements l.I1I {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public char[] f2186ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public char[][] f2187;

        public I1I() {
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.I1I
        public char[] name() {
            return this.f2186ill;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.I1I
        public char[][] with() {
            return this.f2187;
        }
    }

    /* JADX INFO: renamed from: LlILli11.丨lL$IL1Iii */
    public class IL1Iii implements l.IL1Iii {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f2189L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public char[] f2190LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public char[] f2191ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f2192 = false;

        public IL1Iii() {
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.IL1Iii
        /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
        public boolean mo2636L1l() {
            return this.f2192;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l.IL1Iii)) {
                return false;
            }
            l.IL1Iii iL1Iii = (l.IL1Iii) obj;
            if (this.f2189L11 != iL1Iii.getModifiers()) {
                return false;
            }
            return p046LIIi.ILil.llliI(this.f2191ill, iL1Iii.name(), false);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.IL1Iii
        public int getModifiers() {
            return this.f2189L11;
        }

        public int hashCode() {
            return p046LIIi.ILil.m1966lIII(this.f2191ill);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.IL1Iii
        public char[] name() {
            return this.f2191ill;
        }
    }

    /* JADX INFO: renamed from: LlILli11.丨lL$ILil */
    public class ILil implements l.ILil {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f2194L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f2195LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public char[] f2196ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public char[][] f2197;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.ILil
        /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
        public /* synthetic */ boolean mo2638LlLiLL() {
            return C1.IL1Iii(this);
        }

        public ILil() {
        }

        public void IL1Iii(StringBuffer stringBuffer) {
            stringBuffer.append(this.f2196ill);
            if (this.f2194L11 > 0) {
                stringBuffer.append(" to ");
                for (int i = 0; i < this.f2194L11; i++) {
                    stringBuffer.append(this.f2197[i]);
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                    stringBuffer.append(' ');
                }
            }
            stringBuffer.append(';');
            stringBuffer.append('\n');
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.ILil
        /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
        public char[][] mo2637IIi() {
            return this.f2197;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l.ILil
        public char[] name() {
            return this.f2196ill;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            IL1Iii(stringBuffer);
            return stringBuffer.toString();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public /* synthetic */ boolean mo2633iiIIi11() {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.I11L.IL1Iii(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public /* synthetic */ boolean mo2635() {
        return org.greenrobot.eclipse.jdt.internal.compiler.env.I11L.ILil(this);
    }

    public static lL LLL(byte[] bArr, int[] iArr, int i) {
        lL lLVar = new lL(bArr, iArr, 0);
        lLVar.m2629I1L11L(i + 6);
        return lLVar;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public l.I1I[] I11L() {
        return this.f23224iI;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m2629I1L11L(int i) {
        int i2 = this.f2150[m2601ill(this.f2150[m2601ill(i)] + 1)];
        char[] cArrM2599LlIl = m2599LlIl(i2 + 3, m2601ill(i2 + 1));
        this.f2176ILLIi = cArrM2599LlIl;
        p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
        this.f2179LlIl = m2601ill(i + 2);
        int iM2601ill = m2601ill(i + 4);
        if (iM2601ill > 0) {
            int i3 = this.f2150[iM2601ill];
            this.f2184li11 = m2599LlIl(i3 + 3, m2601ill(i3 + 1));
        }
        int iM2601ill2 = m2601ill(i + 6);
        this.f2175IIiI = iM2601ill2;
        this.f23225iIilII1 = new IL1Iii[iM2601ill2];
        int i4 = i + 8;
        for (int i5 = 0; i5 < iM2601ill2; i5++) {
            int i6 = this.f2150[m2601ill(this.f2150[m2601ill(i4)] + 1)];
            char[] cArrM2599LlIl2 = m2599LlIl(i6 + 3, m2601ill(i6 + 1));
            this.f23225iIilII1[i5] = new IL1Iii();
            p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl2, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            this.f23225iIilII1[i5].f2191ill = cArrM2599LlIl2;
            int iM2601ill3 = m2601ill(i4 + 2);
            IL1Iii iL1Iii = this.f23225iIilII1[i5];
            iL1Iii.f2189L11 = iM2601ill3;
            iL1Iii.f2192 = (iM2601ill3 & 32) != 0;
            int iM2601ill4 = m2601ill(i4 + 4);
            if (iM2601ill4 > 0) {
                int i7 = this.f2150[iM2601ill4];
                this.f23225iIilII1[i5].f2190LlIl = m2599LlIl(i7 + 3, m2601ill(i7 + 1));
            }
            i4 += 6;
        }
        int iM2601ill5 = m2601ill(i4);
        int i8 = i4 + 2;
        this.f2183lliiI1 = iM2601ill5;
        this.f23223i1 = new ILil[iM2601ill5];
        for (int i9 = 0; i9 < iM2601ill5; i9++) {
            int i10 = this.f2150[m2601ill(this.f2150[m2601ill(i8)] + 1)];
            char[] cArrM2599LlIl3 = m2599LlIl(i10 + 3, m2601ill(i10 + 1));
            p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl3, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            ILil iLil = new ILil();
            this.f23223i1[i9] = iLil;
            iLil.f2196ill = cArrM2599LlIl3;
            iLil.f2195LlIl = m2601ill(i8 + 2);
            int iM2601ill6 = m2601ill(i8 + 4);
            i8 += 6;
            if (iM2601ill6 > 0) {
                iLil.f2197 = new char[iM2601ill6][];
                iLil.f2194L11 = iM2601ill6;
                for (int i11 = 0; i11 < iM2601ill6; i11++) {
                    int i12 = this.f2150[m2601ill(this.f2150[m2601ill(i8)] + 1)];
                    char[] cArrM2599LlIl4 = m2599LlIl(i12 + 3, m2601ill(i12 + 1));
                    p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl4, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
                    iLil.f2197[i11] = cArrM2599LlIl4;
                    i8 += 2;
                }
            }
        }
        int iM2601ill7 = m2601ill(i8);
        int i13 = i8 + 2;
        this.f2174I1L11L = iM2601ill7;
        this.f2182ili11 = new ILil[iM2601ill7];
        for (int i14 = 0; i14 < iM2601ill7; i14++) {
            int i15 = this.f2150[m2601ill(this.f2150[m2601ill(i13)] + 1)];
            char[] cArrM2599LlIl5 = m2599LlIl(i15 + 3, m2601ill(i15 + 1));
            p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl5, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            ILil iLil2 = new ILil();
            this.f2182ili11[i14] = iLil2;
            iLil2.f2196ill = cArrM2599LlIl5;
            iLil2.f2195LlIl = m2601ill(i13 + 2);
            int iM2601ill8 = m2601ill(i13 + 4);
            i13 += 6;
            if (iM2601ill8 > 0) {
                iLil2.f2197 = new char[iM2601ill8][];
                iLil2.f2194L11 = iM2601ill8;
                for (int i16 = 0; i16 < iM2601ill8; i16++) {
                    int i17 = this.f2150[m2601ill(this.f2150[m2601ill(i13)] + 1)];
                    char[] cArrM2599LlIl6 = m2599LlIl(i17 + 3, m2601ill(i17 + 1));
                    p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl6, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
                    iLil2.f2197[i16] = cArrM2599LlIl6;
                    i13 += 2;
                }
            }
        }
        int iM2601ill9 = m2601ill(i13);
        int i18 = i13 + 2;
        this.f23222LLL = iM2601ill9;
        this.f2178LIl = new char[iM2601ill9][];
        for (int i19 = 0; i19 < iM2601ill9; i19++) {
            int i20 = this.f2150[m2601ill(this.f2150[m2601ill(i18)] + 1)];
            char[] cArrM2599LlIl7 = m2599LlIl(i20 + 3, m2601ill(i20 + 1));
            p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl7, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            this.f2178LIl[i19] = cArrM2599LlIl7;
            i18 += 2;
        }
        int iM2601ill10 = m2601ill(i18);
        int i21 = i18 + 2;
        this.f2181iI1iI = iM2601ill10;
        this.f23224iI = new I1I[iM2601ill10];
        for (int i22 = 0; i22 < iM2601ill10; i22++) {
            int i23 = this.f2150[m2601ill(this.f2150[m2601ill(i21)] + 1)];
            char[] cArrM2599LlIl8 = m2599LlIl(i23 + 3, m2601ill(i23 + 1));
            p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl8, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            I1I i1i = new I1I();
            this.f23224iI[i22] = i1i;
            i1i.f2186ill = cArrM2599LlIl8;
            int iM2601ill11 = m2601ill(i21 + 2);
            i21 += 4;
            i1i.f2187 = new char[iM2601ill11][];
            if (iM2601ill11 > 0) {
                i1i.f2187 = new char[iM2601ill11][];
                for (int i24 = 0; i24 < iM2601ill11; i24++) {
                    int i25 = this.f2150[m2601ill(this.f2150[m2601ill(i21)] + 1)];
                    char[] cArrM2599LlIl9 = m2599LlIl(i25 + 3, m2601ill(i25 + 1));
                    p046LIIi.ILil.m1942ILLIi(cArrM2599LlIl9, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
                    i1i.f2187[i24] = cArrM2599LlIl9;
                    i21 += 2;
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public l.ILil[] IL1Iii() {
        return this.f2182ili11;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m2630ILLIi(LlILli11.IL1Iii[] iL1IiiArr, long j, boolean z) {
        this.f2180LlLiLL = iL1IiiArr;
        this.f2177I = j;
        if (z) {
            for (LlILli11.IL1Iii iL1Iii : iL1IiiArr) {
                iL1Iii.m2560ILLIi();
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI
    public long ILil() {
        return this.f2177I;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public l.ILil[] mo2631L11I() {
        return this.f23223i1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (p046LIIi.ILil.I11li1(this.f2176ILLIi, lVar.name())) {
            return Arrays.equals(this.f23225iIilII1, lVar.llliI());
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI
    public L11I[] getAnnotations() {
        return this.f2180LlLiLL;
    }

    public int hashCode() {
        return ((527 + p046LIIi.ILil.m1966lIII(this.f2176ILLIi)) * 31) + Arrays.hashCode(this.f23225iIilII1);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public char[][] mo2632iI1iI() {
        return this.f2178LIl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public boolean isOpen() {
        return (this.f2179LlIl & 32) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public l.IL1Iii[] llliI() {
        return this.f23225iIilII1;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m2634li11(StringBuffer stringBuffer) {
        stringBuffer.append("\nmodule ");
        stringBuffer.append(this.f2176ILLIi);
        stringBuffer.append(' ');
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        stringBuffer.append('\n');
        if (this.f2175IIiI > 0) {
            for (int i = 0; i < this.f2175IIiI; i++) {
                stringBuffer.append("\trequires ");
                if (this.f23225iIilII1[i].f2192) {
                    stringBuffer.append(" public ");
                }
                stringBuffer.append(this.f23225iIilII1[i].f2191ill);
                stringBuffer.append(';');
                stringBuffer.append('\n');
            }
        }
        if (this.f2183lliiI1 > 0) {
            stringBuffer.append('\n');
            for (int i2 = 0; i2 < this.f2183lliiI1; i2++) {
                stringBuffer.append("\texports ");
                stringBuffer.append(this.f23223i1[i2].toString());
            }
        }
        stringBuffer.append('\n');
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
    public char[] name() {
        return this.f2176ILLIi;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(getClass().getName());
        m2634li11(stringBuffer);
        return stringBuffer.toString();
    }

    public lL(byte[] bArr, int[] iArr, int i) {
        super(bArr, iArr, i);
    }
}
