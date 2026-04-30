package ll1i;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.api.ClientProto;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;

/* JADX INFO: renamed from: ll1i.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Ll1 {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Ll1[] f17320L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Ll1[] f17321il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f31465I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f31466IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f31467ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f31468Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f17322IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f17323IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f17324iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f17325lLi1LL;

    static {
        Ll1[] ll1Arr = {new Ll1(false, 3, 5, 8, 8, 1), new Ll1(false, 5, 7, 10, 10, 1), new Ll1(true, 5, 7, 16, 6, 1), new Ll1(false, 8, 10, 12, 12, 1), new Ll1(true, 10, 11, 14, 6, 2), new Ll1(false, 12, 12, 14, 14, 1), new Ll1(true, 16, 14, 24, 10, 1), new Ll1(false, 18, 14, 16, 16, 1), new Ll1(false, 22, 18, 18, 18, 1), new Ll1(true, 22, 18, 16, 10, 2), new Ll1(false, 30, 20, 20, 20, 1), new Ll1(true, 32, 24, 16, 14, 2), new Ll1(false, 36, 24, 22, 22, 1), new Ll1(false, 44, 28, 24, 24, 1), new Ll1(true, 49, 28, 22, 14, 2), new Ll1(false, 62, 36, 14, 14, 4), new Ll1(false, 86, 42, 16, 16, 4), new Ll1(false, 114, 48, 18, 18, 4), new Ll1(false, 144, 56, 20, 20, 4), new Ll1(false, 174, 68, 22, 22, 4), new Ll1(false, 204, 84, 24, 24, 4, 102, 42), new Ll1(false, 280, 112, 14, 14, 16, 140, 56), new Ll1(false, 368, 144, 16, 16, 16, 92, 36), new Ll1(false, 456, 192, 18, 18, 16, 114, 48), new Ll1(false, 576, 224, 20, 20, 16, 144, 56), new Ll1(false, 696, 272, 22, 22, 16, 174, 68), new Ll1(false, 816, 336, 24, 24, 16, 136, 56), new Ll1(false, ClientProto.OAUTH_SCOPES_FIELD_NUMBER, TTAdConstant.DOWNLOAD_URL_CODE, 18, 18, 36, 175, 68), new Ll1(false, 1304, 496, 20, 20, 36, 163, 62), new IL()};
        f17320L11I = ll1Arr;
        f17321il = ll1Arr;
    }

    public Ll1(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(z, i, i2, i3, i4, i5, i, i2);
    }

    public Ll1(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f31466IL1Iii = z;
        this.f31467ILil = i;
        this.f31465I1I = i2;
        this.f17322IL = i3;
        this.f31468Ilil = i4;
        this.f17325lLi1LL = i5;
        this.f17324iILLL1 = i6;
        this.f17323IiL = i7;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Ll1 m13418Ll1(int i, SymbolShapeHint symbolShapeHint, com.google.zxing.IL1Iii iL1Iii, com.google.zxing.IL1Iii iL1Iii2, boolean z) {
        for (Ll1 ll1 : f17321il) {
            if (!(symbolShapeHint == SymbolShapeHint.FORCE_SQUARE && ll1.f31466IL1Iii) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || ll1.f31466IL1Iii) && i <= ll1.f31467ILil)) {
                return ll1;
            }
        }
        if (z) {
            throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i)));
        }
        return null;
    }

    public final int I1I() {
        return this.f31465I1I;
    }

    public final int IL1Iii() {
        return this.f31467ILil;
    }

    public final int ILL() {
        int i = this.f17325lLi1LL;
        if (i == 1 || i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public int ILil(int i) {
        return this.f17324iILLL1;
    }

    public final int Ilil() {
        int i = this.f17325lLi1LL;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 4) {
                if (i == 16) {
                    return 4;
                }
                if (i == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m13419IL(int i) {
        return this.f17323IiL;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public int mo13417lLi1LL() {
        return this.f31467ILil / this.f17324iILLL1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f31466IL1Iii ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f17322IL);
        sb.append('x');
        sb.append(this.f31468Ilil);
        sb.append(", symbol size ");
        sb.append(m13423il());
        sb.append('x');
        sb.append(m13421L11I());
        sb.append(", symbol data size ");
        sb.append(m13420IiL());
        sb.append('x');
        sb.append(m13422iILLL1());
        sb.append(", codewords ");
        sb.append(this.f31467ILil);
        sb.append('+');
        sb.append(this.f31465I1I);
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m13420IiL() {
        return Ilil() * this.f17322IL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m13421L11I() {
        return m13422iILLL1() + (ILL() << 1);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m13422iILLL1() {
        return ILL() * this.f31468Ilil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m13423il() {
        return m13420IiL() + (Ilil() << 1);
    }
}
