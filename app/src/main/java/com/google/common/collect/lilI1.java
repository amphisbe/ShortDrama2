package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.li丨lI丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class lilI1 {
    public static Object[] I1I(Object[] objArr, int i) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i);
    }

    public static Object[] IL1Iii(Object[] objArr, int i, int i2, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i, i2, objArr2.getClass());
    }

    public static Class ILil(Enum r0) {
        return r0.getDeclaringClass();
    }

    public static Set Ilil(int i) {
        return C1999Li1l.m6080iILLL1(i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Map m6238IL(int i) {
        return IL11L.I11L(i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Map m6239IiL() {
        return IL11L.m5881lIlii();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Map m6240L11I(int i) {
        return I1LilL.iIi1(i);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Set m6241iILLL1(int i) {
        return LL.m6071lIII(i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Map m6242lLi1LL(int i) {
        return I11IIi.m5813LIl(i);
    }
}
