package p070Ll1;

/* JADX INFO: renamed from: Ll丨1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final float f23327I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f23328IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final float f23329ILil;

    public boolean IL1Iii(String str) {
        if (this.f23328IL1Iii.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f23328IL1Iii.endsWith("\r")) {
            String str2 = this.f23328IL1Iii;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public IiL(String str, float f, float f2) {
        this.f23328IL1Iii = str;
        this.f23327I1I = f2;
        this.f23329ILil = f;
    }
}
