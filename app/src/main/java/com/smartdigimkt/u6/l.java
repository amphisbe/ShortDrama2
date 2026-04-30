package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.database.Cursor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class l extends com.smartdigimkt.u6.b<com.smartdigimkt.w6.j> {
    private static l c;
    private final String b;

    public class a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ int Y;
        final /* synthetic */ String Z;

        public a(String str, int i, String str2) {
            this.X = str;
            this.Y = i;
            this.Z = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.this.b(this.X, this.Y, this.Z)) {
                return;
            }
            l.this.a(this.X, this.Y, this.Z);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.smartdigimkt.w6.j X;

        public b(com.smartdigimkt.w6.j jVar) {
            this.X = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("type", Integer.valueOf(this.X.d()));
                contentValues.put("unit_id", this.X.e());
                contentValues.put("click_count", Integer.valueOf(this.X.a()));
                contentValues.put("show_count", Integer.valueOf(this.X.c()));
                contentValues.put("expire_time", Long.valueOf(this.X.b()));
                String unused = l.this.b;
                l.this.b().update("offer_action_record", contentValues, "type = ? and unit_id = ?", new String[]{String.valueOf(this.X.d()), this.X.e()});
            } catch (Exception unused2) {
            }
        }
    }

    public static class c {
        public static final String a = "offer_action_record";
        public static final String b = "adsource_id";
        public static final String c = "type";
        public static final String d = "unit_id";
        public static final String e = "click_count";
        public static final String f = "show_count";
        public static final String g = "expire_time";
        public static final String h = "CREATE TABLE IF NOT EXISTS offer_action_record(adsource_id TEXT ,type INTEGER ,unit_id TEXT ,click_count INTEGER ,show_count INTEGER ,expire_time INTEGER )";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089 A[Catch: all -> 0x0083, PHI: r1
  0x0089: PHI (r1v5 android.database.Cursor) = 
  (r1v2 android.database.Cursor)
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v6 android.database.Cursor)
 binds: [B:15:0x0072, B:18:0x0078, B:27:0x0087, B:13:0x006f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0083, blocks: (B:3:0x0001, B:28:0x0089, B:23:0x007f, B:26:0x0086, B:17:0x0075), top: B:33:0x0001, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.w6.j> b(int r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L83
            r0.<init>()     // Catch: java.lang.Throwable -> L83
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.a()     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String r3 = "offer_action_record"
            java.lang.String r5 = "type = ? and expire_time > ?"
            java.lang.String r4 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String[] r6 = new java.lang.String[]{r4, r6}     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            if (r1 == 0) goto L6f
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            if (r2 <= 0) goto L6f
        L2f:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            if (r2 == 0) goto L6f
            com.smartdigimkt.w6.j r2 = new com.smartdigimkt.w6.j     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String r3 = "unit_id"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String r3 = "click_count"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            r2.a(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String r3 = "show_count"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            r2.b(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            java.lang.String r3 = "expire_time"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            long r3 = r1.getLong(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            r2.a(r3)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            r0.add(r2)     // Catch: java.lang.Throwable -> L72 java.lang.OutOfMemoryError -> L75 java.lang.Exception -> L87
            goto L2f
        L6f:
            if (r1 == 0) goto L8c
            goto L89
        L72:
            if (r1 == 0) goto L8c
            goto L89
        L75:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L7b
            if (r1 == 0) goto L8c
            goto L89
        L7b:
            r0 = move-exception
            r11 = r0
            if (r1 == 0) goto L86
            r1.close()     // Catch: java.lang.Throwable -> L83
            goto L86
        L83:
            r0 = move-exception
            r11 = r0
            goto L8e
        L86:
            throw r11     // Catch: java.lang.Throwable -> L83
        L87:
            if (r1 == 0) goto L8c
        L89:
            r1.close()     // Catch: java.lang.Throwable -> L83
        L8c:
            monitor-exit(r10)
            return r0
        L8e:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L83
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.l.b(int):java.util.List");
    }

    public synchronized void c(String str, int i, String str2) {
        com.smartdigimkt.l7.b.a().g(new a(str, i, str2));
    }

    public String c(int i) {
        if (i < 1) {
            throw new RuntimeException("No placeholders");
        }
        StringBuilder sb = new StringBuilder((i * 2) - 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    private l(com.smartdigimkt.u6.c cVar) {
        super(cVar);
        this.b = l.class.getName();
    }

    public static l a(com.smartdigimkt.u6.c cVar) {
        if (c == null) {
            synchronized (l.class) {
                try {
                    if (c == null) {
                        c = new l(cVar);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public synchronized com.smartdigimkt.w6.j a(int i, com.smartdigimkt.w6.j jVar, String str, int i2, int i3) {
        if (jVar == null) {
            try {
                jVar = b(i, str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jVar != null) {
            jVar.a(jVar.a() + i2);
            jVar.b(jVar.c() + i3);
            a(jVar);
        }
        return jVar;
    }

    public synchronized com.smartdigimkt.w6.j a(int i, com.smartdigimkt.w6.j jVar, String str, long j) {
        if (jVar == null) {
            try {
                jVar = b(i, str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jVar != null) {
            jVar.a(j);
            a(jVar);
        }
        return jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[Catch: all -> 0x0059, PHI: r1
  0x0079: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:19:0x0064, B:23:0x006b, B:31:0x0077] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {, blocks: (B:9:0x0054, B:15:0x005e, B:32:0x0079, B:28:0x0072, B:29:0x0075, B:22:0x0068), top: B:40:0x0002, inners: #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.smartdigimkt.w6.j b(int r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L67 java.lang.Exception -> L76
            java.lang.String r2 = "offer_action_record"
            java.lang.String r4 = "type=? and unit_id = ?"
            java.lang.String r3 = java.lang.String.valueOf(r10)     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L67 java.lang.Exception -> L76
            java.lang.String[] r5 = new java.lang.String[]{r3, r11}     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L67 java.lang.Exception -> L76
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L67 java.lang.Exception -> L76
            if (r1 == 0) goto L5c
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            if (r2 <= 0) goto L5c
            r1.moveToNext()     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            com.smartdigimkt.w6.j r2 = new com.smartdigimkt.w6.j     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            r2.<init>(r10, r11)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            java.lang.String r10 = "click_count"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            int r10 = r1.getInt(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            r2.a(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            java.lang.String r10 = "show_count"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            int r10 = r1.getInt(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            r2.b(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            java.lang.String r10 = "expire_time"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            long r10 = r1.getLong(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            r2.a(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            r1.close()     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L68 java.lang.Exception -> L77
            r1.close()     // Catch: java.lang.Throwable -> L59
            monitor-exit(r9)
            return r2
        L59:
            r0 = move-exception
            r10 = r0
            goto L7d
        L5c:
            if (r1 == 0) goto L61
            r1.close()     // Catch: java.lang.Throwable -> L59
        L61:
            monitor-exit(r9)
            return r0
        L63:
            r1 = r0
        L64:
            if (r1 == 0) goto L7f
            goto L79
        L67:
            r1 = r0
        L68:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto L7f
            goto L79
        L6e:
            r0 = move-exception
            r10 = r0
            if (r1 == 0) goto L75
            r1.close()     // Catch: java.lang.Throwable -> L59
        L75:
            throw r10     // Catch: java.lang.Throwable -> L59
        L76:
            r1 = r0
        L77:
            if (r1 == 0) goto L7f
        L79:
            r1.close()     // Catch: java.lang.Throwable -> L59
            goto L7f
        L7d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L59
            throw r10
        L7f:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.l.b(int, java.lang.String):com.smartdigimkt.w6.j");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081 A[Catch: all -> 0x007b, PHI: r1
  0x0081: PHI (r1v5 android.database.Cursor) = 
  (r1v2 android.database.Cursor)
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v6 android.database.Cursor)
 binds: [B:15:0x006a, B:18:0x0070, B:27:0x007f, B:13:0x0067] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x007b, blocks: (B:3:0x0001, B:28:0x0081, B:23:0x0077, B:26:0x007e, B:17:0x006d), top: B:33:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.w6.j> a(int r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7b
            r0.<init>()     // Catch: java.lang.Throwable -> L7b
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.a()     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            java.lang.String r3 = "offer_action_record"
            java.lang.String r5 = "type = ?"
            java.lang.String r4 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            java.lang.String[] r6 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            if (r1 == 0) goto L67
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            if (r2 <= 0) goto L67
        L27:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            if (r2 == 0) goto L67
            com.smartdigimkt.w6.j r2 = new com.smartdigimkt.w6.j     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            java.lang.String r3 = "unit_id"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            java.lang.String r3 = "click_count"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            r2.a(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            java.lang.String r3 = "show_count"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            r2.b(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            java.lang.String r3 = "expire_time"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            long r3 = r1.getLong(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            r2.a(r3)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            r0.add(r2)     // Catch: java.lang.Throwable -> L6a java.lang.OutOfMemoryError -> L6d java.lang.Exception -> L7f
            goto L27
        L67:
            if (r1 == 0) goto L84
            goto L81
        L6a:
            if (r1 == 0) goto L84
            goto L81
        L6d:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L73
            if (r1 == 0) goto L84
            goto L81
        L73:
            r0 = move-exception
            r11 = r0
            if (r1 == 0) goto L7e
            r1.close()     // Catch: java.lang.Throwable -> L7b
            goto L7e
        L7b:
            r0 = move-exception
            r11 = r0
            goto L86
        L7e:
            throw r11     // Catch: java.lang.Throwable -> L7b
        L7f:
            if (r1 == 0) goto L84
        L81:
            r1.close()     // Catch: java.lang.Throwable -> L7b
        L84:
            monitor-exit(r10)
            return r0
        L86:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L7b
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.l.a(int):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5 A[Catch: all -> 0x00cf, PHI: r1
  0x00d5: PHI (r1v6 android.database.Cursor) = 
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v5 android.database.Cursor)
  (r1v7 android.database.Cursor)
 binds: [B:15:0x00be, B:18:0x00c4, B:27:0x00d3, B:13:0x00bb] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x00cf, blocks: (B:3:0x0001, B:28:0x00d5, B:23:0x00cb, B:26:0x00d2, B:17:0x00c1), top: B:33:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.w6.j> a(java.util.List<java.lang.String> r12, int r13) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.l.a(java.util.List, int):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str, int i, String str2) {
        Cursor cursorQuery = a().query("offer_action_record", null, "adsource_id = ? and type = ? and unit_id = ?", new String[]{str, String.valueOf(i), str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery == null) {
            return false;
        }
        cursorQuery.close();
        return false;
    }

    public synchronized long a(com.smartdigimkt.w6.j jVar) {
        if (b() != null && jVar != null) {
            com.smartdigimkt.l7.b.a().g(new b(jVar));
            return -1L;
        }
        return -1L;
    }

    public synchronized long a(String str, int i, String str2) {
        try {
            if (b() == null) {
                return -1L;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("adsource_id", str);
                contentValues.put("type", Integer.valueOf(i));
                contentValues.put("unit_id", str2);
                com.smartdigimkt.w6.j jVarB = b(i, str2);
                if (jVarB != null) {
                    contentValues.put("click_count", Integer.valueOf(jVarB.a()));
                    contentValues.put("show_count", Integer.valueOf(jVarB.c()));
                    contentValues.put("expire_time", Long.valueOf(jVarB.b()));
                } else {
                    contentValues.put("click_count", (Integer) 0);
                    contentValues.put("show_count", (Integer) 0);
                    contentValues.put("expire_time", (Integer) (-1));
                }
                return b().insert("offer_action_record", null, contentValues);
            } catch (Exception unused) {
                return -1L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean a(int i, String str) {
        Cursor cursorQuery = a().query("offer_action_record", null, "type = ? and unit_id = ?", new String[]{String.valueOf(i), str}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery == null) {
            return false;
        }
        cursorQuery.close();
        return false;
    }
}
