package com.thinkup.core.common;

import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.mon;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class mo {
    private static volatile mo o;

    public static String m() {
        return com.thinkup.core.common.om.n.o().o(mo() ? mo.oo.om0 : mo.oo.om);
    }

    private static String o(String str) {
        return str;
    }

    public static String m0() {
        return mo.oo.oo0;
    }

    public static mo o() {
        if (o == null) {
            synchronized (mo.class) {
                try {
                    if (o == null) {
                        o = new mo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    private mo() {
    }

    public static String m(com.thinkup.core.oo.n0 n0Var) {
        return n0Var.mon();
    }

    public static String mm() {
        String str;
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mo()) {
            str = mo.oo.omm;
        } else {
            str = mo.oo.m0;
        }
        String strO = com.thinkup.core.common.om.n.o().o(str, "smart_wf");
        if (mVarM != null) {
            return o(mVarM.o0n0(), strO);
        }
        return strO;
    }

    public static String mn() {
        String cdnUrl;
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        if (o0mVarN != null) {
            cdnUrl = o0mVarN.getCdnUrl();
        } else {
            cdnUrl = "";
        }
        if (TextUtils.isEmpty(cdnUrl)) {
            cdnUrl = "https://se.rfvtgbyhn.com/v2/open/ns";
        }
        com.thinkup.core.oo.m mVarO = com.thinkup.core.oo.o0.o();
        if (mVarO != null) {
            String strMnm = mVarO.mnm();
            if (!TextUtils.isEmpty(strMnm)) {
                if (strMnm.startsWith("http")) {
                    return strMnm + "/v2/open/ns";
                }
                return com.thinkup.core.common.ooo.o00.o(cdnUrl, strMnm);
            }
            return cdnUrl;
        }
        return cdnUrl;
    }

    public static boolean mo() {
        if (com.thinkup.core.common.n.o0n.m().mon() && com.thinkup.core.common.n.o0n.m().mom()) {
            return true;
        }
        return false;
    }

    public static String n() {
        String str;
        if (mo()) {
            str = mo.oo.omo;
        } else {
            str = mo.oo.on;
        }
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null && !TextUtils.isEmpty(mVarM.o0no())) {
            return mVarM.o0no();
        }
        return com.thinkup.core.common.om.n.o().o(str);
    }

    public static String n0() {
        String cdnTcpDm;
        com.thinkup.core.oo.m mVarO = com.thinkup.core.oo.o0.o();
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        if (o0mVarN != null && o0mVarN.getOsDmEntity() != null) {
            cdnTcpDm = o0mVarN.getOsDmEntity().getCdnTcpDm();
        } else {
            cdnTcpDm = "";
        }
        if (TextUtils.isEmpty(cdnTcpDm)) {
            cdnTcpDm = mo.on.m.n;
        }
        if (mVarO != null) {
            String strOo00 = mVarO.oo00();
            if (!TextUtils.isEmpty(strOo00)) {
                return strOo00;
            }
        }
        return cdnTcpDm;
    }

    public static String nm() {
        String str;
        if (mo()) {
            str = mo.oo.moo;
        } else {
            str = mo.oo.oon;
        }
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null && !TextUtils.isEmpty(mVarM.oo0m())) {
            return mVarM.oo0m();
        }
        return com.thinkup.core.common.om.n.o().o(str);
    }

    private static String nn() {
        if (mo()) {
            return mo.oo.ono;
        }
        return mo.oo.mn;
    }

    public static int no() {
        int iOo0o;
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null && (iOo0o = mVarM.oo0o()) > 0) {
            return iOo0o;
        }
        return 9377;
    }

    public static String o0() {
        String str;
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mo()) {
            str = mo.oo.m0m;
        } else {
            str = mo.oo.o0o;
        }
        String strO = com.thinkup.core.common.om.n.o().o(str, "tracking");
        if (mVarM != null) {
            return o(mVarM.oo0(), strO);
        }
        return strO;
    }

    private static String o00() {
        String str;
        if (mo()) {
            str = mo.oo.m0n;
        } else {
            str = mo.oo.o0m;
        }
        return com.thinkup.core.common.om.n.o().o(str);
    }

    private static String o0m() {
        String str;
        mon monVarOon = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).oon();
        if (mo()) {
            str = mo.oo.m00;
        } else {
            str = mo.oo.nm;
        }
        String strO = com.thinkup.core.common.om.n.o().o(str, "tracking");
        if (monVarOon != null) {
            return o(monVarOon.o0(), strO);
        }
        return strO;
    }

    private static String o0n() {
        String str;
        mon monVarOon = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).oon();
        if (mo()) {
            str = mo.oo.m0o;
        } else {
            str = mo.oo.nn;
        }
        String strO = com.thinkup.core.common.om.n.o().o(str, "bid");
        if (monVarOon != null) {
            return o(monVarOon.o(), strO);
        }
        return strO;
    }

    private static String o0o() {
        String str;
        mon monVarOon = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).oon();
        if (mo()) {
            str = mo.oo.onn;
        } else {
            str = mo.oo.no;
        }
        String strO = com.thinkup.core.common.om.n.o().o(str, "bid");
        if (monVarOon != null) {
            return o(monVarOon.m(), strO);
        }
        return strO;
    }

    public static String om() {
        String str;
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mo()) {
            str = mo.oo.omn;
        } else {
            str = mo.oo.mo;
        }
        String strO = com.thinkup.core.common.om.n.o().o(str, "agent");
        if (mVarM != null) {
            return o(mVarM.nnm(), strO);
        }
        return strO;
    }

    public static String on() {
        String gdprUrl;
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null) {
            return o(mVarM.nom(), "https://img.robin-flow.com/gdpr/PrivacyPolicySetting.html");
        }
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        if (o0mVarN != null) {
            gdprUrl = o0mVarN.getGdprUrl();
        } else {
            gdprUrl = "";
        }
        if (TextUtils.isEmpty(gdprUrl)) {
            return "https://img.robin-flow.com/gdpr/PrivacyPolicySetting.html";
        }
        return gdprUrl;
    }

    public static String oo() {
        String str;
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mo()) {
            str = mo.oo.on0;
        } else {
            str = mo.oo.mm;
        }
        String strO = com.thinkup.core.common.om.n.o().o(str, "tracking");
        if (mVarM != null) {
            return o(mVarM.nmo(), strO);
        }
        return strO;
    }

    private static String oo0() {
        String str;
        if (mo()) {
            str = mo.oo.mo0;
        } else {
            str = mo.oo.oom;
        }
        return com.thinkup.core.common.om.n.o().o(str);
    }

    public static String o(com.thinkup.core.oo.n0 n0Var, boolean z) {
        if (z) {
            String strMn0 = n0Var.mn0();
            n0Var.ooo0();
            if (!TextUtils.isEmpty(strMn0)) {
                return strMn0;
            }
        }
        mon monVarOon = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).oon();
        String strO = com.thinkup.core.common.om.n.o().o(mo() ? mo.oo.onm : mo.oo.n0, "bid");
        return monVarOon != null ? o(monVarOon.n(), strO) : strO;
    }

    public static String o(com.thinkup.core.oo.n0 n0Var) {
        String strMm0 = n0Var.mm0();
        return TextUtils.isEmpty(strMm0) ? "" : strMm0;
    }

    private static String o(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }
}
