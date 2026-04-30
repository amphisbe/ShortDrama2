package iIlLiL;

/* JADX INFO: renamed from: iIlLiL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public float f30018IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public float f30019ILil;

    public IL(float f, float f2) {
        this.f30018IL1Iii = f;
        this.f30019ILil = f2;
    }

    public float I1I() {
        return this.f30019ILil;
    }

    public boolean IL1Iii(float f, float f2) {
        return this.f30018IL1Iii == f && this.f30019ILil == f2;
    }

    public float ILil() {
        return this.f30018IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m10166IL(float f, float f2) {
        this.f30018IL1Iii = f;
        this.f30019ILil = f2;
    }

    public String toString() {
        return ILil() + "x" + I1I();
    }

    public IL() {
        this(1.0f, 1.0f);
    }
}
