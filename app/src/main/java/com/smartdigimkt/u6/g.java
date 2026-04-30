package com.smartdigimkt.u6;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class g extends b<com.smartdigimkt.p6.k> {
    private static volatile g c;
    private final String b;

    public static class a {
        public static final String a = "dsp_offer_install_record";
        public static final String b = "dsp_id";
        public static final String c = "dsp_offer_id";
        public static final String d = "package_name";
        public static final String e = "last_update_time";
        public static final String f = "CREATE TABLE IF NOT EXISTS dsp_offer_install_record(dsp_id TEXT ,dsp_offer_id TEXT ,package_name TEXT ,last_update_time INTEGER)";
    }

    public static g a(c cVar) {
        if (c == null) {
            synchronized (g.class) {
                try {
                    if (c == null) {
                        c = new g(cVar);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private g(c cVar) {
        super(cVar);
        this.b = g.class.getName();
    }

    public synchronized long a(com.smartdigimkt.p6.k kVar) {
        if (b() != null && kVar != null) {
            if (!a(kVar.a(), kVar.b())) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("dsp_id", kVar.a());
                    contentValues.put("dsp_offer_id", kVar.b());
                    contentValues.put("package_name", kVar.c());
                    contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                    kVar.a();
                    kVar.b();
                    kVar.c();
                    return b().insert("dsp_offer_install_record", null, contentValues);
                } catch (Exception unused) {
                }
            } else {
                kVar.a();
                kVar.b();
                kVar.c();
            }
            return -1L;
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0043 A[Catch: all -> 0x0027, PHI: r0
  0x0043: PHI (r0v7 android.database.Cursor) = 
  (r0v1 android.database.Cursor)
  (r0v4 android.database.Cursor)
  (r0v5 android.database.Cursor)
  (r0v8 android.database.Cursor)
 binds: [B:18:0x002f, B:22:0x0037, B:28:0x0041, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:9:0x0021, B:29:0x0043, B:26:0x003d, B:27:0x0040, B:20:0x0032, B:4:0x0002, B:6:0x0018, B:8:0x001e), top: B:35:0x0002, inners: #2, #5, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean a(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.a()     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.Throwable -> L2f java.lang.Exception -> L41
            java.lang.String r2 = "dsp_offer_install_record"
            java.lang.String r4 = "dsp_id = ?  AND dsp_offer_id = ? "
            java.lang.String[] r5 = new java.lang.String[]{r10, r11}     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.Throwable -> L2f java.lang.Exception -> L41
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.Throwable -> L2f java.lang.Exception -> L41
            if (r0 == 0) goto L2c
            int r10 = r0.getCount()     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.Throwable -> L2f java.lang.Exception -> L41
            if (r10 <= 0) goto L2c
            r0.close()     // Catch: java.lang.OutOfMemoryError -> L2a java.lang.Throwable -> L2f java.lang.Exception -> L41
            r0.close()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r9)
            r10 = 1
            return r10
        L27:
            r0 = move-exception
            r10 = r0
            goto L47
        L2a:
            r10 = r0
            goto L32
        L2c:
            if (r0 == 0) goto L49
            goto L43
        L2f:
            if (r0 == 0) goto L49
            goto L43
        L32:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L39
            if (r10 == 0) goto L49
            r0 = r10
            goto L43
        L39:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L40
            r10.close()     // Catch: java.lang.Throwable -> L27
        L40:
            throw r11     // Catch: java.lang.Throwable -> L27
        L41:
            if (r0 == 0) goto L49
        L43:
            r0.close()     // Catch: java.lang.Throwable -> L27
            goto L49
        L47:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L27
            throw r10
        L49:
            monitor-exit(r9)
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u6.g.a(java.lang.String, java.lang.String):boolean");
    }

    public synchronized List<com.smartdigimkt.p6.j> a(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            return arrayList;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = a().query("dsp_offer_install_record", null, null, null, null, null, "last_update_time DESC", i + "");
                List<com.smartdigimkt.p6.k> listA = a(cursorQuery);
                cursorQuery.close();
                listA.size();
                arrayList.addAll(listA);
            } catch (Exception unused) {
                if (cursorQuery != null) {
                }
                return arrayList;
            } catch (OutOfMemoryError unused2) {
                System.gc();
                if (cursorQuery != null) {
                }
                return arrayList;
            } catch (Throwable unused3) {
                if (cursorQuery != null) {
                }
                return arrayList;
            }
            cursorQuery.close();
            return arrayList;
        } finally {
        }
    }

    private synchronized List<com.smartdigimkt.p6.k> a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        com.smartdigimkt.p6.k kVar = new com.smartdigimkt.p6.k();
                        kVar.a(cursor.getString(cursor.getColumnIndex("dsp_id")));
                        kVar.b(cursor.getString(cursor.getColumnIndex("dsp_offer_id")));
                        kVar.c(cursor.getString(cursor.getColumnIndex("package_name")));
                        arrayList.add(kVar);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }
}
