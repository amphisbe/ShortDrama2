package IIllLll1;

import java.util.Arrays;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL1Iii implements Cloneable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int[] f178ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f179;

    public IL1Iii() {
        this.f179 = 0;
        this.f178ill = new int[1];
    }

    public void Lil(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (m253lLi1LL(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int[] m249lIiI(int i) {
        return new int[(i + 31) / 32];
    }

    public void I1I(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        Ilil(this.f179 + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            IL1Iii(z);
            i2--;
        }
    }

    public void IL1Iii(boolean z) {
        Ilil(this.f179 + 1);
        if (z) {
            int[] iArr = this.f178ill;
            int i = this.f179;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f179++;
    }

    public void ILil(IL1Iii iL1Iii) {
        int i = iL1Iii.f179;
        Ilil(this.f179 + i);
        for (int i2 = 0; i2 < i; i2++) {
            IL1Iii(iL1Iii.m253lLi1LL(i2));
        }
    }

    public final void Ilil(int i) {
        if (i > (this.f178ill.length << 5)) {
            int[] iArrM249lIiI = m249lIiI(i);
            int[] iArr = this.f178ill;
            System.arraycopy(iArr, 0, iArrM249lIiI, 0, iArr.length);
            this.f178ill = iArrM249lIiI;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public IL1Iii clone() {
        return new IL1Iii((int[]) this.f178ill.clone(), this.f179);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m251L11I() {
        return this.f179;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IL1Iii)) {
            return false;
        }
        IL1Iii iL1Iii = (IL1Iii) obj;
        return this.f179 == iL1Iii.f179 && Arrays.equals(this.f178ill, iL1Iii.f178ill);
    }

    public int hashCode() {
        return (this.f179 * 31) + Arrays.hashCode(this.f178ill);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m252llL1ii(IL1Iii iL1Iii) {
        if (this.f179 != iL1Iii.f179) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f178ill;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = iArr[i] ^ iL1Iii.f178ill[i];
            i++;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m253lLi1LL(int i) {
        return ((1 << (i & 31)) & this.f178ill[i / 32]) != 0;
    }

    public String toString() {
        int i = this.f179;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.f179; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m253lLi1LL(i2) ? 'X' : FilenameUtils.EXTENSION_SEPARATOR);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m254il() {
        return (this.f179 + 7) / 8;
    }

    public IL1Iii(int[] iArr, int i) {
        this.f178ill = iArr;
        this.f179 = i;
    }
}
