package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import java.util.Locale;

/* JADX INFO: renamed from: com.blankj.utilcode.util.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class Ll1 {
    public static Locale I1I(String str) {
        String[] strArrSplit = str.split("\\$");
        if (strArrSplit.length != 2) {
            return null;
        }
        return new Locale(strArrSplit[0], strArrSplit[1]);
    }

    public static void IL1Iii(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        String strI1I = I11L.m4105ILl().I1I("KEY_LOCALE");
        if (TextUtils.isEmpty(strI1I)) {
            return;
        }
        if ("VALUE_FOLLOW_SYSTEM".equals(strI1I)) {
            Locale locale = Resources.getSystem().getConfiguration().locale;
            m4124IL(iIlLiL.IL1Iii(), locale);
            m4124IL(activity, locale);
        } else {
            Locale localeI1I = I1I(strI1I);
            if (localeI1I == null) {
                return;
            }
            m4124IL(iIlLiL.IL1Iii(), localeI1I);
            m4124IL(activity, localeI1I);
        }
    }

    public static boolean ILil(Locale locale, Locale locale2) {
        if (I11L.m4106IL(locale2.getLanguage(), locale.getLanguage()) && I11L.m4106IL(locale2.getCountry(), locale.getCountry())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m4124IL(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        if (ILil(configuration.locale, locale)) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration.setLocale(locale);
        if (context instanceof Application) {
            Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
            try {
                Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
                declaredField.setAccessible(true);
                declaredField.set(context, contextCreateConfigurationContext);
            } catch (Exception unused) {
            }
        }
        resources.updateConfiguration(configuration, displayMetrics);
    }
}
