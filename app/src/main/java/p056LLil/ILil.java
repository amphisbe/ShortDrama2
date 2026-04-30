package p056LLil;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Seeker;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil implements Seeker {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LongArray f22750I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f22751IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LongArray f22752ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f1551IL;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public void I1I(long j) {
        this.f1551IL = j;
    }

    public boolean IL1Iii(long j) {
        LongArray longArray = this.f22752ILil;
        return j - longArray.get(longArray.size() - 1) < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.f22751IL1Iii;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f1551IL;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.f22752ILil, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f22752ILil.get(iBinarySearchFloor), this.f22750I1I.get(iBinarySearchFloor));
        if (seekPoint.timeUs == j || iBinarySearchFloor == this.f22752ILil.size() - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iBinarySearchFloor + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f22752ILil.get(i), this.f22750I1I.get(i)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j) {
        return this.f22752ILil.get(Util.binarySearchFloor(this.f22750I1I, j, true, true));
    }

    public ILil(long j, long j2, long j3) {
        this.f1551IL = j;
        this.f22751IL1Iii = j3;
        LongArray longArray = new LongArray();
        this.f22752ILil = longArray;
        LongArray longArray2 = new LongArray();
        this.f22750I1I = longArray2;
        longArray.add(0L);
        longArray2.add(j2);
    }

    public void ILil(long j, long j2) {
        if (IL1Iii(j)) {
            return;
        }
        this.f22752ILil.add(j);
        this.f22750I1I.add(j2);
    }
}
