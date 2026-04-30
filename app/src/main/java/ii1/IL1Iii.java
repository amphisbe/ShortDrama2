package II1;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final IL1Iii f21189ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final IL1Iii f148ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final IL1Iii f21190Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final IL1Iii f150Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final IL1Iii f152lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final IL1Iii f153il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f21191I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int[] f21192IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int[] f21193ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f21194Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f154IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f155iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f156lLi1LL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final IL1Iii f149IiL = new IL1Iii(4201, 4096, 1);

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IL1Iii f151L11I = new IL1Iii(1033, 1024, 1);

    public static int IL1Iii(int i, int i2) {
        return i ^ i2;
    }

    static {
        IL1Iii iL1Iii = new IL1Iii(67, 64, 1);
        f153il = iL1Iii;
        f21189ILL = new IL1Iii(19, 16, 1);
        f150Ll1 = new IL1Iii(285, 256, 0);
        IL1Iii iL1Iii2 = new IL1Iii(301, 256, 1);
        f152lIiI = iL1Iii2;
        f148ILl = iL1Iii2;
        f21190Lil = iL1Iii;
    }

    public int I1I(int i) {
        return this.f21192IL1Iii[i];
    }

    public ILil ILil(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f21191I1I;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new ILil(this, iArr);
    }

    public ILil Ilil() {
        return this.f21191I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m212IL() {
        return this.f155iILLL1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m213IiL(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f21192IL1Iii;
        int[] iArr2 = this.f21193ILil;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f21194Ilil - 1)];
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m214iILLL1(int i) {
        if (i != 0) {
            return this.f21193ILil[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m215lLi1LL(int i) {
        if (i != 0) {
            return this.f21192IL1Iii[(this.f21194Ilil - this.f21193ILil[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f156lLi1LL) + AbstractJsonLexerKt.COMMA + this.f21194Ilil + ')';
    }

    public IL1Iii(int i, int i2, int i3) {
        this.f156lLi1LL = i;
        this.f21194Ilil = i2;
        this.f155iILLL1 = i3;
        this.f21192IL1Iii = new int[i2];
        this.f21193ILil = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f21192IL1Iii[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f21193ILil[this.f21192IL1Iii[i6]] = i6;
        }
        this.f21191I1I = new ILil(this, new int[]{0});
        this.f154IL = new ILil(this, new int[]{1});
    }
}
