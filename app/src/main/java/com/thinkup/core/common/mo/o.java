package com.thinkup.core.common.mo;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.vungle.ads.internal.model.Cookie;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class o {
    private static volatile o om;
    SharedPreferences o;
    final String m = "IABTCF_PurposeConsents";
    final String n = Cookie.IABTCF_TC_STRING;
    final String o0 = "IABTCF_AddtlConsent";
    final String oo = "IABTCF_VendorConsents";

    public static o o(Context context) {
        if (om == null) {
            synchronized (o.class) {
                try {
                    if (om == null) {
                        om = new o(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return om;
    }

    public final String m() {
        SharedPreferences sharedPreferences = this.o;
        return sharedPreferences != null ? sharedPreferences.getString(Cookie.IABTCF_TC_STRING, "") : "";
    }

    public final String n() {
        SharedPreferences sharedPreferences = this.o;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_AddtlConsent", "") : "";
    }

    public final String o0() {
        SharedPreferences sharedPreferences = this.o;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_VendorConsents", "") : "";
    }

    private o(Context context) {
        this.o = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public final String o() {
        SharedPreferences sharedPreferences = this.o;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_PurposeConsents", "") : "";
    }
}
