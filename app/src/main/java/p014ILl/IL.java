package p014ILl;

import iIi1.AbstractC3359il;

/* JADX INFO: renamed from: IL丨丨l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final float[] f21381IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int[] f21382ILil;

    public int I1I() {
        return this.f21382ILil.length;
    }

    public int[] IL1Iii() {
        return this.f21382ILil;
    }

    public float[] ILil() {
        return this.f21381IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m345IL(IL il2, IL il3, float f) {
        if (il2.f21382ILil.length == il3.f21382ILil.length) {
            for (int i = 0; i < il2.f21382ILil.length; i++) {
                this.f21381IL1Iii[i] = AbstractC3359il.m10141L11I(il2.f21381IL1Iii[i], il3.f21381IL1Iii[i], f);
                this.f21382ILil[i] = iIi1.IL.I1I(f, il2.f21382ILil[i], il3.f21382ILil[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + il2.f21382ILil.length + " vs " + il3.f21382ILil.length + ")");
    }

    public IL(float[] fArr, int[] iArr) {
        this.f21381IL1Iii = fArr;
        this.f21382ILil = iArr;
    }
}
