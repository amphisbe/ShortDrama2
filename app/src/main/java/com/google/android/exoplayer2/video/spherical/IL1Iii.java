package com.google.android.exoplayer2.video.spherical;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.TimedValueQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f6236IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final float[] f26344IL1Iii = new float[16];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final float[] f26345ILil = new float[16];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final TimedValueQueue f26343I1I = new TimedValueQueue();

    public static void IL1Iii(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float f3 = fArr2[10];
        fArr[0] = f3 / fSqrt;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3 / fSqrt;
    }

    public static void ILil(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = -fArr2[1];
        float f3 = -fArr2[2];
        float length = Matrix.length(f, f2, f3);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    public boolean I1I(float[] fArr, long j) {
        float[] fArr2 = (float[]) this.f26343I1I.pollFloor(j);
        if (fArr2 == null) {
            return false;
        }
        ILil(this.f26345ILil, fArr2);
        if (!this.f6236IL) {
            IL1Iii(this.f26344IL1Iii, this.f26345ILil);
            this.f6236IL = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f26344IL1Iii, 0, this.f26345ILil, 0);
        return true;
    }

    public void Ilil(long j, float[] fArr) {
        this.f26343I1I.add(j, fArr);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5477IL() {
        this.f26343I1I.clear();
        this.f6236IL = false;
    }
}
