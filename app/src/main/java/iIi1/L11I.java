package iIi1;

/* JADX INFO: renamed from: iIi1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public float f29982IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29983ILil;

    public void IL1Iii(float f) {
        float f2 = this.f29982IL1Iii + f;
        this.f29982IL1Iii = f2;
        int i = this.f29983ILil + 1;
        this.f29983ILil = i;
        if (i == Integer.MAX_VALUE) {
            this.f29982IL1Iii = f2 / 2.0f;
            this.f29983ILil = i / 2;
        }
    }
}
