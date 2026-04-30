package lI;

import IIllLll1.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ILL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ILL f31010ILil = new L11I(null, 0, 0);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILL f31011IL1Iii;

    public abstract void I1I(IL1Iii iL1Iii, byte[] bArr);

    public final ILL IL1Iii(int i, int i2) {
        return new L11I(this, i, i2);
    }

    public final ILL ILil(int i, int i2) {
        return new lLi1LL(this, i, i2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILL m12845IL() {
        return this.f31011IL1Iii;
    }

    public ILL(ILL ill) {
        this.f31011IL1Iii = ill;
    }
}
