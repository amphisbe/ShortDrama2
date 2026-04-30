package p206IiIi;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I1I {

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f33119IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f33120ILil;

        public IL1Iii(int i, long j) {
            this.f33119IL1Iii = i;
            this.f33120ILil = j;
        }

        public static IL1Iii IL1Iii(ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws IOException {
            extractorInput.peekFully(parsableByteArray.getData(), 0, 8);
            parsableByteArray.setPosition(0);
            return new IL1Iii(parsableByteArray.readInt(), parsableByteArray.readLittleEndianUnsignedInt());
        }
    }

    public static long I1I(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        IL1Iii IL1Iii2 = IL1Iii.IL1Iii(extractorInput, parsableByteArray);
        if (IL1Iii2.f33119IL1Iii != 1685272116) {
            extractorInput.resetPeekPosition();
            return -1L;
        }
        extractorInput.advancePeekPosition(8);
        parsableByteArray.setPosition(0);
        extractorInput.peekFully(parsableByteArray.getData(), 0, 8);
        long littleEndianLong = parsableByteArray.readLittleEndianLong();
        extractorInput.skipFully(((int) IL1Iii2.f33120ILil) + 8);
        return littleEndianLong;
    }

    public static boolean IL1Iii(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        int i = IL1Iii.IL1Iii(extractorInput, parsableByteArray).f33119IL1Iii;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        extractorInput.peekFully(parsableByteArray.getData(), 0, 4);
        parsableByteArray.setPosition(0);
        int i2 = parsableByteArray.readInt();
        if (i2 == 1463899717) {
            return true;
        }
        StringBuilder sb = new StringBuilder(34);
        sb.append("Unsupported form type: ");
        sb.append(i2);
        Log.e("WavHeaderReader", sb.toString());
        return false;
    }

    public static ILil ILil(ExtractorInput extractorInput) throws IOException {
        byte[] bArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        IL1Iii iL1IiiM15642IL = m15642IL(1718449184, extractorInput, parsableByteArray);
        Assertions.checkState(iL1IiiM15642IL.f33120ILil >= 16);
        extractorInput.peekFully(parsableByteArray.getData(), 0, 16);
        parsableByteArray.setPosition(0);
        int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort2 = parsableByteArray.readLittleEndianUnsignedShort();
        int littleEndianUnsignedIntToInt = parsableByteArray.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedIntToInt2 = parsableByteArray.readLittleEndianUnsignedIntToInt();
        int littleEndianUnsignedShort3 = parsableByteArray.readLittleEndianUnsignedShort();
        int littleEndianUnsignedShort4 = parsableByteArray.readLittleEndianUnsignedShort();
        int i = ((int) iL1IiiM15642IL.f33120ILil) - 16;
        if (i > 0) {
            bArr = new byte[i];
            extractorInput.peekFully(bArr, 0, i);
        } else {
            bArr = Util.EMPTY_BYTE_ARRAY;
        }
        byte[] bArr2 = bArr;
        extractorInput.skipFully((int) (extractorInput.getPeekPosition() - extractorInput.getPosition()));
        return new ILil(littleEndianUnsignedShort, littleEndianUnsignedShort2, littleEndianUnsignedIntToInt, littleEndianUnsignedIntToInt2, littleEndianUnsignedShort3, littleEndianUnsignedShort4, bArr2);
    }

    public static Pair Ilil(ExtractorInput extractorInput) throws IOException {
        extractorInput.resetPeekPosition();
        IL1Iii iL1IiiM15642IL = m15642IL(1684108385, extractorInput, new ParsableByteArray(8));
        extractorInput.skipFully(8);
        return Pair.create(Long.valueOf(extractorInput.getPosition()), Long.valueOf(iL1IiiM15642IL.f33120ILil));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m15642IL(int i, ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws IOException {
        IL1Iii IL1Iii2 = IL1Iii.IL1Iii(extractorInput, parsableByteArray);
        while (true) {
            int i2 = IL1Iii2.f33119IL1Iii;
            if (i2 != i) {
                StringBuilder sb = new StringBuilder(39);
                sb.append("Ignoring unknown WAV chunk: ");
                sb.append(i2);
                Log.w("WavHeaderReader", sb.toString());
                long j = IL1Iii2.f33120ILil + 8;
                if (j <= 2147483647L) {
                    extractorInput.skipFully((int) j);
                    IL1Iii2 = IL1Iii.IL1Iii(extractorInput, parsableByteArray);
                } else {
                    int i3 = IL1Iii2.f33119IL1Iii;
                    StringBuilder sb2 = new StringBuilder(51);
                    sb2.append("Chunk is too large (~2GB+) to skip; id: ");
                    sb2.append(i3);
                    throw ParserException.createForUnsupportedContainerFeature(sb2.toString());
                }
            } else {
                return IL1Iii2;
            }
        }
    }
}
