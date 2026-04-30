package com.google.common.math;

import p016IiL.LlLI1;

/* JADX INFO: renamed from: com.google.common.math.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: com.google.common.math.l丨Li1LL$I1I */
    public static final class I1I extends lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final I1I f26657IL1Iii = new I1I();

        public String toString() {
            return "NaN";
        }
    }

    /* JADX INFO: renamed from: com.google.common.math.l丨Li1LL$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final double f26658IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final double f26659ILil;

        public ILil(double d, double d2) {
            this.f26658IL1Iii = d;
            this.f26659ILil = d2;
        }

        public lLi1LL IL1Iii(double d) {
            LlLI1.m409IL(!Double.isNaN(d));
            if (com.google.common.math.I1I.I1I(d)) {
                return new IL(d, this.f26659ILil - (this.f26658IL1Iii * d));
            }
            return new C0417lLi1LL(this.f26658IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.common.math.l丨Li1LL$I丨L, reason: invalid class name */
    public static final class IL extends lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public lLi1LL f26660I1I = null;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final double f26661IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final double f26662ILil;

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f26661IL1Iii), Double.valueOf(this.f26662ILil));
        }

        public IL(double d, double d2) {
            this.f26661IL1Iii = d;
            this.f26662ILil = d2;
        }
    }

    /* JADX INFO: renamed from: com.google.common.math.l丨Li1LL$l丨Li1LL, reason: invalid class name and collision with other inner class name */
    public static final class C0417lLi1LL extends lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final double f26663IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public lLi1LL f26664ILil = null;

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f26663IL1Iii));
        }

        public C0417lLi1LL(double d) {
            this.f26663IL1Iii = d;
        }
    }

    public static lLi1LL IL1Iii() {
        return I1I.f26657IL1Iii;
    }

    public static ILil I1I(double d, double d2) {
        boolean z;
        if (com.google.common.math.I1I.I1I(d) && com.google.common.math.I1I.I1I(d2)) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m409IL(z);
        return new ILil(d, d2);
    }

    public static lLi1LL ILil(double d) {
        LlLI1.m409IL(com.google.common.math.I1I.I1I(d));
        return new IL(0.0d, d);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lLi1LL m6349IL(double d) {
        LlLI1.m409IL(com.google.common.math.I1I.I1I(d));
        return new C0417lLi1LL(d);
    }
}
