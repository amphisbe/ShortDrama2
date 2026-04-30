package p056LLil;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Seeker;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I1I implements Seeker {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f22747I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long[] f22748IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long[] f22749ILil;

    public static Pair ILil(long j, long[] jArr, long[] jArr2) {
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, j, true, true);
        long j2 = jArr[iBinarySearchFloor];
        long j3 = jArr2[iBinarySearchFloor];
        int i = iBinarySearchFloor + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public static I1I IL1Iii(long j, MlltFrame mlltFrame, long j2) {
        int length = mlltFrame.bytesDeviations.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (mlltFrame.bytesBetweenReference + mlltFrame.bytesDeviations[i3]);
            j3 += (long) (mlltFrame.millisecondsBetweenReference + mlltFrame.millisecondsDeviations[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new I1I(jArr, jArr2, j2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f22747I1I;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j) {
        Pair pairILil = ILil(Util.usToMs(Util.constrainValue(j, 0L, this.f22747I1I)), this.f22749ILil, this.f22748IL1Iii);
        return new SeekMap.SeekPoints(new SeekPoint(Util.msToUs(((Long) pairILil.first).longValue()), ((Long) pairILil.second).longValue()));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j) {
        return Util.msToUs(((Long) ILil(j, this.f22748IL1Iii, this.f22749ILil).second).longValue());
    }

    public I1I(long[] jArr, long[] jArr2, long j) {
        this.f22748IL1Iii = jArr;
        this.f22749ILil = jArr2;
        this.f22747I1I = j == -9223372036854775807L ? Util.msToUs(jArr2[jArr2.length - 1]) : j;
    }
}
