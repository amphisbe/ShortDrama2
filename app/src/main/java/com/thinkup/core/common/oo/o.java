package com.thinkup.core.common.oo;

import android.content.ContentValues;
import android.database.Cursor;
import android.provider.BaseColumns;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class o extends n<com.thinkup.core.common.on.o0> {
    public static final String m = "2";
    public static final String n = "3";
    public static final String o = "1";
    public static final String o0 = "4";
    private static volatile o on;
    private final String om;

    /* JADX INFO: renamed from: com.thinkup.core.common.oo.o$o, reason: collision with other inner class name */
    public static class C0953o implements BaseColumns {
        public static final String m = "event_type";
        public static final String m0 = "source_id";
        public static final String mm = "month";
        public static final String mn = "day";
        public static final String mo = "extra";
        public static final String n = "app";
        public static final String n0 = "hour";
        public static final String nm = "req_num";
        public static final String nn = "rule_id";
        public static final String no = "time_stamp";
        public static final String o = "ad_frequency";
        public static final String o0 = "format";
        public static final String o00 = "fail_count";
        public static final String o0m = "CREATE TABLE IF NOT EXISTS ad_frequency(_id INTEGER PRIMARY KEY AUTOINCREMENT ,event_type TEXT ,app TEXT ,network_id TEXT ,format TEXT ,network_format TEXT ,placement_id TEXT ,source_id TEXT ,extra TEXT ,month INTEGER ,day INTEGER ,hour INTEGER , req_num INTEGER , time_stamp INTEGER)";
        public static final String o0n = "ALTER TABLE ad_frequency ADD COLUMN rule_id INTEGER;";
        public static final String o0o = "next_req_timestamp";
        public static final String om = "network_format";
        public static final String on = "placement_id";
        public static final String oo = "network_id";
        public static final String oo0 = "ALTER TABLE ad_frequency ADD COLUMN fail_count INTEGER;";
        public static final String ooo = "ALTER TABLE ad_frequency ADD COLUMN next_req_timestamp INTEGER;";
    }

    public static o o(o0 o0Var) {
        if (on == null) {
            synchronized (o.class) {
                try {
                    if (on == null) {
                        on = new o(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return on;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d A[Catch: all -> 0x0041, DONT_GENERATE, PHI: r1 r5
  0x003d: PHI (r1v2 com.thinkup.core.common.on.o0) = (r1v0 com.thinkup.core.common.on.o0), (r1v3 com.thinkup.core.common.on.o0) binds: [B:26:0x004d, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r5v4 android.database.Cursor) = (r5v2 android.database.Cursor), (r5v9 android.database.Cursor) binds: [B:26:0x004d, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:16:0x003d, B:28:0x0050, B:32:0x0055, B:33:0x0058, B:25:0x004a), top: B:36:0x004a, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.on.o0 n(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 0
            monitor-enter(r4)
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = "select * from ad_frequency where event_type = '2' and %s = '"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L43
            r2.append(r5)     // Catch: java.lang.Throwable -> L43
            java.lang.String r5 = "' order by time_stamp DESC limit 1"
            r2.append(r5)     // Catch: java.lang.Throwable -> L43
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L43
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L48
            r2[r0] = r6     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = java.lang.String.format(r5, r2)     // Catch: java.lang.Throwable -> L43
            android.database.sqlite.SQLiteDatabase r6 = r4.n()     // Catch: java.lang.Throwable -> L43
            android.database.Cursor r5 = r6.rawQuery(r5, r1)     // Catch: java.lang.Throwable -> L43
            java.util.List r6 = o(r5)     // Catch: java.lang.Throwable -> L39
            boolean r2 = r6.isEmpty()     // Catch: java.lang.Throwable -> L39
            if (r2 != 0) goto L3b
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L39
            com.thinkup.core.common.on.o0 r6 = (com.thinkup.core.common.on.o0) r6     // Catch: java.lang.Throwable -> L39
            r1 = r6
            goto L3b
        L39:
            r6 = move-exception
            goto L4a
        L3b:
            if (r5 == 0) goto L50
        L3d:
            r5.close()     // Catch: java.lang.Throwable -> L41
            goto L50
        L41:
            r5 = move-exception
            goto L59
        L43:
            r6 = move-exception
        L44:
            r5 = r1
            goto L4a
        L46:
            r6 = r5
            goto L44
        L48:
            r5 = move-exception
            goto L46
        L4a:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L52
            if (r5 == 0) goto L50
            goto L3d
        L50:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            return r1
        L52:
            r6 = move-exception
            if (r5 == 0) goto L58
            r5.close()     // Catch: java.lang.Throwable -> L41
        L58:
            throw r6     // Catch: java.lang.Throwable -> L41
        L59:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo.o.n(java.lang.String, java.lang.String):com.thinkup.core.common.on.o0");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: all -> 0x0063, TRY_ENTER, TryCatch #0 {, blocks: (B:18:0x005f, B:31:0x0078, B:30:0x0075, B:36:0x007e, B:37:0x0081, B:28:0x0070), top: B:40:0x0004, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.on.o0 o0(java.lang.String r15, java.lang.String r16) {
        /*
            r14 = this;
            r3 = r16
            monitor-enter(r14)
            r1 = 0
            java.lang.String r0 = "event_type = ? and %s = ?"
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L6d
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> L69
            java.lang.String r8 = java.lang.String.format(r0, r2)     // Catch: java.lang.Throwable -> L66
            android.database.sqlite.SQLiteDatabase r5 = r14.n()     // Catch: java.lang.Throwable -> L66
            java.lang.String r6 = "ad_frequency"
            java.lang.String r0 = "1"
            java.lang.String[] r9 = new java.lang.String[]{r0, r15}     // Catch: java.lang.Throwable -> L66
            java.lang.String r13 = "1"
            r7 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            android.database.Cursor r15 = r5.query(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L66
            r7 = r1
        L27:
            boolean r0 = r15.moveToNext()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L5f
            java.lang.String r0 = "event_type"
            int r0 = r15.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r1 = r15.getString(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "time_stamp"
            int r0 = r15.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L5c
            long r4 = r15.getLong(r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "req_num"
            int r0 = r15.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L5c
            int r6 = r15.getInt(r0)     // Catch: java.lang.Throwable -> L5c
            int r0 = r15.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = r15.getString(r0)     // Catch: java.lang.Throwable -> L5c
            com.thinkup.core.common.on.o0 r0 = new com.thinkup.core.common.on.o0     // Catch: java.lang.Throwable -> L5c
            r0.<init>(r1, r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L5c
            r3 = r16
            r7 = r0
            goto L27
        L5c:
            r0 = move-exception
            r1 = r15
            goto L70
        L5f:
            r15.close()     // Catch: java.lang.Throwable -> L63
            goto L78
        L63:
            r0 = move-exception
            r15 = r0
            goto L82
        L66:
            r0 = move-exception
        L67:
            r7 = r1
            goto L70
        L69:
            r0 = move-exception
            r15 = r0
            r0 = r15
            goto L67
        L6d:
            r0 = move-exception
            r15 = r0
            goto L67
        L70:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L78
            r1.close()     // Catch: java.lang.Throwable -> L63
        L78:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L63
            return r7
        L7a:
            r0 = move-exception
            r15 = r0
            if (r1 == 0) goto L81
            r1.close()     // Catch: java.lang.Throwable -> L63
        L81:
            throw r15     // Catch: java.lang.Throwable -> L63
        L82:
            monitor-exit(r14)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo.o.o0(java.lang.String, java.lang.String):com.thinkup.core.common.on.o0");
    }

    public final void oo(String str, String str2) {
        synchronized (this) {
            try {
            } finally {
            }
            if (o0() == null) {
                return;
            }
            o0().delete(C0953o.o, "event_type = ? and month != ? or day != ?", new String[]{"2", str, str2});
        }
    }

    public final void m(com.thinkup.core.common.on.o0 o0Var) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("event_type", "2");
                    contentValues.put("app", o0Var.mm());
                    contentValues.put("placement_id", o0Var.o0());
                    contentValues.put("network_id", o0Var.m());
                    contentValues.put("format", o0Var.n());
                    contentValues.put(C0953o.om, o0Var.mn());
                    contentValues.put(C0953o.m0, o0Var.oo());
                    contentValues.put(C0953o.mm, Integer.valueOf(o0Var.om()));
                    contentValues.put(C0953o.mn, Integer.valueOf(o0Var.on()));
                    contentValues.put(C0953o.n0, Integer.valueOf(o0Var.m0()));
                    contentValues.put(C0953o.no, Long.valueOf(o0Var.mo()));
                    o0().insert(C0953o.o, null, contentValues);
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private o(o0 o0Var) {
        super(o0Var);
        this.om = "AdFrequencyDao";
    }

    public final void o(final com.thinkup.core.common.on.o0 o0Var) {
        try {
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.oo.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    o.this.m(o0Var);
                }
            }, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[Catch: all -> 0x0039, PHI: r1 r14
  0x0035: PHI (r1v3 java.util.List<com.thinkup.core.common.on.o0>) = (r1v0 java.util.List<com.thinkup.core.common.on.o0>), (r1v5 java.util.List<com.thinkup.core.common.on.o0>) binds: [B:24:0x004b, B:10:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r14v5 android.database.Cursor) = (r14v4 android.database.Cursor), (r14v6 android.database.Cursor) binds: [B:24:0x004b, B:10:0x0033] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:11:0x0035, B:26:0x004e, B:31:0x0054, B:32:0x0057, B:23:0x0048), top: B:39:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.thinkup.core.common.on.o0> o(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            monitor-enter(r13)
            java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L39
            r0.<init>()     // Catch: java.lang.Throwable -> L39
            r1 = 0
            java.lang.String r2 = "event_type = ? and %s = ? and month = ? and day = ?"
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L45
            r4 = 0
            r3[r4] = r15     // Catch: java.lang.Throwable -> L45
            java.lang.String r8 = java.lang.String.format(r2, r3)     // Catch: java.lang.Throwable -> L3f
            android.database.sqlite.SQLiteDatabase r5 = r13.n()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r6 = "ad_frequency"
            java.lang.String r15 = "2"
            java.lang.String r2 = com.thinkup.core.m.m.o(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = com.thinkup.core.m.m.m(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String[] r9 = new java.lang.String[]{r15, r14, r2, r0}     // Catch: java.lang.Throwable -> L3f
            r11 = 0
            r12 = 0
            r7 = 0
            r10 = 0
            android.database.Cursor r14 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L3f
            java.util.List r1 = o(r14)     // Catch: java.lang.Throwable -> L3c
            if (r14 == 0) goto L4e
        L35:
            r14.close()     // Catch: java.lang.Throwable -> L39
            goto L4e
        L39:
            r0 = move-exception
            r14 = r0
            goto L58
        L3c:
            r0 = move-exception
            r15 = r0
            goto L48
        L3f:
            r0 = move-exception
            r15 = r0
        L41:
            r14 = r1
            goto L48
        L43:
            r15 = r14
            goto L41
        L45:
            r0 = move-exception
            r14 = r0
            goto L43
        L48:
            r15.printStackTrace()     // Catch: java.lang.Throwable -> L50
            if (r14 == 0) goto L4e
            goto L35
        L4e:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L39
            return r1
        L50:
            r0 = move-exception
            r15 = r0
            if (r14 == 0) goto L57
            r14.close()     // Catch: java.lang.Throwable -> L39
        L57:
            throw r15     // Catch: java.lang.Throwable -> L39
        L58:
            monitor-exit(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo.o.o(java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(java.lang.String r5, java.lang.String r6, int r7, long r8) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo.o.n(java.lang.String, java.lang.String, int, long):void");
    }

    private void o0(com.thinkup.core.common.on.o0 o0Var) {
        synchronized (this) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(C0953o.no, Long.valueOf(o0Var.mo()));
                contentValues.put(C0953o.o0o, Long.valueOf(o0Var.nm()));
                contentValues.put(C0953o.o00, Integer.valueOf(o0Var.no()));
                contentValues.put(C0953o.nm, Integer.valueOf(o0Var.o));
                if (o0().update(C0953o.o, contentValues, String.format("%s = ? and %s = ? and %s = ?", "event_type", C0953o.m0, C0953o.nn), new String[]{o0Var.o(), o0Var.oo(), String.valueOf(o0Var.n0())}) < 0) {
                    o0Var.oo();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[Catch: all -> 0x003d, PHI: r1 r14
  0x0039: PHI (r1v3 java.util.List<com.thinkup.core.common.on.o0>) = (r1v0 java.util.List<com.thinkup.core.common.on.o0>), (r1v5 java.util.List<com.thinkup.core.common.on.o0>) binds: [B:24:0x004f, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0039: PHI (r14v5 android.database.Cursor) = (r14v4 android.database.Cursor), (r14v6 android.database.Cursor) binds: [B:24:0x004f, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:11:0x0039, B:26:0x0052, B:31:0x0058, B:32:0x005b, B:23:0x004c), top: B:43:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.thinkup.core.common.on.o0> m(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            monitor-enter(r13)
            java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L3d
            r0.<init>()     // Catch: java.lang.Throwable -> L3d
            r1 = 0
            java.lang.String r2 = "event_type = ? and %s = ? and month = ? and day = ? and hour = ?"
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L49
            r4 = 0
            r3[r4] = r15     // Catch: java.lang.Throwable -> L49
            java.lang.String r8 = java.lang.String.format(r2, r3)     // Catch: java.lang.Throwable -> L43
            android.database.sqlite.SQLiteDatabase r5 = r13.n()     // Catch: java.lang.Throwable -> L43
            java.lang.String r6 = "ad_frequency"
            java.lang.String r15 = "2"
            java.lang.String r2 = com.thinkup.core.m.m.o(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = com.thinkup.core.m.m.m(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = com.thinkup.core.m.m.n(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String[] r9 = new java.lang.String[]{r15, r14, r2, r3, r0}     // Catch: java.lang.Throwable -> L43
            r11 = 0
            r12 = 0
            r7 = 0
            r10 = 0
            android.database.Cursor r14 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L43
            java.util.List r1 = o(r14)     // Catch: java.lang.Throwable -> L40
            if (r14 == 0) goto L52
        L39:
            r14.close()     // Catch: java.lang.Throwable -> L3d
            goto L52
        L3d:
            r0 = move-exception
            r14 = r0
            goto L5c
        L40:
            r0 = move-exception
            r15 = r0
            goto L4c
        L43:
            r0 = move-exception
            r15 = r0
        L45:
            r14 = r1
            goto L4c
        L47:
            r15 = r14
            goto L45
        L49:
            r0 = move-exception
            r14 = r0
            goto L47
        L4c:
            r15.printStackTrace()     // Catch: java.lang.Throwable -> L54
            if (r14 == 0) goto L52
            goto L39
        L52:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L3d
            return r1
        L54:
            r0 = move-exception
            r15 = r0
            if (r14 == 0) goto L5b
            r14.close()     // Catch: java.lang.Throwable -> L3d
        L5b:
            throw r15     // Catch: java.lang.Throwable -> L3d
        L5c:
            monitor-exit(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.oo.o.m(java.lang.String, java.lang.String):java.util.List");
    }

    private static List<com.thinkup.core.common.on.o0> o(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    arrayList.add(new com.thinkup.core.common.on.o0(cursor.getString(cursor.getColumnIndex("event_type")), cursor.getString(cursor.getColumnIndex("app")), cursor.getString(cursor.getColumnIndex("network_id")), cursor.getString(cursor.getColumnIndex("format")), cursor.getString(cursor.getColumnIndex(C0953o.om)), cursor.getString(cursor.getColumnIndex("placement_id")), cursor.getString(cursor.getColumnIndex(C0953o.m0)), cursor.getInt(cursor.getColumnIndex(C0953o.mm)), cursor.getInt(cursor.getColumnIndex(C0953o.mn)), cursor.getInt(cursor.getColumnIndex(C0953o.n0)), cursor.getLong(cursor.getColumnIndex(C0953o.no))));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    private void n(com.thinkup.core.common.on.o0 o0Var) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("event_type", o0Var.o());
                    contentValues.put(C0953o.nn, Integer.valueOf(o0Var.n0()));
                    contentValues.put(C0953o.m0, o0Var.oo());
                    contentValues.put(C0953o.no, Long.valueOf(o0Var.mo()));
                    contentValues.put(C0953o.o0o, Long.valueOf(o0Var.nm()));
                    contentValues.put(C0953o.o00, Integer.valueOf(o0Var.no()));
                    contentValues.put(C0953o.nm, Integer.valueOf(o0Var.o));
                    if (o0().insert(C0953o.o, null, contentValues) < 0) {
                        o0Var.oo();
                    }
                } catch (Throwable unused) {
                    o0Var.oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(final String str, final String str2, final int i, final long j) {
        try {
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.oo.o.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (o.this.o0(str, str2) != null) {
                        o.this.o(str, str2, i, j);
                    } else {
                        o.this.n(str, str2, i, j);
                    }
                }
            }, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void m(o oVar, com.thinkup.core.common.on.o0 o0Var) {
        synchronized (oVar) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("event_type", o0Var.o());
                    contentValues.put(C0953o.nn, Integer.valueOf(o0Var.n0()));
                    contentValues.put(C0953o.m0, o0Var.oo());
                    contentValues.put(C0953o.no, Long.valueOf(o0Var.mo()));
                    contentValues.put(C0953o.o0o, Long.valueOf(o0Var.nm()));
                    contentValues.put(C0953o.o00, Integer.valueOf(o0Var.no()));
                    contentValues.put(C0953o.nm, Integer.valueOf(o0Var.o));
                    if (oVar.o0().insert(C0953o.o, null, contentValues) < 0) {
                        o0Var.oo();
                    }
                } catch (Throwable unused) {
                    o0Var.oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(String str, String str2, int i, long j) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(C0953o.nm, Integer.valueOf(i));
                    contentValues.put(C0953o.no, Long.valueOf(j));
                    o0().update(C0953o.o, contentValues, String.format("event_type = ? and %s = ?", str2), new String[]{"1", str});
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Pair<String, String[]> n(List<Pair<String, String>> list) {
        String[] strArr;
        StringBuilder sb = new StringBuilder();
        if (list == null || list.isEmpty()) {
            strArr = null;
        } else {
            strArr = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                Pair<String, String> pair = list.get(i);
                sb.append((String) pair.first);
                if (i != list.size() - 1) {
                    sb.append(" and ");
                }
                strArr[i] = (String) pair.second;
            }
        }
        return new Pair<>(sb.toString(), strArr);
    }

    public final void o(final com.thinkup.core.common.on.o0 o0Var, final boolean z) {
        if (o0Var == null) {
            return;
        }
        try {
            com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.common.oo.o.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        o.o(o.this, o0Var);
                    } else {
                        o.m(o.this, o0Var);
                    }
                }
            }, 13);
        } catch (Throwable unused) {
        }
    }

    public final List<com.thinkup.core.common.on.o0> o(List<Pair<String, String>> list, int i) {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Pair<String, String[]> pairN = n(list);
                cursorQuery = i > 0 ? n().query(C0953o.o, null, (String) pairN.first, (String[]) pairN.second, null, null, "time_stamp DESC", String.valueOf(i)) : n().query(C0953o.o, null, (String) pairN.first, (String[]) pairN.second, null, null, "time_stamp DESC", null);
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("event_type"));
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex(C0953o.no));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0953o.nm));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(C0953o.m0));
                        int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0953o.nn));
                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0953o.o00));
                        long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex(C0953o.o0o));
                        com.thinkup.core.common.on.o0 o0Var = new com.thinkup.core.common.on.o0(string, string2, C0953o.m0, j, i2);
                        o0Var.o(i3);
                        o0Var.m(i4);
                        o0Var.m(j2);
                        arrayList.add(o0Var);
                    } catch (Throwable unused) {
                        if (cursorQuery != null) {
                        }
                        return arrayList;
                    }
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        return arrayList;
    }

    public final void o(final List<Pair<String, String>> list) {
        com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.common.oo.o.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this) {
                    try {
                        Pair pairN = o.n((List<Pair<String, String>>) list);
                        o.this.o0().delete(C0953o.o, (String) pairN.first, (String[]) pairN.second);
                    } catch (Throwable unused) {
                    }
                }
            }
        }, 13);
    }

    public static /* synthetic */ void o(o oVar, com.thinkup.core.common.on.o0 o0Var) {
        synchronized (oVar) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(C0953o.no, Long.valueOf(o0Var.mo()));
                contentValues.put(C0953o.o0o, Long.valueOf(o0Var.nm()));
                contentValues.put(C0953o.o00, Integer.valueOf(o0Var.no()));
                contentValues.put(C0953o.nm, Integer.valueOf(o0Var.o));
                if (oVar.o0().update(C0953o.o, contentValues, String.format("%s = ? and %s = ? and %s = ?", "event_type", C0953o.m0, C0953o.nn), new String[]{o0Var.o(), o0Var.oo(), String.valueOf(o0Var.n0())}) < 0) {
                    o0Var.oo();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
