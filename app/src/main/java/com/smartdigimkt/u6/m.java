package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class m extends b<com.smartdigimkt.p6.n> {
    private static volatile m c;
    private final String b;

    public static class a {
        public static final String a = "offer_data_cache";
        public static final String b = "placement_id";
        public static final String c = "bid_id";
        public static final String d = "adsource_id";
        public static final String e = "network_firm_id";
        public static final String f = "bid_result";
        public static final String g = "offer_data";
        public static final String h = "out_date_timestamp";
        public static final String i = "vast_parse_result";
        public static final String j = "CREATE TABLE IF NOT EXISTS offer_data_cache(placement_id TEXT ,bid_id TEXT ,adsource_id TEXT ,network_firm_id INTEGER ,bid_result TEXT ,offer_data TEXT ,out_date_timestamp INTEGER ,vast_parse_result TEXT)";
    }

    public static m a(c cVar) {
        if (c == null) {
            synchronized (m.class) {
                try {
                    if (c == null) {
                        c = new m(cVar);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: all -> 0x0036, PHI: r10
  0x003f: PHI (r10v4 android.database.Cursor) = (r10v3 android.database.Cursor), (r10v5 android.database.Cursor) binds: [B:17:0x003d, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {, blocks: (B:9:0x0031, B:18:0x003f), top: B:24:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.String b(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r2 = "offer_data_cache"
            java.lang.String r3 = "vast_parse_result"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L3c
            java.lang.String r4 = "bid_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L3c
            r7 = 0
            r8 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L3c
            if (r10 == 0) goto L39
            int r1 = r10.getCount()     // Catch: java.lang.Throwable -> L3d
            if (r1 <= 0) goto L39
            r10.moveToNext()     // Catch: java.lang.Throwable -> L3d
            r1 = 0
            java.lang.String r1 = r10.getString(r1)     // Catch: java.lang.Throwable -> L3d
            r10.close()     // Catch: java.lang.Throwable -> L3d
            r1.length()     // Catch: java.lang.Throwable -> L3d
            r10.close()     // Catch: java.lang.Throwable -> L36
            monitor-exit(r9)
            return r1
        L36:
            r0 = move-exception
            r10 = r0
            goto L43
        L39:
            if (r10 == 0) goto L45
            goto L3f
        L3c:
            r10 = r0
        L3d:
            if (r10 == 0) goto L45
        L3f:
            r10.close()     // Catch: java.lang.Throwable -> L36
            goto L45
        L43:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L36
            throw r10
        L45:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.m.b(java.lang.String):java.lang.String");
    }

    public synchronized void c() {
        try {
            b().delete("offer_data_cache", "out_date_timestamp < ? ", new String[]{String.valueOf(System.currentTimeMillis())});
        } finally {
        }
    }

    public synchronized com.smartdigimkt.y6.d d(String str) {
        com.smartdigimkt.y6.d dVar;
        Cursor cursorQuery;
        dVar = new com.smartdigimkt.y6.d();
        try {
            cursorQuery = a().query("offer_data_cache", new String[]{"placement_id", "adsource_id", "bid_result"}, "out_date_timestamp>? AND placement_id=?", new String[]{String.valueOf(System.currentTimeMillis()), str}, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("adsource_id"));
                    com.smartdigimkt.y6.b bVarB = com.smartdigimkt.y6.b.b(cursorQuery.getString(cursorQuery.getColumnIndex("bid_result")));
                    if (bVarB != null) {
                        dVar.a(string, bVarB);
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        return dVar;
    }

    public synchronized void e(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                b().delete("offer_data_cache", "bid_id = ? ", new String[]{str});
            }
        } finally {
        }
    }

    private m(c cVar) {
        super(cVar);
        this.b = m.class.getName();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034 A[Catch: all -> 0x002b, PHI: r9
  0x0034: PHI (r9v4 android.database.Cursor) = (r9v3 android.database.Cursor), (r9v6 android.database.Cursor) binds: [B:17:0x0032, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {, blocks: (B:8:0x0025, B:18:0x0034), top: B:29:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean c(java.lang.String r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            android.database.sqlite.SQLiteDatabase r0 = r8.a()     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "offer_data_cache"
            java.lang.String r2 = "placement_id"
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = "bid_id=?"
            java.lang.String[] r4 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L31
            r6 = 0
            r7 = 0
            r5 = 0
            android.database.Cursor r9 = r0.query(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L31
            if (r9 == 0) goto L2e
            int r0 = r9.getCount()     // Catch: java.lang.Throwable -> L32
            if (r0 <= 0) goto L2e
            r9.close()     // Catch: java.lang.Throwable -> L32
            r9.close()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r8)
            r9 = 1
            return r9
        L2b:
            r0 = move-exception
            r9 = r0
            goto L38
        L2e:
            if (r9 == 0) goto L3a
            goto L34
        L31:
            r9 = 0
        L32:
            if (r9 == 0) goto L3a
        L34:
            r9.close()     // Catch: java.lang.Throwable -> L2b
            goto L3a
        L38:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L2b
            throw r9
        L3a:
            monitor-exit(r8)
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.m.c(java.lang.String):boolean");
    }

    public synchronized long a(String str, com.smartdigimkt.y6.b bVar) {
        try {
            if (b() == null || bVar == null) {
                return -1L;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("placement_id", str);
                contentValues.put("adsource_id", bVar.D);
                contentValues.put("network_firm_id", Integer.valueOf(bVar.s));
                contentValues.put("bid_id", bVar.e);
                contentValues.put("bid_result", bVar.y());
                contentValues.put("out_date_timestamp", Long.valueOf(bVar.u));
                if (!TextUtils.isEmpty(bVar.B)) {
                    contentValues.put("offer_data", bVar.B);
                }
                if (c(bVar.e)) {
                    return b().update("offer_data_cache", contentValues, "bid_id = ? ", new String[]{bVar.e});
                }
                return b().insert("offer_data_cache", null, contentValues);
            } catch (Exception unused) {
                return -1L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int a(com.smartdigimkt.y6.b bVar) {
        if (c(bVar.e)) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("bid_result", bVar.y());
                return b().update("offer_data_cache", contentValues, "bid_id = ? ", new String[]{bVar.e});
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public synchronized long a(String str, String str2, String str3, String str4) {
        if (b() == null) {
            return -1L;
        }
        try {
            new ContentValues().put("offer_data", str4);
            if (!c(str3)) {
                return -1L;
            }
            return b().update("offer_data_cache", r4, "bid_id = ? ", new String[]{str3});
        } catch (Exception unused) {
            return -1L;
        }
    }

    public synchronized long a(String str, String str2) {
        if (b() == null) {
            return -1L;
        }
        try {
            new ContentValues().put("vast_parse_result", str2);
            if (c(str)) {
                str2.length();
                return b().update("offer_data_cache", r0, "bid_id = ? ", new String[]{str});
            }
            str2.length();
            return -1L;
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048 A[Catch: all -> 0x003f, PHI: r10
  0x0048: PHI (r10v4 android.database.Cursor) = (r10v3 android.database.Cursor), (r10v5 android.database.Cursor) binds: [B:17:0x0046, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {, blocks: (B:9:0x003a, B:18:0x0048), top: B:28:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.smartdigimkt.p6.m a(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L45
            java.lang.String r2 = "offer_data_cache"
            java.lang.String r3 = "offer_data"
            java.lang.String r4 = "out_date_timestamp"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Throwable -> L45
            java.lang.String r4 = "bid_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L45
            r7 = 0
            r8 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L45
            if (r10 == 0) goto L42
            int r1 = r10.getCount()     // Catch: java.lang.Throwable -> L46
            if (r1 <= 0) goto L42
            r10.moveToNext()     // Catch: java.lang.Throwable -> L46
            r1 = 0
            java.lang.String r1 = r10.getString(r1)     // Catch: java.lang.Throwable -> L46
            r2 = 1
            long r2 = r10.getLong(r2)     // Catch: java.lang.Throwable -> L46
            com.smartdigimkt.p6.m r4 = new com.smartdigimkt.p6.m     // Catch: java.lang.Throwable -> L46
            r4.<init>(r1, r2)     // Catch: java.lang.Throwable -> L46
            r10.close()     // Catch: java.lang.Throwable -> L46
            r10.close()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r9)
            return r4
        L3f:
            r0 = move-exception
            r10 = r0
            goto L4c
        L42:
            if (r10 == 0) goto L4e
            goto L48
        L45:
            r10 = r0
        L46:
            if (r10 == 0) goto L4e
        L48:
            r10.close()     // Catch: java.lang.Throwable -> L3f
            goto L4e
        L4c:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L3f
            throw r10
        L4e:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.m.a(java.lang.String):com.smartdigimkt.p6.m");
    }
}
