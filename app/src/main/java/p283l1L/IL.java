package p283l1L;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: renamed from: 丨丨l丨1L.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ParsableByteArray f34102IL1Iii = new ParsableByteArray(8);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f34103ILil;

    public final long IL1Iii(ExtractorInput extractorInput) throws IOException {
        int i = 0;
        extractorInput.peekFully(this.f34102IL1Iii.getData(), 0, 1);
        int i2 = this.f34102IL1Iii.getData()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        extractorInput.peekFully(this.f34102IL1Iii.getData(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f34102IL1Iii.getData()[i] & 255) + (i5 << 8);
        }
        this.f34103ILil += i4 + 1;
        return i5;
    }

    public boolean ILil(ExtractorInput extractorInput) throws IOException {
        long length = extractorInput.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i = (int) j;
        extractorInput.peekFully(this.f34102IL1Iii.getData(), 0, 4);
        long unsignedInt = this.f34102IL1Iii.readUnsignedInt();
        this.f34103ILil = 4;
        while (unsignedInt != 440786851) {
            int i2 = this.f34103ILil + 1;
            this.f34103ILil = i2;
            if (i2 == i) {
                return false;
            }
            extractorInput.peekFully(this.f34102IL1Iii.getData(), 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.f34102IL1Iii.getData()[0] & 255));
        }
        long jIL1Iii = IL1Iii(extractorInput);
        long j2 = this.f34103ILil;
        if (jIL1Iii != Long.MIN_VALUE && (length == -1 || j2 + jIL1Iii < length)) {
            while (true) {
                int i3 = this.f34103ILil;
                long j3 = j2 + jIL1Iii;
                if (i3 < j3) {
                    if (IL1Iii(extractorInput) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jIL1Iii2 = IL1Iii(extractorInput);
                    if (jIL1Iii2 < 0 || jIL1Iii2 > 2147483647L) {
                        break;
                    }
                    if (jIL1Iii2 != 0) {
                        int i4 = (int) jIL1Iii2;
                        extractorInput.advancePeekPosition(i4);
                        this.f34103ILil += i4;
                    }
                } else if (i3 == j3) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
