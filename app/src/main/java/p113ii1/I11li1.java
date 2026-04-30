package p113ii1;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I11li1 implements RtpPayloadReader {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final RtpPayloadFormat f30304I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f30307Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TrackOutput f15680IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f15681IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f15682L11I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ParsableByteArray f30306ILil = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ParsableByteArray f30305IL1Iii = new ParsableByteArray();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f15684lLi1LL = -9223372036854775807L;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15683iILLL1 = -1;

    public static int IL1Iii(int i) {
        return i == 5 ? 1 : 0;
    }

    public final void ILil(ParsableByteArray parsableByteArray, int i) {
        byte b = parsableByteArray.getData()[0];
        byte b2 = parsableByteArray.getData()[1];
        int i2 = (b & 224) | (b2 & 31);
        boolean z = (b2 & 128) > 0;
        boolean z2 = (b2 & 64) > 0;
        if (z) {
            this.f15681IiL += m10550lLi1LL();
            parsableByteArray.getData()[1] = (byte) i2;
            this.f30305IL1Iii.reset(parsableByteArray.getData());
            this.f30305IL1Iii.setPosition(1);
        } else {
            int i3 = (this.f15683iILLL1 + 1) % 65535;
            if (i != i3) {
                Log.w("RtpH264Reader", Util.formatInvariant("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(i3), Integer.valueOf(i)));
                return;
            } else {
                this.f30305IL1Iii.reset(parsableByteArray.getData());
                this.f30305IL1Iii.setPosition(2);
            }
        }
        int iBytesLeft = this.f30305IL1Iii.bytesLeft();
        this.f15680IL.sampleData(this.f30305IL1Iii, iBytesLeft);
        this.f15681IiL += iBytesLeft;
        if (z2) {
            this.f30307Ilil = IL1Iii(i2 & 31);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void createTracks(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputTrack = extractorOutput.track(i, 2);
        this.f15680IL = trackOutputTrack;
        ((TrackOutput) Util.castNonNull(trackOutputTrack)).format(this.f30304I1I.format);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void onReceivingFirstPacket(long j, int i) {
    }

    public static long Ilil(long j, long j2, long j3) {
        return j + Util.scaleLargeTimestamp(j2 - j3, 1000000L, 90000L);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void consume(ParsableByteArray parsableByteArray, long j, int i, boolean z) throws ParserException {
        try {
            int i2 = parsableByteArray.getData()[0] & 31;
            Assertions.checkStateNotNull(this.f15680IL);
            if (i2 > 0 && i2 < 24) {
                I1I(parsableByteArray);
            } else if (i2 == 24) {
                m10549IL(parsableByteArray);
            } else {
                if (i2 != 28) {
                    throw ParserException.createForMalformedManifest(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i2)), null);
                }
                ILil(parsableByteArray, i);
            }
            if (z) {
                if (this.f15684lLi1LL == -9223372036854775807L) {
                    this.f15684lLi1LL = j;
                }
                this.f15680IL.sampleMetadata(Ilil(this.f15682L11I, j, this.f15684lLi1LL), this.f30307Ilil, this.f15681IiL, 0, null);
                this.f15681IiL = 0;
            }
            this.f15683iILLL1 = i;
        } catch (IndexOutOfBoundsException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m10550lLi1LL() {
        this.f30306ILil.setPosition(0);
        int iBytesLeft = this.f30306ILil.bytesLeft();
        ((TrackOutput) Assertions.checkNotNull(this.f15680IL)).sampleData(this.f30306ILil, iBytesLeft);
        return iBytesLeft;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j, long j2) {
        this.f15684lLi1LL = j;
        this.f15681IiL = 0;
        this.f15682L11I = j2;
    }

    public I11li1(RtpPayloadFormat rtpPayloadFormat) {
        this.f30304I1I = rtpPayloadFormat;
    }

    public final void I1I(ParsableByteArray parsableByteArray) {
        int iBytesLeft = parsableByteArray.bytesLeft();
        this.f15681IiL += m10550lLi1LL();
        this.f15680IL.sampleData(parsableByteArray, iBytesLeft);
        this.f15681IiL += iBytesLeft;
        this.f30307Ilil = IL1Iii(parsableByteArray.getData()[0] & 31);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m10549IL(ParsableByteArray parsableByteArray) {
        parsableByteArray.readUnsignedByte();
        while (parsableByteArray.bytesLeft() > 4) {
            int unsignedShort = parsableByteArray.readUnsignedShort();
            this.f15681IiL += m10550lLi1LL();
            this.f15680IL.sampleData(parsableByteArray, unsignedShort);
            this.f15681IiL += unsignedShort;
        }
        this.f30307Ilil = 0;
    }
}
