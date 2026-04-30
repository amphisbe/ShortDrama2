package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: renamed from: com.google.android.exoplayer2.i丨1I1I1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class i1I1I1l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f25803I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MediaSource.MediaPeriodId f25804IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f25805ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f25806Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f5415IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f5416IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean f5417L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f5418iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f5419lLi1LL;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i1I1I1l.class == obj.getClass()) {
            i1I1I1l i1i1i1l = (i1I1I1l) obj;
            if (this.f25805ILil == i1i1i1l.f25805ILil && this.f25803I1I == i1i1i1l.f25803I1I && this.f5415IL == i1i1i1l.f5415IL && this.f25806Ilil == i1i1i1l.f25806Ilil && this.f5419lLi1LL == i1i1i1l.f5419lLi1LL && this.f5418iILLL1 == i1i1i1l.f5418iILLL1 && this.f5416IiL == i1i1i1l.f5416IiL && this.f5417L11I == i1i1i1l.f5417L11I && Util.areEqual(this.f25804IL1Iii, i1i1i1l.f25804IL1Iii)) {
                return true;
            }
        }
        return false;
    }

    public i1I1I1l(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        Assertions.checkArgument(!z4 || z2);
        Assertions.checkArgument(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        Assertions.checkArgument(z5);
        this.f25804IL1Iii = mediaPeriodId;
        this.f25805ILil = j;
        this.f25803I1I = j2;
        this.f5415IL = j3;
        this.f25806Ilil = j4;
        this.f5419lLi1LL = z;
        this.f5418iILLL1 = z2;
        this.f5416IiL = z3;
        this.f5417L11I = z4;
    }

    public i1I1I1l IL1Iii(long j) {
        return j == this.f25803I1I ? this : new i1I1I1l(this.f25804IL1Iii, this.f25805ILil, j, this.f5415IL, this.f25806Ilil, this.f5419lLi1LL, this.f5418iILLL1, this.f5416IiL, this.f5417L11I);
    }

    public i1I1I1l ILil(long j) {
        return j == this.f25805ILil ? this : new i1I1I1l(this.f25804IL1Iii, j, this.f25803I1I, this.f5415IL, this.f25806Ilil, this.f5419lLi1LL, this.f5418iILLL1, this.f5416IiL, this.f5417L11I);
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f25804IL1Iii.hashCode()) * 31) + ((int) this.f25805ILil)) * 31) + ((int) this.f25803I1I)) * 31) + ((int) this.f5415IL)) * 31) + ((int) this.f25806Ilil)) * 31) + (this.f5419lLi1LL ? 1 : 0)) * 31) + (this.f5418iILLL1 ? 1 : 0)) * 31) + (this.f5416IiL ? 1 : 0)) * 31) + (this.f5417L11I ? 1 : 0);
    }
}
