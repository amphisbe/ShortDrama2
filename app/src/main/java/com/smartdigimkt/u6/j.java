package com.smartdigimkt.u6;

import android.content.ContentValues;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class j extends b<com.smartdigimkt.v6.b> {
    private static final String d = "com.smartdigimkt.u6.j";
    private static volatile j e;
    private int b;
    private int c;

    public static class a {
        public static final String a = "inspect_info";
        public static final String b = "inspect_id";
        public static final String c = "inspect_result";
        public static final String d = "inspect_name";
        public static final String e = "update_time";
        public static final String f = "CREATE TABLE IF NOT EXISTS inspect_info(inspect_id TEXT, inspect_result INTEGER, inspect_name TEXT, update_time INTEGER )";
    }

    public static j a(c cVar) {
        if (e == null) {
            synchronized (j.class) {
                try {
                    if (e == null) {
                        e = new j(cVar);
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public synchronized void b(String str) {
        try {
            b().delete("inspect_info", "inspect_id = ? ", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055 A[Catch: all -> 0x0050, PHI: r0 r1
  0x0055: PHI (r0v7 android.database.Cursor) = 
  (r0v1 android.database.Cursor)
  (r0v4 android.database.Cursor)
  (r0v5 android.database.Cursor)
  (r0v13 android.database.Cursor)
 binds: [B:13:0x003c, B:17:0x0044, B:25:0x0053, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x0055: PHI (r1v7 long) = (r1v1 long), (r1v5 long), (r1v6 long), (r1v13 long) binds: [B:13:0x003c, B:17:0x0044, B:25:0x0053, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0050, blocks: (B:27:0x0058, B:26:0x0055, B:21:0x004c, B:24:0x0052, B:4:0x0004, B:6:0x001d, B:8:0x0025, B:15:0x003f), top: B:41:0x0004, inners: #2, #3, #6, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void c() {
        /*
            r12 = this;
            monitor-enter(r12)
            r0 = 0
            r1 = -1
            android.database.sqlite.SQLiteDatabase r3 = r12.a()     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            java.lang.String r4 = "inspect_info"
            java.lang.String r10 = "update_time DESC"
            int r5 = r12.b     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            java.lang.String r11 = java.lang.String.valueOf(r5)     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r0 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            if (r0 == 0) goto L39
            int r3 = r0.getCount()     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            int r4 = r12.b     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            if (r3 < r4) goto L39
            r0.moveToLast()     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            java.lang.String r3 = "update_time"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            long r1 = r0.getLong(r3)     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            r0.close()     // Catch: java.lang.OutOfMemoryError -> L36 java.lang.Throwable -> L3c java.lang.Exception -> L53
            goto L39
        L36:
            r2 = r1
            r1 = r0
            goto L3f
        L39:
            if (r0 == 0) goto L58
            goto L55
        L3c:
            if (r0 == 0) goto L58
            goto L55
        L3f:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L47
            r0 = r1
            r1 = r2
            goto L55
        L47:
            r1 = r2
            goto L58
        L49:
            r0 = move-exception
            if (r1 == 0) goto L52
            r1.close()     // Catch: java.lang.Throwable -> L50
            goto L52
        L50:
            r0 = move-exception
            goto L84
        L52:
            throw r0     // Catch: java.lang.Throwable -> L50
        L53:
            if (r0 == 0) goto L58
        L55:
            r0.close()     // Catch: java.lang.Throwable -> L50
        L58:
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L50
            int r0 = r12.c     // Catch: java.lang.Throwable -> L50
            long r5 = (long) r0
            long r3 = r3 - r5
            r5 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 == 0) goto L6a
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L6b
        L6a:
            r1 = r3
        L6b:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L82
            android.database.sqlite.SQLiteDatabase r0 = r12.b()     // Catch: java.lang.Throwable -> L82
            java.lang.String r3 = "inspect_info"
            java.lang.String r4 = "update_time<?"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L82
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L82
            r0.delete(r3, r4, r1)     // Catch: java.lang.Throwable -> L82
        L82:
            monitor-exit(r12)
            return
        L84:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L50
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.j.c():void");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c A[Catch: all -> 0x0072, PHI: r1
  0x008c: PHI (r1v6 android.database.Cursor) = 
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v5 android.database.Cursor)
  (r1v8 android.database.Cursor)
 binds: [B:25:0x0078, B:29:0x007f, B:36:0x008a, B:22:0x0074] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:17:0x006d, B:37:0x008c, B:33:0x0085, B:34:0x0088, B:28:0x007c), top: B:50:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.v6.b> d() {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.a()     // Catch: java.lang.Throwable -> L77 java.lang.OutOfMemoryError -> L7b java.lang.Exception -> L89
            java.lang.String r2 = "inspect_info"
            r8 = 0
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L77 java.lang.OutOfMemoryError -> L7b java.lang.Exception -> L89
            if (r1 == 0) goto L74
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L78 java.lang.OutOfMemoryError -> L7c java.lang.Exception -> L8a
            if (r2 <= 0) goto L74
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L78 java.lang.OutOfMemoryError -> L7c java.lang.Exception -> L8a
            r2.<init>()     // Catch: java.lang.Throwable -> L78 java.lang.OutOfMemoryError -> L7c java.lang.Exception -> L8a
        L20:
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Throwable -> L78 java.lang.OutOfMemoryError -> L7c java.lang.Exception -> L8a
            if (r3 == 0) goto L6a
            com.smartdigimkt.v6.b r3 = new com.smartdigimkt.v6.b     // Catch: java.lang.Throwable -> L20
            r3.<init>()     // Catch: java.lang.Throwable -> L20
            java.lang.String r4 = "inspect_id"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L20
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L20
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L20
            if (r5 == 0) goto L3c
            goto L20
        L3c:
            java.lang.String r5 = "inspect_result"
            int r5 = r1.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L20
            int r5 = r1.getInt(r5)     // Catch: java.lang.Throwable -> L20
            java.lang.String r6 = "inspect_name"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L20
            java.lang.String r6 = r1.getString(r6)     // Catch: java.lang.Throwable -> L20
            java.lang.String r7 = "update_time"
            int r7 = r1.getColumnIndex(r7)     // Catch: java.lang.Throwable -> L20
            long r7 = r1.getLong(r7)     // Catch: java.lang.Throwable -> L20
            r3.b(r4)     // Catch: java.lang.Throwable -> L20
            r3.a(r5)     // Catch: java.lang.Throwable -> L20
            r3.a(r6)     // Catch: java.lang.Throwable -> L20
            r3.a(r7)     // Catch: java.lang.Throwable -> L20
            r2.add(r3)     // Catch: java.lang.Throwable -> L20
            goto L20
        L6a:
            r1.close()     // Catch: java.lang.Throwable -> L78 java.lang.OutOfMemoryError -> L7c java.lang.Exception -> L8a
            r1.close()     // Catch: java.lang.Throwable -> L72
            monitor-exit(r10)
            return r2
        L72:
            r0 = move-exception
            goto L90
        L74:
            if (r1 == 0) goto L92
            goto L8c
        L77:
            r1 = r0
        L78:
            if (r1 == 0) goto L92
            goto L8c
        L7b:
            r1 = r0
        L7c:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L92
            goto L8c
        L82:
            r0 = move-exception
            if (r1 == 0) goto L88
            r1.close()     // Catch: java.lang.Throwable -> L72
        L88:
            throw r0     // Catch: java.lang.Throwable -> L72
        L89:
            r1 = r0
        L8a:
            if (r1 == 0) goto L92
        L8c:
            r1.close()     // Catch: java.lang.Throwable -> L72
            goto L92
        L90:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L72
            throw r0
        L92:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.j.d():java.util.List");
    }

    public j(c cVar) {
        super(cVar);
        this.b = 500;
        this.c = -1627869184;
    }

    public synchronized long a(String str, boolean z, String str2) {
        if (b() == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("inspect_id", str);
            contentValues.put(a.d, com.smartdigimkt.n8.b.b(str2));
            contentValues.put("inspect_result", Integer.valueOf(z ? 1 : 2));
            contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
            if (a(str)) {
                return b().update("inspect_info", contentValues, "inspect_id = ? ", new String[]{str});
            }
            return b().insert("inspect_info", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039 A[Catch: all -> 0x0030, PHI: r10
  0x0039: PHI (r10v4 android.database.Cursor) = (r10v3 android.database.Cursor), (r10v5 android.database.Cursor) binds: [B:21:0x0037, B:18:0x0033] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {, blocks: (B:12:0x002a, B:22:0x0039), top: B:28:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean a(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            if (r10 != 0) goto L6
            monitor-exit(r9)
            return r0
        L6:
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = "inspect_info"
            java.lang.String r3 = "inspect_id"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L36
            java.lang.String r4 = "inspect_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L36
            r7 = 0
            r8 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L33
            int r1 = r10.getCount()     // Catch: java.lang.Throwable -> L37
            if (r1 <= 0) goto L33
            r10.close()     // Catch: java.lang.Throwable -> L37
            r10.close()     // Catch: java.lang.Throwable -> L30
            monitor-exit(r9)
            r10 = 1
            return r10
        L30:
            r0 = move-exception
            r10 = r0
            goto L3d
        L33:
            if (r10 == 0) goto L3f
            goto L39
        L36:
            r10 = 0
        L37:
            if (r10 == 0) goto L3f
        L39:
            r10.close()     // Catch: java.lang.Throwable -> L30
            goto L3f
        L3d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L30
            throw r10
        L3f:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.j.a(java.lang.String):boolean");
    }
}
