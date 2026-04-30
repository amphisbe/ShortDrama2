package LlILli11;

/* JADX INFO: renamed from: LlILli11.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2148L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public byte[] f2149ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int[] f2150;

    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        this.f2149ill = null;
        this.f2150 = null;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public long m2597L11(int i) {
        int i2 = i + this.f2148L11;
        byte[] bArr = this.f2149ill;
        long j = ((((long) bArr[i2]) & 255) << 24) | ((long) ((bArr[i2 + 1] & 255) << 16));
        return ((long) (bArr[i2 + 3] & 255)) | j | ((long) ((bArr[i2 + 2] & 255) << 8));
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public int m2598LIll(int i) {
        return this.f2149ill[i + this.f2148L11] & 255;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public char[] m2599LlIl(int i, int i2) {
        char[] cArr = new char[i2];
        int i3 = this.f2148L11 + i;
        int i4 = 0;
        int i5 = i2;
        while (i5 != 0) {
            byte[] bArr = this.f2149ill;
            int i6 = i3 + 1;
            byte b = bArr[i3];
            int i7 = b & 255;
            int i8 = i5 - 1;
            if ((b & 128) == 0) {
                i3 = i6;
                i5 = i8;
            } else if ((b & 32) != 0) {
                i5 -= 3;
                int i9 = i3 + 2;
                i3 += 3;
                i7 = ((bArr[i6] & 63) << 6) | ((b & 15) << 12) | (bArr[i9] & 63);
            } else {
                i5 -= 2;
                i3 += 2;
                i7 = ((b & 31) << 6) | (bArr[i6] & 63);
            }
            cArr[i4] = (char) i7;
            i4++;
        }
        if (i4 == i2) {
            return cArr;
        }
        char[] cArr2 = new char[i4];
        System.arraycopy(cArr, 0, cArr2, 0, i4);
        return cArr2;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public long m2600L1l(int i) {
        int i2 = i + this.f2148L11;
        byte[] bArr = this.f2149ill;
        long j = (((long) (bArr[i2] & 255)) << 56) | (((long) (bArr[i2 + 1] & 255)) << 48) | (((long) (bArr[i2 + 2] & 255)) << 40) | (((long) (bArr[i2 + 3] & 255)) << 32) | (((long) (bArr[i2 + 4] & 255)) << 24) | (((long) (bArr[i2 + 5] & 255)) << 16);
        return ((long) (bArr[i2 + 7] & 255)) | j | (((long) (bArr[i2 + 6] & 255)) << 8);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int m2601ill(int i) {
        int i2 = i + this.f2148L11;
        byte[] bArr = this.f2149ill;
        return ((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255);
    }

    public int llI(int i) {
        int i2 = i + this.f2148L11;
        byte[] bArr = this.f2149ill;
        return ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | (((bArr[i2 + 2] & 255) << 8) + (bArr[i2 + 3] & 255));
    }

    public L11I(byte[] bArr, int[] iArr, int i) {
        this.f2149ill = bArr;
        this.f2150 = iArr;
        this.f2148L11 = i;
    }

    public double LL1IL(int i) {
        return Double.longBitsToDouble(m2600L1l(i));
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public float m2602LLlI1(int i) {
        return Float.intBitsToFloat(llI(i));
    }
}
