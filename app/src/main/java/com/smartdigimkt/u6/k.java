package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class k extends com.smartdigimkt.u6.b<k> {
    private static final String b = "com.smartdigimkt.u6.k";
    private static k c;

    public static class a {
        public List<com.smartdigimkt.v3.e> a;
        public Map<String, com.smartdigimkt.v3.e> b;
    }

    public static class b {
        public static final String a = "notice_url_fail_info";
        public static final String b = "id";
        public static final String c = "req_type";
        public static final String d = "req_url";
        public static final String e = "req_head";
        public static final String f = "first_fail_time";
        public static final String g = "offer_out_date_time";
        public static final String h = "retry_count";
        public static final String i = "CREATE TABLE IF NOT EXISTS notice_url_fail_info(id TEXT, req_type INTEGER, req_url TEXT, req_head TEXT, first_fail_time INTEGER, offer_out_date_time INTEGER, retry_count INTEGER )";
    }

    public static k a(c cVar) {
        if (c == null) {
            synchronized (k.class) {
                try {
                    if (c == null) {
                        c = new k(cVar);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public synchronized long b(com.smartdigimkt.v3.e eVar) {
        if (b() == null || eVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", eVar.a);
            contentValues.put("req_type", Integer.valueOf(eVar.b));
            contentValues.put("req_url", eVar.d);
            contentValues.put("req_head", eVar.c);
            contentValues.put("first_fail_time", Long.valueOf(eVar.e));
            contentValues.put("offer_out_date_time", Long.valueOf(eVar.f));
            contentValues.put("retry_count", Integer.valueOf(eVar.g));
            if (a(eVar.a)) {
                return b().update("notice_url_fail_info", contentValues, "id = ? ", new String[]{eVar.a});
            }
            return b().insert("notice_url_fail_info", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    public synchronized void c() {
        try {
            if (b() == null) {
            } else {
                b().delete("notice_url_fail_info", null, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec A[Catch: all -> 0x00d5, DONT_GENERATE, PHI: r2
  0x00ec: PHI (r2v6 android.database.Cursor) = 
  (r2v3 android.database.Cursor)
  (r2v4 android.database.Cursor)
  (r2v5 android.database.Cursor)
  (r2v7 android.database.Cursor)
 binds: [B:30:0x00da, B:33:0x00e0, B:39:0x00ea, B:28:0x00d7] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:23:0x00d0, B:40:0x00ec, B:37:0x00e6, B:38:0x00e9, B:32:0x00dd), top: B:45:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.smartdigimkt.u6.k.a d() {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.k.d():com.smartdigimkt.u6.k$a");
    }

    public k(c cVar) {
        super(cVar);
    }

    private boolean a(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = a().query("notice_url_fail_info", new String[]{"id"}, "id=?", new String[]{str}, "id", null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.close();
                        cursorQuery.close();
                        return true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery == null) {
                        return false;
                    }
                }
            }
            if (cursorQuery == null) {
                return false;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return false;
    }

    public synchronized int a(com.smartdigimkt.v3.e eVar) {
        if (b() == null || eVar == null) {
            return -1;
        }
        try {
            return b().delete("notice_url_fail_info", "id=?", new String[]{eVar.a});
        } catch (Throwable unused) {
            return -1;
        }
    }
}
