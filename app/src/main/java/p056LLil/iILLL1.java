package p056LLil;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Seeker;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: renamed from: LLi丨l.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class iILLL1 implements Seeker {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f22757I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long[] f22758IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long[] f22759ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f1554IL;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public static iILLL1 IL1Iii(long j, long j2, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int unsignedByte;
        parsableByteArray.skipBytes(10);
        int i = parsableByteArray.readInt();
        iILLL1 iilll1 = null;
        if (i <= 0) {
            return null;
        }
        int i2 = header.sampleRate;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(i, ((long) (i2 >= 32000 ? 1152 : 576)) * 1000000, i2);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        int unsignedShort3 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(2);
        long j3 = j2 + ((long) header.frameSize);
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        int i3 = 0;
        long j4 = j2;
        while (i3 < unsignedShort) {
            iILLL1 iilll12 = iilll1;
            int i4 = unsignedShort2;
            long[] jArr3 = jArr;
            jArr3[i3] = (((long) i3) * jScaleLargeTimestamp) / ((long) unsignedShort);
            jArr2[i3] = Math.max(j4, j3);
            if (unsignedShort3 == 1) {
                unsignedByte = parsableByteArray.readUnsignedByte();
            } else if (unsignedShort3 == 2) {
                unsignedByte = parsableByteArray.readUnsignedShort();
            } else if (unsignedShort3 == 3) {
                unsignedByte = parsableByteArray.readUnsignedInt24();
            } else {
                if (unsignedShort3 != 4) {
                    return iilll12;
                }
                unsignedByte = parsableByteArray.readUnsignedIntToInt();
            }
            j4 += (long) (unsignedByte * i4);
            i3++;
            iilll1 = iilll12;
            unsignedShort2 = i4;
            jArr = jArr3;
        }
        long[] jArr4 = jArr;
        if (j != -1 && j != j4) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j4);
            Log.w("VbriSeeker", sb.toString());
        }
        return new iILLL1(jArr4, jArr2, jScaleLargeTimestamp, j4);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.f1554IL;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f22757I1I;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.f22758IL1Iii, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f22758IL1Iii[iBinarySearchFloor], this.f22759ILil[iBinarySearchFloor]);
        if (seekPoint.timeUs >= j || iBinarySearchFloor == this.f22758IL1Iii.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iBinarySearchFloor + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f22758IL1Iii[i], this.f22759ILil[i]));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j) {
        return this.f22758IL1Iii[Util.binarySearchFloor(this.f22759ILil, j, true, true)];
    }

    public iILLL1(long[] jArr, long[] jArr2, long j, long j2) {
        this.f22758IL1Iii = jArr;
        this.f22759ILil = jArr2;
        this.f22757I1I = j;
        this.f1554IL = j2;
    }
}
