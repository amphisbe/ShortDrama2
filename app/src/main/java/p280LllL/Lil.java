package p280LllL;

import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class Lil {
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m17176IiL(int i, int i2) {
        return Long.toString(((long) i) & 4294967295L, i2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static long m17177iILLL1(int i) {
        return ((long) i) & 4294967295L;
    }

    public static int IL1Iii(long j) {
        LlLI1.m418il((j >> 32) == 0, "out of range: %s", j);
        return (int) j;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m17175IL(int i) {
        return i ^ Integer.MIN_VALUE;
    }

    public static int I1I(int i, int i2) {
        return (int) (m17177iILLL1(i) / m17177iILLL1(i2));
    }

    public static int ILil(int i, int i2) {
        return L11I.m17192lLi1LL(m17175IL(i), m17175IL(i2));
    }

    public static int Ilil(String str, int i) {
        LlLI1.m416llL1ii(str);
        long j = Long.parseLong(str, i);
        if ((4294967295L & j) == j) {
            return (int) j;
        }
        throw new NumberFormatException("Input " + str + " in base " + i + " is not in the range of an unsigned integer");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m17178lLi1LL(int i, int i2) {
        return (int) (m17177iILLL1(i) % m17177iILLL1(i2));
    }
}
