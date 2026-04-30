package com.google.android.exoplayer2.extractor.wav;

import android.net.Uri;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.I1I;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.smartdigimkt.b0.a;
import java.io.IOException;
import java.util.Map;
import org.greenrobot.eclipse.core.internal.utils.UniversalUniqueIdentifier;
import p206IiIi.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class WavExtractor implements Extractor {
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() { // from class: 丨IiIi.IL1Iii
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return WavExtractor.IL1Iii();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
            return I1I.IL1Iii(this, uri, map);
        }
    };
    private static final int STATE_READING_FILE_TYPE = 0;
    private static final int STATE_READING_FORMAT = 2;
    private static final int STATE_READING_RF64_SAMPLE_DATA_SIZE = 1;
    private static final int STATE_READING_SAMPLE_DATA = 4;
    private static final int STATE_SKIPPING_TO_SAMPLE_DATA = 3;
    private static final String TAG = "WavExtractor";
    private static final int TARGET_SAMPLES_PER_SECOND = 10;
    private ExtractorOutput extractorOutput;
    private ILil outputWriter;
    private TrackOutput trackOutput;
    private int state = 0;
    private long rf64SampleDataSize = -1;
    private int dataStartPosition = -1;
    private long dataEndPosition = -1;

    public static final class I1I implements ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final p206IiIi.ILil f25785I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ExtractorOutput f25786IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final TrackOutput f25787ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f25788Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Format f5390IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public long f5391IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5392iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public long f5393lLi1LL;

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.ILil
        public boolean IL1Iii(ExtractorInput extractorInput, long j) throws IOException {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.f5392iILLL1) < (i2 = this.f25788Ilil)) {
                int iSampleData = this.f25787ILil.sampleData((DataReader) extractorInput, (int) Math.min(i2 - i, j2), true);
                if (iSampleData == -1) {
                    j2 = 0;
                } else {
                    this.f5392iILLL1 += iSampleData;
                    j2 -= (long) iSampleData;
                }
            }
            int i3 = this.f25785I1I.f33124Ilil;
            int i4 = this.f5392iILLL1 / i3;
            if (i4 > 0) {
                long jScaleLargeTimestamp = this.f5393lLi1LL + Util.scaleLargeTimestamp(this.f5391IiL, 1000000L, r1.f33121I1I);
                int i5 = i4 * i3;
                int i6 = this.f5392iILLL1 - i5;
                this.f25787ILil.sampleMetadata(jScaleLargeTimestamp, 1, i5, i6, null);
                this.f5391IiL += (long) i4;
                this.f5392iILLL1 = i6;
            }
            return j2 <= 0;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.ILil
        public void init(int i, long j) {
            this.f25786IL1Iii.seekMap(new IL(this.f25785I1I, 1, i, j));
            this.f25787ILil.format(this.f5390IL);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.ILil
        public void reset(long j) {
            this.f5393lLi1LL = j;
            this.f5392iILLL1 = 0;
            this.f5391IiL = 0L;
        }

        public I1I(ExtractorOutput extractorOutput, TrackOutput trackOutput, p206IiIi.ILil iLil, String str, int i) throws ParserException {
            this.f25786IL1Iii = extractorOutput;
            this.f25787ILil = trackOutput;
            this.f25785I1I = iLil;
            int i2 = (iLil.f33123ILil * iLil.f19269lLi1LL) / 8;
            int i3 = iLil.f33124Ilil;
            if (i3 == i2) {
                int i4 = iLil.f33121I1I;
                int i5 = i4 * i2 * 8;
                int iMax = Math.max(i2, (i4 * i2) / 10);
                this.f25788Ilil = iMax;
                this.f5390IL = new Format.Builder().setSampleMimeType(str).setAverageBitrate(i5).setPeakBitrate(i5).setMaxInputSize(iMax).setChannelCount(iLil.f33123ILil).setSampleRate(iLil.f33121I1I).setPcmEncoding(i).build();
                return;
            }
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(i3);
            throw ParserException.createForMalformedContainer(sb.toString(), null);
        }
    }

    public static final class IL1Iii implements ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final p206IiIi.ILil f25789I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ExtractorOutput f25790IL1Iii;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public int f25791ILL;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final TrackOutput f25792ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final byte[] f25793Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f5396IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final Format f5397IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public long f5398Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f5399L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int f5400iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final ParsableByteArray f5401lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public long f5402il;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public static final int[] f5395lIiI = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public static final int[] f5394ILl = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 209, 230, 253, a.X0, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, UniversalUniqueIdentifier.MAX_CLOCK_ADJUSTMENT};

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static int m4963lLi1LL(int i, int i2) {
            return i * 2 * i2;
        }

        public final void ILil(byte[] bArr, int i, ParsableByteArray parsableByteArray) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f25789I1I.f33123ILil; i3++) {
                    I1I(bArr, i2, i3, parsableByteArray.getData());
                }
            }
            int iIlil = Ilil(this.f5396IL * i);
            parsableByteArray.setPosition(0);
            parsableByteArray.setLimit(iIlil);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.ILil
        public void reset(long j) {
            this.f5399L11I = 0;
            this.f5402il = j;
            this.f25791ILL = 0;
            this.f5398Ll1 = 0L;
        }

        public final void I1I(byte[] bArr, int i, int i2, byte[] bArr2) {
            p206IiIi.ILil iLil = this.f25789I1I;
            int i3 = iLil.f33124Ilil;
            int i4 = iLil.f33123ILil;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int iConstrainValue = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int iMin = Math.min(bArr[i5 + 2] & 255, 88);
            int i8 = f5394ILl[iMin];
            int i9 = ((i * this.f5396IL * i4) + i2) * 2;
            bArr2[i9] = (byte) (iConstrainValue & 255);
            bArr2[i9 + 1] = (byte) (iConstrainValue >> 8);
            for (int i10 = 0; i10 < i7 * 2; i10++) {
                byte b = bArr[((i10 / 8) * i4 * 4) + i6 + ((i10 / 2) % 4)];
                int i11 = i10 % 2 == 0 ? b & 15 : (b & 255) >> 4;
                int i12 = ((((i11 & 7) * 2) + 1) * i8) >> 3;
                if ((i11 & 8) != 0) {
                    i12 = -i12;
                }
                iConstrainValue = Util.constrainValue(iConstrainValue + i12, -32768, UniversalUniqueIdentifier.MAX_CLOCK_ADJUSTMENT);
                i9 += i4 * 2;
                bArr2[i9] = (byte) (iConstrainValue & 255);
                bArr2[i9 + 1] = (byte) (iConstrainValue >> 8);
                int i13 = iMin + f5395lIiI[i11];
                int[] iArr = f5394ILl;
                iMin = Util.constrainValue(i13, 0, iArr.length - 1);
                i8 = iArr[iMin];
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.ILil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean IL1Iii(com.google.android.exoplayer2.extractor.ExtractorInput r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f5400iILLL1
                int r1 = r6.f25791ILL
                int r1 = r6.m4964IL(r1)
                int r0 = r0 - r1
                int r1 = r6.f5396IL
                int r0 = com.google.android.exoplayer2.util.Util.ceilDivide(r0, r1)
                丨IiIi.ILil r1 = r6.f25789I1I
                int r1 = r1.f33124Ilil
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f5399L11I
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f25793Ilil
                int r5 = r6.f5399L11I
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f5399L11I
                int r4 = r4 + r3
                r6.f5399L11I = r4
                goto L1e
            L3e:
                int r7 = r6.f5399L11I
                丨IiIi.ILil r8 = r6.f25789I1I
                int r8 = r8.f33124Ilil
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f25793Ilil
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.f5401lLi1LL
                r6.ILil(r8, r7, r9)
                int r8 = r6.f5399L11I
                丨IiIi.ILil r9 = r6.f25789I1I
                int r9 = r9.f33124Ilil
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f5399L11I = r8
                com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.f5401lLi1LL
                int r7 = r7.limit()
                com.google.android.exoplayer2.extractor.TrackOutput r8 = r6.f25792ILil
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.f5401lLi1LL
                r8.sampleData(r9, r7)
                int r8 = r6.f25791ILL
                int r8 = r8 + r7
                r6.f25791ILL = r8
                int r7 = r6.m4964IL(r8)
                int r8 = r6.f5400iILLL1
                if (r7 < r8) goto L75
                r6.m4965iILLL1(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f25791ILL
                int r7 = r6.m4964IL(r7)
                if (r7 <= 0) goto L82
                r6.m4965iILLL1(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.wav.WavExtractor.IL1Iii.IL1Iii(com.google.android.exoplayer2.extractor.ExtractorInput, long):boolean");
        }

        public final int Ilil(int i) {
            return m4963lLi1LL(i, this.f25789I1I.f33123ILil);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int m4964IL(int i) {
            return i / (this.f25789I1I.f33123ILil * 2);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m4965iILLL1(int i) {
            long jScaleLargeTimestamp = this.f5402il + Util.scaleLargeTimestamp(this.f5398Ll1, 1000000L, this.f25789I1I.f33121I1I);
            int iIlil = Ilil(i);
            this.f25792ILil.sampleMetadata(jScaleLargeTimestamp, 1, iIlil, this.f25791ILL - iIlil, null);
            this.f5398Ll1 += (long) i;
            this.f25791ILL -= iIlil;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.ILil
        public void init(int i, long j) {
            this.f25790IL1Iii.seekMap(new IL(this.f25789I1I, this.f5396IL, i, j));
            this.f25792ILil.format(this.f5397IiL);
        }

        public IL1Iii(ExtractorOutput extractorOutput, TrackOutput trackOutput, p206IiIi.ILil iLil) throws ParserException {
            this.f25790IL1Iii = extractorOutput;
            this.f25792ILil = trackOutput;
            this.f25789I1I = iLil;
            int iMax = Math.max(1, iLil.f33121I1I / 10);
            this.f5400iILLL1 = iMax;
            ParsableByteArray parsableByteArray = new ParsableByteArray(iLil.f19268iILLL1);
            parsableByteArray.readLittleEndianUnsignedShort();
            int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
            this.f5396IL = littleEndianUnsignedShort;
            int i = iLil.f33123ILil;
            int i2 = (((iLil.f33124Ilil - (i * 4)) * 8) / (iLil.f19269lLi1LL * i)) + 1;
            if (littleEndianUnsignedShort == i2) {
                int iCeilDivide = Util.ceilDivide(iMax, littleEndianUnsignedShort);
                this.f25793Ilil = new byte[iLil.f33124Ilil * iCeilDivide];
                this.f5401lLi1LL = new ParsableByteArray(iCeilDivide * m4963lLi1LL(littleEndianUnsignedShort, i));
                int i3 = ((iLil.f33121I1I * iLil.f33124Ilil) * 8) / littleEndianUnsignedShort;
                this.f5397IiL = new Format.Builder().setSampleMimeType("audio/raw").setAverageBitrate(i3).setPeakBitrate(i3).setMaxInputSize(m4963lLi1LL(iMax, i)).setChannelCount(iLil.f33123ILil).setSampleRate(iLil.f33121I1I).setPcmEncoding(2).build();
                return;
            }
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(littleEndianUnsignedShort);
            throw ParserException.createForMalformedContainer(sb.toString(), null);
        }
    }

    public interface ILil {
        boolean IL1Iii(ExtractorInput extractorInput, long j) throws IOException;

        void init(int i, long j) throws ParserException;

        void reset(long j);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public static /* synthetic */ Extractor[] IL1Iii() {
        return new Extractor[]{new WavExtractor()};
    }

    private void assertInitialized() {
        Assertions.checkStateNotNull(this.trackOutput);
        Util.castNonNull(this.extractorOutput);
    }

    private int readSampleData(ExtractorInput extractorInput) throws IOException {
        Assertions.checkState(this.dataEndPosition != -1);
        return ((ILil) Assertions.checkNotNull(this.outputWriter)).IL1Iii(extractorInput, this.dataEndPosition - extractorInput.getPosition()) ? -1 : 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        this.trackOutput = extractorOutput.track(0, 1);
        extractorOutput.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.state = j == 0 ? 0 : 4;
        ILil iLil = this.outputWriter;
        if (iLil != null) {
            iLil.reset(j2);
        }
    }

    private void readFileType(ExtractorInput extractorInput) throws IOException {
        boolean z;
        if (extractorInput.getPosition() == 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        int i = this.dataStartPosition;
        if (i != -1) {
            extractorInput.skipFully(i);
            this.state = 4;
        } else {
            if (p206IiIi.I1I.IL1Iii(extractorInput)) {
                extractorInput.skipFully((int) (extractorInput.getPeekPosition() - extractorInput.getPosition()));
                this.state = 1;
                return;
            }
            throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
        }
    }

    private void readFormat(ExtractorInput extractorInput) throws IOException {
        p206IiIi.ILil ILil2 = p206IiIi.I1I.ILil(extractorInput);
        int i = ILil2.f33122IL1Iii;
        if (i == 17) {
            this.outputWriter = new IL1Iii(this.extractorOutput, this.trackOutput, ILil2);
        } else if (i == 6) {
            this.outputWriter = new I1I(this.extractorOutput, this.trackOutput, ILil2, "audio/g711-alaw", -1);
        } else if (i == 7) {
            this.outputWriter = new I1I(this.extractorOutput, this.trackOutput, ILil2, "audio/g711-mlaw", -1);
        } else {
            int pcmEncodingForType = WavUtil.getPcmEncodingForType(i, ILil2.f19269lLi1LL);
            if (pcmEncodingForType != 0) {
                this.outputWriter = new I1I(this.extractorOutput, this.trackOutput, ILil2, "audio/raw", pcmEncodingForType);
            } else {
                int i2 = ILil2.f33122IL1Iii;
                StringBuilder sb = new StringBuilder(40);
                sb.append("Unsupported WAV format type: ");
                sb.append(i2);
                throw ParserException.createForUnsupportedContainerFeature(sb.toString());
            }
        }
        this.state = 3;
    }

    private void readRf64SampleDataSize(ExtractorInput extractorInput) throws IOException {
        this.rf64SampleDataSize = p206IiIi.I1I.I1I(extractorInput);
        this.state = 2;
    }

    private void skipToSampleData(ExtractorInput extractorInput) throws IOException {
        Pair pairIlil = p206IiIi.I1I.Ilil(extractorInput);
        this.dataStartPosition = ((Long) pairIlil.first).intValue();
        long jLongValue = ((Long) pairIlil.second).longValue();
        long j = this.rf64SampleDataSize;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        this.dataEndPosition = ((long) this.dataStartPosition) + jLongValue;
        long length = extractorInput.getLength();
        if (length != -1) {
            long j2 = this.dataEndPosition;
            if (j2 > length) {
                StringBuilder sb = new StringBuilder(69);
                sb.append("Data exceeds input length: ");
                sb.append(j2);
                sb.append(", ");
                sb.append(length);
                Log.w(TAG, sb.toString());
                this.dataEndPosition = length;
            }
        }
        ((ILil) Assertions.checkNotNull(this.outputWriter)).init(this.dataStartPosition, this.dataEndPosition);
        this.state = 4;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        assertInitialized();
        int i = this.state;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return readSampleData(extractorInput);
                        }
                        throw new IllegalStateException();
                    }
                    skipToSampleData(extractorInput);
                    return 0;
                }
                readFormat(extractorInput);
                return 0;
            }
            readRf64SampleDataSize(extractorInput);
            return 0;
        }
        readFileType(extractorInput);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) throws IOException {
        return p206IiIi.I1I.IL1Iii(extractorInput);
    }
}
