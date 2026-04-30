package IL1lIiiI;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: IL1lIiiI.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public double f21319IL1Iii;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ILil f21321Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public byte[] f229IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long f230IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f232iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f233lLi1LL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii f231L11I = new IL1Iii() { // from class: IL1lIiiI.l丨Li1LL
        @Override // IL1lIiiI.iILLL1.IL1Iii
        public final void sleep(long j) throws InterruptedException {
            Thread.sleep(j);
        }
    };

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f21320ILil = 0;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f21318I1I = 0;

    /* JADX INFO: renamed from: IL1lIiiI.iI丨LLL1$IL1Iii */
    public interface IL1Iii {
        void sleep(long j) throws InterruptedException;
    }

    /* JADX INFO: renamed from: IL1lIiiI.iI丨LLL1$ILil */
    public interface ILil {
        boolean IL1Iii(ByteBuffer byteBuffer, long j) throws IOException;
    }

    public long I1I() {
        return this.f232iILLL1;
    }

    public boolean IL1Iii() throws IOException {
        int i = (int) (this.f21320ILil - this.f21318I1I);
        if (i == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zIL1Iii = this.f21321Ilil.IL1Iii(ByteBuffer.wrap(this.f229IL, 0, i), this.f21318I1I);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long j = i;
        this.f230IiL += j;
        this.f232iILLL1 += jCurrentTimeMillis2;
        long jMax = Math.max(0L, (this.f233lLi1LL + j) - ((long) (jCurrentTimeMillis2 * this.f21319IL1Iii)));
        this.f233lLi1LL = jMax;
        long j2 = (long) (jMax / this.f21319IL1Iii);
        if (j2 > 0) {
            try {
                this.f231L11I.sleep(j2);
                this.f233lLi1LL = (long) (this.f233lLi1LL - (this.f21319IL1Iii * j2));
            } catch (InterruptedException unused) {
                zIL1Iii = true;
            }
        }
        this.f21318I1I = this.f21320ILil;
        return zIL1Iii;
    }

    public long ILil() {
        return this.f230IiL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m318IL(long j, byte[] bArr) throws IOException {
        long j2 = this.f21320ILil;
        if (j == j2) {
            int i = (int) (j2 - this.f21318I1I);
            int length = bArr.length + i;
            byte[] bArr2 = this.f229IL;
            if (length <= bArr2.length) {
                System.arraycopy(bArr, 0, bArr2, i, bArr.length);
                this.f21320ILil = j + ((long) bArr.length);
                return false;
            }
        }
        boolean zIL1Iii = IL1Iii();
        System.arraycopy(bArr, 0, this.f229IL, 0, bArr.length);
        this.f21318I1I = j;
        this.f21320ILil = j + ((long) bArr.length);
        return zIL1Iii;
    }

    public iILLL1(int i, double d, ILil iLil) {
        this.f229IL = new byte[i];
        this.f21319IL1Iii = d;
        this.f21321Ilil = iLil;
    }
}
