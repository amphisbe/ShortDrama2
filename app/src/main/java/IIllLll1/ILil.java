package IIllLll1;

import java.util.Arrays;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILil implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final int f180L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final int[] f181LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f182ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f183;

    public ILil(int i) {
        this(i, i);
    }

    public ILil(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f182ill = i;
        this.f183 = i2;
        int i3 = (i + 31) / 32;
        this.f180L11 = i3;
        this.f181LlIl = new int[i3 * i2];
    }

    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public ILil clone() {
        return new ILil(this.f182ill, this.f183, this.f180L11, (int[]) this.f181LlIl.clone());
    }

    public final String IL1Iii(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f183 * (this.f182ill + 1));
        for (int i = 0; i < this.f183; i++) {
            for (int i2 = 0; i2 < this.f182ill; i2++) {
                sb.append(m255IL(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public void ILil() {
        int length = this.f181LlIl.length;
        for (int i = 0; i < length; i++) {
            this.f181LlIl[i] = 0;
        }
    }

    public int Ilil() {
        return this.f183;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m255IL(int i, int i2) {
        return ((this.f181LlIl[(i2 * this.f180L11) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m256L11I(int i, int i2) {
        int i3 = (i2 * this.f180L11) + (i / 32);
        int[] iArr = this.f181LlIl;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        return this.f182ill == iLil.f182ill && this.f183 == iLil.f183 && this.f180L11 == iLil.f180L11 && Arrays.equals(this.f181LlIl, iLil.f181LlIl);
    }

    public int hashCode() {
        int i = this.f182ill;
        return (((((((i * 31) + i) * 31) + this.f183) * 31) + this.f180L11) * 31) + Arrays.hashCode(this.f181LlIl);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m257lIiI(String str, String str2) {
        return IL1Iii(str, str2, IOUtils.LINE_SEPARATOR_UNIX);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m258lLi1LL() {
        return this.f182ill;
    }

    public String toString() {
        return m257lIiI("X ", "  ");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m259il(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.f183 || i5 > this.f182ill) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.f180L11 * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.f181LlIl;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public ILil(int i, int i2, int i3, int[] iArr) {
        this.f182ill = i;
        this.f183 = i2;
        this.f180L11 = i3;
        this.f181LlIl = iArr;
    }
}
