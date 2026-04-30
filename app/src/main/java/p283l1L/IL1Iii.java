package p283l1L;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.mkv.EbmlProcessor;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class IL1Iii implements p283l1L.ILil {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f34099Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public EbmlProcessor f20437IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f20438iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f20439lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f34097IL1Iii = new byte[8];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayDeque f34098ILil = new ArrayDeque();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lLi1LL f34096I1I = new lLi1LL();

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f34100IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f34101ILil;

        public ILil(int i, long j) {
            this.f34100IL1Iii = i;
            this.f34101ILil = j;
        }
    }

    @Override // p283l1L.ILil
    public void reset() {
        this.f34099Ilil = 0;
        this.f34098ILil.clear();
        this.f34096I1I.Ilil();
    }

    public static String Ilil(ExtractorInput extractorInput, int i) throws IOException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        extractorInput.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // p283l1L.ILil
    public void IL1Iii(EbmlProcessor ebmlProcessor) {
        this.f20437IL = ebmlProcessor;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long m17195IL(ExtractorInput extractorInput, int i) throws IOException {
        extractorInput.readFully(this.f34097IL1Iii, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.f34097IL1Iii[i2] & 255));
        }
        return j;
    }

    @Override // p283l1L.ILil
    public boolean read(ExtractorInput extractorInput) throws IOException {
        Assertions.checkStateNotNull(this.f20437IL);
        while (true) {
            ILil iLil = (ILil) this.f34098ILil.peek();
            if (iLil != null && extractorInput.getPosition() >= iLil.f34101ILil) {
                this.f20437IL.endMasterElement(((ILil) this.f34098ILil.pop()).f34100IL1Iii);
                return true;
            }
            if (this.f34099Ilil == 0) {
                long jM17196IL = this.f34096I1I.m17196IL(extractorInput, true, false, 4);
                if (jM17196IL == -2) {
                    jM17196IL = ILil(extractorInput);
                }
                if (jM17196IL == -1) {
                    return false;
                }
                this.f20439lLi1LL = (int) jM17196IL;
                this.f34099Ilil = 1;
            }
            if (this.f34099Ilil == 1) {
                this.f20438iILLL1 = this.f34096I1I.m17196IL(extractorInput, false, true, 8);
                this.f34099Ilil = 2;
            }
            int elementType = this.f20437IL.getElementType(this.f20439lLi1LL);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = extractorInput.getPosition();
                    this.f34098ILil.push(new ILil(this.f20439lLi1LL, this.f20438iILLL1 + position));
                    this.f20437IL.startMasterElement(this.f20439lLi1LL, position, this.f20438iILLL1);
                    this.f34099Ilil = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j = this.f20438iILLL1;
                    if (j <= 8) {
                        this.f20437IL.integerElement(this.f20439lLi1LL, m17195IL(extractorInput, (int) j));
                        this.f34099Ilil = 0;
                        return true;
                    }
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid integer size: ");
                    sb.append(j);
                    throw ParserException.createForMalformedContainer(sb.toString(), null);
                }
                if (elementType == 3) {
                    long j2 = this.f20438iILLL1;
                    if (j2 <= 2147483647L) {
                        this.f20437IL.stringElement(this.f20439lLi1LL, Ilil(extractorInput, (int) j2));
                        this.f34099Ilil = 0;
                        return true;
                    }
                    StringBuilder sb2 = new StringBuilder(41);
                    sb2.append("String element size: ");
                    sb2.append(j2);
                    throw ParserException.createForMalformedContainer(sb2.toString(), null);
                }
                if (elementType == 4) {
                    this.f20437IL.binaryElement(this.f20439lLi1LL, (int) this.f20438iILLL1, extractorInput);
                    this.f34099Ilil = 0;
                    return true;
                }
                if (elementType != 5) {
                    StringBuilder sb3 = new StringBuilder(32);
                    sb3.append("Invalid element type ");
                    sb3.append(elementType);
                    throw ParserException.createForMalformedContainer(sb3.toString(), null);
                }
                long j3 = this.f20438iILLL1;
                if (j3 == 4 || j3 == 8) {
                    this.f20437IL.floatElement(this.f20439lLi1LL, I1I(extractorInput, (int) j3));
                    this.f34099Ilil = 0;
                    return true;
                }
                StringBuilder sb4 = new StringBuilder(40);
                sb4.append("Invalid float size: ");
                sb4.append(j3);
                throw ParserException.createForMalformedContainer(sb4.toString(), null);
            }
            extractorInput.skipFully((int) this.f20438iILLL1);
            this.f34099Ilil = 0;
        }
    }

    public final double I1I(ExtractorInput extractorInput, int i) throws IOException {
        long jM17195IL = m17195IL(extractorInput, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) jM17195IL);
        }
        return Double.longBitsToDouble(jM17195IL);
    }

    public final long ILil(ExtractorInput extractorInput) throws IOException {
        extractorInput.resetPeekPosition();
        while (true) {
            extractorInput.peekFully(this.f34097IL1Iii, 0, 4);
            int iI1I = lLi1LL.I1I(this.f34097IL1Iii[0]);
            if (iI1I != -1 && iI1I <= 4) {
                int iIL1Iii = (int) lLi1LL.IL1Iii(this.f34097IL1Iii, iI1I, false);
                if (this.f20437IL.isLevel1Element(iIL1Iii)) {
                    extractorInput.skipFully(iI1I);
                    return iIL1Iii;
                }
            }
            extractorInput.skipFully(1);
        }
    }
}
