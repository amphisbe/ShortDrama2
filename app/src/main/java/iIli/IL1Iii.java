package iIli;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL1Iii implements Comparable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final IL1Iii f15275L11 = ILil("", "");

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f15276ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f15277;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && IL1Iii.class == obj.getClass()) {
            IL1Iii iL1Iii = (IL1Iii) obj;
            if (this.f15276ill.equals(iL1Iii.f15276ill) && this.f15277.equals(iL1Iii.f15277)) {
                return true;
            }
        }
        return false;
    }

    public static IL1Iii ILil(String str, String str2) {
        return new IL1Iii(str, str2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public int compareTo(IL1Iii iL1Iii) {
        int iCompareTo = this.f15276ill.compareTo(iL1Iii.f15276ill);
        return iCompareTo != 0 ? iCompareTo : this.f15277.compareTo(iL1Iii.f15277);
    }

    public int hashCode() {
        return (this.f15276ill.hashCode() * 31) + this.f15277.hashCode();
    }

    public String toString() {
        return "DatabaseId(" + this.f15276ill + ", " + this.f15277 + ")";
    }

    public IL1Iii(String str, String str2) {
        this.f15276ill = str;
        this.f15277 = str2;
    }
}
