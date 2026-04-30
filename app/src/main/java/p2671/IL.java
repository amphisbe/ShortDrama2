package p2671;

import p2671.lLi1LL;

/* JADX INFO: renamed from: 丨丨1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL extends lLi1LL.I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f33985I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33986IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33987ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lLi1LL.I1I) {
            lLi1LL.I1I i1i = (lLi1LL.I1I) obj;
            if (this.f33986IL1Iii.equals(i1i.mo17022IL()) && this.f33987ILil.equals(i1i.I1I()) && this.f33985I1I == i1i.ILil()) {
                return true;
            }
        }
        return false;
    }

    @Override // p2671.lLi1LL.I1I
    public String I1I() {
        return this.f33987ILil;
    }

    @Override // p2671.lLi1LL.I1I
    public boolean ILil() {
        return this.f33985I1I;
    }

    @Override // p2671.lLi1LL.I1I
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String mo17022IL() {
        return this.f33986IL1Iii;
    }

    public int hashCode() {
        return ((((this.f33986IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f33987ILil.hashCode()) * 1000003) ^ (this.f33985I1I ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.f33986IL1Iii + ", osCodeName=" + this.f33987ILil + ", isRooted=" + this.f33985I1I + "}";
    }

    public IL(String str, String str2, boolean z) {
        if (str != null) {
            this.f33986IL1Iii = str;
            if (str2 != null) {
                this.f33987ILil = str2;
                this.f33985I1I = z;
                return;
            }
            throw new NullPointerException("Null osCodeName");
        }
        throw new NullPointerException("Null osRelease");
    }
}
