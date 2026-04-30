package p147lI1Ll;

import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import p135ii1LI1.IiL;
import p274Il1.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class I1I extends iILLL1 implements IiL {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f16893I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f16894IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public char[][] f16895ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f31029LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f16896iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f16897lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f16898li11;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m12860il(int i) {
        if (i == 0) {
            return "none";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 1; i2 <= 32; i2++) {
            int i3 = (1 << (i2 - 1)) & i;
            if (i3 != 0 && stringBuffer.length() > 0) {
                stringBuffer.append(" | ");
            }
            switch (i3) {
                case 64:
                    stringBuffer.append("FIELD_DECLARATION_TYPE_REFERENCE");
                    break;
                case 128:
                    stringBuffer.append("LOCAL_VARIABLE_DECLARATION_TYPE_REFERENCE");
                    break;
                case 256:
                    stringBuffer.append("PARAMETER_DECLARATION_TYPE_REFERENCE");
                    break;
                case 512:
                    stringBuffer.append("SUPERTYPE_TYPE_REFERENCE");
                    break;
                case 1024:
                    stringBuffer.append("THROWS_CLAUSE_TYPE_REFERENCE");
                    break;
                case 2048:
                    stringBuffer.append("CAST_TYPE_REFERENCE");
                    break;
                case 4096:
                    stringBuffer.append("CATCH_TYPE_REFERENCE");
                    break;
                case 8192:
                    stringBuffer.append("CLASS_INSTANCE_CREATION_TYPE_REFERENCE");
                    break;
                case 16384:
                    stringBuffer.append("RETURN_TYPE_REFERENCE");
                    break;
                case 32768:
                    stringBuffer.append("IMPORT_DECLARATION_TYPE_REFERENCE");
                    break;
                case 65536:
                    stringBuffer.append("ANNOTATION_TYPE_REFERENCE");
                    break;
                case 131072:
                    stringBuffer.append("TYPE_ARGUMENT_TYPE_REFERENCE");
                    break;
                case 262144:
                    stringBuffer.append("TYPE_VARIABLE_BOUND_TYPE_REFERENCE");
                    break;
                case 524288:
                    stringBuffer.append("WILDCARD_BOUND_TYPE_REFERENCE");
                    break;
                case 16777216:
                    stringBuffer.append("SUPER_REFERENCE");
                    break;
                case 33554432:
                    stringBuffer.append("QUALIFIED_REFERENCE");
                    break;
                case 67108864:
                    stringBuffer.append("THIS_REFERENCE");
                    break;
                case C.BUFFER_FLAG_FIRST_SAMPLE /* 134217728 */:
                    stringBuffer.append("IMPLICIT_THIS_REFERENCE");
                    break;
                case 268435456:
                    stringBuffer.append("METHOD_REFERENCE_EXPRESSION");
                    break;
            }
        }
        return stringBuffer.toString();
    }

    public final int ILL() {
        return this.f31029LLL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m12861ILl() {
        return this.f16894IIiI;
    }

    public boolean Lil(int i, int i2) {
        if (i == 65) {
            return i2 == 11;
        }
        if (i == 67) {
            return i2 == 9 || i2 == 10;
        }
        if (i == 69) {
            return i2 == 9;
        }
        if (i == 73) {
            return i2 == 10 || i2 == 11;
        }
        switch (i) {
            case 9:
                return i2 == 67 || i2 == 69;
            case 10:
                return i2 == 67 || i2 == 73;
            case 11:
                return i2 == 65 || i2 == 73;
            default:
                return true;
        }
    }

    public StringBuffer LlLI1(StringBuffer stringBuffer) {
        stringBuffer.append(", ");
        if (m12863lIiI() && m12862Ll1()) {
            stringBuffer.append("signature:\"");
            stringBuffer.append(this.f16895ILLIi[0]);
            stringBuffer.append("\", ");
        }
        int iILL = ILL();
        if (iILL == 0) {
            stringBuffer.append("exact match, ");
        } else if (iILL == 1) {
            stringBuffer.append("prefix match, ");
        } else if (iILL == 2) {
            stringBuffer.append("pattern match, ");
        } else if (iILL == 4) {
            stringBuffer.append("regexp match, ");
        } else if (iILL == 128) {
            stringBuffer.append("camel case match, ");
        } else if (iILL == 256) {
            stringBuffer.append("camel case same part count match, ");
        }
        if (m12861ILl()) {
            stringBuffer.append("case sensitive, ");
        } else {
            stringBuffer.append("case insensitive, ");
        }
        if ((this.f16896iI1iI & 64) != 0) {
            stringBuffer.append("generic full match, ");
        }
        if ((this.f16896iI1iI & 16) != 0) {
            stringBuffer.append("generic erasure match, ");
        }
        if ((this.f16896iI1iI & 32) != 0) {
            stringBuffer.append("generic equivalent match, ");
        }
        stringBuffer.append("fine grain: ");
        stringBuffer.append(m12860il(this.f16893I1L11L));
        return stringBuffer;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m12862Ll1() {
        char[][] cArr = this.f16895ILLIi;
        return cArr != null && cArr.length > 0;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m12863lIiI() {
        return (this.f16898li11 & 1) != 0;
    }

    @Override // p274Il1.iILLL1
    public final String toString() {
        return LlLI1(new StringBuffer(30)).toString();
    }

    public I1I(int i, int i2) {
        boolean z;
        super(i2);
        this.f16893I1L11L = 0;
        this.f16898li11 = 0;
        this.f20399L11 = i;
        int iM17122lLi1LL = m17122lLi1LL();
        if ((iM17122lLi1LL & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.f16894IIiI = z;
        this.f16897lliiI1 = (iM17122lLi1LL & RendererCapabilities.DECODER_SUPPORT_MASK) != 0;
        this.f16896iI1iI = iM17122lLi1LL & 112;
        this.f31029LLL = iM17122lLi1LL & 391;
    }
}
