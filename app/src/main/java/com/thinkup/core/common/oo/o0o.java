package com.thinkup.core.common.oo;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.thinkup.core.common.on.o00o;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class o0o extends n<o00o> {
    private static volatile o0o m;
    private final String o;

    public static class o {
        public static final String m = "format";
        public static final String m0 = "date_imp";
        public static final String mm = "CREATE TABLE IF NOT EXISTS placement_ad_impression(format INTEGER ,placement_id TEXT ,adsource_id TEXT ,hour_time TEXT ,hour_imp INTEGER ,date_time TEXT ,date_imp INTEGER , show_time INTEGER)";
        public static final String mo = "show_time";
        public static final String n = "placement_id";
        public static final String o = "placement_ad_impression";
        public static final String o0 = "adsource_id";
        public static final String om = "hour_imp";
        public static final String on = "date_time";
        public static final String oo = "hour_time";
    }

    public static o0o o(o0 o0Var) {
        if (m == null) {
            synchronized (o0o.class) {
                try {
                    if (m == null) {
                        m = new o0o(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private o0o(o0 o0Var) {
        super(o0Var);
        this.o = o0o.class.getName();
    }

    private boolean m(String str) {
        Cursor cursorQuery = n().query(o.o, new String[]{"adsource_id"}, "adsource_id=?", new String[]{str}, "adsource_id", null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[Catch: all -> 0x009d, OutOfMemoryError -> 0x00a0, Exception -> 0x00ae, TryCatch #6 {Exception -> 0x00ae, OutOfMemoryError -> 0x00a0, all -> 0x009d, blocks: (B:32:0x005d, B:34:0x007c, B:36:0x0082, B:38:0x008e, B:40:0x0094), top: B:63:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e A[Catch: all -> 0x009d, OutOfMemoryError -> 0x00a0, Exception -> 0x00ae, TryCatch #6 {Exception -> 0x00ae, OutOfMemoryError -> 0x00a0, all -> 0x009d, blocks: (B:32:0x005d, B:34:0x007c, B:36:0x0082, B:38:0x008e, B:40:0x0094), top: B:63:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099 A[Catch: all -> 0x0045, PHI: r2
  0x0099: PHI (r2v10 android.database.Cursor) = 
  (r2v7 android.database.Cursor)
  (r2v8 android.database.Cursor)
  (r2v9 android.database.Cursor)
  (r2v11 android.database.Cursor)
 binds: [B:44:0x009d, B:47:0x00a3, B:54:0x00ae, B:41:0x0097] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0002, B:16:0x0041, B:42:0x0099, B:52:0x00aa, B:53:0x00ad, B:28:0x0056, B:29:0x0059, B:22:0x004c, B:46:0x00a0), top: B:60:0x0002, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized int[] o(int r12, java.lang.String r13, java.lang.String r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            r0 = 2
            int[] r0 = new int[r0]     // Catch: java.lang.Throwable -> L45
            r1 = 0
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.n()     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            java.lang.String r4 = "placement_ad_impression"
            java.lang.String r5 = "sum(date_imp)"
            java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            java.lang.String r6 = "format=? AND date_time=?"
            java.lang.String r7 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            java.lang.String[] r7 = new java.lang.String[]{r7, r13}     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            if (r2 == 0) goto L34
            int r13 = r2.getCount()     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            if (r13 <= 0) goto L34
            r2.moveToNext()     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            int r13 = r2.getInt(r1)     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            r0[r1] = r13     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
        L34:
            if (r2 == 0) goto L3f
            int r13 = r2.getCount()     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
            if (r13 <= 0) goto L3f
            r2.close()     // Catch: java.lang.Throwable -> L49 java.lang.OutOfMemoryError -> L4c java.lang.Exception -> L5a
        L3f:
            if (r2 == 0) goto L5d
        L41:
            r2.close()     // Catch: java.lang.Throwable -> L45
            goto L5d
        L45:
            r0 = move-exception
            r12 = r0
            goto Lb3
        L49:
            if (r2 == 0) goto L5d
            goto L41
        L4c:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L5d
            goto L41
        L52:
            r0 = move-exception
            r12 = r0
            if (r2 == 0) goto L59
            r2.close()     // Catch: java.lang.Throwable -> L45
        L59:
            throw r12     // Catch: java.lang.Throwable -> L45
        L5a:
            if (r2 == 0) goto L5d
            goto L41
        L5d:
            android.database.sqlite.SQLiteDatabase r3 = r11.n()     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            java.lang.String r4 = "placement_ad_impression"
            java.lang.String r13 = "sum(hour_imp)"
            java.lang.String[] r5 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            java.lang.String r6 = "format=? AND hour_time=?"
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            java.lang.String[] r7 = new java.lang.String[]{r12, r14}     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            if (r2 == 0) goto L8c
            int r12 = r2.getCount()     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            if (r12 <= 0) goto L8c
            r2.moveToNext()     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            int r12 = r2.getInt(r1)     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            r13 = 1
            r0[r13] = r12     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
        L8c:
            if (r2 == 0) goto L97
            int r12 = r2.getCount()     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
            if (r12 <= 0) goto L97
            r2.close()     // Catch: java.lang.Throwable -> L9d java.lang.OutOfMemoryError -> La0 java.lang.Exception -> Lae
        L97:
            if (r2 == 0) goto Lb1
        L99:
            r2.close()     // Catch: java.lang.Throwable -> L45
            goto Lb1
        L9d:
            if (r2 == 0) goto Lb1
        L9f:
            goto L99
        La0:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> La6
            if (r2 == 0) goto Lb1
            goto L9f
        La6:
            r0 = move-exception
            r12 = r0
            if (r2 == 0) goto Lad
            r2.close()     // Catch: java.lang.Throwable -> L45
        Lad:
            throw r12     // Catch: java.lang.Throwable -> L45
        Lae:
            if (r2 == 0) goto Lb1
            goto L9f
        Lb1:
            monitor-exit(r11)
            return r0
        Lb3:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L45
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo.o0o.o(int, java.lang.String, java.lang.String):int[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da A[Catch: all -> 0x00d4, PHI: r10
  0x00da: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:31:0x00d8, B:36:0x00e2, B:45:0x00f0] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:25:0x00cf, B:32:0x00da, B:41:0x00e9, B:42:0x00ec, B:35:0x00df), top: B:53:0x0002, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.thinkup.core.common.on.o00o o(java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo.o0o.o(java.lang.String, java.lang.String, java.lang.String):com.thinkup.core.common.on.o00o");
    }

    private synchronized long o(int i, String str, o00o.o oVar) {
        if (o0() == null || oVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("format", Integer.valueOf(i));
            contentValues.put("placement_id", str);
            contentValues.put("adsource_id", oVar.o);
            contentValues.put(o.oo, oVar.m);
            contentValues.put(o.om, Integer.valueOf(oVar.oo));
            contentValues.put(o.on, oVar.n);
            contentValues.put(o.m0, Integer.valueOf(oVar.o0));
            contentValues.put("show_time", Long.valueOf(oVar.om));
            Cursor cursorQuery = n().query(o.o, new String[]{"adsource_id"}, "adsource_id=?", new String[]{oVar.o}, "adsource_id", null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                cursorQuery.close();
                return o0().update(o.o, contentValues, "adsource_id = ? ", new String[]{oVar.o});
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return o0().insert(o.o, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    private static o00o o(Cursor cursor, String str, String str2) {
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        o00o o00oVar = new o00o();
        o00oVar.m0 = new ConcurrentHashMap<>();
        while (cursor.moveToNext()) {
            o00oVar.o = cursor.getInt(cursor.getColumnIndex("format"));
            o00oVar.m = cursor.getString(cursor.getColumnIndex("placement_id"));
            o00o.o oVar = new o00o.o();
            oVar.o = cursor.getString(cursor.getColumnIndex("adsource_id"));
            oVar.m = cursor.getString(cursor.getColumnIndex(o.oo));
            oVar.n = cursor.getString(cursor.getColumnIndex(o.on));
            if (!TextUtils.equals(oVar.m, str2)) {
                oVar.oo = 0;
            } else {
                oVar.oo = cursor.getInt(cursor.getColumnIndex(o.om));
            }
            o00oVar.o0 += oVar.oo;
            if (!TextUtils.equals(oVar.n, str)) {
                oVar.o0 = 0;
            } else {
                oVar.o0 = cursor.getInt(cursor.getColumnIndex(o.m0));
            }
            o00oVar.n += oVar.o0;
            long j = cursor.getLong(cursor.getColumnIndex("show_time"));
            oVar.om = j;
            if (j >= o00oVar.oo) {
                o00oVar.oo = j;
            }
            o00oVar.m0.put(oVar.o, oVar);
        }
        return o00oVar;
    }

    public final void o(String str) {
        synchronized (this) {
            try {
                String str2 = "date_time!='" + str + "'";
                if (o0() == null) {
                } else {
                    o0().delete(o.o, str2, null);
                }
            } catch (Exception unused) {
            }
        }
    }
}
