package com.example.mvvm.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: com.example.mvvm.utils.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class iILLL1 extends ContextWrapper {
    public static ContextWrapper IL1Iii(Context context, Locale locale) {
        Context contextCreateConfigurationContext;
        Configuration configuration = context.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT >= 24) {
            configuration.setLocale(locale);
            lLi1LL.IL1Iii();
            LocaleList localeListIL1Iii = IL.IL1Iii(new Locale[]{locale});
            LocaleList.setDefault(localeListIL1Iii);
            configuration.setLocales(localeListIL1Iii);
            contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        } else {
            configuration.setLocale(locale);
            contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        }
        return new ContextWrapper(contextCreateConfigurationContext);
    }
}
