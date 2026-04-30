package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ii1 {
    public static Object[] I1I(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            IL1Iii(objArr[i2], i2);
        }
        return objArr;
    }

    public static Object[] ILil(Object... objArr) {
        I1I(objArr, objArr.length);
        return objArr;
    }

    public static Object IL1Iii(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Object[] m6169IiL(Object[] objArr, int i, int i2, Object[] objArr2) {
        p016IiL.LlLI1.I11li1(i, i + i2, objArr.length);
        if (objArr2.length < i2) {
            objArr2 = Ilil(objArr2, i2);
        } else if (objArr2.length > i2) {
            objArr2[i2] = null;
        }
        System.arraycopy(objArr, i, objArr2, 0, i2);
        return objArr2;
    }

    public static Object[] Ilil(Object[] objArr, int i) {
        return lilI1.I1I(objArr, i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Object[] m6168IL(Iterable iterable, Object[] objArr) {
        Iterator it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Object[] m6170iILLL1(Collection collection, Object[] objArr) {
        int size = collection.size();
        if (objArr.length < size) {
            objArr = Ilil(objArr, size);
        }
        m6168IL(collection, objArr);
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Object[] m6171lLi1LL(Collection collection) {
        return m6168IL(collection, new Object[collection.size()]);
    }
}
