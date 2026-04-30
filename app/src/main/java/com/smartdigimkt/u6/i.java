package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.database.Cursor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class i extends b<com.smartdigimkt.a7.d> {
    private static final String c = "com.smartdigimkt.u6.i";
    private static i d;
    private int b;

    public static class a {
        public static final String a = "request_info";
        public static final String b = "id";
        public static final String c = "req_type";
        public static final String d = "req_url";
        public static final String e = "req_head";
        public static final String f = "req_content";
        public static final String g = "time";
        public static final String h = "extra";
        public static final String i = "CREATE TABLE IF NOT EXISTS request_info(id TEXT, req_type INTEGER, req_url TEXT, req_head TEXT, req_content TEXT, time INTEGER, extra TEXT )";
    }

    public static i a(c cVar) {
        if (d == null) {
            synchronized (i.class) {
                try {
                    if (d == null) {
                        d = new i(cVar);
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public synchronized long b(com.smartdigimkt.a7.d dVar) {
        Throwable th;
        Cursor cursorQuery;
        if (b() == null) {
            return -1L;
        }
        Cursor cursor = null;
        try {
            cursorQuery = a().query("request_info", null, null, null, null, null, null);
        } catch (Exception unused) {
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (cursorQuery.getCount() >= this.b) {
                c();
            }
        } catch (Exception unused2) {
            if (cursorQuery != null) {
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", dVar.a);
            contentValues.put("req_type", Integer.valueOf(dVar.b));
            contentValues.put("req_url", dVar.d);
            contentValues.put("req_head", dVar.c);
            contentValues.put("req_content", dVar.e);
            contentValues.put("time", Long.valueOf(dVar.f));
            contentValues.put("extra", dVar.g);
            return b().insert("request_info", null, contentValues);
        } catch (Throwable th3) {
            th = th3;
            cursor = cursorQuery;
            if (cursor == null) {
                throw th;
            }
            try {
                cursor.close();
                throw th;
            } catch (Exception unused3) {
                throw th;
            }
        }
        try {
            cursorQuery.close();
        } catch (Exception unused4) {
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("id", dVar.a);
            contentValues2.put("req_type", Integer.valueOf(dVar.b));
            contentValues2.put("req_url", dVar.d);
            contentValues2.put("req_head", dVar.c);
            contentValues2.put("req_content", dVar.e);
            contentValues2.put("time", Long.valueOf(dVar.f));
            contentValues2.put("extra", dVar.g);
            return b().insert("request_info", null, contentValues2);
        } catch (Exception unused5) {
            return -1L;
        }
    }

    public synchronized void c() {
        try {
            if (b() == null) {
            } else {
                b().delete("request_info", null, null);
            }
        } catch (Exception unused) {
        }
    }

    public i(c cVar) {
        super(cVar);
        this.b = 1000;
    }

    public synchronized int a(com.smartdigimkt.a7.d dVar) {
        if (b() == null || dVar == null) {
            return -1;
        }
        try {
            return b().delete("request_info", "id=?", new String[]{dVar.a});
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae A[Catch: all -> 0x008f, PHI: r11
  0x00ae: PHI (r11v7 android.database.Cursor) = (r11v5 android.database.Cursor), (r11v6 android.database.Cursor), (r11v8 android.database.Cursor) binds: [B:23:0x009a, B:27:0x00a1, B:34:0x00ac] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {, blocks: (B:13:0x008a, B:19:0x0094, B:35:0x00ae, B:31:0x00a7, B:32:0x00aa, B:26:0x009e), top: B:45:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.a7.d> a(int r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.a()     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9d java.lang.Exception -> Lab
            java.lang.String r2 = "request_info"
            java.lang.String r8 = "time"
            java.lang.String r9 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9d java.lang.Exception -> Lab
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L99 java.lang.OutOfMemoryError -> L9d java.lang.Exception -> Lab
            if (r11 == 0) goto L92
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            if (r1 <= 0) goto L92
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r1.<init>()     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
        L24:
            boolean r2 = r11.moveToNext()     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            if (r2 == 0) goto L87
            com.smartdigimkt.a7.d r2 = new com.smartdigimkt.a7.d     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.<init>()     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = "id"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.a = r3     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = "req_type"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            int r3 = r11.getInt(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.b = r3     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = "req_url"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.d = r3     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = "req_head"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.c = r3     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = "req_content"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.e = r3     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = "time"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            long r3 = r11.getLong(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.f = r3     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = "extra"
            int r3 = r11.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.g = r3     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r1.add(r2)     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            goto L24
        L87:
            r11.close()     // Catch: java.lang.Throwable -> L9a java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r11.close()     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r10)
            return r1
        L8f:
            r0 = move-exception
            r11 = r0
            goto Lb2
        L92:
            if (r11 == 0) goto L97
            r11.close()     // Catch: java.lang.Throwable -> L8f
        L97:
            monitor-exit(r10)
            return r0
        L99:
            r11 = r0
        L9a:
            if (r11 == 0) goto Lb4
            goto Lae
        L9d:
            r11 = r0
        L9e:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> La4
            if (r11 == 0) goto Lb4
            goto Lae
        La4:
            r0 = move-exception
            if (r11 == 0) goto Laa
            r11.close()     // Catch: java.lang.Throwable -> L8f
        Laa:
            throw r0     // Catch: java.lang.Throwable -> L8f
        Lab:
            r11 = r0
        Lac:
            if (r11 == 0) goto Lb4
        Lae:
            r11.close()     // Catch: java.lang.Throwable -> L8f
            goto Lb4
        Lb2:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L8f
            throw r11
        Lb4:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.i.a(int):java.util.List");
    }
}
