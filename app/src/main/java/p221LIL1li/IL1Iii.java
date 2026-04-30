package p221LIL1li;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii {
    public static void I1I(boolean z, String str, Object... objArr) {
        if (!z) {
            throw IL1Iii(str, objArr);
        }
    }

    public static AssertionError IL1Iii(String str, Object... objArr) {
        throw new AssertionError(ILil(str, objArr));
    }

    public static String ILil(String str, Object... objArr) {
        return "INTERNAL ASSERTION FAILED: " + String.format(str, objArr);
    }
}
