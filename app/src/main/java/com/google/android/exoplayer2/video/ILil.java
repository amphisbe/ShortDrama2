package com.google.android.exoplayer2.video;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f26319I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f26320IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public IL1Iii f26321ILil = new IL1Iii();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f26322Ilil = -9223372036854775807L;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f6177IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f6178lLi1LL;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public long f26323I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f26324IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public long f26325ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f26326Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f6179IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f6180IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final boolean[] f6181iILLL1 = new boolean[15];

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public long f6182lLi1LL;

        public static int I1I(long j) {
            return (int) (j % 15);
        }

        public long IL1Iii() {
            long j = this.f26326Ilil;
            if (j == 0) {
                return 0L;
            }
            return this.f6182lLi1LL / j;
        }

        public long ILil() {
            return this.f6182lLi1LL;
        }

        public boolean Ilil() {
            return this.f6179IL > 15 && this.f6180IiL == 0;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m5457IL() {
            long j = this.f6179IL;
            if (j == 0) {
                return false;
            }
            return this.f6181iILLL1[I1I(j - 1)];
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m5458iILLL1() {
            this.f6179IL = 0L;
            this.f26326Ilil = 0L;
            this.f6182lLi1LL = 0L;
            this.f6180IiL = 0;
            Arrays.fill(this.f6181iILLL1, false);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m5459lLi1LL(long j) {
            long j2 = this.f6179IL;
            if (j2 == 0) {
                this.f26324IL1Iii = j;
            } else if (j2 == 1) {
                long j3 = j - this.f26324IL1Iii;
                this.f26325ILil = j3;
                this.f6182lLi1LL = j3;
                this.f26326Ilil = 1L;
            } else {
                long j4 = j - this.f26323I1I;
                int iI1I = I1I(j2);
                if (Math.abs(j4 - this.f26325ILil) <= 1000000) {
                    this.f26326Ilil++;
                    this.f6182lLi1LL += j4;
                    boolean[] zArr = this.f6181iILLL1;
                    if (zArr[iI1I]) {
                        zArr[iI1I] = false;
                        this.f6180IiL--;
                    }
                } else {
                    boolean[] zArr2 = this.f6181iILLL1;
                    if (!zArr2[iI1I]) {
                        zArr2[iI1I] = true;
                        this.f6180IiL++;
                    }
                }
            }
            this.f6179IL++;
            this.f26323I1I = j;
        }
    }

    public int I1I() {
        return this.f6178lLi1LL;
    }

    public boolean Ilil() {
        return this.f26320IL1Iii.Ilil();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m5455iILLL1() {
        this.f26320IL1Iii.m5458iILLL1();
        this.f26321ILil.m5458iILLL1();
        this.f26319I1I = false;
        this.f26322Ilil = -9223372036854775807L;
        this.f6178lLi1LL = 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5456lLi1LL(long j) {
        this.f26320IL1Iii.m5459lLi1LL(j);
        if (this.f26320IL1Iii.Ilil() && !this.f6177IL) {
            this.f26319I1I = false;
        } else if (this.f26322Ilil != -9223372036854775807L) {
            if (!this.f26319I1I || this.f26321ILil.m5457IL()) {
                this.f26321ILil.m5458iILLL1();
                this.f26321ILil.m5459lLi1LL(this.f26322Ilil);
            }
            this.f26319I1I = true;
            this.f26321ILil.m5459lLi1LL(j);
        }
        if (this.f26319I1I && this.f26321ILil.Ilil()) {
            IL1Iii iL1Iii = this.f26320IL1Iii;
            this.f26320IL1Iii = this.f26321ILil;
            this.f26321ILil = iL1Iii;
            this.f26319I1I = false;
            this.f6177IL = false;
        }
        this.f26322Ilil = j;
        this.f6178lLi1LL = this.f26320IL1Iii.Ilil() ? 0 : this.f6178lLi1LL + 1;
    }

    public long IL1Iii() {
        if (Ilil()) {
            return this.f26320IL1Iii.IL1Iii();
        }
        return -9223372036854775807L;
    }

    public float ILil() {
        if (Ilil()) {
            return (float) (1.0E9d / this.f26320IL1Iii.IL1Iii());
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m5454IL() {
        if (Ilil()) {
            return this.f26320IL1Iii.ILil();
        }
        return -9223372036854775807L;
    }
}
