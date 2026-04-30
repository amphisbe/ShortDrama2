package p056LLil;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Seeker;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: renamed from: LLi丨l.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class IiL implements Seeker {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f22753I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f22754IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22755ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f22756Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f1552IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long[] f1553lLi1LL;

    public IiL(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    public IiL(long j, int i, long j2, long j3, long[] jArr) {
        this.f22754IL1Iii = j;
        this.f22755ILil = i;
        this.f22753I1I = j2;
        this.f1553lLi1LL = jArr;
        this.f1552IL = j3;
        this.f22756Ilil = j3 != -1 ? j + j3 : -1L;
    }

    public static IiL IL1Iii(long j, long j2, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int unsignedIntToInt;
        int i = header.samplesPerFrame;
        int i2 = header.sampleRate;
        int i3 = parsableByteArray.readInt();
        if ((i3 & 1) != 1 || (unsignedIntToInt = parsableByteArray.readUnsignedIntToInt()) == 0) {
            return null;
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(unsignedIntToInt, ((long) i) * 1000000, i2);
        if ((i3 & 6) != 6) {
            return new IiL(j2, header.frameSize, jScaleLargeTimestamp);
        }
        long unsignedInt = parsableByteArray.readUnsignedInt();
        long[] jArr = new long[100];
        for (int i4 = 0; i4 < 100; i4++) {
            jArr[i4] = parsableByteArray.readUnsignedByte();
        }
        if (j != -1) {
            long j3 = j2 + unsignedInt;
            if (j != j3) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("XING data size mismatch: ");
                sb.append(j);
                sb.append(", ");
                sb.append(j3);
                Log.w("XingSeeker", sb.toString());
            }
        }
        return new IiL(j2, header.frameSize, jScaleLargeTimestamp, unsignedInt, jArr);
    }

    public final long ILil(int i) {
        return (this.f22753I1I * ((long) i)) / 100;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.f22756Ilil;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f22753I1I;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j) {
        long j2 = j - this.f22754IL1Iii;
        if (!isSeekable() || j2 <= this.f22755ILil) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.checkStateNotNull(this.f1553lLi1LL);
        double d = (j2 * 256.0d) / this.f1552IL;
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, (long) d, true, true);
        long jILil = ILil(iBinarySearchFloor);
        long j3 = jArr[iBinarySearchFloor];
        int i = iBinarySearchFloor + 1;
        long jILil2 = ILil(i);
        return jILil + Math.round((j3 == (iBinarySearchFloor == 99 ? 256L : jArr[i]) ? 0.0d : (d - j3) / (r0 - j3)) * (jILil2 - jILil));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return this.f1553lLi1LL != null;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j) {
        double d;
        if (!isSeekable()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f22754IL1Iii + ((long) this.f22755ILil)));
        }
        long jConstrainValue = Util.constrainValue(j, 0L, this.f22753I1I);
        double d2 = (jConstrainValue * 100.0d) / this.f22753I1I;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i = (int) d2;
                long[] jArr = (long[]) Assertions.checkStateNotNull(this.f1553lLi1LL);
                double d4 = jArr[i];
                if (i == 99) {
                    d = 256.0d;
                } else {
                    d = jArr[i + 1];
                }
                d3 = d4 + ((d2 - ((double) i)) * (d - d4));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jConstrainValue, this.f22754IL1Iii + Util.constrainValue(Math.round((d3 / 256.0d) * this.f1552IL), this.f22755ILil, this.f1552IL - 1)));
    }
}
