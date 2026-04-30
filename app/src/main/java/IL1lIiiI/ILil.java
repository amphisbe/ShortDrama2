package IL1lIiiI;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f21285I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final C1163ILl f21287ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f21288Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f206IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f21286IL1Iii = new byte[4096];

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f207lLi1LL = -1;

    public static long ILil(int i) {
        return (((long) i) & 4294967295L) << 3;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final int m282IiL(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int LlLI1(long j) {
        return (int) (j & 4095);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final void m283lIiI(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >> 24);
        bArr[i2 + 1] = (byte) (i >> 16);
        bArr[i2 + 2] = (byte) (i >> 8);
        bArr[i2 + 3] = (byte) i;
    }

    public boolean I1I() {
        if (C1163ILl.f21289LL1IL) {
            System.out.println("CHUNK " + this.f21285I1I + ": flushing - instance " + System.identityHashCode(this));
        }
        try {
            boolean zLlI = this.f21287ILil.llI(ByteBuffer.wrap(this.f21286IL1Iii), ((long) this.f21285I1I) * 4096);
            this.f206IL = false;
            this.f21287ILil.m304lLi1LL(this);
            return zLlI;
        } catch (IOException e) {
            throw new IndexException(new IiL(e));
        }
    }

    public void Ilil(long j, char[] cArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f21286IL1Iii);
        byteBufferWrap.position(LlLI1(j));
        byteBufferWrap.asCharBuffer().get(cArr, i, i2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public byte[] m285IL() {
        byte[] bArr = this.f21286IL1Iii;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public void Lil() {
        try {
            this.f21287ILil.m301lIII(ByteBuffer.wrap(this.f21286IL1Iii), ((long) this.f21285I1I) * 4096);
        } catch (IOException e) {
            throw new IndexException(new IiL(e));
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m286Ll1() {
        ILil iLil;
        int i = this.f21285I1I;
        if (i >= 1 && (iLil = this.f21287ILil.f216L11I[i]) != this) {
            throw new IllegalStateException("CHUNK " + this.f21285I1I + ": found two copies. Copy 1: " + System.identityHashCode(this) + ", Copy 2: " + System.identityHashCode(iLil));
        }
        if (this.f206IL) {
            return;
        }
        if (C1163ILl.f21289LL1IL) {
            System.out.println("CHUNK " + this.f21285I1I + ": dirtied - instance " + System.identityHashCode(this));
        }
        if (this.f21285I1I < 1 || this.f21287ILil.f220llL1ii == this) {
            this.f206IL = true;
            this.f21287ILil.m299iILLL1(this);
        } else {
            throw new IllegalStateException("CHUNK " + this.f21285I1I + " dirtied out of order: Only the most-recently-fetched chunk is allowed to be dirtied");
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m288iILLL1(long j) {
        return m282IiL(this.f21286IL1Iii, LlLI1(j));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m289llL1ii(long j, int i) {
        this.f21287ILil.m303llL1ii().m324il(j, i);
    }

    public ILil(C1163ILl c1163ILl, int i) {
        this.f21287ILil = c1163ILl;
        this.f21285I1I = i;
    }

    public void IL1Iii(long j, int i) {
        m286Ll1();
        int iLlLI1 = LlLI1(j);
        int i2 = iLlLI1 + i;
        if (i2 <= this.f21286IL1Iii.length) {
            while (iLlLI1 < i2) {
                this.f21286IL1Iii[iLlLI1] = 0;
                iLlLI1++;
            }
            m289llL1ii(j, i);
            return;
        }
        throw new IndexException("Attempting to clear beyond end of chunk. Chunk = " + this.f21285I1I + ", offset = " + j + ", length = " + i);
    }

    public short ILL(long j) {
        int iLlLI1 = LlLI1(j);
        byte[] bArr = this.f21286IL1Iii;
        return (short) ((bArr[iLlLI1 + 1] & 255) | (bArr[iLlLI1] << 8));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m284ILl(long j, int i) {
        m286Ll1();
        m283lIiI(i, this.f21286IL1Iii, LlLI1(j));
        m289llL1ii(j, 4);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long m287L11I(long j) {
        int iLlLI1 = LlLI1(j);
        byte[] bArr = this.f21286IL1Iii;
        return (((long) bArr[iLlLI1 + 7]) & 255) | ((((long) bArr[iLlLI1]) & 255) << 56) | ((((long) bArr[iLlLI1 + 1]) & 255) << 48) | ((((long) bArr[iLlLI1 + 2]) & 255) << 40) | ((((long) bArr[iLlLI1 + 3]) & 255) << 32) | ((((long) bArr[iLlLI1 + 4]) & 255) << 24) | ((((long) bArr[iLlLI1 + 5]) & 255) << 16) | ((((long) bArr[iLlLI1 + 6]) & 255) << 8);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m290lLi1LL(long j, char[] cArr, int i, int i2) {
        int iLlLI1 = LlLI1(j);
        for (int i3 = 0; i3 < i2; i3++) {
            cArr[i + i3] = (char) (this.f21286IL1Iii[iLlLI1 + i3] & 255);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long m291il(long j) {
        return C1163ILl.iIlLiL(this.f21286IL1Iii, LlLI1(j));
    }
}
