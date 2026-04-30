package com.example.mvvm.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.example.mvvm.mmkv.MMKVUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.example.mvvm.utils.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IiL {
    public static Locale I1I() {
        String string = MMKVUtils.INSTANCE.getString("language", "");
        if (TextUtils.isEmpty(string)) {
            string = AppUtils.INSTANCE.getSystemLanguage();
        }
        string.getClass();
        switch (string) {
            case "en_US":
                return Locale.US;
            case "es_ES":
                return new Locale("es", "ES");
            case "id_ID":
                return new Locale("in", "ID");
            case "ja_JP":
                return Locale.JAPAN;
            case "ko_KR":
                return Locale.KOREA;
            case "pt_PT":
                return new Locale("pt", "PT");
            case "th_TH":
                return new Locale("th", "TH");
            case "vi_VN":
                return new Locale("vi", "VN");
            case "zh_CN":
                return Locale.SIMPLIFIED_CHINESE;
            case "zh_TW":
                return Locale.TRADITIONAL_CHINESE;
            default:
                return Locale.US;
        }
    }

    public static String ILil() {
        String string = MMKVUtils.INSTANCE.getString("language", "");
        if (TextUtils.isEmpty(string)) {
            string = AppUtils.INSTANCE.getSystemLanguage();
        }
        string.getClass();
        switch (string) {
            case "es_ES":
                return MainConstant.es_ES;
            case "id_ID":
                return MainConstant.id_ID;
            case "ja_JP":
                return MainConstant.ja_JP;
            case "ko_KR":
                return MainConstant.ko_KR;
            case "pt_PT":
                return MainConstant.pt_PT;
            case "th_TH":
                return MainConstant.th_TH;
            case "vi_VN":
                return MainConstant.vi_VN;
            case "zh_CN":
                return MainConstant.zh_CN;
            case "zh_TW":
                return MainConstant.zh_TW;
            default:
                return MainConstant.en_US;
        }
    }

    public static void IL1Iii(Context context, Locale locale) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        context.getResources().updateConfiguration(configuration, displayMetrics);
    }
}
