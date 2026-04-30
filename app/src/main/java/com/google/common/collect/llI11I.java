package com.google.common.collect;

import java.util.Arrays;
import kotlin.UShort;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.丨ll丨I11I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class llI11I {
    public static int I1I(int i, int i2) {
        return i & i2;
    }

    public static Object IL1Iii(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i);
    }

    public static int ILil(int i, int i2) {
        return i & (~i2);
    }

    public static int Ilil(int i) {
        return (i < 32 ? 4 : 2) * (i + 1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m6293IL(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m6294IiL(Object obj, int i) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & 255 : obj instanceof short[] ? ((short[]) obj)[i] & UShort.MAX_VALUE : ((int[]) obj)[i];
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m6295L11I(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m6296iILLL1(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m6298il(int i) {
        return Math.max(4, AbstractC2016l11.IL1Iii(i + 1, 1.0d));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m6297lLi1LL(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i2;
        int i3;
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int i4 = iM6187IL & i;
        int iM6294IiL = m6294IiL(obj3, i4);
        if (iM6294IiL == 0) {
            return -1;
        }
        int iILil = ILil(iM6187IL, i);
        int i5 = -1;
        while (true) {
            i2 = iM6294IiL - 1;
            i3 = iArr[i2];
            if (ILil(i3, i) == iILil && lIiI.IL1Iii(obj, objArr[i2]) && (objArr2 == null || lIiI.IL1Iii(obj2, objArr2[i2]))) {
                break;
            }
            int iI1I = I1I(i3, i);
            if (iI1I == 0) {
                return -1;
            }
            i5 = i2;
            iM6294IiL = iI1I;
        }
        int iI1I2 = I1I(i3, i);
        if (i5 == -1) {
            m6295L11I(obj3, i4, iI1I2);
            return i2;
        }
        iArr[i5] = m6293IL(iArr[i5], iI1I2, i);
        return i2;
    }
}
