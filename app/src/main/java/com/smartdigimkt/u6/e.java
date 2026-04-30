package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.database.Cursor;
import com.smartdigimkt.v6.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e extends b<com.smartdigimkt.v6.c> {
    private static final String b = "com.smartdigimkt.u6.e";
    private static volatile e c;

    public static class a {
        public static final String a = "sdkconfig";
        public static final String b = "key";
        public static final String c = "type";
        public static final String d = "value";
        public static final String e = "lastupdatetime";
        public static final String f = "CREATE TABLE IF NOT EXISTS sdkconfig(key TEXT ,type TEXT ,lastupdatetime TEXT ,value TEXT )";
    }

    public static e a(c cVar) {
        if (c == null) {
            synchronized (e.class) {
                try {
                    if (c == null) {
                        c = new e(cVar);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public synchronized long b(String str, String str2, String str3) {
        if (b() == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", str);
            contentValues.put("type", str3);
            contentValues.put("value", str2);
            contentValues.put("lastupdatetime", System.currentTimeMillis() + "");
            if (b(str, str3)) {
                return b().update("sdkconfig", contentValues, "key = ? AND type = ?", new String[]{str, str3});
            }
            return b().insert("sdkconfig", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003b A[Catch: all -> 0x0020, PHI: r10
  0x003b: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:18:0x002d, B:26:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:7:0x001c, B:27:0x003b, B:23:0x0034, B:24:0x0037, B:17:0x002a), top: B:37:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.v6.c> c(java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "key = ? and type = ? and lastupdatetime = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10, r12, r11}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            java.util.List r11 = r9.a(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2a java.lang.Exception -> L39
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3f
        L23:
            monitor-exit(r9)
            return r11
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L41
            goto L3b
        L29:
            r10 = r0
        L2a:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L41
            goto L3b
        L30:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L37
            r10.close()     // Catch: java.lang.Throwable -> L20
        L37:
            throw r11     // Catch: java.lang.Throwable -> L20
        L38:
            r10 = r0
        L39:
            if (r10 == 0) goto L41
        L3b:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L41
        L3f:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L41:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.e.c(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003b A[Catch: all -> 0x0020, PHI: r10
  0x003b: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:18:0x002d, B:26:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:7:0x001c, B:27:0x003b, B:23:0x0034, B:24:0x0037, B:17:0x002a), top: B:37:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.v6.c> d(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "key != ? and type = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10, r11}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            java.util.List r11 = r9.a(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2a java.lang.Exception -> L39
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3f
        L23:
            monitor-exit(r9)
            return r11
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L41
            goto L3b
        L29:
            r10 = r0
        L2a:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L41
            goto L3b
        L30:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L37
            r10.close()     // Catch: java.lang.Throwable -> L20
        L37:
            throw r11     // Catch: java.lang.Throwable -> L20
        L38:
            r10 = r0
        L39:
            if (r10 == 0) goto L41
        L3b:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L41
        L3f:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L41:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.e.d(java.lang.String, java.lang.String):java.util.List");
    }

    public e(c cVar) {
        super(cVar);
    }

    public synchronized long a(com.smartdigimkt.v6.c cVar) {
        if (b() == null || cVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", cVar.a());
            contentValues.put("type", cVar.b());
            contentValues.put("value", cVar.d());
            contentValues.put("lastupdatetime", cVar.c());
            if (a(cVar.a(), cVar.c(), cVar.b())) {
                return b().update("sdkconfig", contentValues, "key = ? AND type = ? AND lastupdatetime = ?  ", new String[]{cVar.a(), cVar.b(), cVar.c()});
            }
            return b().insert("sdkconfig", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003b A[Catch: all -> 0x0020, PHI: r10
  0x003b: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:18:0x002d, B:26:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:7:0x001c, B:27:0x003b, B:23:0x0034, B:24:0x0037, B:17:0x002a), top: B:37:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.v6.c> c(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "key = ? and type = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10, r11}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L38
            java.util.List r11 = r9.a(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2a java.lang.Exception -> L39
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3f
        L23:
            monitor-exit(r9)
            return r11
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L41
            goto L3b
        L29:
            r10 = r0
        L2a:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L41
            goto L3b
        L30:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L37
            r10.close()     // Catch: java.lang.Throwable -> L20
        L37:
            throw r11     // Catch: java.lang.Throwable -> L20
        L38:
            r10 = r0
        L39:
            if (r10 == 0) goto L41
        L3b:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L41
        L3f:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L41:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.e.c(java.lang.String, java.lang.String):java.util.List");
    }

    public synchronized boolean b(String str, String str2) {
        Cursor cursorQuery = a().query("sdkconfig", new String[]{"key"}, "key=? AND type=?", new String[]{str, str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003a A[Catch: all -> 0x0020, PHI: r10
  0x003a: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:18:0x002d, B:25:0x0038] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:7:0x001c, B:26:0x003a, B:22:0x0033, B:23:0x0036, B:17:0x002a), top: B:36:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.v6.c> b(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L37
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "type = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L37
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L29 java.lang.Exception -> L37
            java.util.List r0 = r9.a(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2a java.lang.Exception -> L38
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3e
        L23:
            monitor-exit(r9)
            return r0
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L40
            goto L3a
        L29:
            r10 = r0
        L2a:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L40
            goto L3a
        L30:
            r0 = move-exception
            if (r10 == 0) goto L36
            r10.close()     // Catch: java.lang.Throwable -> L20
        L36:
            throw r0     // Catch: java.lang.Throwable -> L20
        L37:
            r10 = r0
        L38:
            if (r10 == 0) goto L40
        L3a:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L40
        L3e:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L40:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.e.b(java.lang.String):java.util.List");
    }

    public synchronized boolean a(String str, String str2, String str3) {
        Cursor cursorQuery = a().query("sdkconfig", new String[]{"key"}, "key=? AND type=? AND lastupdatetime=?", new String[]{str, str3, str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    public synchronized void a(String str, String str2) {
        try {
            List<com.smartdigimkt.v6.c> listC = c(str, str2, c.a.a);
            if (listC != null && listC.size() > 0) {
                for (com.smartdigimkt.v6.c cVar : listC) {
                    cVar.d((Integer.parseInt(cVar.d()) + 1) + "");
                    a(cVar);
                }
            } else {
                com.smartdigimkt.v6.c cVar2 = new com.smartdigimkt.v6.c();
                cVar2.c(str2);
                cVar2.d("1");
                cVar2.b(c.a.a);
                cVar2.a(str);
                a(cVar2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized List<com.smartdigimkt.v6.c> a(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        com.smartdigimkt.v6.c cVar = new com.smartdigimkt.v6.c();
                        cVar.a(cursor.getString(cursor.getColumnIndex("key")));
                        cVar.b(cursor.getString(cursor.getColumnIndex("type")));
                        cVar.d(cursor.getString(cursor.getColumnIndex("value")));
                        cVar.c(cursor.getString(cursor.getColumnIndex("lastupdatetime")));
                        arrayList.add(cVar);
                    }
                    cursor.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    public synchronized void a(String str) {
        try {
            if (b() == null) {
            } else {
                b().delete("sdkconfig", "lastupdatetime< ? and type = ?", new String[]{str, c.a.a});
            }
        } catch (Exception unused) {
        }
    }
}
