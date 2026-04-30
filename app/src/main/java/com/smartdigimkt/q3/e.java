package com.smartdigimkt.q3;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.v3.m;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.l;
import com.smartdigimkt.w6.n;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class e {
    public static void a(int i, l lVar, @NonNull com.smartdigimkt.v3.l lVar2) {
        n nVarR0 = lVar.R0();
        if (nVarR0 == null) {
            return;
        }
        Map<String, Object> mapF = h.f(nVarR0.u());
        a(i, lVar, nVarR0, mapF, lVar2);
        a(i, lVar2, lVar, nVarR0, mapF);
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.contains("__SLD__") && !str.contains("__DOWN_X__") && !str.contains("__RE_DOWN_X__") && !str.contains("__DOWN_Y__") && !str.contains("__RE_DOWN_Y__") && !str.contains("__UP_X__") && !str.contains("__RE_UP_X__") && !str.contains("__UP_Y__") && !str.contains("__RE_UP_Y__") && !str.contains("__DOWN_X_DT__") && !str.contains("__RE_DOWN_X_DT__") && !str.contains("__DOWN_Y_DT__") && !str.contains("__RE_DOWN_Y_DT__") && !str.contains("__UP_X_DT__") && !str.contains("__RE_UP_X_DT__") && !str.contains("__UP_Y_DT__") && !str.contains("__RE_UP_Y_DT__")) {
            return false;
        }
        return true;
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.contains("__C_SLD__") && !str.contains("__C_DOWN_X__") && !str.contains("__RE_C_DOWN_X__") && !str.contains("__C_DOWN_Y__") && !str.contains("__RE_C_DOWN_Y__") && !str.contains("__C_UP_X__") && !str.contains("__RE_C_UP_X__") && !str.contains("__C_UP_Y__") && !str.contains("__RE_C_UP_Y__") && !str.contains("__C_DOWN_X_DT__") && !str.contains("__RE_C_DOWN_X_DT__") && !str.contains("__C_DOWN_Y_DT__") && !str.contains("__RE_C_DOWN_Y_DT__") && !str.contains("__C_UP_X_DT__") && !str.contains("__RE_C_UP_X_DT__") && !str.contains("__C_UP_Y_DT__") && !str.contains("__RE_C_UP_Y_DT__")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r17, com.smartdigimkt.w6.l r18, com.smartdigimkt.w6.n r19, java.util.Map<java.lang.String, java.lang.Object> r20, @androidx.annotation.NonNull com.smartdigimkt.v3.l r21) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.q3.e.a(int, com.smartdigimkt.w6.l, com.smartdigimkt.w6.n, java.util.Map, com.smartdigimkt.v3.l):void");
    }

    private static boolean a(String str, int i, com.smartdigimkt.v3.l lVar) {
        if (a(i, lVar)) {
            return b(str) || c(str);
        }
        return false;
    }

    private static boolean a(int i, com.smartdigimkt.v3.l lVar) {
        com.smartdigimkt.v3.b bVar;
        return i == 9 && ((lVar == null || (bVar = lVar.k) == null) ? 0 : bVar.c) == 1001;
    }

    private static void a(int i, @NonNull com.smartdigimkt.v3.l lVar, l lVar2, n nVar, Map<String, Object> map) {
        String strB0;
        switch (i) {
            case 1:
                strB0 = nVar.b0();
                break;
            case 2:
                strB0 = nVar.V();
                break;
            case 3:
                strB0 = nVar.W();
                break;
            case 4:
                strB0 = nVar.X();
                break;
            case 5:
                strB0 = nVar.U();
                break;
            case 6:
                strB0 = nVar.J();
                break;
            case 7:
                strB0 = nVar.I();
                break;
            case 8:
                strB0 = nVar.K();
                break;
            case 9:
                strB0 = nVar.D();
                break;
            case 10:
                strB0 = nVar.N();
                break;
            case 11:
                strB0 = nVar.S();
                break;
            case 12:
                strB0 = nVar.R();
                break;
            case 13:
                strB0 = nVar.c0();
                break;
            case 14:
                strB0 = nVar.P();
                break;
            case 15:
                strB0 = nVar.Z();
                break;
            case 16:
                strB0 = nVar.a0();
                break;
            case 17:
                strB0 = nVar.T();
                break;
            case 18:
                strB0 = nVar.x();
                break;
            case 19:
                strB0 = nVar.w();
                break;
            case 20:
                strB0 = nVar.z();
                break;
            case 21:
                strB0 = nVar.y();
                break;
            case 22:
            case 32:
            default:
                strB0 = "";
                break;
            case 23:
                strB0 = nVar.F();
                break;
            case 24:
                strB0 = nVar.G();
                break;
            case 25:
                strB0 = nVar.A();
                break;
            case 26:
                strB0 = nVar.B();
                break;
            case 27:
                strB0 = nVar.C();
                break;
            case 28:
                strB0 = nVar.E();
                break;
            case 29:
                strB0 = nVar.H();
                break;
            case 30:
                strB0 = nVar.Q();
                break;
            case 31:
                strB0 = nVar.O();
                break;
            case 33:
                strB0 = nVar.M();
                break;
            case 34:
                strB0 = nVar.L();
                break;
            case 35:
                strB0 = nVar.Y();
                break;
        }
        if (a(strB0)) {
            return;
        }
        com.smartdigimkt.b8.l lVar3 = new com.smartdigimkt.b8.l(i, lVar2, strB0, map);
        lVar3.a(lVar.d);
        lVar3.a(0, (com.smartdigimkt.w7.c) null);
    }

    public static String a(String str, com.smartdigimkt.v3.l lVar, long j, f fVar) {
        return a(str, lVar, j, fVar, false);
    }

    public static String a(String str, com.smartdigimkt.v3.l lVar, long j, f fVar, boolean z) {
        String str2;
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (lVar.i != null) {
            str = a(str, lVar, fVar, z);
        }
        m mVar = lVar.j;
        if (mVar != null) {
            str = a(str, mVar);
        }
        com.smartdigimkt.v3.b bVar = lVar.k;
        if (bVar != null) {
            str = a(str, bVar);
        }
        Map<String, Object> map = lVar.r;
        if (map != null) {
            str = a(str, map);
        }
        long j2 = j / 1000;
        if (lVar.e == 0) {
            str2 = "__REQ_WIDTH__";
        } else {
            str2 = lVar.e + "";
        }
        String strReplaceAll = str.replaceAll("\\{__REQ_WIDTH__\\}", str2);
        if (lVar.f == 0) {
            str3 = "__REQ_HEIGHT__";
        } else {
            str3 = lVar.f + "";
        }
        String strReplaceAll2 = strReplaceAll.replaceAll("\\{__REQ_HEIGHT__\\}", str3).replaceAll("__WIDTH__", lVar.g + "").replaceAll("__HEIGHT__", lVar.h + "").replaceAll("\\{__PLAY_SEC__\\}", "0").replaceAll("__S_SCREEN_X__", lVar.n + "").replaceAll("__S_SCREEN_Y__", lVar.o + "");
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (contextK != null) {
            strReplaceAll2 = strReplaceAll2.replaceAll("__WIDTH_DT__", h.b(contextK, lVar.g) + "").replaceAll("__HEIGHT_DT__", h.b(contextK, (float) lVar.h) + "").replaceAll("__S_SCREEN_X_DT__", h.b(contextK, (float) lVar.n) + "").replaceAll("__S_SCREEN_Y_DT__", h.b(contextK, (float) lVar.o) + "");
        }
        if (lVar.i == null) {
            strReplaceAll2 = strReplaceAll2.replaceAll("__TS__", j2 + "").replaceAll("__TS_MSEC__", j + "").replaceAll("__END_TS__", j2 + "").replaceAll("__END_TS_MSEC__", j + "");
        }
        long jCurrentTimeMillis = lVar.q;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 < 500) {
            jCurrentTimeMillis2 = new Random().nextInt(500) + 500;
        }
        String strReplaceAll3 = strReplaceAll2.replaceAll("__SHOW_T__", jCurrentTimeMillis2 + "");
        int i = lVar.p;
        if (i <= 0 || i > 100) {
            str4 = "__M_SHOW_RATIO__";
        } else {
            str4 = lVar.p + "";
        }
        return strReplaceAll3.replaceAll("__M_SHOW_RATIO__", str4).replaceAll("__DENSITY__", com.smartdigimkt.n8.c.v(com.smartdigimkt.m6.b.p().k())).replaceAll("\\{", "").replaceAll("\\}", "");
    }

    private static String a(String str, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                str = str.replace(entry.getKey(), entry.getValue().toString());
            } catch (Throwable th) {
                th.getMessage();
                th.printStackTrace();
            }
        }
        return str;
    }

    private static String a(String str, m mVar) {
        return str.replaceAll("\\{__VIDEO_TIME__\\}", mVar.a + "").replaceAll("\\{__BEGIN_TIME__\\}", mVar.b + "").replaceAll("\\{__END_TIME__\\}", mVar.c + "").replaceAll("\\{__PLAY_FIRST_FRAME__\\}", mVar.d + "").replaceAll("\\{__PLAY_LAST_FRAME__\\}", mVar.e + "").replaceAll("\\{__SCENE__\\}", mVar.j + "").replaceAll("\\{__TYPE__\\}", mVar.k + "").replaceAll("\\{__BEHAVIOR__\\}", mVar.l + "").replaceAll("\\{__STATUS__\\}", mVar.m + "").replaceAll("__TS__", (mVar.f / 1000) + "").replaceAll("__TS_MSEC__", mVar.f + "").replaceAll("__END_TS__", (mVar.g / 1000) + "").replaceAll("__END_TS_MSEC__", mVar.g + "").replaceAll("\\{__PLAY_SEC__\\}", (mVar.h / 1000) + "").replaceAll("\\{__PLAY_MSEC__\\}", mVar.h + "");
    }

    private static String a(String str, com.smartdigimkt.v3.b bVar) {
        String str2 = bVar.a;
        if (str2 == null) {
            str2 = "";
        }
        String strReplaceAll = str.replaceAll("\\{__CLICK_ID__\\}", str2);
        int i = bVar.b;
        return i > 0 ? str.replaceAll("__DP_APP_INSTALL__", String.valueOf(i)) : strReplaceAll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0ae2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0af2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0b07  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x09e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String a(java.lang.String r35, com.smartdigimkt.v3.l r36, com.smartdigimkt.w6.f r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 2847
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.q3.e.a(java.lang.String, com.smartdigimkt.v3.l, com.smartdigimkt.w6.f, boolean):java.lang.String");
    }

    private static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return new JSONObject(str).length() <= 0;
    }

    private static String a(com.smartdigimkt.t3.b bVar, String str, String str2) {
        return bVar != null ? bVar.a(str, str2) : str2;
    }
}
