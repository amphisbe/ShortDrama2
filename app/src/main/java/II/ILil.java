package II;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f21179IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f21180ILil = 0;

    public void IL1Iii(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f21180ILil;
            this.f21180ILil = i3 + 1;
            I1I(i3, z);
        }
    }

    public final void I1I(int i, boolean z) {
        this.f21179IL1Iii[i] = z ? (byte) 1 : (byte) 0;
    }

    public byte[] ILil(int i) {
        int length = this.f21179IL1Iii.length * i;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = this.f21179IL1Iii[i2 / i];
        }
        return bArr;
    }

    public ILil(int i) {
        this.f21179IL1Iii = new byte[i];
    }
}
