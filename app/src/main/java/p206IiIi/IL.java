package p206IiIi;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: renamed from: 丨IiIi.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL implements SeekMap {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f33125I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f33126IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f33127ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f33128Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f19270IL;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public final long IL1Iii(long j) {
        return Util.scaleLargeTimestamp(j * ((long) this.f33127ILil), 1000000L, this.f33126IL1Iii.f33121I1I);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f33128Ilil;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j) {
        long jConstrainValue = Util.constrainValue((((long) this.f33126IL1Iii.f33121I1I) * j) / (((long) this.f33127ILil) * 1000000), 0L, this.f19270IL - 1);
        long j2 = this.f33125I1I + (((long) this.f33126IL1Iii.f33124Ilil) * jConstrainValue);
        long jIL1Iii = IL1Iii(jConstrainValue);
        SeekPoint seekPoint = new SeekPoint(jIL1Iii, j2);
        if (jIL1Iii >= j || jConstrainValue == this.f19270IL - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j3 = jConstrainValue + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(IL1Iii(j3), this.f33125I1I + (((long) this.f33126IL1Iii.f33124Ilil) * j3)));
    }

    public IL(ILil iLil, int i, long j, long j2) {
        this.f33126IL1Iii = iLil;
        this.f33127ILil = i;
        this.f33125I1I = j;
        long j3 = (j2 - j) / ((long) iLil.f33124Ilil);
        this.f19270IL = j3;
        this.f33128Ilil = IL1Iii(j3);
    }
}
