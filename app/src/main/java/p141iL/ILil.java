package p141iL;

import LIIiL.llL1ii;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILil {
    public static boolean I1I(CharSequence charSequence, CharSequence charSequence2) {
        int length;
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || (length = charSequence.length()) != charSequence2.length()) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void IL1Iii(Context context, Locale locale) {
        ILil(context, locale, false);
    }

    public static void ILil(Context context, Locale locale, boolean z) {
        if (z) {
            llL1ii.I1I(context, "KEY_LOCALE", "VALUE_FOLLOW_SYSTEM");
        } else {
            llL1ii.I1I(context, "KEY_LOCALE", locale.getLanguage() + "$" + locale.getCountry());
        }
        m11143lLi1LL(context, locale);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m11142IL(Context context, int i, int i2) {
        WeakReference weakReference = new WeakReference(context);
        if (i >= 0) {
            IL1Iii((Context) weakReference.get(), IL1Iii.IL1Iii(i));
        } else if (i2 >= 0) {
            IL1Iii((Context) weakReference.get(), IL1Iii.IL1Iii(i2));
        } else {
            Ilil((Context) weakReference.get());
        }
    }

    public static void Ilil(Context context) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration.setLocale(Locale.getDefault());
        context.createConfigurationContext(configuration);
        resources.updateConfiguration(configuration, displayMetrics);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m11143lLi1LL(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        Locale locale2 = configuration.locale;
        if (I1I(locale2.getLanguage(), locale.getLanguage()) && I1I(locale2.getCountry(), locale.getCountry())) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);
        resources.updateConfiguration(configuration, displayMetrics);
    }
}
