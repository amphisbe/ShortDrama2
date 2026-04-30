package com.google.firebase;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL1Iii extends lIiI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f26736I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f26737IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f26738ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lIiI) {
            lIiI liii = (lIiI) obj;
            if (this.f26737IL1Iii == liii.I1I() && this.f26738ILil == liii.ILil() && this.f26736I1I == liii.mo6429IL()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.lIiI
    public long I1I() {
        return this.f26737IL1Iii;
    }

    @Override // com.google.firebase.lIiI
    public long ILil() {
        return this.f26738ILil;
    }

    @Override // com.google.firebase.lIiI
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long mo6429IL() {
        return this.f26736I1I;
    }

    public int hashCode() {
        long j = this.f26737IL1Iii;
        long j2 = this.f26738ILil;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f26736I1I;
        return i ^ ((int) ((j3 >>> 32) ^ j3));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f26737IL1Iii + ", elapsedRealtime=" + this.f26738ILil + ", uptimeMillis=" + this.f26736I1I + "}";
    }

    public IL1Iii(long j, long j2, long j3) {
        this.f26737IL1Iii = j;
        this.f26738ILil = j2;
        this.f26736I1I = j3;
    }
}
