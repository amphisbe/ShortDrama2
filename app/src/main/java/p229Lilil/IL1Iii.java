package p229Lilil;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii {
    public static void I1I(List list, int i, int i2) {
        for (int i3 = 0; i3 < i; i3++) {
            list.add(Integer.valueOf(i2));
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m15807IL(char[] cArr, int i, Set set) {
        while (i < cArr.length) {
            if (!set.contains(Character.valueOf(cArr[i]))) {
                return i;
            }
            i++;
        }
        return cArr.length;
    }

    public static void IL1Iii(List list, char[] cArr, char[] cArr2, int i, int i2, int i3, int i4) {
        int i5 = i2 - i;
        int i6 = i4 - i3;
        int iMax = Math.max(i5, i6);
        int i7 = 0;
        if (i5 == i6) {
            I1I(list, iMax, 0);
            return;
        }
        int i8 = i5 + 1;
        int i9 = i6 + 1;
        int i10 = 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i8, i9);
        for (int i11 = 0; i11 < i8; i11++) {
            iArr[i11][0] = i11;
        }
        for (int i12 = 0; i12 < i9; i12++) {
            iArr[0][i12] = i12;
        }
        for (int i13 = 1; i13 < i8; i13++) {
            int i14 = 1;
            while (i14 < i9) {
                int i15 = i13 - 1;
                int i16 = i14 - 1;
                int i17 = cArr[i15 + i] == cArr2[i16 + i3] ? i7 : 1;
                int[] iArr2 = iArr[i13];
                int[] iArr3 = iArr[i15];
                iArr2[i14] = Ilil(iArr3[i14] + 1, iArr2[i16] + 1, iArr3[i16] + i17);
                i14++;
                i7 = i7;
                i10 = i10;
            }
        }
        int i18 = i7;
        int i19 = i10;
        ArrayList arrayList = new ArrayList(iMax * 2);
        while (true) {
            if (i5 <= 0 && i6 <= 0) {
                break;
            }
            if (i5 == 0) {
                arrayList.add(1);
            } else {
                if (i6 == 0) {
                    arrayList.add(Integer.valueOf(i19));
                } else {
                    int i20 = i6 - 1;
                    int i21 = iArr[i5][i20];
                    int[] iArr4 = iArr[i5 - 1];
                    int i22 = iArr4[i6];
                    int i23 = iArr4[i20];
                    if (i21 < i22 && i21 < i23) {
                        arrayList.add(1);
                    } else if (i22 < i23) {
                        arrayList.add(Integer.valueOf(i19));
                    } else {
                        arrayList.add(Integer.valueOf(i18));
                        i5--;
                    }
                }
                i5--;
            }
            i6--;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            list.add(arrayList.get(size));
        }
    }

    public static int[] ILil(char[] cArr, char[] cArr2, Set set) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = i == cArr.length;
            boolean z2 = i2 == cArr2.length;
            if (z && z2) {
                break;
            }
            if (z) {
                I1I(arrayList, cArr2.length - i2, 1);
                break;
            }
            if (z2) {
                I1I(arrayList, cArr.length - i, 2);
                break;
            }
            boolean zContains = set.contains(Character.valueOf(cArr[i]));
            boolean zContains2 = set.contains(Character.valueOf(cArr2[i2]));
            if (zContains && zContains2) {
                int iM15807IL = m15807IL(cArr, i + 1, set);
                int iM15807IL2 = m15807IL(cArr2, i2 + 1, set);
                IL1Iii(arrayList, cArr, cArr2, i, iM15807IL, i2, iM15807IL2);
                i = iM15807IL;
                i2 = iM15807IL2;
            } else {
                if (zContains) {
                    arrayList.add(1);
                } else if (zContains2) {
                    arrayList.add(2);
                    i++;
                } else {
                    arrayList.add(0);
                    i++;
                }
                i2++;
            }
        }
        int[] iArr = new int[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        return iArr;
    }

    public static int Ilil(int i, int i2, int i3) {
        return Math.min(i, Math.min(i2, i3));
    }
}
