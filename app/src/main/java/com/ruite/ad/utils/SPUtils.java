package com.ruite.ad.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mmkv.MMKV;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class SPUtils {
    private static final String isImportFromSp = "isImportFromSp";
    public static boolean isInitSuccess = false;
    public static Context mContext = null;
    private static final String name = "SharedPreferences_ruit";

    public static boolean getBoolean(String str, boolean z) {
        try {
            return MMKV.m9039l(name).I1I(str, z);
        } catch (Exception unused) {
            return z;
        }
    }

    public static float getFloat(String str, float f) {
        try {
            return MMKV.m9039l(name).m9041IL(str, f);
        } catch (Exception unused) {
            return f;
        }
    }

    public static int getInt(String str, int i) {
        try {
            return MMKV.m9039l(name).Ilil(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    public static long getLong(String str, Long l) {
        try {
            return MMKV.m9039l(name).m9048lLi1LL(str, l.longValue());
        } catch (Exception unused) {
            return l.longValue();
        }
    }

    public static String getString(String str, String str2) {
        try {
            return MMKV.m9039l(name).m9044iILLL1(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    public static Set<String> getStringSet(String str, Set<String> set) {
        try {
            return MMKV.m9039l(name).m9042IiL(str, set);
        } catch (Exception unused) {
            return set;
        }
    }

    public static boolean putBoolean(String str, boolean z) {
        try {
            MMKV.m9039l(name).m9046lIlii(str, z);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean putFloat(String str, float f) {
        try {
            MMKV.m9039l(name).m9045lIiI(str, f);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean putInt(String str, int i) {
        try {
            MMKV.m9039l(name).m9040ILl(str, i);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean putLong(String str, Long l) {
        try {
            MMKV.m9039l(name).Lil(str, l.longValue());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean putString(String str, String str2) {
        try {
            MMKV.m9039l(name).LlLI1(str, str2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean putStringSet(String str, Set<String> set) {
        try {
            MMKV.m9039l(name).m9047llL1ii(str, set);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void removeShare(String str) {
        try {
            MMKV.m9039l(name).remove(str);
        } catch (Exception unused) {
        }
    }

    private SPUtils() {
    }

    public static void init(Context context) {
        MMKV.iIlLiL(context);
        mContext = context;
        MMKV mmkvM9039l = MMKV.m9039l(name);
        if (!mmkvM9039l.I1I(isImportFromSp, false)) {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(name, 0);
            mmkvM9039l.iIi1(sharedPreferences);
            sharedPreferences.edit().clear().commit();
            mmkvM9039l.m9046lIlii(isImportFromSp, true);
        }
        isInitSuccess = true;
    }
}
