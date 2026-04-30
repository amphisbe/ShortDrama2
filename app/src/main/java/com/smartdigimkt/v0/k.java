package com.smartdigimkt.v0;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class k {
    private static final String a = "ResourceUtil";
    public static final String b = "layout";
    public static final String c = "id";
    public static final String d = "drawable";
    public static final String e = "color";
    public static final String f = "style";
    public static final String g = "anim";
    public static final String h = "string";
    public static final int i = -1;

    public static Resources a(Context context) {
        if (context != null) {
            try {
                return context.getResources();
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
        return null;
    }

    public static int a(Context context, String str, String str2) {
        if (context == null) {
            return -1;
        }
        try {
            String strC = com.smartdigimkt.u.a.f().c();
            int identifier = !TextUtils.isEmpty(strC) ? context.getResources().getIdentifier(str, str2, strC) : -1;
            if (identifier > 0) {
                return identifier;
            }
            String packageName = "";
            try {
                packageName = com.smartdigimkt.u.a.f().g();
            } catch (Exception unused) {
            }
            if (y.a(packageName)) {
                packageName = context.getPackageName();
            }
            if (y.a(packageName)) {
                return -1;
            }
            return context.getResources().getIdentifier(str, str2, packageName);
        } catch (Exception unused2) {
            return -1;
        }
    }
}
