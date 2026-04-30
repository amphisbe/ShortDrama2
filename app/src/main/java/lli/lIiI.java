package Lli;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: renamed from: Lli.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lIiI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f23260I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f23261IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f23263ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f23264Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f2225IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f2226IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f2227L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f2228iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f2229lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int[] f2230il = new int[255];

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final ParsableByteArray f23262ILL = new ParsableByteArray(255);

    public void ILil() {
        this.f23261IL1Iii = 0;
        this.f23263ILil = 0;
        this.f23260I1I = 0L;
        this.f2225IL = 0L;
        this.f23264Ilil = 0L;
        this.f2229lLi1LL = 0L;
        this.f2228iILLL1 = 0;
        this.f2226IiL = 0;
        this.f2227L11I = 0;
    }

    public boolean I1I(ExtractorInput extractorInput) {
        return m2679IL(extractorInput, -1L);
    }

    public boolean IL1Iii(ExtractorInput extractorInput, boolean z) throws ParserException {
        ILil();
        this.f23262ILL.reset(27);
        if (!ExtractorUtil.peekFullyQuietly(extractorInput, this.f23262ILL.getData(), 0, 27, z) || this.f23262ILL.readUnsignedInt() != 1332176723) {
            return false;
        }
        int unsignedByte = this.f23262ILL.readUnsignedByte();
        this.f23261IL1Iii = unsignedByte;
        if (unsignedByte != 0) {
            if (z) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.f23263ILil = this.f23262ILL.readUnsignedByte();
        this.f23260I1I = this.f23262ILL.readLittleEndianLong();
        this.f2225IL = this.f23262ILL.readLittleEndianUnsignedInt();
        this.f23264Ilil = this.f23262ILL.readLittleEndianUnsignedInt();
        this.f2229lLi1LL = this.f23262ILL.readLittleEndianUnsignedInt();
        int unsignedByte2 = this.f23262ILL.readUnsignedByte();
        this.f2228iILLL1 = unsignedByte2;
        this.f2226IiL = unsignedByte2 + 27;
        this.f23262ILL.reset(unsignedByte2);
        if (!ExtractorUtil.peekFullyQuietly(extractorInput, this.f23262ILL.getData(), 0, this.f2228iILLL1, z)) {
            return false;
        }
        for (int i = 0; i < this.f2228iILLL1; i++) {
            this.f2230il[i] = this.f23262ILL.readUnsignedByte();
            this.f2227L11I += this.f2230il[i];
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r9.getPosition() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9.skip(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return false;
     */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m2679IL(com.google.android.exoplayer2.extractor.ExtractorInput r9, long r10) throws java.io.IOException {
        /*
            r8 = this;
            long r0 = r9.getPosition()
            long r2 = r9.getPeekPosition()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.f23262ILL
            r3 = 4
            r0.reset(r3)
        L1a:
            r4 = -1
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r4 = r9.getPosition()
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L51
        L2b:
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r8.f23262ILL
            byte[] r4 = r4.getData()
            boolean r4 = com.google.android.exoplayer2.extractor.ExtractorUtil.peekFullyQuietly(r9, r4, r1, r3, r2)
            if (r4 == 0) goto L51
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.f23262ILL
            r0.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.f23262ILL
            long r4 = r0.readUnsignedInt()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L4d
            r9.resetPeekPosition()
            return r2
        L4d:
            r9.skipFully(r2)
            goto L1a
        L51:
            if (r0 == 0) goto L5b
            long r3 = r9.getPosition()
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L63
        L5b:
            int r3 = r9.skip(r2)
            r4 = -1
            if (r3 == r4) goto L63
            goto L51
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Lli.lIiI.m2679IL(com.google.android.exoplayer2.extractor.ExtractorInput, long):boolean");
    }
}
