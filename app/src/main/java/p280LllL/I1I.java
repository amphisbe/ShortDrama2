package p280LllL;

import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class I1I {
    public static char IL1Iii(long j) {
        char c = (char) j;
        LlLI1.m418il(((long) c) == j, "Out of range: %s", j);
        return c;
    }

    public static boolean ILil(char[] cArr, char c) {
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    public static char I1I(byte b, byte b2) {
        return (char) ((b << 8) | (b2 & 255));
    }
}
