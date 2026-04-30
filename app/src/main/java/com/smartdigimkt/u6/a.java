package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a extends b<com.smartdigimkt.p6.l> {
    private static volatile a c;
    private final String b;

    /* JADX INFO: renamed from: com.smartdigimkt.u6.a$a, reason: collision with other inner class name */
    public static class C0894a {
        public static final String a = "adx_offer_tracking";
        public static final String b = "placement_id";
        public static final String c = "dsp_id";
        public static final String d = "offer_id";
        public static final String e = "tk_type";
        public static final String f = "extra_info";
        public static final String g = "create_time";
        public static final String h = "CREATE TABLE IF NOT EXISTS adx_offer_tracking(placement_id TEXT ,dsp_id TEXT ,offer_id TEXT ,tk_type INTEGER ,extra_info TEXT ,create_time INTEGER)";
    }

    public static a a(c cVar) {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a(cVar);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044 A[Catch: all -> 0x002d, PHI: r1
  0x0044: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:12:0x0030, B:16:0x0037, B:23:0x0042] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {, blocks: (B:6:0x0028, B:24:0x0044, B:20:0x003d, B:21:0x0040, B:15:0x0034), top: B:34:0x0002, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.List<com.smartdigimkt.p6.g> e() {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.Throwable -> L2f java.lang.OutOfMemoryError -> L33 java.lang.Exception -> L41
            java.lang.String r2 = "adx_offer_tracking"
            java.lang.String r4 = "create_time >= ? "
            long r5 = r9.d()     // Catch: java.lang.Throwable -> L2f java.lang.OutOfMemoryError -> L33 java.lang.Exception -> L41
            java.lang.String r3 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L2f java.lang.OutOfMemoryError -> L33 java.lang.Exception -> L41
            java.lang.String[] r5 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L2f java.lang.OutOfMemoryError -> L33 java.lang.Exception -> L41
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L2f java.lang.OutOfMemoryError -> L33 java.lang.Exception -> L41
            java.util.List r2 = r9.a(r1)     // Catch: java.lang.Throwable -> L30 java.lang.OutOfMemoryError -> L34 java.lang.Exception -> L42
            r1.close()     // Catch: java.lang.Throwable -> L30 java.lang.OutOfMemoryError -> L34 java.lang.Exception -> L42
            r2.size()     // Catch: java.lang.Throwable -> L30 java.lang.OutOfMemoryError -> L34 java.lang.Exception -> L42
            r1.close()     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r9)
            return r2
        L2d:
            r0 = move-exception
            goto L48
        L2f:
            r1 = r0
        L30:
            if (r1 == 0) goto L4a
            goto L44
        L33:
            r1 = r0
        L34:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L4a
            goto L44
        L3a:
            r0 = move-exception
            if (r1 == 0) goto L40
            r1.close()     // Catch: java.lang.Throwable -> L2d
        L40:
            throw r0     // Catch: java.lang.Throwable -> L2d
        L41:
            r1 = r0
        L42:
            if (r1 == 0) goto L4a
        L44:
            r1.close()     // Catch: java.lang.Throwable -> L2d
            goto L4a
        L48:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2d
            throw r0
        L4a:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.a.e():java.util.List");
    }

    public void c() {
        try {
            String str = "create_time < " + d();
            if (b() == null) {
                return;
            }
            b().delete("adx_offer_tracking", str, null);
        } catch (Exception unused) {
        }
    }

    private a(c cVar) {
        super(cVar);
        this.b = a.class.getName();
    }

    private long d() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public synchronized long a(com.smartdigimkt.p6.g gVar) {
        if (b() == null || gVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("placement_id", gVar.d());
            contentValues.put("dsp_id", gVar.a());
            contentValues.put("offer_id", gVar.c());
            contentValues.put("tk_type", Integer.valueOf(gVar.e()));
            contentValues.put("extra_info", gVar.b());
            contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
            gVar.a();
            gVar.c();
            return b().insert("adx_offer_tracking", null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    private synchronized List<com.smartdigimkt.p6.g> a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        com.smartdigimkt.p6.g gVar = new com.smartdigimkt.p6.g();
                        int columnIndex = cursor.getColumnIndex("placement_id");
                        if (columnIndex >= 0) {
                            gVar.d(cursor.getString(columnIndex));
                        }
                        int columnIndex2 = cursor.getColumnIndex("dsp_id");
                        if (columnIndex2 >= 0) {
                            gVar.a(cursor.getString(columnIndex2));
                        }
                        int columnIndex3 = cursor.getColumnIndex("offer_id");
                        if (columnIndex3 >= 0) {
                            gVar.c(cursor.getString(columnIndex3));
                        }
                        int columnIndex4 = cursor.getColumnIndex("tk_type");
                        if (columnIndex4 >= 0) {
                            gVar.a(cursor.getInt(columnIndex4));
                        }
                        int columnIndex5 = cursor.getColumnIndex("extra_info");
                        if (columnIndex5 >= 0) {
                            gVar.b(cursor.getString(columnIndex5));
                        }
                        arrayList.add(gVar);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }
}
