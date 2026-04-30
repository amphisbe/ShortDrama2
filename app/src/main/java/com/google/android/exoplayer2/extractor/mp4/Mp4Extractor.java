package com.google.android.exoplayer2.extractor.mp4;

import android.net.Uri;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.container.Mp4Box;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.I1I;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrueHdSampleRechunker;
import com.google.android.exoplayer2.extractor.mp4.IL1Iii;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p016IiL.L11I;
import p209IlL1ll1.IL;
import p209IlL1ll1.ILL;
import p209IlL1ll1.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class Mp4Extractor implements Extractor, SeekMap {
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() { // from class: 丨IlL1ll1.iI丨LLL1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Mp4Extractor.ILil();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
            return I1I.IL1Iii(this, uri, map);
        }
    };
    private static final int FILE_TYPE_HEIC = 2;
    private static final int FILE_TYPE_MP4 = 0;
    private static final int FILE_TYPE_QUICKTIME = 1;
    public static final int FLAG_READ_MOTION_PHOTO_METADATA = 2;
    public static final int FLAG_READ_SEF_DATA = 4;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 1;
    private static final long MAXIMUM_READ_AHEAD_BYTES_STREAM = 10485760;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private static final int STATE_READING_SEF = 3;
    private long[][] accumulatedSampleSizes;

    @Nullable
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final ArrayDeque<IL1Iii.C0370IL1Iii> containerAtoms;
    private long durationUs;
    private ExtractorOutput extractorOutput;
    private int fileType;
    private int firstVideoTrackIndex;
    private final int flags;

    @Nullable
    private MotionPhotoMetadata motionPhotoMetadata;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleTrackIndex;
    private final ParsableByteArray scratch;
    private final IiL sefReader;
    private final List<Metadata.Entry> slowMotionMetadataEntries;
    private IL1Iii[] tracks;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public Mp4Extractor() {
        this(0);
    }

    public static /* synthetic */ Track IL1Iii(Track track) {
        return track;
    }

    private static int brandToFileType(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] calculateAccumulatedSampleSizes(IL1Iii[] iL1IiiArr) {
        long[][] jArr = new long[iL1IiiArr.length][];
        int[] iArr = new int[iL1IiiArr.length];
        long[] jArr2 = new long[iL1IiiArr.length];
        boolean[] zArr = new boolean[iL1IiiArr.length];
        for (int i = 0; i < iL1IiiArr.length; i++) {
            jArr[i] = new long[iL1IiiArr[i].f25720ILil.f33146ILil];
            jArr2[i] = iL1IiiArr[i].f25720ILil.f19282lLi1LL[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < iL1IiiArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < iL1IiiArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            ILL ill = iL1IiiArr[i3].f25720ILil;
            j += (long) ill.f19279IL[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = ill.f19282lLi1LL[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private void enterReadingAtomHeaderState() {
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }

    private void processEndOfStreamReadingAtomHeader() {
        if (this.fileType != 2 || (this.flags & 2) == 0) {
            return;
        }
        ExtractorOutput extractorOutput = (ExtractorOutput) Assertions.checkNotNull(this.extractorOutput);
        extractorOutput.track(0, 4).format(new Format.Builder().setMetadata(this.motionPhotoMetadata == null ? null : new Metadata(this.motionPhotoMetadata)).build());
        extractorOutput.endTracks();
        extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
    }

    private static boolean shouldParseContainerAtom(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    private static boolean shouldParseLeafAtom(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final TrackOutput f25718I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Track f25719IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ILL f25720ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f25721Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final TrueHdSampleRechunker f5338IL;

        public IL1Iii(Track track, ILL ill, TrackOutput trackOutput) {
            TrueHdSampleRechunker trueHdSampleRechunker;
            this.f25719IL1Iii = track;
            this.f25720ILil = ill;
            this.f25718I1I = trackOutput;
            if ("audio/true-hd".equals(track.format.sampleMimeType)) {
                trueHdSampleRechunker = new TrueHdSampleRechunker();
            } else {
                trueHdSampleRechunker = null;
            }
            this.f5338IL = trueHdSampleRechunker;
        }
    }

    public Mp4Extractor(int i) {
        this.flags = i;
        this.parserState = (i & 4) != 0 ? 3 : 0;
        this.sefReader = new IiL();
        this.slowMotionMetadataEntries = new ArrayList();
        this.atomHeader = new ParsableByteArray(16);
        this.containerAtoms = new ArrayDeque<>();
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.scratch = new ParsableByteArray();
        this.sampleTrackIndex = -1;
    }

    public static /* synthetic */ Extractor[] ILil() {
        return new Extractor[]{new Mp4Extractor()};
    }

    private int getTrackIndexOfNextReadSample(long j) {
        int i = -1;
        int i2 = -1;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < ((IL1Iii[]) Util.castNonNull(this.tracks)).length; i3++) {
            IL1Iii iL1Iii = this.tracks[i3];
            int i4 = iL1Iii.f25721Ilil;
            ILL ill = iL1Iii.f25720ILil;
            if (i4 != ill.f33146ILil) {
                long j5 = ill.f33144I1I[i4];
                long j6 = ((long[][]) Util.castNonNull(this.accumulatedSampleSizes))[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    j3 = j6;
                    i2 = i3;
                    j4 = j7;
                }
                if (j6 < j2) {
                    z = z3;
                    j2 = j6;
                    i = i3;
                }
            }
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + MAXIMUM_READ_AHEAD_BYTES_STREAM) ? i2 : i;
    }

    private void maybeSkipRemainingMetaAtomHeaderBytes(ExtractorInput extractorInput) throws IOException {
        this.scratch.reset(8);
        extractorInput.peekFully(this.scratch.getData(), 0, 8);
        ILil.Ilil(this.scratch);
        extractorInput.skipFully(this.scratch.getPosition());
        extractorInput.resetPeekPosition();
    }

    private void processAtomEnded(long j) throws ParserException {
        while (!this.containerAtoms.isEmpty() && this.containerAtoms.peek().f25698ILil == j) {
            IL1Iii.C0370IL1Iii c0370IL1IiiPop = this.containerAtoms.pop();
            if (c0370IL1IiiPop.f25696IL1Iii == 1836019574) {
                processMoovAtom(c0370IL1IiiPop);
                this.containerAtoms.clear();
                this.parserState = 2;
            } else if (!this.containerAtoms.isEmpty()) {
                this.containerAtoms.peek().m4918IL(c0370IL1IiiPop);
            }
        }
        if (this.parserState != 2) {
            enterReadingAtomHeaderState();
        }
    }

    private static int processFtypAtom(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int iBrandToFileType = brandToFileType(parsableByteArray.readInt());
        if (iBrandToFileType != 0) {
            return iBrandToFileType;
        }
        parsableByteArray.skipBytes(4);
        while (parsableByteArray.bytesLeft() > 0) {
            int iBrandToFileType2 = brandToFileType(parsableByteArray.readInt());
            if (iBrandToFileType2 != 0) {
                return iBrandToFileType2;
            }
        }
        return 0;
    }

    private void processMoovAtom(IL1Iii.C0370IL1Iii c0370IL1Iii) throws ParserException {
        Metadata metadata;
        Metadata metadata2;
        List list;
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        boolean z = this.fileType == 1;
        GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
        IL1Iii.ILil iLilM4919iILLL1 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_udta);
        if (iLilM4919iILLL1 != null) {
            Pair pairM4930lIII = ILil.m4930lIII(iLilM4919iILLL1);
            Metadata metadata3 = (Metadata) pairM4930lIII.first;
            Metadata metadata4 = (Metadata) pairM4930lIII.second;
            if (metadata3 != null) {
                gaplessInfoHolder.setFromMetadata(metadata3);
            }
            metadata = metadata4;
            metadata2 = metadata3;
        } else {
            metadata = null;
            metadata2 = null;
        }
        IL1Iii.C0370IL1Iii c0370IL1IiiM4920lLi1LL = c0370IL1Iii.m4920lLi1LL(Mp4Box.TYPE_meta);
        Metadata metadataM4921ILl = c0370IL1IiiM4920lLi1LL != null ? ILil.m4921ILl(c0370IL1IiiM4920lLi1LL) : null;
        List listM4927LlLLL = ILil.m4927LlLLL(c0370IL1Iii, gaplessInfoHolder, -9223372036854775807L, null, (this.flags & 1) != 0, z, new L11I() { // from class: 丨IlL1ll1.l丨Li1LL
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return Mp4Extractor.IL1Iii((Track) obj);
            }
        });
        ExtractorOutput extractorOutput = (ExtractorOutput) Assertions.checkNotNull(this.extractorOutput);
        long j = -9223372036854775807L;
        int i3 = -1;
        int i4 = 0;
        for (int size = listM4927LlLLL.size(); i4 < size; size = i) {
            ILL ill = (ILL) listM4927LlLLL.get(i4);
            if (ill.f33146ILil == 0) {
                list = listM4927LlLLL;
                i = size;
            } else {
                Track track = ill.f33145IL1Iii;
                ArrayList arrayList2 = arrayList;
                long j2 = track.durationUs;
                if (j2 == -9223372036854775807L) {
                    j2 = ill.f19280IiL;
                }
                long jMax = Math.max(j, j2);
                list = listM4927LlLLL;
                i = size;
                IL1Iii iL1Iii = new IL1Iii(track, ill, extractorOutput.track(i4, track.type));
                int i5 = "audio/true-hd".equals(track.format.sampleMimeType) ? ill.f33147Ilil * 16 : ill.f33147Ilil + 30;
                Format.Builder builderBuildUpon = track.format.buildUpon();
                builderBuildUpon.setMaxInputSize(i5);
                if (track.type == 2 && j2 > 0 && (i2 = ill.f33146ILil) > 1) {
                    builderBuildUpon.setFrameRate(i2 / (j2 / 1000000.0f));
                }
                IL.ILL(track.type, gaplessInfoHolder, builderBuildUpon);
                IL.m15653Ll1(track.type, metadata2, metadataM4921ILl, builderBuildUpon, metadata, this.slowMotionMetadataEntries.isEmpty() ? null : new Metadata(this.slowMotionMetadataEntries));
                iL1Iii.f25718I1I.format(builderBuildUpon.build());
                int size2 = (track.type == 2 && i3 == -1) ? arrayList2.size() : i3;
                arrayList = arrayList2;
                arrayList.add(iL1Iii);
                i3 = size2;
                j = jMax;
            }
            i4++;
            listM4927LlLLL = list;
        }
        this.firstVideoTrackIndex = i3;
        this.durationUs = j;
        IL1Iii[] iL1IiiArr = (IL1Iii[]) arrayList.toArray(new IL1Iii[0]);
        this.tracks = iL1IiiArr;
        this.accumulatedSampleSizes = calculateAccumulatedSampleSizes(iL1IiiArr);
        extractorOutput.endTracks();
        extractorOutput.seekMap(this);
    }

    private void processUnparsedAtom(long j) {
        if (this.atomType == 1836086884) {
            int i = this.atomHeaderBytesRead;
            this.motionPhotoMetadata = new MotionPhotoMetadata(0L, j, -9223372036854775807L, j + ((long) i), this.atomSize - ((long) i));
        }
    }

    private boolean readAtomHeader(ExtractorInput extractorInput) throws IOException {
        IL1Iii.C0370IL1Iii c0370IL1IiiPeek;
        if (this.atomHeaderBytesRead == 0) {
            if (!extractorInput.readFully(this.atomHeader.getData(), 0, 8, true)) {
                processEndOfStreamReadingAtomHeader();
                return false;
            }
            this.atomHeaderBytesRead = 8;
            this.atomHeader.setPosition(0);
            this.atomSize = this.atomHeader.readUnsignedInt();
            this.atomType = this.atomHeader.readInt();
        }
        long j = this.atomSize;
        if (j == 1) {
            extractorInput.readFully(this.atomHeader.getData(), 8, 8);
            this.atomHeaderBytesRead += 8;
            this.atomSize = this.atomHeader.readUnsignedLongToLong();
        } else if (j == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && (c0370IL1IiiPeek = this.containerAtoms.peek()) != null) {
                length = c0370IL1IiiPeek.f25698ILil;
            }
            if (length != -1) {
                this.atomSize = (length - extractorInput.getPosition()) + ((long) this.atomHeaderBytesRead);
            }
        }
        if (this.atomSize < this.atomHeaderBytesRead) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (shouldParseContainerAtom(this.atomType)) {
            long position = extractorInput.getPosition();
            long j2 = this.atomSize;
            int i = this.atomHeaderBytesRead;
            long j3 = (position + j2) - ((long) i);
            if (j2 != i && this.atomType == 1835365473) {
                maybeSkipRemainingMetaAtomHeaderBytes(extractorInput);
            }
            this.containerAtoms.push(new IL1Iii.C0370IL1Iii(this.atomType, j3));
            if (this.atomSize == this.atomHeaderBytesRead) {
                processAtomEnded(j3);
            } else {
                enterReadingAtomHeaderState();
            }
        } else if (shouldParseLeafAtom(this.atomType)) {
            Assertions.checkState(this.atomHeaderBytesRead == 8);
            Assertions.checkState(this.atomSize <= 2147483647L);
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.atomSize);
            System.arraycopy(this.atomHeader.getData(), 0, parsableByteArray.getData(), 0, 8);
            this.atomData = parsableByteArray;
            this.parserState = 1;
        } else {
            processUnparsedAtom(extractorInput.getPosition() - ((long) this.atomHeaderBytesRead));
            this.atomData = null;
            this.parserState = 1;
        }
        return true;
    }

    private boolean readAtomPayload(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        boolean z;
        long j = this.atomSize - ((long) this.atomHeaderBytesRead);
        long position = extractorInput.getPosition() + j;
        ParsableByteArray parsableByteArray = this.atomData;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.getData(), this.atomHeaderBytesRead, (int) j);
            if (this.atomType == 1718909296) {
                this.fileType = processFtypAtom(parsableByteArray);
            } else if (!this.containerAtoms.isEmpty()) {
                this.containerAtoms.peek().Ilil(new IL1Iii.ILil(this.atomType, parsableByteArray));
            }
        } else {
            if (j >= 262144) {
                positionHolder.position = extractorInput.getPosition() + j;
                z = true;
                processAtomEnded(position);
                return (z || this.parserState == 2) ? false : true;
            }
            extractorInput.skipFully((int) j);
        }
        z = false;
        processAtomEnded(position);
        if (z) {
        }
    }

    private int readSample(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int i;
        long position = extractorInput.getPosition();
        if (this.sampleTrackIndex == -1) {
            int trackIndexOfNextReadSample = getTrackIndexOfNextReadSample(position);
            this.sampleTrackIndex = trackIndexOfNextReadSample;
            if (trackIndexOfNextReadSample == -1) {
                return -1;
            }
        }
        IL1Iii iL1Iii = ((IL1Iii[]) Util.castNonNull(this.tracks))[this.sampleTrackIndex];
        TrackOutput trackOutput = iL1Iii.f25718I1I;
        int i2 = iL1Iii.f25721Ilil;
        ILL ill = iL1Iii.f25720ILil;
        long j = ill.f33144I1I[i2];
        int i3 = ill.f19279IL[i2];
        TrueHdSampleRechunker trueHdSampleRechunker = iL1Iii.f5338IL;
        long j2 = (j - position) + ((long) this.sampleBytesRead);
        if (j2 < 0 || j2 >= 262144) {
            positionHolder.position = j;
            return 1;
        }
        if (iL1Iii.f25719IL1Iii.sampleTransformation == 1) {
            j2 += 8;
            i3 -= 8;
        }
        extractorInput.skipFully((int) j2);
        Track track = iL1Iii.f25719IL1Iii;
        if (track.nalUnitLengthFieldLength == 0) {
            if ("audio/ac4".equals(track.format.sampleMimeType)) {
                if (this.sampleBytesWritten == 0) {
                    Ac4Util.getAc4SampleHeader(i3, this.scratch);
                    trackOutput.sampleData(this.scratch, 7);
                    this.sampleBytesWritten += 7;
                }
                i3 += 7;
            } else if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.startSample(extractorInput);
            }
            while (true) {
                int i4 = this.sampleBytesWritten;
                if (i4 >= i3) {
                    break;
                }
                int iSampleData = trackOutput.sampleData((DataReader) extractorInput, i3 - i4, false);
                this.sampleBytesRead += iSampleData;
                this.sampleBytesWritten += iSampleData;
                this.sampleCurrentNalBytesRemaining -= iSampleData;
            }
        } else {
            byte[] data = this.nalLength.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i5 = iL1Iii.f25719IL1Iii.nalUnitLengthFieldLength;
            int i6 = 4 - i5;
            while (this.sampleBytesWritten < i3) {
                int i7 = this.sampleCurrentNalBytesRemaining;
                if (i7 == 0) {
                    extractorInput.readFully(data, i6, i5);
                    this.sampleBytesRead += i5;
                    this.nalLength.setPosition(0);
                    int i8 = this.nalLength.readInt();
                    if (i8 < 0) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.sampleCurrentNalBytesRemaining = i8;
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten += 4;
                    i3 += i6;
                } else {
                    int iSampleData2 = trackOutput.sampleData((DataReader) extractorInput, i7, false);
                    this.sampleBytesRead += iSampleData2;
                    this.sampleBytesWritten += iSampleData2;
                    this.sampleCurrentNalBytesRemaining -= iSampleData2;
                }
            }
        }
        int i9 = i3;
        ILL ill2 = iL1Iii.f25720ILil;
        long j3 = ill2.f19282lLi1LL[i2];
        int i10 = ill2.f19281iILLL1[i2];
        if (trueHdSampleRechunker != null) {
            i = 0;
            trueHdSampleRechunker.sampleMetadata(trackOutput, j3, i10, i9, 0, null);
            if (i2 + 1 == iL1Iii.f25720ILil.f33146ILil) {
                trueHdSampleRechunker.outputPendingSampleMetadata(trackOutput, null);
            }
        } else {
            i = 0;
            trackOutput.sampleMetadata(j3, i10, i9, 0, null);
        }
        iL1Iii.f25721Ilil++;
        this.sampleTrackIndex = -1;
        this.sampleBytesRead = i;
        this.sampleBytesWritten = i;
        this.sampleCurrentNalBytesRemaining = i;
        return i;
    }

    private int readSefData(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int iI1I = this.sefReader.I1I(extractorInput, positionHolder, this.slowMotionMetadataEntries);
        if (iI1I == 1 && positionHolder.position == 0) {
            enterReadingAtomHeaderState();
        }
        return iI1I;
    }

    private void updateSampleIndex(IL1Iii iL1Iii, long j) {
        ILL ill = iL1Iii.f25720ILil;
        int iIL1Iii = ill.IL1Iii(j);
        if (iIL1Iii == -1) {
            iIL1Iii = ill.ILil(j);
        }
        iL1Iii.f25721Ilil = iIL1Iii;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j) {
        long j2;
        long jMaybeAdjustSeekOffset;
        long j3;
        long j4;
        int iILil;
        if (((IL1Iii[]) Assertions.checkNotNull(this.tracks)).length == 0) {
            return new SeekMap.SeekPoints(SeekPoint.START);
        }
        int i = this.firstVideoTrackIndex;
        if (i != -1) {
            ILL ill = this.tracks[i].f25720ILil;
            int synchronizationSampleIndex = getSynchronizationSampleIndex(ill, j);
            if (synchronizationSampleIndex == -1) {
                return new SeekMap.SeekPoints(SeekPoint.START);
            }
            long j5 = ill.f19282lLi1LL[synchronizationSampleIndex];
            j2 = ill.f33144I1I[synchronizationSampleIndex];
            if (j5 >= j || synchronizationSampleIndex >= ill.f33146ILil - 1 || (iILil = ill.ILil(j)) == -1 || iILil == synchronizationSampleIndex) {
                j4 = -1;
                j3 = -9223372036854775807L;
            } else {
                j3 = ill.f19282lLi1LL[iILil];
                j4 = ill.f33144I1I[iILil];
            }
            jMaybeAdjustSeekOffset = j4;
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            jMaybeAdjustSeekOffset = -1;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            IL1Iii[] iL1IiiArr = this.tracks;
            if (i2 >= iL1IiiArr.length) {
                break;
            }
            if (i2 != this.firstVideoTrackIndex) {
                ILL ill2 = iL1IiiArr[i2].f25720ILil;
                long jMaybeAdjustSeekOffset2 = maybeAdjustSeekOffset(ill2, j, j2);
                if (j3 != -9223372036854775807L) {
                    jMaybeAdjustSeekOffset = maybeAdjustSeekOffset(ill2, j3, jMaybeAdjustSeekOffset);
                }
                j2 = jMaybeAdjustSeekOffset2;
            }
            i2++;
        }
        SeekPoint seekPoint = new SeekPoint(j, j2);
        return j3 == -9223372036854775807L ? new SeekMap.SeekPoints(seekPoint) : new SeekMap.SeekPoints(seekPoint, new SeekPoint(j3, jMaybeAdjustSeekOffset));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        while (true) {
            int i = this.parserState;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return readSample(extractorInput, positionHolder);
                    }
                    if (i == 3) {
                        return readSefData(extractorInput, positionHolder);
                    }
                    throw new IllegalStateException();
                }
                if (readAtomPayload(extractorInput, positionHolder)) {
                    return 1;
                }
            } else if (!readAtomHeader(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.containerAtoms.clear();
        this.atomHeaderBytesRead = 0;
        this.sampleTrackIndex = -1;
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        if (j == 0) {
            if (this.parserState != 3) {
                enterReadingAtomHeaderState();
                return;
            } else {
                this.sefReader.m15660iILLL1();
                this.slowMotionMetadataEntries.clear();
                return;
            }
        }
        IL1Iii[] iL1IiiArr = this.tracks;
        if (iL1IiiArr != null) {
            for (IL1Iii iL1Iii : iL1IiiArr) {
                updateSampleIndex(iL1Iii, j2);
                TrueHdSampleRechunker trueHdSampleRechunker = iL1Iii.f5338IL;
                if (trueHdSampleRechunker != null) {
                    trueHdSampleRechunker.reset();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) throws IOException {
        return p209IlL1ll1.L11I.m15661IL(extractorInput, (this.flags & 2) != 0);
    }

    private static int getSynchronizationSampleIndex(ILL ill, long j) {
        int iIL1Iii = ill.IL1Iii(j);
        if (iIL1Iii == -1) {
            return ill.ILil(j);
        }
        return iIL1Iii;
    }

    private static long maybeAdjustSeekOffset(ILL ill, long j, long j2) {
        int synchronizationSampleIndex = getSynchronizationSampleIndex(ill, j);
        if (synchronizationSampleIndex == -1) {
            return j2;
        }
        return Math.min(ill.f33144I1I[synchronizationSampleIndex], j2);
    }
}
