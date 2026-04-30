package p070Ll1;

import android.graphics.PointF;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final PointF f23317I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final PointF f23318IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final PointF f23319ILil;

    public IL1Iii() {
        this.f23318IL1Iii = new PointF();
        this.f23319ILil = new PointF();
        this.f23317I1I = new PointF();
    }

    public PointF I1I() {
        return this.f23317I1I;
    }

    public PointF IL1Iii() {
        return this.f23318IL1Iii;
    }

    public PointF ILil() {
        return this.f23319ILil;
    }

    public void Ilil(float f, float f2) {
        this.f23319ILil.set(f, f2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2711IL(float f, float f2) {
        this.f23318IL1Iii.set(f, f2);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2712lLi1LL(float f, float f2) {
        this.f23317I1I.set(f, f2);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f23317I1I.x), Float.valueOf(this.f23317I1I.y), Float.valueOf(this.f23318IL1Iii.x), Float.valueOf(this.f23318IL1Iii.y), Float.valueOf(this.f23319ILil.x), Float.valueOf(this.f23319ILil.y));
    }

    public IL1Iii(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f23318IL1Iii = pointF;
        this.f23319ILil = pointF2;
        this.f23317I1I = pointF3;
    }
}
