package II;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f21176I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil[] f21177IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f21178ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f146IL;

    public void I1I() {
        this.f21178ILil++;
    }

    public ILil IL1Iii() {
        return this.f21177IL1Iii[this.f21178ILil];
    }

    public byte[][] ILil(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f21176I1I * i2, this.f146IL * i);
        int i3 = this.f21176I1I * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.f21177IL1Iii[i4 / i2].ILil(i);
        }
        return bArr;
    }

    public IL1Iii(int i, int i2) {
        ILil[] iLilArr = new ILil[i];
        this.f21177IL1Iii = iLilArr;
        int length = iLilArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f21177IL1Iii[i3] = new ILil(((i2 + 4) * 17) + 1);
        }
        this.f146IL = i2 * 17;
        this.f21176I1I = i;
        this.f21178ILil = -1;
    }
}
