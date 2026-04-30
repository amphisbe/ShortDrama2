package LlIII;

import java.util.Comparator;

/* JADX INFO: renamed from: LlIII.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class L111 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Comparator f23145IL1Iii = new Comparator() { // from class: LlIII.lI丨II
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return L111.IL1Iii((char[]) obj, (char[]) obj2);
        }
    };

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Comparator f23146ILil = new Comparator() { // from class: LlIII.LL1IL
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return L111.ILil((char[][]) obj, (char[][]) obj2);
        }
    };

    public static int IL1Iii(char[] cArr, char[] cArr2) {
        if (cArr == cArr2) {
            return 0;
        }
        int length = cArr.length;
        int length2 = cArr2.length - length;
        if (length2 == 0) {
            for (int i = 0; i < length; i++) {
                length2 = cArr[i] - cArr2[i];
                if (length2 != 0) {
                    return length2;
                }
            }
        }
        return length2;
    }

    public static int ILil(char[][] cArr, char[][] cArr2) {
        if (cArr == cArr2) {
            return 0;
        }
        int length = cArr.length;
        int length2 = cArr2.length - length;
        if (length2 == 0) {
            for (int i = 0; i < length; i++) {
                length2 = IL1Iii(cArr[i], cArr2[i]);
                if (length2 != 0) {
                    return length2;
                }
            }
        }
        return length2;
    }

    public static Object[] I1I(Object[] objArr, Object[] objArr2, Object obj, int i, int i2) {
        if (objArr != objArr2) {
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(objArr, i, objArr2, i + 1, i2 - i);
        } else if (i != i2) {
            System.arraycopy(objArr, i, objArr2, i + 1, i2 - i);
        }
        objArr2[i] = obj;
        return objArr2;
    }
}
