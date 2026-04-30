package IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil implements IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static ILil f21248IL1Iii;

    public static ILil IL1Iii() {
        if (f21248IL1Iii == null) {
            f21248IL1Iii = new ILil();
        }
        return f21248IL1Iii;
    }

    @Override // IL.IL1Iii
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
