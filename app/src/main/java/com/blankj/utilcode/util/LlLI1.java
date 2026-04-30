package com.blankj.utilcode.util;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LlLI1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Map f24814ILil = new HashMap();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public SharedPreferences f24815IL1Iii;

    public static LlLI1 IL1Iii(String str) {
        return ILil(str, 0);
    }

    public static boolean Ilil(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String I1I(String str) {
        if (str != null) {
            return m4123IL(str, "");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m4123IL(String str, String str2) {
        if (str != null) {
            return this.f24815IL1Iii.getString(str, str2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public LlLI1(String str, int i) {
        this.f24815IL1Iii = iIlLiL.IL1Iii().getSharedPreferences(str, i);
    }

    public static LlLI1 ILil(String str, int i) {
        LlLI1 llLI1;
        if (Ilil(str)) {
            str = "spUtils";
        }
        Map map = f24814ILil;
        LlLI1 llLI12 = (LlLI1) map.get(str);
        if (llLI12 == null) {
            synchronized (LlLI1.class) {
                try {
                    llLI1 = (LlLI1) map.get(str);
                    if (llLI1 == null) {
                        llLI1 = new LlLI1(str, i);
                        map.put(str, llLI1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return llLI1;
        }
        return llLI12;
    }
}
