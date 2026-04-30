package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class cHk {
    private static final Object ax = new Object();
    private ax gb;
    private Context pFY;

    public class ax {
        private SQLiteDatabase pFY = null;

        private synchronized boolean cHk() {
            SQLiteDatabase sQLiteDatabase = this.pFY;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized void jK() {
            try {
                synchronized (cHk.ax) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.pFY;
                        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                            cHk chk = cHk.this;
                            SQLiteDatabase writableDatabase = chk.new gb(chk.ax()).getWritableDatabase();
                            this.pFY = writableDatabase;
                            writableDatabase.setLockingEnabled(false);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax("DBHelper", th.getMessage());
                if (cHk()) {
                    throw th;
                }
            }
        }

        public synchronized void ax() {
            jK();
            SQLiteDatabase sQLiteDatabase = this.pFY;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }

        public SQLiteDatabase gb() {
            jK();
            return this.pFY;
        }

        public synchronized void gq() {
            jK();
            SQLiteDatabase sQLiteDatabase = this.pFY;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        public synchronized void pFY() {
            jK();
            SQLiteDatabase sQLiteDatabase = this.pFY;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        public ax() {
        }

        public synchronized void gb(String str) throws SQLException {
            try {
                jK();
                this.pFY.execSQL(str);
            } catch (Throwable th) {
                if (cHk()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor gb(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursorQuery;
            try {
                jK();
                cursorQuery = this.pFY.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax("DBHelper", th.getMessage());
                pFY pfy = new pFY();
                if (cHk()) {
                    throw th;
                }
                cursorQuery = pfy;
            }
            return cursorQuery;
        }

        public synchronized int gb(String str, ContentValues contentValues, String str2, String[] strArr) {
            int iUpdate;
            try {
                jK();
                iUpdate = this.pFY.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.ax("DBHelper", e.getMessage());
                if (cHk()) {
                    throw e;
                }
                iUpdate = 0;
            }
            return iUpdate;
        }

        public synchronized long gb(String str, String str2, ContentValues contentValues) {
            long jReplace;
            try {
                jK();
                jReplace = this.pFY.replace(str, str2, contentValues);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.ax("DBHelper", e.getMessage());
                if (cHk()) {
                    throw e;
                }
                jReplace = -1;
            }
            return jReplace;
        }

        public synchronized int gb(String str, String str2, String[] strArr) {
            int iDelete;
            try {
                jK();
                iDelete = this.pFY.delete(str, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.ax("DBHelper", e.getMessage());
                if (cHk()) {
                    throw e;
                }
                iDelete = 0;
            }
            return iDelete;
        }
    }

    public class gb extends SQLiteOpenHelper {
        final Context gb;

        private void gb(SQLiteDatabase sQLiteDatabase, Context context) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.gq.gb());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.LQ.ax());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.kf.gb());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.pn.gb());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.Wm.pFY.gb());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.ZMn.ax());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.gb.pFY.pFY.ax());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.Is.gb.ax.ax());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.YM.gb());
        }

        public gb(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.gb = context;
        }

        private ArrayList<String> gq(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayList = new ArrayList<>();
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(0);
                        if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                            arrayList.add(string);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    return arrayList;
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
            return arrayList;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                gb(sQLiteDatabase, this.gb);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax("DBHelper", th.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i > i2) {
                try {
                    ax(sQLiteDatabase);
                    gb(sQLiteDatabase, cHk.this.pFY);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.CJb.ax(th.getMessage(), new Object[0]);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0012 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        @Override // android.database.sqlite.SQLiteOpenHelper
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            /*
                r0 = this;
                if (r2 <= r3) goto L5
                r0.ax(r1)     // Catch: java.lang.Throwable -> L43
            L5:
                com.bytedance.sdk.openadsdk.core.cHk r3 = com.bytedance.sdk.openadsdk.core.cHk.this     // Catch: java.lang.Throwable -> L43
                android.content.Context r3 = com.bytedance.sdk.openadsdk.core.cHk.pFY(r3)     // Catch: java.lang.Throwable -> L43
                r0.gb(r1, r3)     // Catch: java.lang.Throwable -> L43
                switch(r2) {
                    case 1: goto L40;
                    case 2: goto L37;
                    case 3: goto L2c;
                    case 4: goto L21;
                    case 5: goto L16;
                    case 6: goto L12;
                    default: goto L11;
                }     // Catch: java.lang.Throwable -> L43
            L11:
                goto L43
            L12:
                r0.gb(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L16:
                java.lang.String r3 = com.bytedance.sdk.openadsdk.gq.pn.gb()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.gb(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L21:
                java.lang.String r3 = com.bytedance.sdk.component.adexpress.gb.pFY.pFY.ax()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.gb(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L2c:
                java.lang.String r3 = com.bytedance.sdk.openadsdk.gq.kf.gb()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.gb(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L37:
                java.lang.String r3 = "DROP TABLE IF EXISTS 'ad_video_info';"
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.gb(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L40:
                r0.gb(r1)     // Catch: java.lang.Throwable -> L43
            L43:
                r3 = 11
                if (r2 >= r3) goto L58
                r0.pFY(r1)     // Catch: java.lang.Throwable -> L4e
                com.bytedance.sdk.openadsdk.Wm.pFY.gb(r1)     // Catch: java.lang.Throwable -> L4e
                goto L58
            L4e:
                r1 = move-exception
                java.lang.String r2 = "DBHelper"
                java.lang.String r1 = r1.getMessage()
                com.bytedance.sdk.component.utils.CJb.ax(r2, r1)
            L58:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.cHk.gb.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
        }

        private void ax(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayListGq = gq(sQLiteDatabase);
            if (arrayListGq != null && arrayListGq.size() > 0) {
                Iterator<String> it = arrayListGq.iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
                }
            }
        }

        private void pFY(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.Is.gb.ax.gq());
        }

        private void gb(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.gq.pFY());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.LQ.gq());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.kf.pFY());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.gq.pn.pFY());
        }
    }

    public class pFY extends AbstractCursor {
        private pFY() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context ax() {
        Context context = this.pFY;
        return context == null ? ZMn.gb() : context;
    }

    public ax gb() {
        return this.gb;
    }

    public cHk(Context context) {
        Context applicationContext;
        try {
            if (context == null) {
                applicationContext = ZMn.gb();
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.pFY = applicationContext;
            if (this.gb == null) {
                this.gb = new ax();
            }
        } catch (Throwable unused) {
        }
    }
}
