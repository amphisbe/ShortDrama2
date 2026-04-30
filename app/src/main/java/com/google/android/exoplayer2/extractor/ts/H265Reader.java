package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class H265Reader implements ElementaryStreamReader {
    private static final int AUD_NUT = 35;
    private static final int BLA_W_LP = 16;
    private static final int CRA_NUT = 21;
    private static final int PPS_NUT = 34;
    private static final int PREFIX_SEI_NUT = 39;
    private static final int RASL_R = 9;
    private static final int SPS_NUT = 33;
    private static final int SUFFIX_SEI_NUT = 40;
    private static final String TAG = "H265Reader";
    private static final int VPS_NUT = 32;
    private String formatId;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private IL1Iii sampleReader;
    private final SeiReader seiReader;
    private long totalBytesWritten;
    private final boolean[] prefixFlags = new boolean[3];
    private final IL vps = new IL(32, 128);
    private final IL sps = new IL(33, 128);
    private final IL pps = new IL(34, 128);
    private final IL prefixSei = new IL(39, 128);
    private final IL suffixSei = new IL(40, 128);
    private long pesTimeUs = -9223372036854775807L;
    private final ParsableByteArray seiWrapper = new ParsableByteArray();

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f25751I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TrackOutput f25752IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public long f25753ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public long f25754ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f25755Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5366IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public boolean f5367IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public long f5368Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean f5369L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f5370iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public boolean f5371lIiI;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f5372lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public boolean f5373il;

        public static boolean I1I(int i) {
            return i < 32 || i == 40;
        }

        public static boolean ILil(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m4946iILLL1(long j, int i, int i2, long j2, boolean z) {
            this.f5370iILLL1 = false;
            this.f5367IiL = false;
            this.f25755Ilil = j2;
            this.f5366IL = 0;
            this.f25754ILil = j;
            if (!I1I(i2)) {
                if (this.f5369L11I && !this.f5373il) {
                    if (z) {
                        m4945IL(i);
                    }
                    this.f5369L11I = false;
                }
                if (ILil(i2)) {
                    this.f5367IiL = !this.f5373il;
                    this.f5373il = true;
                }
            }
            boolean z2 = i2 >= 16 && i2 <= 21;
            this.f25751I1I = z2;
            this.f5372lLi1LL = z2 || i2 <= 9;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m4947lLi1LL() {
            this.f5372lLi1LL = false;
            this.f5370iILLL1 = false;
            this.f5367IiL = false;
            this.f5369L11I = false;
            this.f5373il = false;
        }

        public void IL1Iii(long j, int i, boolean z) {
            if (this.f5373il && this.f5370iILLL1) {
                this.f5371lIiI = this.f25751I1I;
                this.f5373il = false;
            } else if (this.f5367IiL || this.f5370iILLL1) {
                if (z && this.f5369L11I) {
                    m4945IL(i + ((int) (j - this.f25754ILil)));
                }
                this.f25753ILL = this.f25754ILil;
                this.f5368Ll1 = this.f25755Ilil;
                this.f5371lIiI = this.f25751I1I;
                this.f5369L11I = true;
            }
        }

        public void Ilil(byte[] bArr, int i, int i2) {
            if (this.f5372lLi1LL) {
                int i3 = this.f5366IL;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.f5366IL = i3 + (i2 - i);
                } else {
                    this.f5370iILLL1 = (bArr[i4] & 128) != 0;
                    this.f5372lLi1LL = false;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m4945IL(int i) {
            long j = this.f5368Ll1;
            if (j == -9223372036854775807L) {
                return;
            }
            boolean z = this.f5371lIiI;
            this.f25752IL1Iii.sampleMetadata(j, z ? 1 : 0, (int) (this.f25754ILil - this.f25753ILL), i, null);
        }

        public IL1Iii(TrackOutput trackOutput) {
            this.f25752IL1Iii = trackOutput;
        }
    }

    private static void skipScalingList(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (parsableNalUnitBitArray.readBit()) {
                    int iMin = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                    }
                    for (int i4 = 0; i4 < iMin; i4++) {
                        parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                    }
                } else {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    private void assertTracksCreated() {
        Assertions.checkStateNotNull(this.output);
        Util.castNonNull(this.sampleReader);
    }

    private void endNalUnit(long j, int i, int i2, long j2) {
        this.sampleReader.IL1Iii(j, i, this.hasOutputFormat);
        if (!this.hasOutputFormat) {
            this.vps.ILil(i2);
            this.sps.ILil(i2);
            this.pps.ILil(i2);
            if (this.vps.I1I() && this.sps.I1I() && this.pps.I1I()) {
                this.output.format(parseMediaFormat(this.formatId, this.vps, this.sps, this.pps));
                this.hasOutputFormat = true;
            }
        }
        if (this.prefixSei.ILil(i2)) {
            IL il2 = this.prefixSei;
            this.seiWrapper.reset(this.prefixSei.f5374IL, NalUnitUtil.unescapeStream(il2.f5374IL, il2.f25759Ilil));
            this.seiWrapper.skipBytes(5);
            this.seiReader.consume(j2, this.seiWrapper);
        }
        if (this.suffixSei.ILil(i2)) {
            IL il3 = this.suffixSei;
            this.seiWrapper.reset(this.suffixSei.f5374IL, NalUnitUtil.unescapeStream(il3.f5374IL, il3.f25759Ilil));
            this.seiWrapper.skipBytes(5);
            this.seiReader.consume(j2, this.seiWrapper);
        }
    }

    private void nalUnitData(byte[] bArr, int i, int i2) {
        this.sampleReader.Ilil(bArr, i, i2);
        if (!this.hasOutputFormat) {
            this.vps.IL1Iii(bArr, i, i2);
            this.sps.IL1Iii(bArr, i, i2);
            this.pps.IL1Iii(bArr, i, i2);
        }
        this.prefixSei.IL1Iii(bArr, i, i2);
        this.suffixSei.IL1Iii(bArr, i, i2);
    }

    private static Format parseMediaFormat(@Nullable String str, IL il2, IL il3, IL il4) {
        int i = il2.f25759Ilil;
        byte[] bArr = new byte[il3.f25759Ilil + i + il4.f25759Ilil];
        System.arraycopy(il2.f5374IL, 0, bArr, 0, i);
        System.arraycopy(il3.f5374IL, 0, bArr, il2.f25759Ilil, il3.f25759Ilil);
        System.arraycopy(il4.f5374IL, 0, bArr, il2.f25759Ilil + il3.f25759Ilil, il4.f25759Ilil);
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(il3.f5374IL, 0, il3.f25759Ilil);
        parsableNalUnitBitArray.skipBits(44);
        int bits = parsableNalUnitBitArray.readBits(3);
        parsableNalUnitBitArray.skipBit();
        int bits2 = parsableNalUnitBitArray.readBits(2);
        boolean bit = parsableNalUnitBitArray.readBit();
        int bits3 = parsableNalUnitBitArray.readBits(5);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= 32) {
                break;
            }
            if (parsableNalUnitBitArray.readBit()) {
                i3 |= 1 << i2;
            }
            i2++;
        }
        int i4 = i3;
        int[] iArr = new int[6];
        for (int i5 = 0; i5 < 6; i5++) {
            iArr[i5] = parsableNalUnitBitArray.readBits(8);
        }
        int bits4 = parsableNalUnitBitArray.readBits(8);
        int i6 = 0;
        for (int i7 = 0; i7 < bits; i7++) {
            if (parsableNalUnitBitArray.readBit()) {
                i6 += 89;
            }
            if (parsableNalUnitBitArray.readBit()) {
                i6 += 8;
            }
        }
        parsableNalUnitBitArray.skipBits(i6);
        if (bits > 0) {
            parsableNalUnitBitArray.skipBits((8 - bits) * 2);
        }
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt == 3) {
            parsableNalUnitBitArray.skipBit();
        }
        int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (parsableNalUnitBitArray.readBit()) {
            int unsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt5 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt6 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt7 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            unsignedExpGolombCodedInt2 -= ((unsignedExpGolombCodedInt == 1 || unsignedExpGolombCodedInt == 2) ? 2 : 1) * (unsignedExpGolombCodedInt4 + unsignedExpGolombCodedInt5);
            unsignedExpGolombCodedInt3 -= (unsignedExpGolombCodedInt == 1 ? 2 : 1) * (unsignedExpGolombCodedInt6 + unsignedExpGolombCodedInt7);
        }
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt8 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        for (int i8 = parsableNalUnitBitArray.readBit() ? 0 : bits; i8 <= bits; i8++) {
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        }
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (parsableNalUnitBitArray.readBit() && parsableNalUnitBitArray.readBit()) {
            skipScalingList(parsableNalUnitBitArray);
        }
        parsableNalUnitBitArray.skipBits(2);
        if (parsableNalUnitBitArray.readBit()) {
            parsableNalUnitBitArray.skipBits(8);
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.skipBit();
        }
        skipShortTermRefPicSets(parsableNalUnitBitArray);
        if (parsableNalUnitBitArray.readBit()) {
            for (int i9 = 0; i9 < parsableNalUnitBitArray.readUnsignedExpGolombCodedInt(); i9++) {
                parsableNalUnitBitArray.skipBits(unsignedExpGolombCodedInt8 + 5);
            }
        }
        parsableNalUnitBitArray.skipBits(2);
        float f = 1.0f;
        if (parsableNalUnitBitArray.readBit()) {
            if (parsableNalUnitBitArray.readBit()) {
                int bits5 = parsableNalUnitBitArray.readBits(8);
                if (bits5 == 255) {
                    int bits6 = parsableNalUnitBitArray.readBits(16);
                    int bits7 = parsableNalUnitBitArray.readBits(16);
                    if (bits6 != 0 && bits7 != 0) {
                        f = bits6 / bits7;
                    }
                } else {
                    float[] fArr = NalUnitUtil.ASPECT_RATIO_IDC_VALUES;
                    if (bits5 < fArr.length) {
                        f = fArr[bits5];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(bits5);
                        Log.w(TAG, sb.toString());
                    }
                }
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBit();
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.skipBits(4);
                if (parsableNalUnitBitArray.readBit()) {
                    parsableNalUnitBitArray.skipBits(24);
                }
            }
            if (parsableNalUnitBitArray.readBit()) {
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            }
            parsableNalUnitBitArray.skipBit();
            if (parsableNalUnitBitArray.readBit()) {
                unsignedExpGolombCodedInt3 *= 2;
            }
        }
        return new Format.Builder().setId(str).setSampleMimeType("video/hevc").setCodecs(CodecSpecificDataUtil.buildHevcCodecString(bits2, bit, bits3, i4, iArr, bits4)).setWidth(unsignedExpGolombCodedInt2).setHeight(unsignedExpGolombCodedInt3).setPixelWidthHeightRatio(f).setInitializationData(Collections.singletonList(bArr)).build();
    }

    private void startNalUnit(long j, int i, int i2, long j2) {
        this.sampleReader.m4946iILLL1(j, i, i2, j2, this.hasOutputFormat);
        if (!this.hasOutputFormat) {
            this.vps.Ilil(i2);
            this.sps.Ilil(i2);
            this.pps.Ilil(i2);
        }
        this.prefixSei.Ilil(i2);
        this.suffixSei.Ilil(i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.totalBytesWritten = 0L;
        this.pesTimeUs = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.vps.m4948IL();
        this.sps.m4948IL();
        this.pps.m4948IL();
        this.prefixSei.m4948IL();
        this.suffixSei.m4948IL();
        IL1Iii iL1Iii = this.sampleReader;
        if (iL1Iii != null) {
            iL1Iii.m4947lLi1LL();
        }
    }

    public H265Reader(SeiReader seiReader) {
        this.seiReader = seiReader;
    }

    private static void skipShortTermRefPicSets(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        boolean bit = false;
        int i = 0;
        for (int i2 = 0; i2 < unsignedExpGolombCodedInt; i2++) {
            if (i2 != 0) {
                bit = parsableNalUnitBitArray.readBit();
            }
            if (bit) {
                parsableNalUnitBitArray.skipBit();
                parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (parsableNalUnitBitArray.readBit()) {
                        parsableNalUnitBitArray.skipBit();
                    }
                }
            } else {
                int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int i4 = unsignedExpGolombCodedInt2 + unsignedExpGolombCodedInt3;
                for (int i5 = 0; i5 < unsignedExpGolombCodedInt2; i5++) {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.skipBit();
                }
                for (int i6 = 0; i6 < unsignedExpGolombCodedInt3; i6++) {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                    parsableNalUnitBitArray.skipBit();
                }
                i = i4;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray) {
        int i;
        assertTracksCreated();
        while (parsableByteArray.bytesLeft() > 0) {
            int position = parsableByteArray.getPosition();
            int iLimit = parsableByteArray.limit();
            byte[] data = parsableByteArray.getData();
            this.totalBytesWritten += (long) parsableByteArray.bytesLeft();
            this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft());
            while (position < iLimit) {
                int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.prefixFlags);
                if (iFindNalUnit == iLimit) {
                    nalUnitData(data, position, iLimit);
                    return;
                }
                int h265NalUnitType = NalUnitUtil.getH265NalUnitType(data, iFindNalUnit);
                int i2 = iFindNalUnit - position;
                if (i2 > 0) {
                    nalUnitData(data, position, iFindNalUnit);
                }
                int i3 = iLimit - iFindNalUnit;
                long j = this.totalBytesWritten - ((long) i3);
                if (i2 < 0) {
                    i = -i2;
                } else {
                    i = 0;
                }
                endNalUnit(j, i3, i, this.pesTimeUs);
                startNalUnit(j, i3, h265NalUnitType, this.pesTimeUs);
                position = iFindNalUnit + 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.getTrackId(), 2);
        this.output = trackOutputTrack;
        this.sampleReader = new IL1Iii(trackOutputTrack);
        this.seiReader.createTracks(extractorOutput, trackIdGenerator);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long j, int i) {
        if (j != -9223372036854775807L) {
            this.pesTimeUs = j;
        }
    }
}
