package p123iliiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30443IL1Iii;

    public static I1I ILil(String str) {
        return new I1I(str);
    }

    public String IL1Iii() {
        return this.f30443IL1Iii;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I1I) {
            return this.f30443IL1Iii.equals(((I1I) obj).f30443IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return this.f30443IL1Iii.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f30443IL1Iii + "\"}";
    }

    public I1I(String str) {
        if (str != null) {
            this.f30443IL1Iii = str;
            return;
        }
        throw new NullPointerException("name is null");
    }
}
