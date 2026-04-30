package freemarker.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class LliLiLl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public LiiLIiIL[] f29564IL1Iii = new LiiLIiIL[8];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29565ILil;

    public void I1I(LiiLIiIL liiLIiIL) {
        int i = this.f29565ILil;
        int i2 = i + 1;
        this.f29565ILil = i2;
        LiiLIiIL[] liiLIiILArr = this.f29564IL1Iii;
        if (liiLIiILArr.length < i2) {
            LiiLIiIL[] liiLIiILArr2 = new LiiLIiIL[i2 * 2];
            for (int i3 = 0; i3 < liiLIiILArr.length; i3++) {
                liiLIiILArr2[i3] = liiLIiILArr[i3];
            }
            this.f29564IL1Iii = liiLIiILArr2;
            liiLIiILArr = liiLIiILArr2;
        }
        liiLIiILArr[i] = liiLIiIL;
    }

    public LiiLIiIL IL1Iii(int i) {
        return this.f29564IL1Iii[i];
    }

    public void ILil() {
        LiiLIiIL[] liiLIiILArr = this.f29564IL1Iii;
        int i = this.f29565ILil - 1;
        this.f29565ILil = i;
        liiLIiILArr[i] = null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m9538IL() {
        return this.f29565ILil;
    }
}
