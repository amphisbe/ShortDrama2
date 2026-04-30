package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class k extends a {
    private static String a = "ReplaceTempDao";
    private static k b;

    public static k a(f fVar) {
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = new k(fVar);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private k(f fVar) {
        super(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057 A[EXC_TOP_SPLITTER, PHI: r1
  0x0057: PHI (r1v4 org.json.JSONObject) = (r1v0 org.json.JSONObject), (r1v6 org.json.JSONObject) binds: [B:20:0x004b, B:26:0x0055] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject b(java.lang.String r4) throws org.json.JSONException {
        /*
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.lang.String[] r4 = new java.lang.String[]{r4}
            android.database.sqlite.SQLiteDatabase r0 = r3.getReadableDatabase()
            java.lang.String r2 = "SELECT * FROM c_replace_temp WHERE d_key = ? "
            android.database.Cursor r4 = r0.rawQuery(r2, r4)
            if (r4 == 0) goto L3c
            int r0 = r4.getCount()     // Catch: java.lang.Throwable -> L3a
            if (r0 <= 0) goto L3c
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3a
            r0.<init>()     // Catch: java.lang.Throwable -> L3a
            r1 = r0
        L24:
            boolean r0 = r4.moveToNext()     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L55
            java.lang.String r0 = "d_value"
            int r0 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Throwable -> L3a
            org.json.JSONObject r2 = com.safedk.android.internal.partials.MintegralNetworkBridge.jsonObjectInit(r0)     // Catch: java.lang.Throwable -> L3a
            r1 = r2
            goto L24
        L3a:
            r0 = move-exception
            goto L42
        L3c:
            if (r4 == 0) goto L55
            r4.close()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L55
            goto L55
        L42:
            java.lang.String r2 = com.mbridge.msdk.foundation.db.k.a     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L4e
            com.mbridge.msdk.foundation.tools.p0.b(r2, r0)     // Catch: java.lang.Throwable -> L4e
            if (r4 == 0) goto L5a
            goto L57
        L4e:
            r0 = move-exception
            if (r4 == 0) goto L54
            r4.close()     // Catch: java.lang.Exception -> L54
        L54:
            throw r0
        L55:
            if (r4 == 0) goto L5a
        L57:
            r4.close()     // Catch: java.lang.Exception -> L5a
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.k.b(java.lang.String):org.json.JSONObject");
    }

    public void a(String str, JSONObject jSONObject) {
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("d_key", str);
            contentValues.put("d_value", jSONObject.toString());
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            if (!a(str)) {
                getWritableDatabase().insert("c_replace_temp", null, contentValues);
            } else {
                getWritableDatabase().update("c_replace_temp", contentValues, "d_key = ? ", new String[]{str});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean a(String str) {
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT d_value FROM c_replace_temp WHERE d_key= ? ", new String[]{str});
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            try {
                cursorRawQuery.close();
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        if (cursorRawQuery == null) {
            return false;
        }
        try {
            cursorRawQuery.close();
            return false;
        } catch (Exception unused2) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject a() {
        /*
            r6 = this;
            r0 = 7
            r6.a(r0)
            android.database.sqlite.SQLiteDatabase r0 = r6.getReadableDatabase()
            java.lang.String r1 = "SELECT * FROM c_replace_temp"
            r2 = 0
            android.database.Cursor r0 = r0.rawQuery(r1, r2)
            if (r0 == 0) goto L44
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L42
            if (r1 <= 0) goto L44
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L42
            r1.<init>()     // Catch: java.lang.Throwable -> L42
        L1c:
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L3e
            if (r2 == 0) goto L40
            java.lang.String r2 = "d_key"
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r3 = "d_value"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Throwable -> L3e
            org.json.JSONObject r4 = com.safedk.android.internal.partials.MintegralNetworkBridge.jsonObjectInit(r3)     // Catch: java.lang.Throwable -> L3e
            r1.put(r2, r4)     // Catch: java.lang.Throwable -> L3e
            goto L1c
        L3e:
            r2 = move-exception
            goto L4d
        L40:
            r2 = r1
            goto L60
        L42:
            r1 = move-exception
            goto L4a
        L44:
            if (r0 == 0) goto L60
            r0.close()     // Catch: java.lang.Throwable -> L42
            goto L60
        L4a:
            r5 = r2
            r2 = r1
            r1 = r5
        L4d:
            java.lang.String r3 = com.mbridge.msdk.foundation.db.k.a     // Catch: java.lang.Throwable -> L59
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L59
            com.mbridge.msdk.foundation.tools.p0.b(r3, r2)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L66
            goto L63
        L59:
            r1 = move-exception
            if (r0 == 0) goto L5f
            r0.close()     // Catch: java.lang.Exception -> L5f
        L5f:
            throw r1
        L60:
            if (r0 == 0) goto L67
            r1 = r2
        L63:
            r0.close()     // Catch: java.lang.Exception -> L66
        L66:
            return r1
        L67:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.k.a():org.json.JSONObject");
    }

    public void a(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (i * BrandSafetyUtils.g));
        try {
            if (getWritableDatabase() == null) {
                return;
            }
            getWritableDatabase().delete("c_replace_temp", "time<?", new String[]{String.valueOf(jCurrentTimeMillis)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
