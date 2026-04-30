package p158lLili;

import i1I.LlLI1;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL1Iii implements Checksum {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static LlLI1 f31168ILL = LlLI1.IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f31169I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f31170IL1Iii = 0;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f31171ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f31172Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f16991IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f16992IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f16993L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f16994iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f16995lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long f16996il;

    @Override // java.util.zip.Checksum
    public void update(int i) {
        this.f16992IiL = false;
        int i2 = this.f31172Ilil;
        switch (i2) {
            case 0:
                this.f16995lLi1LL = i & 255;
                break;
            case 1:
                this.f16995lLi1LL |= (long) ((i & 255) << 8);
                break;
            case 2:
                this.f16995lLi1LL |= (long) ((i & 255) << 16);
                break;
            case 3:
                this.f16995lLi1LL |= (((long) i) & 255) << 24;
                break;
            case 4:
                this.f16995lLi1LL = ((255 & ((long) i)) << 32) | this.f16995lLi1LL;
                break;
            case 5:
                this.f16995lLi1LL |= (((long) i) & 255) << 40;
                break;
            case 6:
                this.f16995lLi1LL |= (255 & ((long) i)) << 48;
                break;
            case 7:
                this.f16995lLi1LL |= (((long) i) & 255) << 56;
                break;
            case 8:
                this.f16994iILLL1 = i & 255;
                break;
            case 9:
                this.f16994iILLL1 |= (long) ((i & 255) << 8);
                break;
            case 10:
                this.f16994iILLL1 |= (long) ((i & 255) << 16);
                break;
            case 11:
                this.f16994iILLL1 |= (((long) i) & 255) << 24;
                break;
            case 12:
                this.f16994iILLL1 = ((255 & ((long) i)) << 32) | this.f16994iILLL1;
                break;
            case 13:
                this.f16994iILLL1 |= (((long) i) & 255) << 40;
                break;
            case 14:
                this.f16994iILLL1 |= (255 & ((long) i)) << 48;
                break;
            case 15:
                this.f16994iILLL1 |= (((long) i) & 255) << 56;
                break;
        }
        int i3 = i2 + 1;
        this.f31172Ilil = i3;
        if (i3 == 16) {
            IL1Iii(this.f16995lLi1LL, this.f16994iILLL1);
            this.f31172Ilil = 0;
        }
        this.f16991IL++;
    }

    public final long I1I(long j) {
        long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
        long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
        return j3 ^ (j3 >>> 33);
    }

    public final void ILil() {
        if (this.f16992IiL) {
            return;
        }
        this.f16992IiL = true;
        this.f16993L11I = this.f31171ILil;
        this.f16996il = this.f31169I1I;
        int i = this.f31172Ilil;
        if (i > 0) {
            if (i > 8) {
                this.f16996il = (Long.rotateLeft(this.f16994iILLL1 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ this.f16996il;
            }
            this.f16993L11I = (Long.rotateLeft(this.f16995lLi1LL * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f16993L11I;
        }
        long j = this.f16993L11I;
        int i2 = this.f16991IL;
        long j2 = this.f16996il ^ ((long) i2);
        long j3 = (j ^ ((long) i2)) + j2;
        this.f16993L11I = j3;
        this.f16996il = j2 + j3;
        this.f16993L11I = I1I(j3);
        long jI1I = I1I(this.f16996il);
        long j4 = this.f16993L11I + jI1I;
        this.f16993L11I = j4;
        this.f16996il = jI1I + j4;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        long j = this.f31170IL1Iii;
        this.f31169I1I = j;
        this.f31171ILil = j;
        this.f16991IL = 0;
        this.f31172Ilil = 0;
        this.f16992IiL = false;
        this.f16994iILLL1 = 0L;
        this.f16995lLi1LL = 0L;
        this.f16996il = 0L;
        this.f16993L11I = 0L;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        ILil();
        return this.f16993L11I;
    }

    public final void IL1Iii(long j, long j2) {
        long jRotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f31171ILil;
        this.f31171ILil = jRotateLeft;
        this.f31171ILil = ((Long.rotateLeft(jRotateLeft, 27) + this.f31169I1I) * 5) + 1390208809;
        long jRotateLeft2 = (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ this.f31169I1I;
        this.f31169I1I = jRotateLeft2;
        this.f31169I1I = ((Long.rotateLeft(jRotateLeft2, 31) + this.f31171ILil) * 5) + 944331445;
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr) {
        update(bArr, 0, bArr.length);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i, int i2) {
        this.f16992IiL = false;
        while (this.f31172Ilil != 0 && i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
        int i3 = i2 & 15;
        int i4 = (i2 + i) - i3;
        for (int i5 = i; i5 < i4; i5 += 16) {
            IL1Iii(f31168ILL.ILil(bArr, i5), f31168ILL.ILil(bArr, i5 + 8));
        }
        this.f16991IL += i4 - i;
        for (int i6 = 0; i6 < i3; i6++) {
            update(bArr[i4 + i6]);
        }
    }
}
