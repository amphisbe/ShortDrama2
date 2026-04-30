package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static List f24812IL1Iii;

    public static class IL1Iii implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            ILil.m4119iILLL1();
        }
    }

    public static void I1I(Resources resources, float f) {
        Iterator it = f24812IL1Iii.iterator();
        while (it.hasNext()) {
            try {
                DisplayMetrics displayMetrics = (DisplayMetrics) ((Field) it.next()).get(resources);
                if (displayMetrics != null) {
                    displayMetrics.xdpi = f;
                }
            } catch (Exception e) {
                e.toString();
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m4118IL(Resources resources, float f) {
        if (f24812IL1Iii != null) {
            I1I(resources, f);
            return;
        }
        f24812IL1Iii = new ArrayList();
        Class<?> superclass = resources.getClass();
        Field[] declaredFields = superclass.getDeclaredFields();
        while (declaredFields != null && declaredFields.length > 0) {
            for (Field field : declaredFields) {
                if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                    field.setAccessible(true);
                    DisplayMetrics displayMetricsIlil = Ilil(resources, field);
                    if (displayMetricsIlil != null) {
                        f24812IL1Iii.add(field);
                        displayMetricsIlil.xdpi = f;
                    }
                }
            }
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return;
            } else {
                declaredFields = superclass.getDeclaredFields();
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Runnable m4120lLi1LL() {
        return new IL1Iii();
    }

    public static void ILil(Resources resources, float f) {
        resources.getDisplayMetrics().xdpi = f;
        iIlLiL.IL1Iii().getResources().getDisplayMetrics().xdpi = f;
        m4118IL(resources, f);
    }

    public static DisplayMetrics Ilil(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m4119iILLL1() {
        ILil(Resources.getSystem(), Resources.getSystem().getDisplayMetrics().xdpi);
    }
}
