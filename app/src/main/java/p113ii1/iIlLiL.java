package p113ii1;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import p016IiL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iIlLiL implements RtpPayloadReader {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f30308I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final RtpPayloadFormat f30309IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ParsableBitArray f30310ILil = new ParsableBitArray();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f30311Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f15685IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public TrackOutput f15686IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f15687L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f15688iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f15689lLi1LL;

    public static void IL1Iii(TrackOutput trackOutput, long j, int i) {
        trackOutput.sampleMetadata(j, 1, i, 0, null);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void createTracks(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputTrack = extractorOutput.track(i, 1);
        this.f15686IiL = trackOutputTrack;
        trackOutputTrack.format(this.f30309IL1Iii.format);
    }

    public static long ILil(long j, long j2, long j3, int i) {
        return j + Util.scaleLargeTimestamp(j2 - j3, 1000000L, i);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void consume(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        Assertions.checkNotNull(this.f15686IiL);
        short s = parsableByteArray.readShort();
        int i2 = s / this.f15689lLi1LL;
        long jILil = ILil(this.f15687L11I, j, this.f15688iILLL1, this.f30308I1I);
        this.f30310ILil.reset(parsableByteArray);
        if (i2 == 1) {
            int bits = this.f30310ILil.readBits(this.f15685IL);
            this.f30310ILil.skipBits(this.f30311Ilil);
            this.f15686IiL.sampleData(parsableByteArray, parsableByteArray.bytesLeft());
            if (z) {
                IL1Iii(this.f15686IiL, jILil, bits);
                return;
            }
            return;
        }
        parsableByteArray.skipBytes((s + 7) / 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int bits2 = this.f30310ILil.readBits(this.f15685IL);
            this.f30310ILil.skipBits(this.f30311Ilil);
            this.f15686IiL.sampleData(parsableByteArray, bits2);
            IL1Iii(this.f15686IiL, jILil, bits2);
            jILil += Util.scaleLargeTimestamp(i2, 1000000L, this.f30308I1I);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void onReceivingFirstPacket(long j, int i) {
        this.f15688iILLL1 = j;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j, long j2) {
        this.f15688iILLL1 = j;
        this.f15687L11I = j2;
    }

    public iIlLiL(RtpPayloadFormat rtpPayloadFormat) {
        this.f30309IL1Iii = rtpPayloadFormat;
        this.f30308I1I = rtpPayloadFormat.clockRate;
        String str = (String) Assertions.checkNotNull(rtpPayloadFormat.fmtpParameters.get("mode"));
        if (I1I.IL1Iii(str, "AAC-hbr")) {
            this.f15685IL = 13;
            this.f30311Ilil = 3;
        } else if (I1I.IL1Iii(str, "AAC-lbr")) {
            this.f15685IL = 6;
            this.f30311Ilil = 2;
        } else {
            throw new UnsupportedOperationException("AAC mode not supported");
        }
        this.f15689lLi1LL = this.f30311Ilil + this.f15685IL;
    }
}
