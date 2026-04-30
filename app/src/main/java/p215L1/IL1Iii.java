package p215L1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii extends AbstractC3790ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f33352IL1Iii = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int[] f33353ILil = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[] f33351I1I = {'A', 'B', 'C', 'D'};

    public static boolean IL1Iii(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }
}
