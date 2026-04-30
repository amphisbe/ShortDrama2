package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class H264Reader implements ElementaryStreamReader {
    private static final int NAL_UNIT_TYPE_PPS = 8;
    private static final int NAL_UNIT_TYPE_SEI = 6;
    private static final int NAL_UNIT_TYPE_SPS = 7;
    private final boolean allowNonIdrKeyframes;
    private final boolean detectAccessUnits;
    private String formatId;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private boolean randomAccessIndicator;
    private ILil sampleReader;
    private final SeiReader seiReader;
    private long totalBytesWritten;
    private final boolean[] prefixFlags = new boolean[3];
    private final IL sps = new IL(7, 128);
    private final IL pps = new IL(8, 128);
    private final IL sei = new IL(6, 128);
    private long pesTimeUs = -9223372036854775807L;
    private final ParsableByteArray seiWrapper = new ParsableByteArray();

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final boolean f25737I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TrackOutput f25738IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public boolean f25739ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f25740ILil;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public IL1Iii f5346ILl;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f5348IiL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public boolean f25742Lil;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public long f25743LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public long f5349Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f5350L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public byte[] f5351iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public IL1Iii f5352lIiI;

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public boolean f5353lIlii;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public long f5354llL1ii;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final ParsableNalUnitBitArray f5355lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public long f5356il;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final SparseArray f5347IL = new SparseArray();

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final SparseArray f25741Ilil = new SparseArray();

        public static final class IL1Iii {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public NalUnitUtil.SpsData f25744I1I;

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public boolean f25745IL1Iii;

            /* JADX INFO: renamed from: ILL, reason: collision with root package name */
            public boolean f25746ILL;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public boolean f25747ILil;

            /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
            public int f5357ILl;

            /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
            public int f25748Ilil;

            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public int f5358IL;

            /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
            public boolean f5359IiL;

            /* JADX INFO: renamed from: Lil, reason: collision with root package name */
            public int f25749Lil;

            /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
            public int f25750LlLI1;

            /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
            public int f5360Ll1;

            /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
            public boolean f5361L11I;

            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
            public int f5362iILLL1;

            /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
            public int f5363lIiI;

            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
            public int f5364lLi1LL;

            /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
            public boolean f5365il;

            public IL1Iii() {
            }

            public void ILil() {
                this.f25747ILil = false;
                this.f25745IL1Iii = false;
            }

            public final boolean I1I(IL1Iii iL1Iii) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.f25745IL1Iii) {
                    return false;
                }
                if (!iL1Iii.f25745IL1Iii) {
                    return true;
                }
                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) Assertions.checkStateNotNull(this.f25744I1I);
                NalUnitUtil.SpsData spsData2 = (NalUnitUtil.SpsData) Assertions.checkStateNotNull(iL1Iii.f25744I1I);
                return (this.f5364lLi1LL == iL1Iii.f5364lLi1LL && this.f5362iILLL1 == iL1Iii.f5362iILLL1 && this.f5359IiL == iL1Iii.f5359IiL && (!this.f5361L11I || !iL1Iii.f5361L11I || this.f5365il == iL1Iii.f5365il) && (((i = this.f5358IL) == (i2 = iL1Iii.f5358IL) || (i != 0 && i2 != 0)) && (((i3 = spsData.picOrderCountType) != 0 || spsData2.picOrderCountType != 0 || (this.f5363lIiI == iL1Iii.f5363lIiI && this.f5357ILl == iL1Iii.f5357ILl)) && ((i3 != 1 || spsData2.picOrderCountType != 1 || (this.f25749Lil == iL1Iii.f25749Lil && this.f25750LlLI1 == iL1Iii.f25750LlLI1)) && (z = this.f25746ILL) == iL1Iii.f25746ILL && (!z || this.f5360Ll1 == iL1Iii.f5360Ll1))))) ? false : true;
            }

            public void Ilil(NalUnitUtil.SpsData spsData, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f25744I1I = spsData;
                this.f5358IL = i;
                this.f25748Ilil = i2;
                this.f5364lLi1LL = i3;
                this.f5362iILLL1 = i4;
                this.f5359IiL = z;
                this.f5361L11I = z2;
                this.f5365il = z3;
                this.f25746ILL = z4;
                this.f5360Ll1 = i5;
                this.f5363lIiI = i6;
                this.f5357ILl = i7;
                this.f25749Lil = i8;
                this.f25750LlLI1 = i9;
                this.f25745IL1Iii = true;
                this.f25747ILil = true;
            }

            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public boolean m4943IL() {
                if (!this.f25747ILil) {
                    return false;
                }
                int i = this.f25748Ilil;
                return i == 7 || i == 2;
            }

            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
            public void m4944lLi1LL(int i) {
                this.f25748Ilil = i;
                this.f25747ILil = true;
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m4941iILLL1() {
            this.f25739ILL = false;
            this.f25742Lil = false;
            this.f5346ILl.ILil();
        }

        public boolean I1I() {
            return this.f25737I1I;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0161  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void IL1Iii(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instruction units count: 426
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.H264Reader.ILil.IL1Iii(byte[], int, int):void");
        }

        public boolean ILil(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f5350L11I == 9 || (this.f25737I1I && this.f5346ILl.I1I(this.f5352lIiI))) {
                if (z && this.f25742Lil) {
                    m4939IL(i + ((int) (j - this.f5356il)));
                }
                this.f25743LlLI1 = this.f5356il;
                this.f5354llL1ii = this.f5349Ll1;
                this.f5353lIlii = false;
                this.f25742Lil = true;
            }
            if (this.f25740ILil) {
                z2 = this.f5346ILl.m4943IL();
            }
            boolean z4 = this.f5353lIlii;
            int i2 = this.f5350L11I;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.f5353lIlii = z5;
            return z5;
        }

        public void Ilil(NalUnitUtil.PpsData ppsData) {
            this.f25741Ilil.append(ppsData.picParameterSetId, ppsData);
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
        public final void m4939IL(int i) {
            long j = this.f5354llL1ii;
            if (j == -9223372036854775807L) {
                return;
            }
            boolean z = this.f5353lIlii;
            this.f25738IL1Iii.sampleMetadata(j, z ? 1 : 0, (int) (this.f5356il - this.f25743LlLI1), i, null);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void m4940IiL(long j, int i, long j2) {
            this.f5350L11I = i;
            this.f5349Ll1 = j2;
            this.f5356il = j;
            if (!this.f25740ILil || i != 1) {
                if (!this.f25737I1I) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            IL1Iii iL1Iii = this.f5352lIiI;
            this.f5352lIiI = this.f5346ILl;
            this.f5346ILl = iL1Iii;
            iL1Iii.ILil();
            this.f5348IiL = 0;
            this.f25739ILL = true;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m4942lLi1LL(NalUnitUtil.SpsData spsData) {
            this.f5347IL.append(spsData.seqParameterSetId, spsData);
        }

        public ILil(TrackOutput trackOutput, boolean z, boolean z2) {
            this.f25738IL1Iii = trackOutput;
            this.f25740ILil = z;
            this.f25737I1I = z2;
            this.f5352lIiI = new IL1Iii();
            this.f5346ILl = new IL1Iii();
            byte[] bArr = new byte[128];
            this.f5351iILLL1 = bArr;
            this.f5355lLi1LL = new ParsableNalUnitBitArray(bArr, 0, 0);
            m4941iILLL1();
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
        if (!this.hasOutputFormat || this.sampleReader.I1I()) {
            this.sps.ILil(i2);
            this.pps.ILil(i2);
            if (this.hasOutputFormat) {
                if (this.sps.I1I()) {
                    IL il2 = this.sps;
                    this.sampleReader.m4942lLi1LL(NalUnitUtil.parseSpsNalUnit(il2.f5374IL, 3, il2.f25759Ilil));
                    this.sps.m4948IL();
                } else if (this.pps.I1I()) {
                    IL il3 = this.pps;
                    this.sampleReader.Ilil(NalUnitUtil.parsePpsNalUnit(il3.f5374IL, 3, il3.f25759Ilil));
                    this.pps.m4948IL();
                }
            } else if (this.sps.I1I() && this.pps.I1I()) {
                ArrayList arrayList = new ArrayList();
                IL il4 = this.sps;
                arrayList.add(Arrays.copyOf(il4.f5374IL, il4.f25759Ilil));
                IL il5 = this.pps;
                arrayList.add(Arrays.copyOf(il5.f5374IL, il5.f25759Ilil));
                IL il6 = this.sps;
                NalUnitUtil.SpsData spsNalUnit = NalUnitUtil.parseSpsNalUnit(il6.f5374IL, 3, il6.f25759Ilil);
                IL il7 = this.pps;
                NalUnitUtil.PpsData ppsNalUnit = NalUnitUtil.parsePpsNalUnit(il7.f5374IL, 3, il7.f25759Ilil);
                this.output.format(new Format.Builder().setId(this.formatId).setSampleMimeType("video/avc").setCodecs(CodecSpecificDataUtil.buildAvcCodecString(spsNalUnit.profileIdc, spsNalUnit.constraintsFlagsAndReservedZero2Bits, spsNalUnit.levelIdc)).setWidth(spsNalUnit.width).setHeight(spsNalUnit.height).setPixelWidthHeightRatio(spsNalUnit.pixelWidthHeightRatio).setInitializationData(arrayList).build());
                this.hasOutputFormat = true;
                this.sampleReader.m4942lLi1LL(spsNalUnit);
                this.sampleReader.Ilil(ppsNalUnit);
                this.sps.m4948IL();
                this.pps.m4948IL();
            }
        }
        if (this.sei.ILil(i2)) {
            IL il8 = this.sei;
            this.seiWrapper.reset(this.sei.f5374IL, NalUnitUtil.unescapeStream(il8.f5374IL, il8.f25759Ilil));
            this.seiWrapper.setPosition(4);
            this.seiReader.consume(j2, this.seiWrapper);
        }
        if (this.sampleReader.ILil(j, i, this.hasOutputFormat, this.randomAccessIndicator)) {
            this.randomAccessIndicator = false;
        }
    }

    private void nalUnitData(byte[] bArr, int i, int i2) {
        if (!this.hasOutputFormat || this.sampleReader.I1I()) {
            this.sps.IL1Iii(bArr, i, i2);
            this.pps.IL1Iii(bArr, i, i2);
        }
        this.sei.IL1Iii(bArr, i, i2);
        this.sampleReader.IL1Iii(bArr, i, i2);
    }

    private void startNalUnit(long j, int i, long j2) {
        if (!this.hasOutputFormat || this.sampleReader.I1I()) {
            this.sps.Ilil(i);
            this.pps.Ilil(i);
        }
        this.sei.Ilil(i);
        this.sampleReader.m4940IiL(j, i, j2);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        this.totalBytesWritten = 0L;
        this.randomAccessIndicator = false;
        this.pesTimeUs = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.sps.m4948IL();
        this.pps.m4948IL();
        this.sei.m4948IL();
        ILil iLil = this.sampleReader;
        if (iLil != null) {
            iLil.m4941iILLL1();
        }
    }

    public H264Reader(SeiReader seiReader, boolean z, boolean z2) {
        this.seiReader = seiReader;
        this.allowNonIdrKeyframes = z;
        this.detectAccessUnits = z2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray) {
        int i;
        assertTracksCreated();
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        byte[] data = parsableByteArray.getData();
        this.totalBytesWritten += (long) parsableByteArray.bytesLeft();
        this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.prefixFlags);
            if (iFindNalUnit == iLimit) {
                nalUnitData(data, position, iLimit);
                return;
            }
            int nalUnitType = NalUnitUtil.getNalUnitType(data, iFindNalUnit);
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
            startNalUnit(j, nalUnitType, this.pesTimeUs);
            position = iFindNalUnit + 3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.getTrackId(), 2);
        this.output = trackOutputTrack;
        this.sampleReader = new ILil(trackOutputTrack, this.allowNonIdrKeyframes, this.detectAccessUnits);
        this.seiReader.createTracks(extractorOutput, trackIdGenerator);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long j, int i) {
        boolean z;
        if (j != -9223372036854775807L) {
            this.pesTimeUs = j;
        }
        boolean z2 = this.randomAccessIndicator;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.randomAccessIndicator = z2 | z;
    }
}
