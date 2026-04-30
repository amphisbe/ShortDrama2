package p163li;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii extends iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f31325IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31326ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iILLL1) {
            iILLL1 iilll1 = (iILLL1) obj;
            if (this.f31325IL1Iii.equals(iilll1.ILil()) && this.f31326ILil.equals(iilll1.I1I())) {
                return true;
            }
        }
        return false;
    }

    @Override // p163li.iILLL1
    public String I1I() {
        return this.f31326ILil;
    }

    @Override // p163li.iILLL1
    public String ILil() {
        return this.f31325IL1Iii;
    }

    public int hashCode() {
        return ((this.f31325IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f31326ILil.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f31325IL1Iii + ", version=" + this.f31326ILil + "}";
    }

    public IL1Iii(String str, String str2) {
        if (str != null) {
            this.f31325IL1Iii = str;
            if (str2 != null) {
                this.f31326ILil = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }
}
