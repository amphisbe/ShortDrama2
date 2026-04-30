package com.google.android.exoplayer2.extractor.mp4;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.media3.container.Mp4Box;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.I1I;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.IL1Iii;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p016IiL.L11I;
import p209IlL1ll1.C3766il;
import p209IlL1ll1.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class FragmentedMp4Extractor implements Extractor {
    private static final int EXTRA_TRACKS_BASE_ID = 100;
    public static final int FLAG_ENABLE_EMSG_TRACK = 4;
    public static final int FLAG_WORKAROUND_EVERY_VIDEO_FRAME_IS_SYNC_FRAME = 1;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 16;
    public static final int FLAG_WORKAROUND_IGNORE_TFDT_BOX = 2;
    private static final int SAMPLE_GROUP_TYPE_seig = 1936025959;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_ENCRYPTION_DATA = 2;
    private static final int STATE_READING_SAMPLE_CONTINUE = 4;
    private static final int STATE_READING_SAMPLE_START = 3;
    private static final String TAG = "FragmentedMp4Extractor";

    @Nullable
    private final TrackOutput additionalEmsgTrackOutput;

    @Nullable
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private TrackOutput[] ceaTrackOutputs;
    private final List<Format> closedCaptionFormats;
    private final ArrayDeque<IL1Iii.C0370IL1Iii> containerAtoms;

    @Nullable
    private ILil currentTrackBundle;
    private long durationUs;
    private TrackOutput[] emsgTrackOutputs;
    private long endOfMdatPosition;
    private final EventMessageEncoder eventMessageEncoder;
    private ExtractorOutput extractorOutput;
    private final int flags;
    private boolean haveOutputSeekMap;
    private final ParsableByteArray nalBuffer;
    private final ParsableByteArray nalPrefix;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int pendingMetadataSampleBytes;
    private final ArrayDeque<IL1Iii> pendingMetadataSampleInfos;
    private long pendingSeekTimeUs;
    private boolean processSeiNalUnitPayload;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleSize;
    private final ParsableByteArray scratch;
    private final byte[] scratchBytes;
    private long segmentIndexEarliestPresentationTimeUs;

    @Nullable
    private final Track sideloadedTrack;

    @Nullable
    private final TimestampAdjuster timestampAdjuster;
    private final SparseArray<ILil> trackBundles;
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() { // from class: 丨IlL1ll1.ILil
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return FragmentedMp4Extractor.IL1Iii();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
            return I1I.IL1Iii(this, uri, map);
        }
    };
    private static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final Format EMSG_FORMAT = new Format.Builder().setSampleMimeType("application/x-emsg").build();

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TrackOutput f25692IL1Iii;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public p209IlL1ll1.IL1Iii f25695Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILL f5323IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f5324IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public boolean f5325Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f5326L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5327iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f5328lLi1LL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final C3766il f25694ILil = new C3766il();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final ParsableByteArray f25691I1I = new ParsableByteArray();

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final ParsableByteArray f5329il = new ParsableByteArray(1);

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final ParsableByteArray f25693ILL = new ParsableByteArray();

        public int I1I() {
            int i = !this.f5325Ll1 ? this.f5323IL.f19281iILLL1[this.f5328lLi1LL] : this.f25694ILil.f33159ILL[this.f5328lLi1LL] ? 1 : 0;
            return m4914iILLL1() != null ? i | 1073741824 : i;
        }

        public void ILL() {
            this.f25694ILil.m15664lLi1LL();
            this.f5328lLi1LL = 0;
            this.f5324IiL = 0;
            this.f5327iILLL1 = 0;
            this.f5326L11I = 0;
            this.f5325Ll1 = false;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public void m4909ILl(DrmInitData drmInitData) {
            TrackEncryptionBox sampleDescriptionEncryptionBox = this.f5323IL.f33145IL1Iii.getSampleDescriptionEncryptionBox(((p209IlL1ll1.IL1Iii) Util.castNonNull(this.f25694ILil.f33158IL1Iii)).f33142IL1Iii);
            this.f25692IL1Iii.format(this.f5323IL.f33145IL1Iii.format.buildUpon().setDrmInitData(drmInitData.copyWithSchemeType(sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.schemeType : null)).build());
        }

        public long Ilil() {
            return !this.f5325Ll1 ? this.f5323IL.f19282lLi1LL[this.f5328lLi1LL] : this.f25694ILil.I1I(this.f5328lLi1LL);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long m4910IL() {
            return !this.f5325Ll1 ? this.f5323IL.f33144I1I[this.f5328lLi1LL] : this.f25694ILil.f19289iILLL1[this.f5324IiL];
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public boolean m4911IiL() {
            this.f5328lLi1LL++;
            if (!this.f5325Ll1) {
                return false;
            }
            int i = this.f5327iILLL1 + 1;
            this.f5327iILLL1 = i;
            int[] iArr = this.f25694ILil.f19286IiL;
            int i2 = this.f5324IiL;
            if (i != iArr[i2]) {
                return true;
            }
            this.f5324IiL = i2 + 1;
            this.f5327iILLL1 = 0;
            return false;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public void m4912Ll1(long j) {
            int i = this.f5328lLi1LL;
            while (true) {
                C3766il c3766il = this.f25694ILil;
                if (i >= c3766il.f19293lLi1LL || c3766il.I1I(i) >= j) {
                    return;
                }
                if (this.f25694ILil.f33159ILL[i]) {
                    this.f5326L11I = i;
                }
                i++;
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public TrackEncryptionBox m4914iILLL1() {
            if (!this.f5325Ll1) {
                return null;
            }
            int i = ((p209IlL1ll1.IL1Iii) Util.castNonNull(this.f25694ILil.f33158IL1Iii)).f33142IL1Iii;
            TrackEncryptionBox sampleDescriptionEncryptionBox = this.f25694ILil.f19284ILl;
            if (sampleDescriptionEncryptionBox == null) {
                sampleDescriptionEncryptionBox = this.f5323IL.f33145IL1Iii.getSampleDescriptionEncryptionBox(i);
            }
            if (sampleDescriptionEncryptionBox == null || !sampleDescriptionEncryptionBox.isEncrypted) {
                return null;
            }
            return sampleDescriptionEncryptionBox;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m4916lLi1LL() {
            return !this.f5325Ll1 ? this.f5323IL.f19279IL[this.f5328lLi1LL] : this.f25694ILil.f19288L11I[this.f5328lLi1LL];
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public void m4917il(ILL ill, p209IlL1ll1.IL1Iii iL1Iii) {
            this.f5323IL = ill;
            this.f25695Ilil = iL1Iii;
            this.f25692IL1Iii.format(ill.f33145IL1Iii.format);
            ILL();
        }

        public ILil(TrackOutput trackOutput, ILL ill, p209IlL1ll1.IL1Iii iL1Iii) {
            this.f25692IL1Iii = trackOutput;
            this.f5323IL = ill;
            this.f25695Ilil = iL1Iii;
            m4917il(ill, iL1Iii);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int m4913L11I(int i, int i2) {
            ParsableByteArray parsableByteArray;
            boolean z;
            int i3;
            TrackEncryptionBox trackEncryptionBoxM4914iILLL1 = m4914iILLL1();
            if (trackEncryptionBoxM4914iILLL1 == null) {
                return 0;
            }
            int length = trackEncryptionBoxM4914iILLL1.perSampleIvSize;
            if (length != 0) {
                parsableByteArray = this.f25694ILil.f33162Lil;
            } else {
                byte[] bArr = (byte[]) Util.castNonNull(trackEncryptionBoxM4914iILLL1.defaultInitializationVector);
                this.f25693ILL.reset(bArr, bArr.length);
                ParsableByteArray parsableByteArray2 = this.f25693ILL;
                length = bArr.length;
                parsableByteArray = parsableByteArray2;
            }
            boolean zM15663iILLL1 = this.f25694ILil.m15663iILLL1(this.f5328lLi1LL);
            if (!zM15663iILLL1 && i2 == 0) {
                z = false;
            } else {
                z = true;
            }
            byte[] data = this.f5329il.getData();
            if (z) {
                i3 = 128;
            } else {
                i3 = 0;
            }
            data[0] = (byte) (i3 | length);
            this.f5329il.setPosition(0);
            this.f25692IL1Iii.sampleData(this.f5329il, 1, 1);
            this.f25692IL1Iii.sampleData(parsableByteArray, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!zM15663iILLL1) {
                this.f25691I1I.reset(8);
                byte[] data2 = this.f25691I1I.getData();
                data2[0] = 0;
                data2[1] = 1;
                data2[2] = (byte) ((i2 >> 8) & 255);
                data2[3] = (byte) (i2 & 255);
                data2[4] = (byte) ((i >> 24) & 255);
                data2[5] = (byte) ((i >> 16) & 255);
                data2[6] = (byte) ((i >> 8) & 255);
                data2[7] = (byte) (i & 255);
                this.f25692IL1Iii.sampleData(this.f25691I1I, 8, 1);
                return length + 9;
            }
            ParsableByteArray parsableByteArray3 = this.f25694ILil.f33162Lil;
            int unsignedShort = parsableByteArray3.readUnsignedShort();
            parsableByteArray3.skipBytes(-2);
            int i4 = (unsignedShort * 6) + 2;
            if (i2 != 0) {
                this.f25691I1I.reset(i4);
                byte[] data3 = this.f25691I1I.getData();
                parsableByteArray3.readBytes(data3, 0, i4);
                int i5 = (((data3[2] & 255) << 8) | (data3[3] & 255)) + i2;
                data3[2] = (byte) ((i5 >> 8) & 255);
                data3[3] = (byte) (i5 & 255);
                parsableByteArray3 = this.f25691I1I;
            }
            this.f25692IL1Iii.sampleData(parsableByteArray3, i4, 1);
            return length + 1 + i4;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public void m4915lIiI() {
            TrackEncryptionBox trackEncryptionBoxM4914iILLL1 = m4914iILLL1();
            if (trackEncryptionBoxM4914iILLL1 != null) {
                ParsableByteArray parsableByteArray = this.f25694ILil.f33162Lil;
                int i = trackEncryptionBoxM4914iILLL1.perSampleIvSize;
                if (i != 0) {
                    parsableByteArray.skipBytes(i);
                }
                if (this.f25694ILil.m15663iILLL1(this.f5328lLi1LL)) {
                    parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort() * 6);
                }
            }
        }
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    private void enterReadingAtomHeaderState() {
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }

    private void initExtraTracks() {
        int i;
        TrackOutput[] trackOutputArr = new TrackOutput[2];
        this.emsgTrackOutputs = trackOutputArr;
        TrackOutput trackOutput = this.additionalEmsgTrackOutput;
        int i2 = 0;
        if (trackOutput != null) {
            trackOutputArr[0] = trackOutput;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = 100;
        if ((this.flags & 4) != 0) {
            trackOutputArr[i] = this.extractorOutput.track(100, 5);
            i3 = 101;
            i++;
        }
        TrackOutput[] trackOutputArr2 = (TrackOutput[]) Util.nullSafeArrayCopy(this.emsgTrackOutputs, i);
        this.emsgTrackOutputs = trackOutputArr2;
        for (TrackOutput trackOutput2 : trackOutputArr2) {
            trackOutput2.format(EMSG_FORMAT);
        }
        this.ceaTrackOutputs = new TrackOutput[this.closedCaptionFormats.size()];
        while (i2 < this.ceaTrackOutputs.length) {
            TrackOutput trackOutputTrack = this.extractorOutput.track(i3, 3);
            trackOutputTrack.format(this.closedCaptionFormats.get(i2));
            this.ceaTrackOutputs[i2] = trackOutputTrack;
            i2++;
            i3++;
        }
    }

    private static void parseSenc(ParsableByteArray parsableByteArray, C3766il c3766il) throws ParserException {
        parseSenc(parsableByteArray, 0, c3766il);
    }

    private static boolean shouldParseContainerAtom(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    private static boolean shouldParseLeafAtom(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783;
    }

    @Nullable
    public Track modifyTrack(@Nullable Track track) {
        return track;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f25689IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f25690ILil;

        public IL1Iii(long j, int i) {
            this.f25689IL1Iii = j;
            this.f25690ILil = i;
        }
    }

    public FragmentedMp4Extractor(int i) {
        this(i, null);
    }

    public static /* synthetic */ Extractor[] IL1Iii() {
        return new Extractor[]{new FragmentedMp4Extractor()};
    }

    private static int checkNonNegative(int i) throws ParserException {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw ParserException.createForMalformedContainer(sb.toString(), null);
    }

    private void onContainerAtomRead(IL1Iii.C0370IL1Iii c0370IL1Iii) throws ParserException {
        int i = c0370IL1Iii.f25696IL1Iii;
        if (i == 1836019574) {
            onMoovContainerAtomRead(c0370IL1Iii);
        } else if (i == 1836019558) {
            onMoofContainerAtomRead(c0370IL1Iii);
        } else {
            if (this.containerAtoms.isEmpty()) {
                return;
            }
            this.containerAtoms.peek().m4918IL(c0370IL1Iii);
        }
    }

    private void onEmsgLeafAtomRead(ParsableByteArray parsableByteArray) {
        String str;
        String str2;
        long jScaleLargeTimestamp;
        long jScaleLargeTimestamp2;
        long unsignedInt;
        long jAdjustSampleTimestamp;
        if (this.emsgTrackOutputs.length == 0) {
            return;
        }
        parsableByteArray.setPosition(8);
        int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
        if (iI1I == 0) {
            str = (String) Assertions.checkNotNull(parsableByteArray.readNullTerminatedString());
            str2 = (String) Assertions.checkNotNull(parsableByteArray.readNullTerminatedString());
            long unsignedInt2 = parsableByteArray.readUnsignedInt();
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(parsableByteArray.readUnsignedInt(), 1000000L, unsignedInt2);
            long j = this.segmentIndexEarliestPresentationTimeUs;
            long j2 = j != -9223372036854775807L ? j + jScaleLargeTimestamp : -9223372036854775807L;
            jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(parsableByteArray.readUnsignedInt(), 1000L, unsignedInt2);
            unsignedInt = parsableByteArray.readUnsignedInt();
            jAdjustSampleTimestamp = j2;
        } else {
            if (iI1I != 1) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Skipping unsupported emsg version: ");
                sb.append(iI1I);
                Log.w(TAG, sb.toString());
                return;
            }
            long unsignedInt3 = parsableByteArray.readUnsignedInt();
            jAdjustSampleTimestamp = Util.scaleLargeTimestamp(parsableByteArray.readUnsignedLongToLong(), 1000000L, unsignedInt3);
            long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(parsableByteArray.readUnsignedInt(), 1000L, unsignedInt3);
            long unsignedInt4 = parsableByteArray.readUnsignedInt();
            str = (String) Assertions.checkNotNull(parsableByteArray.readNullTerminatedString());
            str2 = (String) Assertions.checkNotNull(parsableByteArray.readNullTerminatedString());
            jScaleLargeTimestamp2 = jScaleLargeTimestamp3;
            unsignedInt = unsignedInt4;
            jScaleLargeTimestamp = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[parsableByteArray.bytesLeft()];
        parsableByteArray.readBytes(bArr, 0, parsableByteArray.bytesLeft());
        ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.eventMessageEncoder.encode(new EventMessage(str3, str4, jScaleLargeTimestamp2, unsignedInt, bArr)));
        int iBytesLeft = parsableByteArray2.bytesLeft();
        for (TrackOutput trackOutput : this.emsgTrackOutputs) {
            parsableByteArray2.setPosition(0);
            trackOutput.sampleData(parsableByteArray2, iBytesLeft);
        }
        if (jAdjustSampleTimestamp == -9223372036854775807L) {
            this.pendingMetadataSampleInfos.addLast(new IL1Iii(jScaleLargeTimestamp, iBytesLeft));
            this.pendingMetadataSampleBytes += iBytesLeft;
            return;
        }
        TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
        if (timestampAdjuster != null) {
            jAdjustSampleTimestamp = timestampAdjuster.adjustSampleTimestamp(jAdjustSampleTimestamp);
        }
        long j3 = jAdjustSampleTimestamp;
        for (TrackOutput trackOutput2 : this.emsgTrackOutputs) {
            trackOutput2.sampleMetadata(j3, 1, iBytesLeft, 0, null);
        }
    }

    private void onLeafAtomRead(IL1Iii.ILil iLil, long j) throws ParserException {
        if (!this.containerAtoms.isEmpty()) {
            this.containerAtoms.peek().Ilil(iLil);
            return;
        }
        int i = iLil.f25696IL1Iii;
        if (i != 1936286840) {
            if (i == 1701671783) {
                onEmsgLeafAtomRead(iLil.f25699ILil);
            }
        } else {
            Pair<Long, ChunkIndex> sidx = parseSidx(iLil.f25699ILil, j);
            this.segmentIndexEarliestPresentationTimeUs = ((Long) sidx.first).longValue();
            this.extractorOutput.seekMap((SeekMap) sidx.second);
            this.haveOutputSeekMap = true;
        }
    }

    private void onMoofContainerAtomRead(IL1Iii.C0370IL1Iii c0370IL1Iii) throws ParserException {
        parseMoof(c0370IL1Iii, this.trackBundles, this.sideloadedTrack != null, this.flags, this.scratchBytes);
        DrmInitData drmInitDataFromAtoms = getDrmInitDataFromAtoms(c0370IL1Iii.f25697I1I);
        if (drmInitDataFromAtoms != null) {
            int size = this.trackBundles.size();
            for (int i = 0; i < size; i++) {
                this.trackBundles.valueAt(i).m4909ILl(drmInitDataFromAtoms);
            }
        }
        if (this.pendingSeekTimeUs != -9223372036854775807L) {
            int size2 = this.trackBundles.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.trackBundles.valueAt(i2).m4912Ll1(this.pendingSeekTimeUs);
            }
            this.pendingSeekTimeUs = -9223372036854775807L;
        }
    }

    private void onMoovContainerAtomRead(IL1Iii.C0370IL1Iii c0370IL1Iii) throws ParserException {
        int i = 0;
        Assertions.checkState(this.sideloadedTrack == null, "Unexpected moov box.");
        DrmInitData drmInitDataFromAtoms = getDrmInitDataFromAtoms(c0370IL1Iii.f25697I1I);
        IL1Iii.C0370IL1Iii c0370IL1Iii2 = (IL1Iii.C0370IL1Iii) Assertions.checkNotNull(c0370IL1Iii.m4920lLi1LL(Mp4Box.TYPE_mvex));
        SparseArray<p209IlL1ll1.IL1Iii> sparseArray = new SparseArray<>();
        int size = c0370IL1Iii2.f25697I1I.size();
        long mehd = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            IL1Iii.ILil iLil = (IL1Iii.ILil) c0370IL1Iii2.f25697I1I.get(i2);
            int i3 = iLil.f25696IL1Iii;
            if (i3 == 1953654136) {
                Pair<Integer, p209IlL1ll1.IL1Iii> trex = parseTrex(iLil.f25699ILil);
                sparseArray.put(((Integer) trex.first).intValue(), (p209IlL1ll1.IL1Iii) trex.second);
            } else if (i3 == 1835362404) {
                mehd = parseMehd(iLil.f25699ILil);
            }
        }
        List listM4927LlLLL = com.google.android.exoplayer2.extractor.mp4.ILil.m4927LlLLL(c0370IL1Iii, new GaplessInfoHolder(), mehd, drmInitDataFromAtoms, (this.flags & 16) != 0, false, new L11I() { // from class: 丨IlL1ll1.I1I
            @Override // p016IiL.L11I
            public final Object apply(Object obj) {
                return this.f19277ill.modifyTrack((Track) obj);
            }
        });
        int size2 = listM4927LlLLL.size();
        if (this.trackBundles.size() != 0) {
            Assertions.checkState(this.trackBundles.size() == size2);
            while (i < size2) {
                ILL ill = (ILL) listM4927LlLLL.get(i);
                Track track = ill.f33145IL1Iii;
                this.trackBundles.get(track.id).m4917il(ill, getDefaultSampleValues(sparseArray, track.id));
                i++;
            }
            return;
        }
        while (i < size2) {
            ILL ill2 = (ILL) listM4927LlLLL.get(i);
            Track track2 = ill2.f33145IL1Iii;
            this.trackBundles.put(track2.id, new ILil(this.extractorOutput.track(i, track2.type), ill2, getDefaultSampleValues(sparseArray, track2.id)));
            this.durationUs = Math.max(this.durationUs, track2.durationUs);
            i++;
        }
        this.extractorOutput.endTracks();
    }

    private void outputPendingMetadataSamples(long j) {
        while (!this.pendingMetadataSampleInfos.isEmpty()) {
            IL1Iii iL1IiiRemoveFirst = this.pendingMetadataSampleInfos.removeFirst();
            this.pendingMetadataSampleBytes -= iL1IiiRemoveFirst.f25690ILil;
            long jAdjustSampleTimestamp = iL1IiiRemoveFirst.f25689IL1Iii + j;
            TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
            if (timestampAdjuster != null) {
                jAdjustSampleTimestamp = timestampAdjuster.adjustSampleTimestamp(jAdjustSampleTimestamp);
            }
            long j2 = jAdjustSampleTimestamp;
            for (TrackOutput trackOutput : this.emsgTrackOutputs) {
                trackOutput.sampleMetadata(j2, 1, iL1IiiRemoveFirst.f25690ILil, this.pendingMetadataSampleBytes, null);
            }
        }
    }

    private static long parseMehd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        return com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt()) == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
    }

    private static void parseMoof(IL1Iii.C0370IL1Iii c0370IL1Iii, SparseArray<ILil> sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        int size = c0370IL1Iii.f5330IL.size();
        for (int i2 = 0; i2 < size; i2++) {
            IL1Iii.C0370IL1Iii c0370IL1Iii2 = (IL1Iii.C0370IL1Iii) c0370IL1Iii.f5330IL.get(i2);
            if (c0370IL1Iii2.f25696IL1Iii == 1953653094) {
                parseTraf(c0370IL1Iii2, sparseArray, z, i, bArr);
            }
        }
    }

    private static void parseSaio(ParsableByteArray parsableByteArray, C3766il c3766il) throws ParserException {
        parsableByteArray.setPosition(8);
        int i = parsableByteArray.readInt();
        if ((com.google.android.exoplayer2.extractor.mp4.IL1Iii.ILil(i) & 1) == 1) {
            parsableByteArray.skipBytes(8);
        }
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (unsignedIntToInt == 1) {
            c3766il.f19285IL += com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(i) == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
        } else {
            StringBuilder sb = new StringBuilder(40);
            sb.append("Unexpected saio entry count: ");
            sb.append(unsignedIntToInt);
            throw ParserException.createForMalformedContainer(sb.toString(), null);
        }
    }

    private static void parseSaiz(TrackEncryptionBox trackEncryptionBox, ParsableByteArray parsableByteArray, C3766il c3766il) throws ParserException {
        int i;
        int i2 = trackEncryptionBox.perSampleIvSize;
        parsableByteArray.setPosition(8);
        if ((com.google.android.exoplayer2.extractor.mp4.IL1Iii.ILil(parsableByteArray.readInt()) & 1) == 1) {
            parsableByteArray.skipBytes(8);
        }
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        int i3 = c3766il.f19293lLi1LL;
        if (unsignedIntToInt > i3) {
            StringBuilder sb = new StringBuilder(78);
            sb.append("Saiz sample count ");
            sb.append(unsignedIntToInt);
            sb.append(" is greater than fragment sample count");
            sb.append(i3);
            throw ParserException.createForMalformedContainer(sb.toString(), null);
        }
        if (unsignedByte == 0) {
            boolean[] zArr = c3766il.f19290lIiI;
            i = 0;
            for (int i4 = 0; i4 < unsignedIntToInt; i4++) {
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                i += unsignedByte2;
                zArr[i4] = unsignedByte2 > i2;
            }
        } else {
            i = unsignedByte * unsignedIntToInt;
            Arrays.fill(c3766il.f19290lIiI, 0, unsignedIntToInt, unsignedByte > i2);
        }
        Arrays.fill(c3766il.f19290lIiI, unsignedIntToInt, c3766il.f19293lLi1LL, false);
        if (i > 0) {
            c3766il.m15662IL(i);
        }
    }

    private static void parseSampleGroups(IL1Iii.C0370IL1Iii c0370IL1Iii, @Nullable String str, C3766il c3766il) throws ParserException {
        byte[] bArr = null;
        ParsableByteArray parsableByteArray = null;
        ParsableByteArray parsableByteArray2 = null;
        for (int i = 0; i < c0370IL1Iii.f25697I1I.size(); i++) {
            IL1Iii.ILil iLil = (IL1Iii.ILil) c0370IL1Iii.f25697I1I.get(i);
            ParsableByteArray parsableByteArray3 = iLil.f25699ILil;
            int i2 = iLil.f25696IL1Iii;
            if (i2 == 1935828848) {
                parsableByteArray3.setPosition(12);
                if (parsableByteArray3.readInt() == SAMPLE_GROUP_TYPE_seig) {
                    parsableByteArray = parsableByteArray3;
                }
            } else if (i2 == 1936158820) {
                parsableByteArray3.setPosition(12);
                if (parsableByteArray3.readInt() == SAMPLE_GROUP_TYPE_seig) {
                    parsableByteArray2 = parsableByteArray3;
                }
            }
        }
        if (parsableByteArray == null || parsableByteArray2 == null) {
            return;
        }
        parsableByteArray.setPosition(8);
        int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
        parsableByteArray.skipBytes(4);
        if (iI1I == 1) {
            parsableByteArray.skipBytes(4);
        }
        if (parsableByteArray.readInt() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        parsableByteArray2.setPosition(8);
        int iI1I2 = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray2.readInt());
        parsableByteArray2.skipBytes(4);
        if (iI1I2 == 1) {
            if (parsableByteArray2.readUnsignedInt() == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (iI1I2 >= 2) {
            parsableByteArray2.skipBytes(4);
        }
        if (parsableByteArray2.readUnsignedInt() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        parsableByteArray2.skipBytes(1);
        int unsignedByte = parsableByteArray2.readUnsignedByte();
        int i3 = (unsignedByte & 240) >> 4;
        int i4 = unsignedByte & 15;
        boolean z = parsableByteArray2.readUnsignedByte() == 1;
        if (z) {
            int unsignedByte2 = parsableByteArray2.readUnsignedByte();
            byte[] bArr2 = new byte[16];
            parsableByteArray2.readBytes(bArr2, 0, 16);
            if (unsignedByte2 == 0) {
                int unsignedByte3 = parsableByteArray2.readUnsignedByte();
                bArr = new byte[unsignedByte3];
                parsableByteArray2.readBytes(bArr, 0, unsignedByte3);
            }
            c3766il.f19287Ll1 = true;
            c3766il.f19284ILl = new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i3, i4, bArr);
        }
    }

    private static void parseSenc(ParsableByteArray parsableByteArray, int i, C3766il c3766il) throws ParserException {
        parsableByteArray.setPosition(i + 8);
        int iILil = com.google.android.exoplayer2.extractor.mp4.IL1Iii.ILil(parsableByteArray.readInt());
        if ((iILil & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iILil & 2) != 0;
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (unsignedIntToInt == 0) {
            Arrays.fill(c3766il.f19290lIiI, 0, c3766il.f19293lLi1LL, false);
            return;
        }
        int i2 = c3766il.f19293lLi1LL;
        if (unsignedIntToInt == i2) {
            Arrays.fill(c3766il.f19290lIiI, 0, unsignedIntToInt, z);
            c3766il.m15662IL(parsableByteArray.bytesLeft());
            c3766il.ILil(parsableByteArray);
        } else {
            StringBuilder sb = new StringBuilder(80);
            sb.append("Senc sample count ");
            sb.append(unsignedIntToInt);
            sb.append(" is different from fragment sample count");
            sb.append(i2);
            throw ParserException.createForMalformedContainer(sb.toString(), null);
        }
    }

    private static Pair<Long, ChunkIndex> parseSidx(ParsableByteArray parsableByteArray, long j) throws ParserException {
        long unsignedLongToLong;
        long unsignedLongToLong2;
        parsableByteArray.setPosition(8);
        int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
        parsableByteArray.skipBytes(4);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        if (iI1I == 0) {
            unsignedLongToLong = parsableByteArray.readUnsignedInt();
            unsignedLongToLong2 = parsableByteArray.readUnsignedInt();
        } else {
            unsignedLongToLong = parsableByteArray.readUnsignedLongToLong();
            unsignedLongToLong2 = parsableByteArray.readUnsignedLongToLong();
        }
        long j2 = j + unsignedLongToLong2;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(unsignedLongToLong, 1000000L, unsignedInt);
        parsableByteArray.skipBytes(2);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int[] iArr = new int[unsignedShort];
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        long[] jArr3 = new long[unsignedShort];
        long j3 = j2;
        long jScaleLargeTimestamp2 = jScaleLargeTimestamp;
        int i = 0;
        while (i < unsignedShort) {
            int i2 = parsableByteArray.readInt();
            if ((Integer.MIN_VALUE & i2) != 0) {
                throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long unsignedInt2 = parsableByteArray.readUnsignedInt();
            iArr[i] = i2 & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = jScaleLargeTimestamp2;
            unsignedLongToLong += unsignedInt2;
            long[] jArr4 = jArr3;
            jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(unsignedLongToLong, 1000000L, unsignedInt);
            jArr2[i] = jScaleLargeTimestamp2 - jArr4[i];
            parsableByteArray.skipBytes(4);
            j3 += (long) iArr[i];
            i++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jScaleLargeTimestamp), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    private static long parseTfdt(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        return com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt()) == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
    }

    @Nullable
    private static ILil parseTfhd(ParsableByteArray parsableByteArray, SparseArray<ILil> sparseArray, boolean z) {
        parsableByteArray.setPosition(8);
        int iILil = com.google.android.exoplayer2.extractor.mp4.IL1Iii.ILil(parsableByteArray.readInt());
        ILil iLilValueAt = z ? sparseArray.valueAt(0) : sparseArray.get(parsableByteArray.readInt());
        if (iLilValueAt == null) {
            return null;
        }
        if ((iILil & 1) != 0) {
            long unsignedLongToLong = parsableByteArray.readUnsignedLongToLong();
            C3766il c3766il = iLilValueAt.f25694ILil;
            c3766il.f33157I1I = unsignedLongToLong;
            c3766il.f19285IL = unsignedLongToLong;
        }
        p209IlL1ll1.IL1Iii iL1Iii = iLilValueAt.f25695Ilil;
        iLilValueAt.f25694ILil.f33158IL1Iii = new p209IlL1ll1.IL1Iii((iILil & 2) != 0 ? parsableByteArray.readInt() - 1 : iL1Iii.f33142IL1Iii, (iILil & 8) != 0 ? parsableByteArray.readInt() : iL1Iii.f33143ILil, (iILil & 16) != 0 ? parsableByteArray.readInt() : iL1Iii.f33141I1I, (iILil & 32) != 0 ? parsableByteArray.readInt() : iL1Iii.f19278IL);
        return iLilValueAt;
    }

    private static Pair<Integer, p209IlL1ll1.IL1Iii> parseTrex(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(12);
        return Pair.create(Integer.valueOf(parsableByteArray.readInt()), new p209IlL1ll1.IL1Iii(parsableByteArray.readInt() - 1, parsableByteArray.readInt(), parsableByteArray.readInt(), parsableByteArray.readInt()));
    }

    private static int parseTrun(ILil iLil, int i, int i2, ParsableByteArray parsableByteArray, int i3) throws ParserException {
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        parsableByteArray.setPosition(8);
        int iILil = com.google.android.exoplayer2.extractor.mp4.IL1Iii.ILil(parsableByteArray.readInt());
        Track track = iLil.f5323IL.f33145IL1Iii;
        C3766il c3766il = iLil.f25694ILil;
        p209IlL1ll1.IL1Iii iL1Iii = (p209IlL1ll1.IL1Iii) Util.castNonNull(c3766il.f33158IL1Iii);
        c3766il.f19286IiL[i] = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = c3766il.f19289iILLL1;
        long j = c3766il.f33157I1I;
        jArr[i] = j;
        if ((iILil & 1) != 0) {
            jArr[i] = j + ((long) parsableByteArray.readInt());
        }
        boolean z2 = (iILil & 4) != 0;
        int i11 = iL1Iii.f19278IL;
        if (z2) {
            i11 = parsableByteArray.readInt();
        }
        boolean z3 = (iILil & 256) != 0;
        boolean z4 = (iILil & 512) != 0;
        boolean z5 = (iILil & 1024) != 0;
        boolean z6 = (iILil & 2048) != 0;
        long[] jArr2 = track.editListDurations;
        long j2 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j2 = ((long[]) Util.castNonNull(track.editListMediaTimes))[0];
        }
        int[] iArr = c3766il.f19288L11I;
        long[] jArr3 = c3766il.f19294il;
        boolean[] zArr = c3766il.f33159ILL;
        boolean z7 = z6;
        boolean z8 = track.type == 2 && (i2 & 1) != 0;
        int i12 = i3 + c3766il.f19286IiL[i];
        boolean z9 = z2;
        long j3 = track.timescale;
        long j4 = c3766il.f19292llL1ii;
        int i13 = i3;
        while (i13 < i12) {
            if (z3) {
                i4 = parsableByteArray.readInt();
                z = z8;
            } else {
                z = z8;
                i4 = iL1Iii.f33143ILil;
            }
            int iCheckNonNegative = checkNonNegative(i4);
            if (z4) {
                i6 = parsableByteArray.readInt();
                i5 = i12;
            } else {
                i5 = i12;
                i6 = iL1Iii.f33141I1I;
            }
            int iCheckNonNegative2 = checkNonNegative(i6);
            if (z5) {
                i7 = iCheckNonNegative2;
                i8 = parsableByteArray.readInt();
            } else if (i13 == 0 && z9) {
                i7 = iCheckNonNegative2;
                i8 = i11;
            } else {
                i7 = iCheckNonNegative2;
                i8 = iL1Iii.f19278IL;
            }
            if (z7) {
                i9 = i8;
                i10 = parsableByteArray.readInt();
            } else {
                i9 = i8;
                i10 = 0;
            }
            int i14 = i13;
            long jScaleLargeTimestamp = Util.scaleLargeTimestamp((((long) i10) + j4) - j2, 1000000L, j3);
            jArr3[i14] = jScaleLargeTimestamp;
            if (!c3766il.f19291lIlii) {
                jArr3[i14] = jScaleLargeTimestamp + iLil.f5323IL.f19280IiL;
            }
            iArr[i14] = i7;
            zArr[i14] = ((i9 >> 16) & 1) == 0 && (!z || i14 == 0);
            j4 += (long) iCheckNonNegative;
            i13 = i14 + 1;
            i12 = i5;
            z8 = z;
        }
        int i15 = i12;
        c3766il.f19292llL1ii = j4;
        return i15;
    }

    private static void parseTruns(IL1Iii.C0370IL1Iii c0370IL1Iii, ILil iLil, int i) throws ParserException {
        List list = c0370IL1Iii.f25697I1I;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            IL1Iii.ILil iLil2 = (IL1Iii.ILil) list.get(i4);
            if (iLil2.f25696IL1Iii == 1953658222) {
                ParsableByteArray parsableByteArray = iLil2.f25699ILil;
                parsableByteArray.setPosition(12);
                int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
                if (unsignedIntToInt > 0) {
                    i3 += unsignedIntToInt;
                    i2++;
                }
            }
        }
        iLil.f5324IiL = 0;
        iLil.f5327iILLL1 = 0;
        iLil.f5328lLi1LL = 0;
        iLil.f25694ILil.Ilil(i2, i3);
        int i5 = 0;
        int trun = 0;
        for (int i6 = 0; i6 < size; i6++) {
            IL1Iii.ILil iLil3 = (IL1Iii.ILil) list.get(i6);
            if (iLil3.f25696IL1Iii == 1953658222) {
                trun = parseTrun(iLil, i5, i, iLil3.f25699ILil, trun);
                i5++;
            }
        }
    }

    private static void parseUuid(ParsableByteArray parsableByteArray, C3766il c3766il, byte[] bArr) throws ParserException {
        parsableByteArray.setPosition(8);
        parsableByteArray.readBytes(bArr, 0, 16);
        if (Arrays.equals(bArr, PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE)) {
            parseSenc(parsableByteArray, 16, c3766il);
        }
    }

    private void processAtomEnded(long j) throws ParserException {
        while (!this.containerAtoms.isEmpty() && this.containerAtoms.peek().f25698ILil == j) {
            onContainerAtomRead(this.containerAtoms.pop());
        }
        enterReadingAtomHeaderState();
    }

    private boolean readAtomHeader(ExtractorInput extractorInput) throws IOException {
        if (this.atomHeaderBytesRead == 0) {
            if (!extractorInput.readFully(this.atomHeader.getData(), 0, 8, true)) {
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
            if (length == -1 && !this.containerAtoms.isEmpty()) {
                length = this.containerAtoms.peek().f25698ILil;
            }
            if (length != -1) {
                this.atomSize = (length - extractorInput.getPosition()) + ((long) this.atomHeaderBytesRead);
            }
        }
        if (this.atomSize < this.atomHeaderBytesRead) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        long position = extractorInput.getPosition() - ((long) this.atomHeaderBytesRead);
        int i = this.atomType;
        if ((i == 1836019558 || i == 1835295092) && !this.haveOutputSeekMap) {
            this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs, position));
            this.haveOutputSeekMap = true;
        }
        if (this.atomType == 1836019558) {
            int size = this.trackBundles.size();
            for (int i2 = 0; i2 < size; i2++) {
                C3766il c3766il = this.trackBundles.valueAt(i2).f25694ILil;
                c3766il.f33160ILil = position;
                c3766il.f19285IL = position;
                c3766il.f33157I1I = position;
            }
        }
        int i3 = this.atomType;
        if (i3 == 1835295092) {
            this.currentTrackBundle = null;
            this.endOfMdatPosition = position + this.atomSize;
            this.parserState = 2;
            return true;
        }
        if (shouldParseContainerAtom(i3)) {
            long position2 = (extractorInput.getPosition() + this.atomSize) - 8;
            this.containerAtoms.push(new IL1Iii.C0370IL1Iii(this.atomType, position2));
            if (this.atomSize == this.atomHeaderBytesRead) {
                processAtomEnded(position2);
            } else {
                enterReadingAtomHeaderState();
            }
        } else if (shouldParseLeafAtom(this.atomType)) {
            if (this.atomHeaderBytesRead != 8) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            long j2 = this.atomSize;
            if (j2 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) j2);
            System.arraycopy(this.atomHeader.getData(), 0, parsableByteArray.getData(), 0, 8);
            this.atomData = parsableByteArray;
            this.parserState = 1;
        } else {
            if (this.atomSize > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.atomData = null;
            this.parserState = 1;
        }
        return true;
    }

    private void readAtomPayload(ExtractorInput extractorInput) throws IOException {
        int i = ((int) this.atomSize) - this.atomHeaderBytesRead;
        ParsableByteArray parsableByteArray = this.atomData;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.getData(), 8, i);
            onLeafAtomRead(new IL1Iii.ILil(this.atomType, parsableByteArray), extractorInput.getPosition());
        } else {
            extractorInput.skipFully(i);
        }
        processAtomEnded(extractorInput.getPosition());
    }

    private void readEncryptionData(ExtractorInput extractorInput) throws IOException {
        int size = this.trackBundles.size();
        long j = Long.MAX_VALUE;
        ILil iLilValueAt = null;
        for (int i = 0; i < size; i++) {
            C3766il c3766il = this.trackBundles.valueAt(i).f25694ILil;
            if (c3766il.f33163LlLI1) {
                long j2 = c3766il.f19285IL;
                if (j2 < j) {
                    iLilValueAt = this.trackBundles.valueAt(i);
                    j = j2;
                }
            }
        }
        if (iLilValueAt == null) {
            this.parserState = 3;
            return;
        }
        int position = (int) (j - extractorInput.getPosition());
        if (position < 0) {
            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        extractorInput.skipFully(position);
        iLilValueAt.f25694ILil.IL1Iii(extractorInput);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean readSample(ExtractorInput extractorInput) throws IOException {
        boolean z;
        int i;
        int iSampleData;
        ILil nextTrackBundle = this.currentTrackBundle;
        Throwable th = null;
        if (nextTrackBundle == null) {
            nextTrackBundle = getNextTrackBundle(this.trackBundles);
            if (nextTrackBundle == null) {
                int position = (int) (this.endOfMdatPosition - extractorInput.getPosition());
                if (position < 0) {
                    throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                }
                extractorInput.skipFully(position);
                enterReadingAtomHeaderState();
                return false;
            }
            int iM4910IL = (int) (nextTrackBundle.m4910IL() - extractorInput.getPosition());
            if (iM4910IL < 0) {
                Log.w(TAG, "Ignoring negative offset to sample data.");
                iM4910IL = 0;
            }
            extractorInput.skipFully(iM4910IL);
            this.currentTrackBundle = nextTrackBundle;
        }
        int i2 = 4;
        int i3 = 1;
        if (this.parserState == 3) {
            int iM4916lLi1LL = nextTrackBundle.m4916lLi1LL();
            this.sampleSize = iM4916lLi1LL;
            if (nextTrackBundle.f5328lLi1LL < nextTrackBundle.f5326L11I) {
                extractorInput.skipFully(iM4916lLi1LL);
                nextTrackBundle.m4915lIiI();
                if (!nextTrackBundle.m4911IiL()) {
                    this.currentTrackBundle = null;
                }
                this.parserState = 3;
                return true;
            }
            if (nextTrackBundle.f5323IL.f33145IL1Iii.sampleTransformation == 1) {
                this.sampleSize = iM4916lLi1LL - 8;
                extractorInput.skipFully(8);
            }
            if ("audio/ac4".equals(nextTrackBundle.f5323IL.f33145IL1Iii.format.sampleMimeType)) {
                this.sampleBytesWritten = nextTrackBundle.m4913L11I(this.sampleSize, 7);
                Ac4Util.getAc4SampleHeader(this.sampleSize, this.scratch);
                nextTrackBundle.f25692IL1Iii.sampleData(this.scratch, 7);
                this.sampleBytesWritten += 7;
            } else {
                this.sampleBytesWritten = nextTrackBundle.m4913L11I(this.sampleSize, 0);
            }
            this.sampleSize += this.sampleBytesWritten;
            this.parserState = 4;
            this.sampleCurrentNalBytesRemaining = 0;
        }
        Track track = nextTrackBundle.f5323IL.f33145IL1Iii;
        TrackOutput trackOutput = nextTrackBundle.f25692IL1Iii;
        long jIlil = nextTrackBundle.Ilil();
        TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
        if (timestampAdjuster != null) {
            jIlil = timestampAdjuster.adjustSampleTimestamp(jIlil);
        }
        if (track.nalUnitLengthFieldLength == 0) {
            z = 1;
            while (true) {
                int i4 = this.sampleBytesWritten;
                int i5 = this.sampleSize;
                if (i4 >= i5) {
                    break;
                }
                this.sampleBytesWritten += trackOutput.sampleData((DataReader) extractorInput, i5 - i4, false);
            }
        } else {
            byte[] data = this.nalPrefix.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i6 = track.nalUnitLengthFieldLength;
            int i7 = i6 + 1;
            int i8 = 4 - i6;
            while (this.sampleBytesWritten < this.sampleSize) {
                int i9 = this.sampleCurrentNalBytesRemaining;
                if (i9 == 0) {
                    extractorInput.readFully(data, i8, i7);
                    this.nalPrefix.setPosition(0);
                    int i10 = this.nalPrefix.readInt();
                    if (i10 < i3) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", th);
                    }
                    this.sampleCurrentNalBytesRemaining = i10 - 1;
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, i2);
                    trackOutput.sampleData(this.nalPrefix, i3);
                    this.processSeiNalUnitPayload = (this.ceaTrackOutputs.length <= 0 || !NalUnitUtil.isNalUnitSei(track.format.sampleMimeType, data[i2])) ? 0 : i3;
                    this.sampleBytesWritten += 5;
                    this.sampleSize += i8;
                } else {
                    if (this.processSeiNalUnitPayload) {
                        this.nalBuffer.reset(i9);
                        extractorInput.readFully(this.nalBuffer.getData(), 0, this.sampleCurrentNalBytesRemaining);
                        trackOutput.sampleData(this.nalBuffer, this.sampleCurrentNalBytesRemaining);
                        iSampleData = this.sampleCurrentNalBytesRemaining;
                        int iUnescapeStream = NalUnitUtil.unescapeStream(this.nalBuffer.getData(), this.nalBuffer.limit());
                        i = i3;
                        this.nalBuffer.setPosition("video/hevc".equals(track.format.sampleMimeType) ? 1 : 0);
                        this.nalBuffer.setLimit(iUnescapeStream);
                        CeaUtil.consume(jIlil, this.nalBuffer, this.ceaTrackOutputs);
                    } else {
                        i = i3;
                        iSampleData = trackOutput.sampleData((DataReader) extractorInput, i9, false);
                    }
                    this.sampleBytesWritten += iSampleData;
                    this.sampleCurrentNalBytesRemaining -= iSampleData;
                    i3 = i;
                    th = null;
                    i2 = 4;
                }
            }
            z = i3;
        }
        int iI1I = nextTrackBundle.I1I();
        TrackEncryptionBox trackEncryptionBoxM4914iILLL1 = nextTrackBundle.m4914iILLL1();
        trackOutput.sampleMetadata(jIlil, iI1I, this.sampleSize, 0, trackEncryptionBoxM4914iILLL1 != null ? trackEncryptionBoxM4914iILLL1.cryptoData : null);
        outputPendingMetadataSamples(jIlil);
        if (!nextTrackBundle.m4911IiL()) {
            this.currentTrackBundle = null;
        }
        this.parserState = 3;
        return z;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        enterReadingAtomHeaderState();
        initExtraTracks();
        Track track = this.sideloadedTrack;
        if (track != null) {
            this.trackBundles.put(0, new ILil(extractorOutput.track(0, track.type), new ILL(this.sideloadedTrack, new long[0], new int[0], 0, new long[0], new int[0], 0L), new p209IlL1ll1.IL1Iii(0, 0, 0, 0)));
            this.extractorOutput.endTracks();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        while (true) {
            int i = this.parserState;
            if (i != 0) {
                if (i == 1) {
                    readAtomPayload(extractorInput);
                } else if (i == 2) {
                    readEncryptionData(extractorInput);
                } else if (readSample(extractorInput)) {
                    return 0;
                }
            } else if (!readAtomHeader(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        int size = this.trackBundles.size();
        for (int i = 0; i < size; i++) {
            this.trackBundles.valueAt(i).ILL();
        }
        this.pendingMetadataSampleInfos.clear();
        this.pendingMetadataSampleBytes = 0;
        this.pendingSeekTimeUs = j2;
        this.containerAtoms.clear();
        enterReadingAtomHeaderState();
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster) {
        this(i, timestampAdjuster, null, Collections.EMPTY_LIST);
    }

    private p209IlL1ll1.IL1Iii getDefaultSampleValues(SparseArray<p209IlL1ll1.IL1Iii> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (p209IlL1ll1.IL1Iii) Assertions.checkNotNull(sparseArray.get(i));
    }

    @Nullable
    private static DrmInitData getDrmInitDataFromAtoms(List<IL1Iii.ILil> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            IL1Iii.ILil iLil = list.get(i);
            if (iLil.f25696IL1Iii == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] data = iLil.f25699ILil.getData();
                UUID uuid = PsshAtomUtil.parseUuid(data);
                if (uuid == null) {
                    Log.w(TAG, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuid, "video/mp4", data));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    @Nullable
    private static ILil getNextTrackBundle(SparseArray<ILil> sparseArray) {
        int size = sparseArray.size();
        ILil iLil = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            ILil iLilValueAt = sparseArray.valueAt(i);
            if ((iLilValueAt.f5325Ll1 || iLilValueAt.f5328lLi1LL != iLilValueAt.f5323IL.f33146ILil) && (!iLilValueAt.f5325Ll1 || iLilValueAt.f5324IiL != iLilValueAt.f25694ILil.f33161Ilil)) {
                long jM4910IL = iLilValueAt.m4910IL();
                if (jM4910IL < j) {
                    iLil = iLilValueAt;
                    j = jM4910IL;
                }
            }
        }
        return iLil;
    }

    private static void parseTraf(IL1Iii.C0370IL1Iii c0370IL1Iii, SparseArray<ILil> sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        String str;
        ILil tfhd = parseTfhd(((IL1Iii.ILil) Assertions.checkNotNull(c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_tfhd))).f25699ILil, sparseArray, z);
        if (tfhd != null) {
            C3766il c3766il = tfhd.f25694ILil;
            long j = c3766il.f19292llL1ii;
            boolean z2 = c3766il.f19291lIlii;
            tfhd.ILL();
            tfhd.f5325Ll1 = true;
            IL1Iii.ILil iLilM4919iILLL1 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_tfdt);
            if (iLilM4919iILLL1 != null && (i & 2) == 0) {
                c3766il.f19292llL1ii = parseTfdt(iLilM4919iILLL1.f25699ILil);
                c3766il.f19291lIlii = true;
            } else {
                c3766il.f19292llL1ii = j;
                c3766il.f19291lIlii = z2;
            }
            parseTruns(c0370IL1Iii, tfhd, i);
            TrackEncryptionBox sampleDescriptionEncryptionBox = tfhd.f5323IL.f33145IL1Iii.getSampleDescriptionEncryptionBox(((p209IlL1ll1.IL1Iii) Assertions.checkNotNull(c3766il.f33158IL1Iii)).f33142IL1Iii);
            IL1Iii.ILil iLilM4919iILLL12 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_saiz);
            if (iLilM4919iILLL12 != null) {
                parseSaiz((TrackEncryptionBox) Assertions.checkNotNull(sampleDescriptionEncryptionBox), iLilM4919iILLL12.f25699ILil, c3766il);
            }
            IL1Iii.ILil iLilM4919iILLL13 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_saio);
            if (iLilM4919iILLL13 != null) {
                parseSaio(iLilM4919iILLL13.f25699ILil, c3766il);
            }
            IL1Iii.ILil iLilM4919iILLL14 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_senc);
            if (iLilM4919iILLL14 != null) {
                parseSenc(iLilM4919iILLL14.f25699ILil, c3766il);
            }
            if (sampleDescriptionEncryptionBox != null) {
                str = sampleDescriptionEncryptionBox.schemeType;
            } else {
                str = null;
            }
            parseSampleGroups(c0370IL1Iii, str, c3766il);
            int size = c0370IL1Iii.f25697I1I.size();
            for (int i2 = 0; i2 < size; i2++) {
                IL1Iii.ILil iLil = (IL1Iii.ILil) c0370IL1Iii.f25697I1I.get(i2);
                if (iLil.f25696IL1Iii == 1970628964) {
                    parseUuid(iLil.f25699ILil, c3766il, bArr);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) throws IOException {
        return p209IlL1ll1.L11I.ILil(extractorInput);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track) {
        this(i, timestampAdjuster, track, Collections.EMPTY_LIST);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track, List<Format> list) {
        this(i, timestampAdjuster, track, list, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track, List<Format> list, @Nullable TrackOutput trackOutput) {
        this.flags = i;
        this.timestampAdjuster = timestampAdjuster;
        this.sideloadedTrack = track;
        this.closedCaptionFormats = Collections.unmodifiableList(list);
        this.additionalEmsgTrackOutput = trackOutput;
        this.eventMessageEncoder = new EventMessageEncoder();
        this.atomHeader = new ParsableByteArray(16);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalPrefix = new ParsableByteArray(5);
        this.nalBuffer = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.scratchBytes = bArr;
        this.scratch = new ParsableByteArray(bArr);
        this.containerAtoms = new ArrayDeque<>();
        this.pendingMetadataSampleInfos = new ArrayDeque<>();
        this.trackBundles = new SparseArray<>();
        this.durationUs = -9223372036854775807L;
        this.pendingSeekTimeUs = -9223372036854775807L;
        this.segmentIndexEarliestPresentationTimeUs = -9223372036854775807L;
        this.extractorOutput = ExtractorOutput.PLACEHOLDER;
        this.emsgTrackOutputs = new TrackOutput[0];
        this.ceaTrackOutputs = new TrackOutput[0];
    }
}
