package I1I1LL1;

/* JADX INFO: renamed from: I1I1LL1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f21039IL1Iii;

    public boolean equals(Object obj) {
        if (obj instanceof IL) {
            return ((IL) obj).f21039IL1Iii.equalsIgnoreCase(this.f21039IL1Iii);
        }
        return false;
    }

    public String toString() {
        return this.f21039IL1Iii;
    }

    public IL(String str) {
        this.f21039IL1Iii = str;
    }

    public int hashCode() {
        return toString().hashCode();
    }
}
