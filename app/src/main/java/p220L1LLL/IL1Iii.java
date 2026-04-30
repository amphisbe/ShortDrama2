package p220L1LLL;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[][] f33387I1I = new char[0][];

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f33388IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final char[] f33389ILil;

    static {
        char[] cArr = new char[0];
        f33388IL1Iii = cArr;
        f33389ILil = cArr;
    }

    public static boolean Ilil(char[] cArr, char c) {
        return cArr.length > 0 && cArr[0] == c;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int m15802IL(char c, char[] cArr) {
        for (int i = 0; i < cArr.length; i++) {
            if (c == cArr[i]) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final char[] m15803lLi1LL(char[] cArr, int i, int i2) {
        if (i2 == -1) {
            i2 = cArr.length;
        }
        if (i > i2 || i < 0 || i2 > cArr.length) {
            return null;
        }
        int i3 = i2 - i;
        char[] cArr2 = new char[i3];
        System.arraycopy(cArr, i, cArr2, 0, i3);
        return cArr2;
    }

    public static final char[] IL1Iii(char[] cArr, char[] cArr2) {
        if (cArr == null) {
            return cArr2;
        }
        if (cArr2 == null) {
            return cArr;
        }
        int length = cArr.length;
        int length2 = cArr2.length;
        char[] cArr3 = new char[length + length2];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr3, length, length2);
        return cArr3;
    }

    public static final char[] ILil(char[] cArr, char[] cArr2, char[] cArr3) {
        if (cArr == null) {
            return IL1Iii(cArr2, cArr3);
        }
        if (cArr2 == null) {
            return IL1Iii(cArr, cArr3);
        }
        if (cArr3 == null) {
            return IL1Iii(cArr, cArr2);
        }
        int length = cArr.length;
        int length2 = cArr2.length;
        int length3 = cArr3.length;
        int i = length + length2;
        char[] cArr4 = new char[i + length3];
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr2, 0, cArr4, length, length2);
        System.arraycopy(cArr3, 0, cArr4, i, length3);
        return cArr4;
    }

    public static final boolean I1I(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }
}
