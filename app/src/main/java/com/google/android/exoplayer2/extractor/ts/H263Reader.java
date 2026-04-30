package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class H263Reader implements ElementaryStreamReader {
    private static final float[] PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private static final int START_CODE_VALUE_GROUP_OF_VOP = 179;
    private static final int START_CODE_VALUE_MAX_VIDEO_OBJECT = 31;
    private static final int START_CODE_VALUE_UNSET = -1;
    private static final int START_CODE_VALUE_USER_DATA = 178;
    private static final int START_CODE_VALUE_VISUAL_OBJECT = 181;
    private static final int START_CODE_VALUE_VISUAL_OBJECT_SEQUENCE = 176;
    private static final int START_CODE_VALUE_VOP = 182;
    private static final String TAG = "H263Reader";
    private static final int VIDEO_OBJECT_LAYER_SHAPE_RECTANGULAR = 0;
    private final IL1Iii csdBuffer;
    private String formatId;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private long pesTimeUs;
    private final boolean[] prefixFlags;
    private ILil sampleReader;
    private long totalBytesWritten;

    @Nullable
    private final IL userData;

    @Nullable
    private final ParsableByteArray userDataParsable;

    @Nullable
    private final Ll1 userDataReader;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final byte[] f5340lLi1LL = {0, 0, 1};

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f25729I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f25730IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f25731ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public byte[] f25732Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5341IL;

        public void I1I() {
            this.f25730IL1Iii = false;
            this.f25729I1I = 0;
            this.f25731ILil = 0;
        }

        public void IL1Iii(byte[] bArr, int i, int i2) {
            if (this.f25730IL1Iii) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f25732Ilil;
                int length = bArr2.length;
                int i4 = this.f25729I1I;
                if (length < i4 + i3) {
                    this.f25732Ilil = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f25732Ilil, this.f25729I1I, i3);
                this.f25729I1I += i3;
            }
        }

        public boolean ILil(int i, int i2) {
            int i3 = this.f25731ILil;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i == H263Reader.START_CODE_VALUE_GROUP_OF_VOP || i == H263Reader.START_CODE_VALUE_VISUAL_OBJECT) {
                                this.f25729I1I -= i2;
                                this.f25730IL1Iii = false;
                                return true;
                            }
                        } else if ((i & 240) != 32) {
                            Log.w(H263Reader.TAG, "Unexpected start code value");
                            I1I();
                        } else {
                            this.f5341IL = this.f25729I1I;
                            this.f25731ILil = 4;
                        }
                    } else if (i > 31) {
                        Log.w(H263Reader.TAG, "Unexpected start code value");
                        I1I();
                    } else {
                        this.f25731ILil = 3;
                    }
                } else if (i != H263Reader.START_CODE_VALUE_VISUAL_OBJECT) {
                    Log.w(H263Reader.TAG, "Unexpected start code value");
                    I1I();
                } else {
                    this.f25731ILil = 2;
                }
            } else if (i == H263Reader.START_CODE_VALUE_VISUAL_OBJECT_SEQUENCE) {
                this.f25731ILil = 1;
                this.f25730IL1Iii = true;
            }
            byte[] bArr = f5340lLi1LL;
            IL1Iii(bArr, 0, bArr.length);
            return false;
        }

        public IL1Iii(int i) {
            this.f25732Ilil = new byte[i];
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f25733I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TrackOutput f25734IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f25735ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f25736Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f5342IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public long f5343IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public long f5344iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f5345lLi1LL;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m4938IL() {
            this.f25735ILil = false;
            this.f25733I1I = false;
            this.f5342IL = false;
            this.f25736Ilil = -1;
        }

        public void I1I(int i, long j) {
            this.f25736Ilil = i;
            this.f5342IL = false;
            this.f25735ILil = i == H263Reader.START_CODE_VALUE_VOP || i == H263Reader.START_CODE_VALUE_GROUP_OF_VOP;
            this.f25733I1I = i == H263Reader.START_CODE_VALUE_VOP;
            this.f5345lLi1LL = 0;
            this.f5343IiL = j;
        }

        public void IL1Iii(byte[] bArr, int i, int i2) {
            if (this.f25733I1I) {
                int i3 = this.f5345lLi1LL;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f5345lLi1LL = i3 + (i2 - i);
                } else {
                    this.f5342IL = ((bArr[i4] & 192) >> 6) == 0;
                    this.f25733I1I = false;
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
        public void ILil(long j, int i, boolean z) {
            if (this.f25736Ilil == H263Reader.START_CODE_VALUE_VOP && z && this.f25735ILil) {
                long j2 = this.f5343IiL;
                if (j2 != -9223372036854775807L) {
                    this.f25734IL1Iii.sampleMetadata(j2, this.f5342IL ? 1 : 0, (int) (j - this.f5344iILLL1), i, null);
                }
            }
            if (this.f25736Ilil != H263Reader.START_CODE_VALUE_GROUP_OF_VOP) {
                this.f5344iILLL1 = j;
            }
        }

        public ILil(TrackOutput trackOutput) {
            this.f25734IL1Iii = trackOutput;
        }
    }

    public H263Reader() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    public H263Reader(@Nullable Ll1 ll1) {
        this.userDataReader = ll1;
        this.prefixFlags = new boolean[4];
        this.csdBuffer = new IL1Iii(128);
        this.pesTimeUs = -9223372036854775807L;
        if (ll1 != null) {
            this.userData = new IL(START_CODE_VALUE_USER_DATA, 128);
            this.userDataParsable = new ParsableByteArray();
        } else {
            this.userData = null;
            this.userDataParsable = null;
        }
    }

    private static Format parseCsdBuffer(IL1Iii iL1Iii, int i, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(iL1Iii.f25732Ilil, iL1Iii.f25729I1I);
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        parsableBitArray.skipBytes(i);
        parsableBitArray.skipBytes(4);
        parsableBitArray.skipBit();
        parsableBitArray.skipBits(8);
        if (parsableBitArray.readBit()) {
            parsableBitArray.skipBits(4);
            parsableBitArray.skipBits(3);
        }
        int bits = parsableBitArray.readBits(4);
        float f = 1.0f;
        if (bits == 15) {
            int bits2 = parsableBitArray.readBits(8);
            int bits3 = parsableBitArray.readBits(8);
            if (bits3 == 0) {
                Log.w(TAG, "Invalid aspect ratio");
            } else {
                f = bits2 / bits3;
            }
        } else {
            float[] fArr = PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO;
            if (bits < fArr.length) {
                f = fArr[bits];
            } else {
                Log.w(TAG, "Invalid aspect ratio");
            }
        }
        if (parsableBitArray.readBit()) {
            parsableBitArray.skipBits(2);
            parsableBitArray.skipBits(1);
            if (parsableBitArray.readBit()) {
                parsableBitArray.skipBits(15);
                parsableBitArray.skipBit();
                parsableBitArray.skipBits(15);
                parsableBitArray.skipBit();
                parsableBitArray.skipBits(15);
                parsableBitArray.skipBit();
                parsableBitArray.skipBits(3);
                parsableBitArray.skipBits(11);
                parsableBitArray.skipBit();
                parsableBitArray.skipBits(15);
                parsableBitArray.skipBit();
            }
        }
        if (parsableBitArray.readBits(2) != 0) {
            Log.w(TAG, "Unhandled video object layer shape");
        }
        parsableBitArray.skipBit();
        int bits4 = parsableBitArray.readBits(16);
        parsableBitArray.skipBit();
        if (parsableBitArray.readBit()) {
            if (bits4 == 0) {
                Log.w(TAG, "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = bits4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                parsableBitArray.skipBits(i2);
            }
        }
        parsableBitArray.skipBit();
        int bits5 = parsableBitArray.readBits(13);
        parsableBitArray.skipBit();
        int bits6 = parsableBitArray.readBits(13);
        parsableBitArray.skipBit();
        parsableBitArray.skipBit();
        return new Format.Builder().setId(str).setSampleMimeType("video/mp4v-es").setWidth(bits5).setHeight(bits6).setPixelWidthHeightRatio(f).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray) {
        Assertions.checkStateNotNull(this.sampleReader);
        Assertions.checkStateNotNull(this.output);
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        byte[] data = parsableByteArray.getData();
        this.totalBytesWritten += (long) parsableByteArray.bytesLeft();
        this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.prefixFlags);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i = iFindNalUnit + 3;
            int i2 = parsableByteArray.getData()[i] & 255;
            int i3 = iFindNalUnit - position;
            int i4 = 0;
            if (!this.hasOutputFormat) {
                if (i3 > 0) {
                    this.csdBuffer.IL1Iii(data, position, iFindNalUnit);
                }
                if (this.csdBuffer.ILil(i2, i3 < 0 ? -i3 : 0)) {
                    TrackOutput trackOutput = this.output;
                    IL1Iii iL1Iii = this.csdBuffer;
                    trackOutput.format(parseCsdBuffer(iL1Iii, iL1Iii.f5341IL, (String) Assertions.checkNotNull(this.formatId)));
                    this.hasOutputFormat = true;
                }
            }
            this.sampleReader.IL1Iii(data, position, iFindNalUnit);
            IL il2 = this.userData;
            if (il2 != null) {
                if (i3 > 0) {
                    il2.IL1Iii(data, position, iFindNalUnit);
                } else {
                    i4 = -i3;
                }
                if (this.userData.ILil(i4)) {
                    IL il3 = this.userData;
                    ((ParsableByteArray) Util.castNonNull(this.userDataParsable)).reset(this.userData.f5374IL, NalUnitUtil.unescapeStream(il3.f5374IL, il3.f25759Ilil));
                    ((Ll1) Util.castNonNull(this.userDataReader)).IL1Iii(this.pesTimeUs, this.userDataParsable);
                }
                if (i2 == START_CODE_VALUE_USER_DATA && parsableByteArray.getData()[iFindNalUnit + 2] == 1) {
                    this.userData.Ilil(i2);
                }
            }
            int i5 = iLimit - iFindNalUnit;
            this.sampleReader.ILil(this.totalBytesWritten - ((long) i5), i5, this.hasOutputFormat);
            this.sampleReader.I1I(i2, this.pesTimeUs);
            position = i;
        }
        if (!this.hasOutputFormat) {
            this.csdBuffer.IL1Iii(data, position, iLimit);
        }
        this.sampleReader.IL1Iii(data, position, iLimit);
        IL il4 = this.userData;
        if (il4 != null) {
            il4.IL1Iii(data, position, iLimit);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.csdBuffer.I1I();
        ILil iLil = this.sampleReader;
        if (iLil != null) {
            iLil.m4938IL();
        }
        IL il2 = this.userData;
        if (il2 != null) {
            il2.m4948IL();
        }
        this.totalBytesWritten = 0L;
        this.pesTimeUs = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.getTrackId(), 2);
        this.output = trackOutputTrack;
        this.sampleReader = new ILil(trackOutputTrack);
        Ll1 ll1 = this.userDataReader;
        if (ll1 != null) {
            ll1.ILil(extractorOutput, trackIdGenerator);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long j, int i) {
        if (j != -9223372036854775807L) {
            this.pesTimeUs = j;
        }
    }
}
