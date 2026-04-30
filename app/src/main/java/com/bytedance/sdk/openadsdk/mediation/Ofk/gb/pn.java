package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.ContentValues;
import android.text.TextUtils;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pn {
    private static volatile pn gb;

    public static String gb() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS sb_disk (_id INTEGER PRIMARY KEY AUTOINCREMENT,winner TEXT ,adm_request_id TEXT ,ad_unit_id TEXT ,adn_name TEXT ,ad_placement_id TEXT ,cpm INTEGER default 0,ad_type INTEGER default 0,sdk_version TEXT ,adn_version TEXT ,is_resolve INTEGER default 0,expiration INTEGER ,expiration_time INTEGER ,gen_time INTEGER)").toString();
    }

    public static pn pFY() {
        if (gb == null) {
            synchronized (pn.class) {
                try {
                    if (gb == null) {
                        gb = new pn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private pn() {
    }

    public void gb(final com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is is, final String str, String str2, final String str3) {
        if (is == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new com.bytedance.sdk.component.Ofk.ax.pFY(6, "pagm_insert") { // from class: com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pn.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("winner", str);
                    contentValues.put("adm_request_id", is.pn());
                    contentValues.put("ad_unit_id", str3);
                    contentValues.put("adn_name", is.Ofk());
                    contentValues.put("ad_placement_id", is.id());
                    contentValues.put("cpm", Long.valueOf(new BigDecimal(is.cHk()).multiply(BigDecimal.valueOf(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US)).longValue()));
                    contentValues.put("sdk_version", BuildConfig.VERSION_NAME);
                    contentValues.put("expiration", Long.valueOf(is.kf()));
                    contentValues.put("expiration_time", Long.valueOf(is.YM()));
                    contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                    id.gb("sb_disk", contentValues);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public List<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is> gb(String str) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is isGb;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        Db db = new Db(id.gb("sb_disk", null, "ad_unit_id=? AND (expiration_time>=? AND gen_time<?)", new String[]{str, strValueOf, strValueOf}, null, null, null));
        try {
            if (db.moveToFirst()) {
                do {
                    int columnIndex = db.getColumnIndex("winner");
                    if (columnIndex != -1) {
                        String string = db.getString(columnIndex);
                        if (!TextUtils.isEmpty(string) && (isGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is.gb(PangleNetworkBridge.jsonObjectInit(string))) != null) {
                            arrayList.add(isGb);
                        }
                    }
                } while (db.moveToNext());
            }
        } catch (Throwable unused) {
        }
        db.close();
        gb(str, strValueOf);
        return arrayList;
    }

    public void pFY(final String str) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new com.bytedance.sdk.component.Ofk.ax.pFY("pagm_remove_req") { // from class: com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pn.2
            @Override // java.lang.Runnable
            public void run() {
                id.gb("sb_disk", "adm_request_id=?", new String[]{str});
            }
        });
    }

    private void gb(final String str, final String str2) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new com.bytedance.sdk.component.Ofk.ax.pFY("pagm_remove_exp") { // from class: com.bytedance.sdk.openadsdk.mediation.Ofk.gb.pn.3
            @Override // java.lang.Runnable
            public void run() {
                String str3 = str;
                String str4 = str2;
                id.gb("sb_disk", "ad_unit_id=? AND (expiration_time<? OR gen_time>?)", new String[]{str3, str4, str4});
            }
        });
    }
}
