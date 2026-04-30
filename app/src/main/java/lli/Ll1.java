package Lli;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;

/* JADX INFO: renamed from: Lli.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Ll1 {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f23253Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f2217IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lIiI f23251IL1Iii = new lIiI();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ParsableByteArray f23252ILil = new ParsableByteArray(new byte[65025], 0);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f23250I1I = -1;

    public final int IL1Iii(int i) {
        int i2;
        int i3 = 0;
        this.f2217IL = 0;
        do {
            int i4 = this.f2217IL;
            int i5 = i + i4;
            lIiI liii = this.f23251IL1Iii;
            if (i5 >= liii.f2228iILLL1) {
                break;
            }
            int[] iArr = liii.f2230il;
            this.f2217IL = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m2673IL(ExtractorInput extractorInput) {
        int i;
        Assertions.checkState(extractorInput != null);
        if (this.f23253Ilil) {
            this.f23253Ilil = false;
            this.f23252ILil.reset(0);
        }
        while (!this.f23253Ilil) {
            if (this.f23250I1I < 0) {
                if (!this.f23251IL1Iii.I1I(extractorInput) || !this.f23251IL1Iii.IL1Iii(extractorInput, true)) {
                    return false;
                }
                lIiI liii = this.f23251IL1Iii;
                int iIL1Iii = liii.f2226IiL;
                if ((liii.f23263ILil & 1) == 1 && this.f23252ILil.limit() == 0) {
                    iIL1Iii += IL1Iii(0);
                    i = this.f2217IL;
                } else {
                    i = 0;
                }
                if (!ExtractorUtil.skipFullyQuietly(extractorInput, iIL1Iii)) {
                    return false;
                }
                this.f23250I1I = i;
            }
            int iIL1Iii2 = IL1Iii(this.f23250I1I);
            int i2 = this.f23250I1I + this.f2217IL;
            if (iIL1Iii2 > 0) {
                ParsableByteArray parsableByteArray = this.f23252ILil;
                parsableByteArray.ensureCapacity(parsableByteArray.limit() + iIL1Iii2);
                if (!ExtractorUtil.readFullyQuietly(extractorInput, this.f23252ILil.getData(), this.f23252ILil.limit(), iIL1Iii2)) {
                    return false;
                }
                ParsableByteArray parsableByteArray2 = this.f23252ILil;
                parsableByteArray2.setLimit(parsableByteArray2.limit() + iIL1Iii2);
                this.f23253Ilil = this.f23251IL1Iii.f2230il[i2 + (-1)] != 255;
            }
            if (i2 == this.f23251IL1Iii.f2228iILLL1) {
                i2 = -1;
            }
            this.f23250I1I = i2;
        }
        return true;
    }

    public ParsableByteArray I1I() {
        return this.f23252ILil;
    }

    public lIiI ILil() {
        return this.f23251IL1Iii;
    }

    public void Ilil() {
        this.f23251IL1Iii.ILil();
        this.f23252ILil.reset(0);
        this.f23250I1I = -1;
        this.f23253Ilil = false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2674lLi1LL() {
        if (this.f23252ILil.getData().length == 65025) {
            return;
        }
        ParsableByteArray parsableByteArray = this.f23252ILil;
        parsableByteArray.reset(Arrays.copyOf(parsableByteArray.getData(), Math.max(65025, this.f23252ILil.limit())), this.f23252ILil.limit());
    }
}
