package com.bytedance.sdk.openadsdk.mediation.Rct.gq;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Db;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ax {
    private static volatile ax gb;
    private final Map<String, Db> pFY = new HashMap();

    public static ax gb() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private Db pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar) {
        if (gqVar == null || !gqVar.jK()) {
            return null;
        }
        String strIxo = gqVar.ixo();
        if (TextUtils.isEmpty(strIxo)) {
            return null;
        }
        return gb(strIxo);
    }

    private ax() {
    }

    private Db gb(String str) {
        Db db;
        Db db2 = this.pFY.get(str);
        if (db2 != null) {
            return db2;
        }
        synchronized (this.pFY) {
            try {
                db = this.pFY.get(str);
                if (db == null) {
                    db = new Db(str);
                    this.pFY.put(str, db);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return db;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar) {
        pFY(gqVar);
    }

    public void gb(Is is, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is2, JSONObject jSONObject) {
        Db dbPFY;
        if (is == null || is2 == null || jSONObject == null || (dbPFY = pFY(is.BPf())) == null) {
            return;
        }
        try {
            dbPFY.gb(is2, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public Pair<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is, ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is>> gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> arrayList) {
        Db dbPFY = pFY(gqVar);
        if (dbPFY == null) {
            return new Pair<>(null, new ArrayList());
        }
        ArrayList<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> arrayListGb = dbPFY.gb(arrayList, gqVar.cHk());
        if (arrayListGb.isEmpty()) {
            return new Pair<>(null, arrayListGb);
        }
        return new Pair<>(arrayListGb.get(0), arrayListGb);
    }
}
