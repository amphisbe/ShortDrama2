package llliI;

import p110iiIIi11.IL1Iii;

/* JADX INFO: renamed from: llliI.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL implements IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31611IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31612ILil;

    @Override // p110iiIIi11.IL1Iii
    public int IL1Iii() {
        return (this.f31612ILil - this.f31611IL1Iii) + 1;
    }

    @Override // p110iiIIi11.IL1Iii
    public Object getItem(int i) {
        if (i < 0 || i >= IL1Iii()) {
            return 0;
        }
        return Integer.valueOf(this.f31611IL1Iii + i);
    }

    public lLi1LL(int i, int i2) {
        this.f31611IL1Iii = i;
        this.f31612ILil = i2;
    }
}
