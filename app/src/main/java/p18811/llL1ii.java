package p18811;

/* JADX INFO: renamed from: 丨11.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class llL1ii extends iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f33011I1I;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        llL1ii lll1ii = (llL1ii) obj;
        String str = this.f33011I1I;
        return str == null ? lll1ii.f33011I1I == null : str.equals(lll1ii.f33011I1I);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static iILLL1 m15603l1IIi1(String str) {
        return new llL1ii(str);
    }

    public int hashCode() {
        String str = this.f33011I1I;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "(String)\"" + this.f33011I1I + "\"";
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨 */
    public int mo15564() {
        return 11;
    }

    @Override // p18811.iILLL1
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public String mo15565LLlI1() {
        return this.f33011I1I;
    }

    public llL1ii(String str) {
        this.f33011I1I = str;
    }
}
