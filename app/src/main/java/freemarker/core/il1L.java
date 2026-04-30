package freemarker.core;

/* JADX INFO: renamed from: freemarker.core.il1L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class il1L implements LL1L11 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f14768ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f14769;

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract lIiILl1 mo9468lLi1LL();

    public final String I1I() {
        return this.f14769;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m9602IiL(String str) {
        this.f14769 = str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m9603iILLL1() {
        return this.f14768ill;
    }

    public String toString() {
        StringBuilder sb;
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("markupOutput(format=");
        sb2.append(mo9468lLi1LL().ILil());
        sb2.append(", ");
        if (this.f14768ill != null) {
            sb = new StringBuilder();
            sb.append("plainText=");
            str = this.f14768ill;
        } else {
            sb = new StringBuilder();
            sb.append("markup=");
            str = this.f14769;
        }
        sb.append(str);
        sb2.append(sb.toString());
        sb2.append(")");
        return sb2.toString();
    }

    public il1L(String str, String str2) {
        this.f14768ill = str;
        this.f14769 = str2;
    }
}
