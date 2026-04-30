package p034Il;

import io.adjoe.sdk.internal.I11L;

/* JADX INFO: renamed from: I丨l.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iI1iI extends AbstractC1212i implements Comparable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f853IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public long f854L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f855LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f856ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f857;

    public final void I1I(long j) {
        this.f854L11 = j;
    }

    public final String IL1Iii() {
        return this.f853IIiI;
    }

    public final void ILil(int i) {
        this.f856ill = i;
    }

    public final int Ilil() {
        return this.f856ill;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1219IL(String str) {
        this.f853IIiI = str;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String m1220IiL() {
        return this.f857;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final long m1221L11I() {
        return this.f854L11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return I11L.m10802IiL(this.f856ill, ((iI1iI) obj).f856ill);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iI1iI.class != obj.getClass()) {
            return false;
        }
        iI1iI ii1ii = (iI1iI) obj;
        if (this.f856ill == ii1ii.f856ill && this.f854L11 == ii1ii.f854L11 && this.f855LlIl == ii1ii.f855LlIl && I11L.LL1IL(this.f857, ii1ii.f857)) {
            return I11L.LL1IL(this.f853IIiI, ii1ii.f853IIiI);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f856ill * 31;
        String str = this.f857;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.f854L11;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f855LlIl;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.f853IIiI;
        return i3 + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1222iILLL1(String str) {
        this.f857 = str;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1223lLi1LL(long j) {
        this.f855LlIl = j;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final long m1224il() {
        return this.f855LlIl;
    }

    public final String toString() {
        return super.toString();
    }
}
