package com.thinkup.core.o0.m;

import com.thinkup.core.o0.m.oo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class om {
    private static final String m = "UserValueCalculator";
    public static final double o = -1.0d;
    private final oo on;
    private static final String[] n = {"MAX", "MIN", "AVG", "SUM", "COUNT"};
    private static final String[] o0 = {com.safedk.android.analytics.brandsafety.m.ae, ">", "<", "!=", ">=", "<="};
    private static final String[] oo = {"OR", "AND"};
    private static final String[] om = {"DESC", "ASC"};

    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c A[Catch: Exception -> 0x0128, TRY_LEAVE, TryCatch #4 {Exception -> 0x0128, blocks: (B:56:0x0110, B:58:0x011c), top: B:115:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0135 A[Catch: Exception -> 0x014c, TRY_LEAVE, TryCatch #3 {Exception -> 0x014c, blocks: (B:63:0x012c, B:65:0x0135), top: B:113:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0156 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:24:0x007c, B:69:0x0150, B:71:0x0156, B:73:0x015c, B:74:0x0166, B:76:0x0171, B:77:0x0191, B:79:0x0197, B:81:0x019d, B:82:0x01a0, B:83:0x01a3, B:85:0x01a9, B:87:0x01af, B:88:0x01b2, B:89:0x01b5, B:91:0x01d2, B:92:0x01e4, B:68:0x014d, B:50:0x0102), top: B:117:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0171 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:24:0x007c, B:69:0x0150, B:71:0x0156, B:73:0x015c, B:74:0x0166, B:76:0x0171, B:77:0x0191, B:79:0x0197, B:81:0x019d, B:82:0x01a0, B:83:0x01a3, B:85:0x01a9, B:87:0x01af, B:88:0x01b2, B:89:0x01b5, B:91:0x01d2, B:92:0x01e4, B:68:0x014d, B:50:0x0102), top: B:117:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0197 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:24:0x007c, B:69:0x0150, B:71:0x0156, B:73:0x015c, B:74:0x0166, B:76:0x0171, B:77:0x0191, B:79:0x0197, B:81:0x019d, B:82:0x01a0, B:83:0x01a3, B:85:0x01a9, B:87:0x01af, B:88:0x01b2, B:89:0x01b5, B:91:0x01d2, B:92:0x01e4, B:68:0x014d, B:50:0x0102), top: B:117:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a9 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:24:0x007c, B:69:0x0150, B:71:0x0156, B:73:0x015c, B:74:0x0166, B:76:0x0171, B:77:0x0191, B:79:0x0197, B:81:0x019d, B:82:0x01a0, B:83:0x01a3, B:85:0x01a9, B:87:0x01af, B:88:0x01b2, B:89:0x01b5, B:91:0x01d2, B:92:0x01e4, B:68:0x014d, B:50:0x0102), top: B:117:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d2 A[Catch: Exception -> 0x0106, TryCatch #5 {Exception -> 0x0106, blocks: (B:24:0x007c, B:69:0x0150, B:71:0x0156, B:73:0x015c, B:74:0x0166, B:76:0x0171, B:77:0x0191, B:79:0x0197, B:81:0x019d, B:82:0x01a0, B:83:0x01a3, B:85:0x01a9, B:87:0x01af, B:88:0x01b2, B:89:0x01b5, B:91:0x01d2, B:92:0x01e4, B:68:0x014d, B:50:0x0102), top: B:117:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021e A[Catch: Exception -> 0x0230, TryCatch #0 {Exception -> 0x0230, blocks: (B:94:0x020c, B:96:0x021e, B:98:0x0224, B:100:0x022d, B:103:0x0232), top: B:108:0x020c }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double o(int r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.o0.m.om.o(int, java.lang.String):double");
    }

    public om(oo ooVar) {
        this.on = ooVar;
    }

    private static JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("f", 2);
            jSONObject.put("q_f", "price");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("type");
            jSONObject.put("w_c_f", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0);
            jSONObject.put("w_c_o", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put("4");
            jSONObject.put("w_c_v", jSONArray3);
            jSONObject.put("o_f", oo.o.mo);
            jSONObject.put("o", 0);
            jSONObject.put("l", 3);
            return jSONObject;
        } catch (JSONException e) {
            e.getMessage();
            return jSONObject;
        }
    }
}
