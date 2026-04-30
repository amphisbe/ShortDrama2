package p215L1;

import com.google.zxing.FormatException;

/* JADX INFO: renamed from: 丨L1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class llL1ii extends AbstractC3790ILl {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final int[][] f33367Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int[][] f19623IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int[] f33365IL1Iii = {1, 1, 1};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int[] f33366ILil = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int[] f33364I1I = {1, 1, 1, 1, 1, 1};

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f19623IL = iArr;
        int[][] iArr2 = new int[20][];
        f33367Ilil = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = f19623IL[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            f33367Ilil[i] = iArr4;
        }
    }

    public static boolean IL1Iii(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        if (ILil(charSequence.subSequence(0, i)) != Character.digit(charSequence.charAt(i), 10)) {
            return false;
        }
        return true;
    }

    public static int ILil(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt >= 0 && iCharAt <= 9) {
                i += iCharAt;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 >= 0 && iCharAt2 <= 9) {
                i3 += iCharAt2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        return (1000 - i3) % 10;
    }
}
