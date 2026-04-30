package p2671;

import p2671.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL1Iii extends lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lLi1LL.ILil f33978I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL.IL1Iii f33979IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL.I1I f33980ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lLi1LL) {
            lLi1LL lli1ll = (lLi1LL) obj;
            if (this.f33979IL1Iii.equals(lli1ll.IL1Iii()) && this.f33980ILil.equals(lli1ll.mo17018IL()) && this.f33978I1I.equals(lli1ll.I1I())) {
                return true;
            }
        }
        return false;
    }

    @Override // p2671.lLi1LL
    public lLi1LL.ILil I1I() {
        return this.f33978I1I;
    }

    @Override // p2671.lLi1LL
    public lLi1LL.IL1Iii IL1Iii() {
        return this.f33979IL1Iii;
    }

    @Override // p2671.lLi1LL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL.I1I mo17018IL() {
        return this.f33980ILil;
    }

    public int hashCode() {
        return ((((this.f33979IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f33980ILil.hashCode()) * 1000003) ^ this.f33978I1I.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f33979IL1Iii + ", osData=" + this.f33980ILil + ", deviceData=" + this.f33978I1I + "}";
    }

    public IL1Iii(lLi1LL.IL1Iii iL1Iii, lLi1LL.I1I i1i, lLi1LL.ILil iLil) {
        if (iL1Iii != null) {
            this.f33979IL1Iii = iL1Iii;
            if (i1i != null) {
                this.f33980ILil = i1i;
                if (iLil != null) {
                    this.f33978I1I = iLil;
                    return;
                }
                throw new NullPointerException("Null deviceData");
            }
            throw new NullPointerException("Null osData");
        }
        throw new NullPointerException("Null appData");
    }
}
