package com.google.android.exoplayer2.extractor.ts;

import android.net.Uri;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class PsExtractor implements Extractor {
    public static final int AUDIO_STREAM = 192;
    public static final int AUDIO_STREAM_MASK = 224;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.I丨iL
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return PsExtractor.IL1Iii();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
            return com.google.android.exoplayer2.extractor.I1I.IL1Iii(this, uri, map);
        }
    };
    private static final long MAX_SEARCH_LENGTH = 1048576;
    private static final long MAX_SEARCH_LENGTH_AFTER_AUDIO_AND_VIDEO_FOUND = 8192;
    private static final int MAX_STREAM_ID_PLUS_ONE = 256;
    static final int MPEG_PROGRAM_END_CODE = 441;
    static final int PACKET_START_CODE_PREFIX = 1;
    static final int PACK_START_CODE = 442;
    public static final int PRIVATE_STREAM_1 = 189;
    static final int SYSTEM_HEADER_START_CODE = 443;
    public static final int VIDEO_STREAM = 224;
    public static final int VIDEO_STREAM_MASK = 240;
    private final iILLL1 durationReader;
    private boolean foundAllTracks;
    private boolean foundAudioTrack;
    private boolean foundVideoTrack;
    private boolean hasOutputSeekMap;
    private long lastTrackPosition;
    private ExtractorOutput output;

    @Nullable
    private lLi1LL psBinarySearchSeeker;
    private final ParsableByteArray psPacketBuffer;
    private final SparseArray<IL1Iii> psPayloadReaders;
    private final TimestampAdjuster timestampAdjuster;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final ParsableBitArray f25765I1I = new ParsableBitArray(new byte[64]);

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ElementaryStreamReader f25766IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final TimestampAdjuster f25767ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f25768Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f5376IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public long f5377IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5378iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f5379lLi1LL;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m4949IL() {
            this.f5379lLi1LL = false;
            this.f25766IL1Iii.seek();
        }

        public final void I1I() {
            this.f5377IiL = 0L;
            if (this.f5376IL) {
                this.f25765I1I.skipBits(4);
                long bits = ((long) this.f25765I1I.readBits(3)) << 30;
                this.f25765I1I.skipBits(1);
                long bits2 = bits | ((long) (this.f25765I1I.readBits(15) << 15));
                this.f25765I1I.skipBits(1);
                long bits3 = bits2 | ((long) this.f25765I1I.readBits(15));
                this.f25765I1I.skipBits(1);
                if (!this.f5379lLi1LL && this.f25768Ilil) {
                    this.f25765I1I.skipBits(4);
                    long bits4 = ((long) this.f25765I1I.readBits(3)) << 30;
                    this.f25765I1I.skipBits(1);
                    long bits5 = bits4 | ((long) (this.f25765I1I.readBits(15) << 15));
                    this.f25765I1I.skipBits(1);
                    long bits6 = bits5 | ((long) this.f25765I1I.readBits(15));
                    this.f25765I1I.skipBits(1);
                    this.f25767ILil.adjustTsTimestamp(bits6);
                    this.f5379lLi1LL = true;
                }
                this.f5377IiL = this.f25767ILil.adjustTsTimestamp(bits3);
            }
        }

        public void IL1Iii(ParsableByteArray parsableByteArray) throws ParserException {
            parsableByteArray.readBytes(this.f25765I1I.data, 0, 3);
            this.f25765I1I.setPosition(0);
            ILil();
            parsableByteArray.readBytes(this.f25765I1I.data, 0, this.f5378iILLL1);
            this.f25765I1I.setPosition(0);
            I1I();
            this.f25766IL1Iii.packetStarted(this.f5377IiL, 4);
            this.f25766IL1Iii.consume(parsableByteArray);
            this.f25766IL1Iii.packetFinished();
        }

        public final void ILil() {
            this.f25765I1I.skipBits(8);
            this.f5376IL = this.f25765I1I.readBit();
            this.f25768Ilil = this.f25765I1I.readBit();
            this.f25765I1I.skipBits(6);
            this.f5378iILLL1 = this.f25765I1I.readBits(8);
        }

        public IL1Iii(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.f25766IL1Iii = elementaryStreamReader;
            this.f25767ILil = timestampAdjuster;
        }
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public PsExtractor(TimestampAdjuster timestampAdjuster) {
        this.timestampAdjuster = timestampAdjuster;
        this.psPacketBuffer = new ParsableByteArray(4096);
        this.psPayloadReaders = new SparseArray<>();
        this.durationReader = new iILLL1();
    }

    public static /* synthetic */ Extractor[] IL1Iii() {
        return new Extractor[]{new PsExtractor()};
    }

    private void maybeOutputSeekMap(long j) {
        if (this.hasOutputSeekMap) {
            return;
        }
        this.hasOutputSeekMap = true;
        if (this.durationReader.I1I() == -9223372036854775807L) {
            this.output.seekMap(new SeekMap.Unseekable(this.durationReader.I1I()));
            return;
        }
        lLi1LL lli1ll = new lLi1LL(this.durationReader.m4952IL(), this.durationReader.I1I(), j);
        this.psBinarySearchSeeker = lli1ll;
        this.output.seekMap(lli1ll.getSeekMap());
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(ExtractorOutput extractorOutput) {
        this.output = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        ElementaryStreamReader h262Reader;
        Assertions.checkStateNotNull(this.output);
        long length = extractorInput.getLength();
        if (length != -1 && !this.durationReader.Ilil()) {
            return this.durationReader.m4955iILLL1(extractorInput, positionHolder);
        }
        maybeOutputSeekMap(length);
        lLi1LL lli1ll = this.psBinarySearchSeeker;
        if (lli1ll != null && lli1ll.isSeeking()) {
            return this.psBinarySearchSeeker.handlePendingSeek(extractorInput, positionHolder);
        }
        extractorInput.resetPeekPosition();
        long peekPosition = length != -1 ? length - extractorInput.getPeekPosition() : -1L;
        if ((peekPosition != -1 && peekPosition < 4) || !extractorInput.peekFully(this.psPacketBuffer.getData(), 0, 4, true)) {
            return -1;
        }
        this.psPacketBuffer.setPosition(0);
        int i = this.psPacketBuffer.readInt();
        if (i == MPEG_PROGRAM_END_CODE) {
            return -1;
        }
        if (i == PACK_START_CODE) {
            extractorInput.peekFully(this.psPacketBuffer.getData(), 0, 10);
            this.psPacketBuffer.setPosition(9);
            extractorInput.skipFully((this.psPacketBuffer.readUnsignedByte() & 7) + 14);
            return 0;
        }
        if (i == SYSTEM_HEADER_START_CODE) {
            extractorInput.peekFully(this.psPacketBuffer.getData(), 0, 2);
            this.psPacketBuffer.setPosition(0);
            extractorInput.skipFully(this.psPacketBuffer.readUnsignedShort() + 6);
            return 0;
        }
        if (((i & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            extractorInput.skipFully(1);
            return 0;
        }
        int i2 = i & 255;
        IL1Iii iL1Iii = this.psPayloadReaders.get(i2);
        if (!this.foundAllTracks) {
            if (iL1Iii == null) {
                if (i2 == 189) {
                    h262Reader = new Ac3Reader();
                    this.foundAudioTrack = true;
                    this.lastTrackPosition = extractorInput.getPosition();
                } else if ((i & 224) == 192) {
                    h262Reader = new MpegAudioReader();
                    this.foundAudioTrack = true;
                    this.lastTrackPosition = extractorInput.getPosition();
                } else if ((i & 240) == 224) {
                    h262Reader = new H262Reader();
                    this.foundVideoTrack = true;
                    this.lastTrackPosition = extractorInput.getPosition();
                } else {
                    h262Reader = null;
                }
                if (h262Reader != null) {
                    h262Reader.createTracks(this.output, new TsPayloadReader.TrackIdGenerator(i2, 256));
                    iL1Iii = new IL1Iii(h262Reader, this.timestampAdjuster);
                    this.psPayloadReaders.put(i2, iL1Iii);
                }
            }
            if (extractorInput.getPosition() > ((this.foundAudioTrack && this.foundVideoTrack) ? this.lastTrackPosition + 8192 : 1048576L)) {
                this.foundAllTracks = true;
                this.output.endTracks();
            }
        }
        extractorInput.peekFully(this.psPacketBuffer.getData(), 0, 2);
        this.psPacketBuffer.setPosition(0);
        int unsignedShort = this.psPacketBuffer.readUnsignedShort() + 6;
        if (iL1Iii == null) {
            extractorInput.skipFully(unsignedShort);
        } else {
            this.psPacketBuffer.reset(unsignedShort);
            extractorInput.readFully(this.psPacketBuffer.getData(), 0, unsignedShort);
            this.psPacketBuffer.setPosition(6);
            iL1Iii.IL1Iii(this.psPacketBuffer);
            ParsableByteArray parsableByteArray = this.psPacketBuffer;
            parsableByteArray.setLimit(parsableByteArray.capacity());
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        boolean z = this.timestampAdjuster.getTimestampOffsetUs() == -9223372036854775807L;
        if (!z) {
            long firstSampleTimestampUs = this.timestampAdjuster.getFirstSampleTimestampUs();
            z = (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j2) ? false : true;
        }
        if (z) {
            this.timestampAdjuster.reset(j2);
        }
        lLi1LL lli1ll = this.psBinarySearchSeeker;
        if (lli1ll != null) {
            lli1ll.setSeekTargetUs(j2);
        }
        for (int i = 0; i < this.psPayloadReaders.size(); i++) {
            this.psPayloadReaders.valueAt(i).m4949IL();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) throws IOException {
        byte[] bArr = new byte[14];
        extractorInput.peekFully(bArr, 0, 14);
        if (PACK_START_CODE != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        extractorInput.advancePeekPosition(bArr[13] & 7);
        extractorInput.peekFully(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }
}
