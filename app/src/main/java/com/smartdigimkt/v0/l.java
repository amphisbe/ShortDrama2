package com.smartdigimkt.v0;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class l {
    private static final String a = "SameCommon";
    public static final int b = 0;
    public static final int c = 1;
    public static final String d = "mbridge.msdk.db";
    public static final int e = 30000;
    public static final int f = 60000;
    public static final int g = 60000;
    public static final int h = 60000;

    public static abstract class a {
        public abstract void a(String str, com.smartdigimkt.q0.e eVar);
    }

    public static long a(long j, long j2) {
        return j >= 0 ? j : j2;
    }

    public static String a(List<com.smartdigimkt.x.d> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (com.smartdigimkt.x.d dVar : list) {
            if (dVar != null && dVar.r0() != 0) {
                arrayList.add(dVar);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                com.smartdigimkt.x.d dVar2 = (com.smartdigimkt.x.d) arrayList.get(i);
                if (dVar2 != null) {
                    long jR0 = dVar2.r0();
                    if (i == arrayList.size() - 1) {
                        sb.append(jR0);
                    } else {
                        sb.append(jR0);
                        sb.append(",");
                    }
                }
            } catch (Exception unused) {
            }
        }
        return sb.toString();
    }

    public static boolean a(Context context, com.smartdigimkt.x.d dVar) {
        if (context == null || dVar == null) {
            return false;
        }
        return v.b(dVar) || dVar.y2() == 1 || !v.a(context, dVar.n());
    }

    public static void a(com.smartdigimkt.x.d dVar, Context context, com.smartdigimkt.q0.e eVar, a aVar) {
        a(dVar, context, eVar, aVar, 1);
    }

    public static void a(com.smartdigimkt.x.d dVar, Context context, com.smartdigimkt.q0.e eVar, a aVar, int i) {
        int i2;
        if (dVar == null || aVar == null) {
            return;
        }
        if (eVar == null) {
            try {
                eVar = new com.smartdigimkt.q0.e();
            } catch (Exception e2) {
                if (com.smartdigimkt.b.b.a) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        boolean zB = v.b(dVar);
        int iB = v.b(context, dVar.n());
        if (context != null) {
            try {
                i2 = d.a(context) ? 1 : 2;
            } catch (Exception e3) {
                e3.getMessage();
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        com.smartdigimkt.q0.f fVar = new com.smartdigimkt.q0.f();
        fVar.a("cid", dVar.j());
        fVar.a("wtick", Integer.valueOf(dVar.y2()));
        fVar.a("retarget_offer", Integer.valueOf(dVar.P1()));
        fVar.a(com.smartdigimkt.q0.b.W0, Integer.valueOf(iB));
        fVar.a(com.smartdigimkt.q0.b.X0, Integer.valueOf(i));
        fVar.a("ac", 0);
        fVar.a(com.smartdigimkt.q0.b.Z0, Integer.valueOf(i2));
        if (zB) {
            if (iB != 1) {
                eVar.a(com.smartdigimkt.q0.c.Q, fVar);
                aVar.a(com.smartdigimkt.q0.c.Q, eVar);
            }
            eVar.a(com.smartdigimkt.q0.c.R, fVar);
            aVar.a(com.smartdigimkt.q0.c.R, eVar);
            return;
        }
        if (iB == 1) {
            eVar.a(com.smartdigimkt.q0.c.Q, fVar);
            aVar.a(com.smartdigimkt.q0.c.Q, eVar);
        }
        eVar.a(com.smartdigimkt.q0.c.S, fVar);
        aVar.a(com.smartdigimkt.q0.c.S, eVar);
    }

    public static JSONObject a(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split(com.safedk.android.analytics.brandsafety.m.ae);
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str3)) {
                        String str4 = strArrSplit[1];
                        jSONObject.put(str3, str4 != null ? str4 : "");
                    }
                } else if (strArrSplit.length == 1) {
                    String str5 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str5)) {
                        jSONObject.put(str5, "");
                    }
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(String str, Map<String, String> map) {
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str2 : uri.getQueryParameterNames()) {
            if (map.containsKey(str2)) {
                builderBuildUpon.appendQueryParameter(str2, map.get(str2));
            } else {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str2, it.next());
                }
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!uri.getQueryParameterNames().contains(key)) {
                builderBuildUpon.appendQueryParameter(key, entry.getValue());
            }
        }
        return builderBuildUpon.build().toString();
    }
}
