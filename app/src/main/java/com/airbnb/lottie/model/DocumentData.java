package com.airbnb.lottie.model;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class DocumentData {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public float f24609I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f24610IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f24611ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f24612ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f24613Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Justification f3627IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f3628IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f3629L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float f3630iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f3631lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f3632il;

    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f, Justification justification, int i, float f2, float f3, int i2, int i3, float f4, boolean z) {
        IL1Iii(str, str2, f, justification, i, f2, f3, i2, i3, f4, z);
    }

    public void IL1Iii(String str, String str2, float f, Justification justification, int i, float f2, float f3, int i2, int i3, float f4, boolean z) {
        this.f24610IL1Iii = str;
        this.f24612ILil = str2;
        this.f24609I1I = f;
        this.f3627IL = justification;
        this.f24613Ilil = i;
        this.f3631lLi1LL = f2;
        this.f3630iILLL1 = f3;
        this.f3628IiL = i2;
        this.f3629L11I = i3;
        this.f3632il = f4;
        this.f24611ILL = z;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f24610IL1Iii.hashCode() * 31) + this.f24612ILil.hashCode()) * 31) + this.f24609I1I)) * 31) + this.f3627IL.ordinal()) * 31) + this.f24613Ilil;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f3631lLi1LL);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f3628IiL;
    }

    public DocumentData() {
    }
}
