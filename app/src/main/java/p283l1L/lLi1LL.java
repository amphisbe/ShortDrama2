package p283l1L;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: renamed from: 丨丨l丨1L.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final long[] f20440IL = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f34104I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f34105IL1Iii = new byte[8];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f34106ILil;

    public static int I1I(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f20440IL;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & ((long) i)) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    public static long IL1Iii(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~f20440IL[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public void Ilil() {
        this.f34106ILil = 0;
        this.f34104I1I = 0;
    }

    public int ILil() {
        return this.f34104I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m17196IL(ExtractorInput extractorInput, boolean z, boolean z2, int i) throws IOException {
        if (this.f34106ILil == 0) {
            if (!extractorInput.readFully(this.f34105IL1Iii, 0, 1, z)) {
                return -1L;
            }
            int iI1I = I1I(this.f34105IL1Iii[0] & 255);
            this.f34104I1I = iI1I;
            if (iI1I == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f34106ILil = 1;
        }
        int i2 = this.f34104I1I;
        if (i2 > i) {
            this.f34106ILil = 0;
            return -2L;
        }
        if (i2 != 1) {
            extractorInput.readFully(this.f34105IL1Iii, 1, i2 - 1);
        }
        this.f34106ILil = 0;
        return IL1Iii(this.f34105IL1Iii, this.f34104I1I, z2);
    }
}
