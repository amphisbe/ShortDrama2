package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.upstream.Allocation;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LL1IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ParsableByteArray f25902I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Allocator f25903IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f25904ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public IL1Iii f25905Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii f5555IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f5556iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii f5557lLi1LL;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f25906I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f25907IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f25908ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public IL1Iii f25909Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Allocation f5558IL;

        public IL1Iii IL1Iii() {
            this.f5558IL = null;
            IL1Iii iL1Iii = this.f25909Ilil;
            this.f25909Ilil = null;
            return iL1Iii;
        }

        public int I1I(long j) {
            return ((int) (j - this.f25907IL1Iii)) + this.f5558IL.offset;
        }

        public void ILil(Allocation allocation, IL1Iii iL1Iii) {
            this.f5558IL = allocation;
            this.f25909Ilil = iL1Iii;
            this.f25906I1I = true;
        }

        public IL1Iii(long j, int i) {
            this.f25907IL1Iii = j;
            this.f25908ILil = j + ((long) i);
        }
    }

    public static IL1Iii ILL(IL1Iii iL1Iii, DecoderInputBuffer decoderInputBuffer, SampleQueue.ILil iLil, ParsableByteArray parsableByteArray) {
        long j = iLil.f25917ILil;
        int unsignedShort = 1;
        parsableByteArray.reset(1);
        IL1Iii iL1IiiM5064il = m5064il(iL1Iii, j, parsableByteArray.getData(), 1);
        long j2 = j + 1;
        byte b = parsableByteArray.getData()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        CryptoInfo cryptoInfo = decoderInputBuffer.cryptoInfo;
        byte[] bArr = cryptoInfo.iv;
        if (bArr == null) {
            cryptoInfo.iv = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        IL1Iii iL1IiiM5064il2 = m5064il(iL1IiiM5064il, j2, cryptoInfo.iv, i);
        long j3 = j2 + ((long) i);
        if (z) {
            parsableByteArray.reset(2);
            iL1IiiM5064il2 = m5064il(iL1IiiM5064il2, j3, parsableByteArray.getData(), 2);
            j3 += 2;
            unsignedShort = parsableByteArray.readUnsignedShort();
        }
        int i2 = unsignedShort;
        int[] iArr = cryptoInfo.numBytesOfClearData;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            parsableByteArray.reset(i3);
            iL1IiiM5064il2 = m5064il(iL1IiiM5064il2, j3, parsableByteArray.getData(), i3);
            j3 += (long) i3;
            parsableByteArray.setPosition(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = parsableByteArray.readUnsignedShort();
                iArr4[i4] = parsableByteArray.readUnsignedIntToInt();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = iLil.f25916IL1Iii - ((int) (j3 - iLil.f25917ILil));
        }
        TrackOutput.CryptoData cryptoData = (TrackOutput.CryptoData) Util.castNonNull(iLil.f25915I1I);
        cryptoInfo.set(i2, iArr2, iArr4, cryptoData.encryptionKey, cryptoInfo.iv, cryptoData.cryptoMode, cryptoData.encryptedBlocks, cryptoData.clearBlocks);
        long j4 = iLil.f25917ILil;
        int i5 = (int) (j3 - j4);
        iLil.f25917ILil = j4 + ((long) i5);
        iLil.f25916IL1Iii -= i5;
        return iL1IiiM5064il2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m5061IL(IL1Iii iL1Iii, long j) {
        while (j >= iL1Iii.f25908ILil) {
            iL1Iii = iL1Iii.f25909Ilil;
        }
        return iL1Iii;
    }

    public void I1I(long j) {
        this.f5556iILLL1 = j;
        if (j != 0) {
            IL1Iii iL1Iii = this.f5555IL;
            if (j != iL1Iii.f25907IL1Iii) {
                while (this.f5556iILLL1 > iL1Iii.f25908ILil) {
                    iL1Iii = iL1Iii.f25909Ilil;
                }
                IL1Iii iL1Iii2 = iL1Iii.f25909Ilil;
                IL1Iii(iL1Iii2);
                IL1Iii iL1Iii3 = new IL1Iii(iL1Iii.f25908ILil, this.f25904ILil);
                iL1Iii.f25909Ilil = iL1Iii3;
                if (this.f5556iILLL1 == iL1Iii.f25908ILil) {
                    iL1Iii = iL1Iii3;
                }
                this.f5557lLi1LL = iL1Iii;
                if (this.f25905Ilil == iL1Iii2) {
                    this.f25905Ilil = iL1Iii3;
                    return;
                }
                return;
            }
        }
        IL1Iii(this.f5555IL);
        IL1Iii iL1Iii4 = new IL1Iii(this.f5556iILLL1, this.f25904ILil);
        this.f5555IL = iL1Iii4;
        this.f25905Ilil = iL1Iii4;
        this.f5557lLi1LL = iL1Iii4;
    }

    public final void IL1Iii(IL1Iii iL1Iii) {
        if (iL1Iii.f25906I1I) {
            IL1Iii iL1Iii2 = this.f5557lLi1LL;
            boolean z = iL1Iii2.f25906I1I;
            int i = (z ? 1 : 0) + (((int) (iL1Iii2.f25907IL1Iii - iL1Iii.f25907IL1Iii)) / this.f25904ILil);
            Allocation[] allocationArr = new Allocation[i];
            for (int i2 = 0; i2 < i; i2++) {
                allocationArr[i2] = iL1Iii.f5558IL;
                iL1Iii = iL1Iii.IL1Iii();
            }
            this.f25903IL1Iii.release(allocationArr);
        }
    }

    public void ILil(long j) {
        IL1Iii iL1Iii;
        if (j == -1) {
            return;
        }
        while (true) {
            iL1Iii = this.f5555IL;
            if (j < iL1Iii.f25908ILil) {
                break;
            }
            this.f25903IL1Iii.release(iL1Iii.f5558IL);
            this.f5555IL = this.f5555IL.IL1Iii();
        }
        if (this.f25905Ilil.f25907IL1Iii < iL1Iii.f25907IL1Iii) {
            this.f25905Ilil = iL1Iii;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m5065ILl() {
        IL1Iii(this.f5555IL);
        IL1Iii iL1Iii = new IL1Iii(0L, this.f25904ILil);
        this.f5555IL = iL1Iii;
        this.f25905Ilil = iL1Iii;
        this.f5557lLi1LL = iL1Iii;
        this.f5556iILLL1 = 0L;
        this.f25903IL1Iii.trim();
    }

    public long Ilil() {
        return this.f5556iILLL1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m5066IiL(int i) {
        IL1Iii iL1Iii = this.f5557lLi1LL;
        if (!iL1Iii.f25906I1I) {
            iL1Iii.ILil(this.f25903IL1Iii.allocate(), new IL1Iii(this.f5557lLi1LL.f25908ILil, this.f25904ILil));
        }
        return Math.min(i, (int) (this.f5557lLi1LL.f25908ILil - this.f5556iILLL1));
    }

    public void Lil() {
        this.f25905Ilil = this.f5555IL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m5067iILLL1(int i) {
        long j = this.f5556iILLL1 + ((long) i);
        this.f5556iILLL1 = j;
        IL1Iii iL1Iii = this.f5557lLi1LL;
        if (j == iL1Iii.f25908ILil) {
            this.f5557lLi1LL = iL1Iii.f25909Ilil;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m5068lIiI(DecoderInputBuffer decoderInputBuffer, SampleQueue.ILil iLil) {
        this.f25905Ilil = m5062Ll1(this.f25905Ilil, decoderInputBuffer, iLil, this.f25902I1I);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m5069llL1ii(ParsableByteArray parsableByteArray, int i) {
        while (i > 0) {
            int iM5066IiL = m5066IiL(i);
            IL1Iii iL1Iii = this.f5557lLi1LL;
            parsableByteArray.readBytes(iL1Iii.f5558IL.data, iL1Iii.I1I(this.f5556iILLL1), iM5066IiL);
            i -= iM5066IiL;
            m5067iILLL1(iM5066IiL);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5070lLi1LL(DecoderInputBuffer decoderInputBuffer, SampleQueue.ILil iLil) {
        m5062Ll1(this.f25905Ilil, decoderInputBuffer, iLil, this.f25902I1I);
    }

    public LL1IL(Allocator allocator) {
        this.f25903IL1Iii = allocator;
        int individualAllocationLength = allocator.getIndividualAllocationLength();
        this.f25904ILil = individualAllocationLength;
        this.f25902I1I = new ParsableByteArray(32);
        IL1Iii iL1Iii = new IL1Iii(0L, individualAllocationLength);
        this.f5555IL = iL1Iii;
        this.f25905Ilil = iL1Iii;
        this.f5557lLi1LL = iL1Iii;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static IL1Iii m5062Ll1(IL1Iii iL1Iii, DecoderInputBuffer decoderInputBuffer, SampleQueue.ILil iLil, ParsableByteArray parsableByteArray) {
        if (decoderInputBuffer.isEncrypted()) {
            iL1Iii = ILL(iL1Iii, decoderInputBuffer, iLil, parsableByteArray);
        }
        if (decoderInputBuffer.hasSupplementalData()) {
            parsableByteArray.reset(4);
            IL1Iii iL1IiiM5064il = m5064il(iL1Iii, iLil.f25917ILil, parsableByteArray.getData(), 4);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            iLil.f25917ILil += 4;
            iLil.f25916IL1Iii -= 4;
            decoderInputBuffer.ensureSpaceForWrite(unsignedIntToInt);
            IL1Iii iL1IiiM5063L11I = m5063L11I(iL1IiiM5064il, iLil.f25917ILil, decoderInputBuffer.data, unsignedIntToInt);
            iLil.f25917ILil += (long) unsignedIntToInt;
            int i = iLil.f25916IL1Iii - unsignedIntToInt;
            iLil.f25916IL1Iii = i;
            decoderInputBuffer.resetSupplementalData(i);
            return m5063L11I(iL1IiiM5063L11I, iLil.f25917ILil, decoderInputBuffer.supplementalData, iLil.f25916IL1Iii);
        }
        decoderInputBuffer.ensureSpaceForWrite(iLil.f25916IL1Iii);
        return m5063L11I(iL1Iii, iLil.f25917ILil, decoderInputBuffer.data, iLil.f25916IL1Iii);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static IL1Iii m5063L11I(IL1Iii iL1Iii, long j, ByteBuffer byteBuffer, int i) {
        IL1Iii iL1IiiM5061IL = m5061IL(iL1Iii, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (iL1IiiM5061IL.f25908ILil - j));
            byteBuffer.put(iL1IiiM5061IL.f5558IL.data, iL1IiiM5061IL.I1I(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == iL1IiiM5061IL.f25908ILil) {
                iL1IiiM5061IL = iL1IiiM5061IL.f25909Ilil;
            }
        }
        return iL1IiiM5061IL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static IL1Iii m5064il(IL1Iii iL1Iii, long j, byte[] bArr, int i) {
        IL1Iii iL1IiiM5061IL = m5061IL(iL1Iii, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (iL1IiiM5061IL.f25908ILil - j));
            System.arraycopy(iL1IiiM5061IL.f5558IL.data, iL1IiiM5061IL.I1I(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == iL1IiiM5061IL.f25908ILil) {
                iL1IiiM5061IL = iL1IiiM5061IL.f25909Ilil;
            }
        }
        return iL1IiiM5061IL;
    }

    public int LlLI1(DataReader dataReader, int i, boolean z) throws IOException {
        int iM5066IiL = m5066IiL(i);
        IL1Iii iL1Iii = this.f5557lLi1LL;
        int i2 = dataReader.read(iL1Iii.f5558IL.data, iL1Iii.I1I(this.f5556iILLL1), iM5066IiL);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        m5067iILLL1(i2);
        return i2;
    }
}
