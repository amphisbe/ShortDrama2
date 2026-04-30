package I1I1LL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f21037IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f21038ILil;

    public String IL1Iii() {
        return this.f21037IL1Iii;
    }

    public String ILil() {
        return this.f21038ILil;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ILil) {
            ILil iLil = (ILil) obj;
            if (iLil.f21037IL1Iii.equalsIgnoreCase(this.f21037IL1Iii) && iLil.f21038ILil.equalsIgnoreCase(this.f21038ILil)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return this.f21037IL1Iii + ": " + this.f21038ILil;
    }

    public ILil(String str, String str2) {
        this.f21037IL1Iii = str;
        this.f21038ILil = str2;
    }

    public int hashCode() {
        return toString().hashCode();
    }
}
