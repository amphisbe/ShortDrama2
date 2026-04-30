package Lli;

import Lli.LlLI1;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: renamed from: Lli.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C1301il extends LlLI1 {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public FlacStreamMetadata f2235ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public IL1Iii f23271Lil;

    /* JADX INFO: renamed from: Lli.丨il$IL1Iii */
    public static final class IL1Iii implements InterfaceC1300ILl {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public FlacStreamMetadata f23273IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public FlacStreamMetadata.SeekTable f23274ILil;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public long f23272I1I = -1;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f2236IL = -1;

        public void IL1Iii(long j) {
            this.f23272I1I = j;
        }

        @Override // Lli.InterfaceC1300ILl
        public SeekMap createSeekMap() {
            Assertions.checkState(this.f23272I1I != -1);
            return new FlacSeekTableSeekMap(this.f23273IL1Iii, this.f23272I1I);
        }

        @Override // Lli.InterfaceC1300ILl
        public long read(ExtractorInput extractorInput) {
            long j = this.f2236IL;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f2236IL = -1L;
            return j2;
        }

        @Override // Lli.InterfaceC1300ILl
        public void startSeek(long j) {
            long[] jArr = this.f23274ILil.pointSampleNumbers;
            this.f2236IL = jArr[Util.binarySearchFloor(jArr, j, true, true)];
        }

        public IL1Iii(FlacStreamMetadata flacStreamMetadata, FlacStreamMetadata.SeekTable seekTable) {
            this.f23273IL1Iii = flacStreamMetadata;
            this.f23274ILil = seekTable;
        }
    }

    public static boolean Lil(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean LlLI1(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.bytesLeft() >= 5 && parsableByteArray.readUnsignedByte() == 127 && parsableByteArray.readUnsignedInt() == 1179402563) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final int m2683ILl(ParsableByteArray parsableByteArray) {
        int i = (parsableByteArray.getData()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            parsableByteArray.skipBytes(4);
            parsableByteArray.readUtf8EncodedLong();
        }
        int frameBlockSizeSamplesFromKey = FlacFrameReader.readFrameBlockSizeSamplesFromKey(parsableByteArray, i);
        parsableByteArray.setPosition(0);
        return frameBlockSizeSamplesFromKey;
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo2665Ll1(boolean z) {
        super.mo2665Ll1(z);
        if (z) {
            this.f2235ILl = null;
            this.f23271Lil = null;
        }
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public boolean mo2666L11I(ParsableByteArray parsableByteArray, long j, LlLI1.ILil iLil) {
        byte[] data = parsableByteArray.getData();
        FlacStreamMetadata flacStreamMetadata = this.f2235ILl;
        if (flacStreamMetadata == null) {
            FlacStreamMetadata flacStreamMetadata2 = new FlacStreamMetadata(data, 17);
            this.f2235ILl = flacStreamMetadata2;
            iLil.f23248IL1Iii = flacStreamMetadata2.getFormat(Arrays.copyOfRange(data, 9, parsableByteArray.limit()), null);
            return true;
        }
        if ((data[0] & 127) == 3) {
            FlacStreamMetadata.SeekTable seekTableMetadataBlock = FlacMetadataReader.readSeekTableMetadataBlock(parsableByteArray);
            FlacStreamMetadata flacStreamMetadataCopyWithSeekTable = flacStreamMetadata.copyWithSeekTable(seekTableMetadataBlock);
            this.f2235ILl = flacStreamMetadataCopyWithSeekTable;
            this.f23271Lil = new IL1Iii(flacStreamMetadataCopyWithSeekTable, seekTableMetadataBlock);
            return true;
        }
        if (!Lil(data)) {
            return true;
        }
        IL1Iii iL1Iii = this.f23271Lil;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(j);
            iLil.f23249ILil = this.f23271Lil;
        }
        Assertions.checkNotNull(iLil.f23248IL1Iii);
        return false;
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: l丨Li1LL */
    public long mo2667lLi1LL(ParsableByteArray parsableByteArray) {
        if (!Lil(parsableByteArray.getData())) {
            return -1L;
        }
        return m2683ILl(parsableByteArray);
    }
}
