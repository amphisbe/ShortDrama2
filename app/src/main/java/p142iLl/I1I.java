package p142iLl;

import android.os.SystemClock;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.source.rtsp.reader.DefaultRtpPayloadReaderFactory;
import com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class I1I implements Extractor {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final RtpPayloadReader f30873IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f30874ILL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f16624IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f16625IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ExtractorOutput f16628iILLL1;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ParsableByteArray f30875ILil = new ParsableByteArray(65507);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ParsableByteArray f30872I1I = new ParsableByteArray();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Object f30876Ilil = new Object();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lLi1LL f16630lLi1LL = new lLi1LL();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public volatile long f16627L11I = -9223372036854775807L;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public volatile int f16631il = -1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long f16626Ll1 = -9223372036854775807L;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public long f16629lIiI = -9223372036854775807L;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public static long IL1Iii(long j) {
        return j - 30;
    }

    public void I1I() {
        synchronized (this.f30876Ilil) {
            this.f30874ILL = true;
        }
    }

    public boolean ILil() {
        return this.f16625IiL;
    }

    public void Ilil(long j) {
        this.f16627L11I = j;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m11144IL(int i) {
        this.f16631il = i;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(ExtractorOutput extractorOutput) {
        this.f30873IL1Iii.createTracks(extractorOutput, this.f16624IL);
        extractorOutput.endTracks();
        extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
        this.f16628iILLL1 = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.checkNotNull(this.f16628iILLL1);
        int i = extractorInput.read(this.f30875ILil.getData(), 0, 65507);
        if (i == -1) {
            return -1;
        }
        if (i == 0) {
            return 0;
        }
        this.f30875ILil.setPosition(0);
        this.f30875ILil.setLimit(i);
        RtpPacket rtpPacket = RtpPacket.parse(this.f30875ILil);
        if (rtpPacket == null) {
            return 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jIL1Iii = IL1Iii(jElapsedRealtime);
        this.f16630lLi1LL.Ilil(rtpPacket, jElapsedRealtime);
        RtpPacket rtpPacketM11149lLi1LL = this.f16630lLi1LL.m11149lLi1LL(jIL1Iii);
        if (rtpPacketM11149lLi1LL == null) {
            return 0;
        }
        if (!this.f16625IiL) {
            if (this.f16627L11I == -9223372036854775807L) {
                this.f16627L11I = rtpPacketM11149lLi1LL.timestamp;
            }
            if (this.f16631il == -1) {
                this.f16631il = rtpPacketM11149lLi1LL.sequenceNumber;
            }
            this.f30873IL1Iii.onReceivingFirstPacket(this.f16627L11I, this.f16631il);
            this.f16625IiL = true;
        }
        synchronized (this.f30876Ilil) {
            try {
                if (!this.f30874ILL) {
                    do {
                        this.f30872I1I.reset(rtpPacketM11149lLi1LL.payloadData);
                        this.f30873IL1Iii.consume(this.f30872I1I, rtpPacketM11149lLi1LL.timestamp, rtpPacketM11149lLi1LL.sequenceNumber, rtpPacketM11149lLi1LL.marker);
                        rtpPacketM11149lLi1LL = this.f16630lLi1LL.m11149lLi1LL(jIL1Iii);
                    } while (rtpPacketM11149lLi1LL != null);
                } else if (this.f16626Ll1 != -9223372036854775807L && this.f16629lIiI != -9223372036854775807L) {
                    this.f16630lLi1LL.m11148IiL();
                    this.f30873IL1Iii.seek(this.f16626Ll1, this.f16629lIiI);
                    this.f30874ILL = false;
                    this.f16626Ll1 = -9223372036854775807L;
                    this.f16629lIiI = -9223372036854775807L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        synchronized (this.f30876Ilil) {
            this.f16626Ll1 = j;
            this.f16629lIiI = j2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    public I1I(RtpPayloadFormat rtpPayloadFormat, int i) {
        this.f16624IL = i;
        this.f30873IL1Iii = (RtpPayloadReader) Assertions.checkNotNull(new DefaultRtpPayloadReaderFactory().createPayloadReader(rtpPayloadFormat));
    }
}
