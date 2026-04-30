package com.bytedance.sdk.openadsdk.core.Ofk;

import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.pn;
import com.bytedance.sdk.openadsdk.multipro.aidl.ax;
import com.bytedance.sdk.openadsdk.utils.UF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY {
    private static volatile pFY gb;

    public static pFY gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public List<pn> gb(String str, int i) {
        String strValueOf;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i != -1) {
            strValueOf = String.valueOf(System.currentTimeMillis() - (((long) i) * 86400000));
        } else {
            strValueOf = "-1";
        }
        String strValueOf2 = String.valueOf(System.currentTimeMillis());
        ax axVar = new ax(com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "user_value", null, "rit_id=? AND (gen_time>=? AND gen_time<?)", new String[]{str, strValueOf, strValueOf2}, null, null, null));
        try {
            int columnIndex = axVar.getColumnIndex("rit_id");
            int columnIndex2 = axVar.getColumnIndex("cpm");
            int columnIndex3 = axVar.getColumnIndex("adn_name");
            int columnIndex4 = axVar.getColumnIndex("adn_slot_id");
            int columnIndex5 = axVar.getColumnIndex("gen_time");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1 && columnIndex5 != -1 && axVar.moveToFirst()) {
                do {
                    arrayList.add(new pn(axVar.getString(columnIndex), axVar.getString(columnIndex2), axVar.getString(columnIndex3), axVar.getString(columnIndex4), axVar.getLong(columnIndex5)));
                } while (axVar.moveToNext());
            }
        } catch (Throwable unused) {
        }
        axVar.close();
        gb(str, strValueOf, strValueOf2);
        return arrayList;
    }

    public void gb(final pn pnVar) {
        if (pnVar == null || TextUtils.isEmpty(pnVar.gb()) || TextUtils.isEmpty(pnVar.pFY()) || TextUtils.isEmpty(pnVar.ax()) || TextUtils.isEmpty(pnVar.gq())) {
            return;
        }
        UF.Ofk().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                ContentValues contentValues = new ContentValues();
                contentValues.put("rit_id", pnVar.gb());
                contentValues.put("cpm", pnVar.pFY());
                contentValues.put("adn_name", pnVar.ax());
                contentValues.put("adn_slot_id", pnVar.gq());
                contentValues.put("gen_time", Long.valueOf(pnVar.jK()));
                com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "user_value", contentValues);
            }
        });
    }

    private void gb(final String str, final String str2, final String str3) {
        UF.Ofk().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "user_value", "rit_id=? AND (gen_time<? OR gen_time>?)", new String[]{str, str2, str3});
            }
        });
    }
}
