package com.smartdigimkt.w7;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class d {

    public static class a {
        public static final String a = com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + b() + "/sdk/app_strategy";
        public static final String b = com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + b() + "/sdk/pl_strategy";
        public static final String c = com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + c() + "/request";
        public static final String d = com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + c() + "/bid";
        public static final String e = com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + a() + "/v1";
        public static final String f = com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + e() + "/v2/open/a_tk";
        public static final String g = com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u + d() + "/v1/open/da";

        public static String a() {
            return "adx-tk-sg.hookspf.com";
        }

        public static String b() {
            return "adx-strategy-api.hookspf.com";
        }

        public static String c() {
            return "adx.hookspf.com";
        }

        public static String d() {
            return "da.hookspf.com";
        }

        public static String e() {
            return "tk.hookspf.com";
        }

        private a() {
        }
    }

    private static String a(String str) {
        return a(str, i());
    }

    private static String a(String str, boolean z) {
        return z ? str.replace(com.safedk.android.analytics.brandsafety.creatives.discoveries.d.u, com.safedk.android.analytics.brandsafety.creatives.discoveries.d.v) : str;
    }

    public static String e() {
        return a(a.a);
    }

    public static String a() {
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        String strB = "";
        if (aVarB != null && aVarB.K() != null) {
            strB = aVarB.K().b();
        }
        return TextUtils.isEmpty(strB) ? a.c : strB;
    }

    public static String b() {
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        String strC = "";
        if (aVarB != null && aVarB.K() != null) {
            strC = aVarB.K().c();
        }
        if (TextUtils.isEmpty(strC)) {
            return a.e;
        }
        return strC;
    }

    public static String c() {
        String strC;
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null) {
            strC = aVarB.C();
        } else {
            strC = "";
        }
        if (TextUtils.isEmpty(strC)) {
            return a.g;
        }
        return strC;
    }

    public static String d() {
        return a.b();
    }

    public static String f() {
        com.smartdigimkt.x6.a aVarK;
        String strA;
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null) {
            aVarK = aVarB.K();
        } else {
            aVarK = null;
        }
        if (aVarK != null) {
            strA = aVarK.a();
        } else {
            strA = "";
        }
        if (TextUtils.isEmpty(strA)) {
            return a.d;
        }
        return strA;
    }

    public static String g() {
        String strH0;
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null && !TextUtils.isEmpty(aVarB.h0())) {
            strH0 = aVarB.h0();
        } else {
            strH0 = "";
        }
        if (TextUtils.isEmpty(strH0)) {
            return a(a.b);
        }
        return strH0;
    }

    public static String h() {
        String strB0;
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null) {
            strB0 = aVarB.B0();
        } else {
            strB0 = "";
        }
        if (TextUtils.isEmpty(strB0)) {
            return a.f;
        }
        return strB0;
    }

    public static boolean i() {
        if (com.smartdigimkt.m6.b.p().z() && com.smartdigimkt.m6.b.p().w()) {
            return true;
        }
        return false;
    }
}
