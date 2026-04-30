package com.smartdigimkt.u3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a {
    private static a b;
    private Context a;

    /* JADX INFO: renamed from: com.smartdigimkt.u3.a$a, reason: collision with other inner class name */
    public static class C0893a {
        public static final String a = "my_offer_cap_pacing";
        public static final String b = "offer_id";
        public static final String c = "offer_cap";
        public static final String d = "offer_pacing";
        public static final String e = "show_num";
        public static final String f = "show_time";
        public static final String g = "record_date";
        public static final String h = "CREATE TABLE IF NOT EXISTS my_offer_cap_pacing (offer_id TEXT,offer_cap INTEGER,offer_pacing INTEGER,show_num INTEGER,show_time INTEGER,record_date INTEGER )";
    }

    public static a a(Context context) {
        if (b == null) {
            b = new a(context);
        }
        return b;
    }

    public synchronized boolean b(String str) {
        Cursor cursorQuery = c.a(this.a).getReadableDatabase().query(C0893a.a, new String[]{"offer_id"}, "offer_id = ?", new String[]{str}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e A[Catch: all -> 0x0033, PHI: r11
  0x004e: PHI (r11v8 android.database.Cursor) = 
  (r11v5 android.database.Cursor)
  (r11v6 android.database.Cursor)
  (r11v7 android.database.Cursor)
  (r11v9 android.database.Cursor)
 binds: [B:17:0x003a, B:21:0x0041, B:28:0x004c, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:9:0x002e, B:29:0x004e, B:25:0x0047, B:26:0x004a, B:20:0x003e), top: B:37:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.smartdigimkt.v3.c c(java.lang.String r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.content.Context r1 = r10.a     // Catch: java.lang.Throwable -> L39 java.lang.OutOfMemoryError -> L3d java.lang.Exception -> L4b
            com.smartdigimkt.u3.c r1 = com.smartdigimkt.u3.c.a(r1)     // Catch: java.lang.Throwable -> L39 java.lang.OutOfMemoryError -> L3d java.lang.Exception -> L4b
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: java.lang.Throwable -> L39 java.lang.OutOfMemoryError -> L3d java.lang.Exception -> L4b
            java.lang.String r3 = "my_offer_cap_pacing"
            java.lang.String r5 = "offer_id = ?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L39 java.lang.OutOfMemoryError -> L3d java.lang.Exception -> L4b
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L39 java.lang.OutOfMemoryError -> L3d java.lang.Exception -> L4b
            if (r11 == 0) goto L36
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L3a java.lang.OutOfMemoryError -> L3e java.lang.Exception -> L4c
            if (r1 <= 0) goto L36
            r11.moveToNext()     // Catch: java.lang.Throwable -> L3a java.lang.OutOfMemoryError -> L3e java.lang.Exception -> L4c
            com.smartdigimkt.v3.c r1 = r10.a(r11)     // Catch: java.lang.Throwable -> L3a java.lang.OutOfMemoryError -> L3e java.lang.Exception -> L4c
            r11.close()     // Catch: java.lang.Throwable -> L3a java.lang.OutOfMemoryError -> L3e java.lang.Exception -> L4c
            r11.close()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r10)
            return r1
        L33:
            r0 = move-exception
            r11 = r0
            goto L52
        L36:
            if (r11 == 0) goto L54
            goto L4e
        L39:
            r11 = r0
        L3a:
            if (r11 == 0) goto L54
            goto L4e
        L3d:
            r11 = r0
        L3e:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L44
            if (r11 == 0) goto L54
            goto L4e
        L44:
            r0 = move-exception
            if (r11 == 0) goto L4a
            r11.close()     // Catch: java.lang.Throwable -> L33
        L4a:
            throw r0     // Catch: java.lang.Throwable -> L33
        L4b:
            r11 = r0
        L4c:
            if (r11 == 0) goto L54
        L4e:
            r11.close()     // Catch: java.lang.Throwable -> L33
            goto L54
        L52:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L33
            throw r11
        L54:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u3.a.c(java.lang.String):com.smartdigimkt.v3.c");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c A[Catch: all -> 0x0041, PHI: r11
  0x005c: PHI (r11v8 android.database.Cursor) = 
  (r11v5 android.database.Cursor)
  (r11v6 android.database.Cursor)
  (r11v7 android.database.Cursor)
  (r11v9 android.database.Cursor)
 binds: [B:21:0x0048, B:25:0x004f, B:32:0x005a, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:13:0x003c, B:33:0x005c, B:29:0x0055, B:30:0x0058, B:24:0x004c), top: B:41:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.v3.c> d(java.lang.String r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.content.Context r1 = r10.a     // Catch: java.lang.Throwable -> L47 java.lang.OutOfMemoryError -> L4b java.lang.Exception -> L59
            com.smartdigimkt.u3.c r1 = com.smartdigimkt.u3.c.a(r1)     // Catch: java.lang.Throwable -> L47 java.lang.OutOfMemoryError -> L4b java.lang.Exception -> L59
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: java.lang.Throwable -> L47 java.lang.OutOfMemoryError -> L4b java.lang.Exception -> L59
            java.lang.String r3 = "my_offer_cap_pacing"
            java.lang.String r5 = "offer_cap <= show_num AND record_date = ? AND offer_cap  >= ?"
            java.lang.String r1 = "0"
            java.lang.String[] r6 = new java.lang.String[]{r11, r1}     // Catch: java.lang.Throwable -> L47 java.lang.OutOfMemoryError -> L4b java.lang.Exception -> L59
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L47 java.lang.OutOfMemoryError -> L4b java.lang.Exception -> L59
            if (r11 == 0) goto L44
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L48 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            if (r1 <= 0) goto L44
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L48 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            r1.<init>()     // Catch: java.lang.Throwable -> L48 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
        L2b:
            boolean r2 = r11.moveToNext()     // Catch: java.lang.Throwable -> L48 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            if (r2 == 0) goto L39
            com.smartdigimkt.v3.c r2 = r10.a(r11)     // Catch: java.lang.Throwable -> L48 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            r1.add(r2)     // Catch: java.lang.Throwable -> L48 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            goto L2b
        L39:
            r11.close()     // Catch: java.lang.Throwable -> L48 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            r11.close()     // Catch: java.lang.Throwable -> L41
            monitor-exit(r10)
            return r1
        L41:
            r0 = move-exception
            r11 = r0
            goto L60
        L44:
            if (r11 == 0) goto L62
            goto L5c
        L47:
            r11 = r0
        L48:
            if (r11 == 0) goto L62
            goto L5c
        L4b:
            r11 = r0
        L4c:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L52
            if (r11 == 0) goto L62
            goto L5c
        L52:
            r0 = move-exception
            if (r11 == 0) goto L58
            r11.close()     // Catch: java.lang.Throwable -> L41
        L58:
            throw r0     // Catch: java.lang.Throwable -> L41
        L59:
            r11 = r0
        L5a:
            if (r11 == 0) goto L62
        L5c:
            r11.close()     // Catch: java.lang.Throwable -> L41
            goto L62
        L60:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L41
            throw r11
        L62:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u3.a.d(java.lang.String):java.util.List");
    }

    private a(Context context) {
        this.a = context;
    }

    public synchronized void a(String str) {
        synchronized (this) {
            try {
                String str2 = "record_date != '" + str + "'";
                if (c.a(this.a).getWritableDatabase() == null) {
                } else {
                    c.a(this.a).getWritableDatabase().delete(C0893a.a, str2, null);
                }
            } catch (Exception unused) {
            }
        }
    }

    public synchronized long a(com.smartdigimkt.v3.c cVar) {
        synchronized (this) {
            if (cVar == null) {
                return 0L;
            }
            try {
                if (c.a(this.a).getWritableDatabase() == null) {
                    return -1L;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("offer_id", cVar.a);
                contentValues.put(C0893a.e, Integer.valueOf(cVar.d));
                contentValues.put("show_time", Long.valueOf(cVar.e));
                contentValues.put(C0893a.g, cVar.f);
                contentValues.put(C0893a.c, Integer.valueOf(cVar.b));
                contentValues.put(C0893a.d, Long.valueOf(cVar.c));
                if (b(cVar.a)) {
                    return c.a(this.a).getWritableDatabase().update(C0893a.a, contentValues, "offer_id = '" + cVar.a + "'", null);
                }
                return c.a(this.a).getWritableDatabase().insert(C0893a.a, null, contentValues);
            } catch (Exception e) {
                e.printStackTrace();
                return -1L;
            }
        }
    }

    private com.smartdigimkt.v3.c a(Cursor cursor) {
        com.smartdigimkt.v3.c cVar = new com.smartdigimkt.v3.c();
        cVar.a = cursor.getString(cursor.getColumnIndex("offer_id"));
        cVar.d = cursor.getInt(cursor.getColumnIndex(C0893a.e));
        cVar.e = cursor.getLong(cursor.getColumnIndex("show_time"));
        cVar.f = cursor.getString(cursor.getColumnIndex(C0893a.g));
        cVar.b = cursor.getInt(cursor.getColumnIndex(C0893a.c));
        cVar.c = cursor.getLong(cursor.getColumnIndex(C0893a.d));
        return cVar;
    }
}
