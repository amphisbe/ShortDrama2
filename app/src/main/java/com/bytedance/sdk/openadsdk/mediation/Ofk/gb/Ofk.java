package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.ContentValues;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Ofk extends SQLiteOpenHelper {
    private static volatile Ofk gb;
    private SQLiteDatabase pFY;

    public class gb extends AbstractCursor {
        private gb() {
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

    private ArrayList<String> ax(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!"android_metadata".equals(string) && !"sqlite_sequence".equals(string)) {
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

    public static Ofk gb() {
        if (gb == null) {
            synchronized (Ofk.class) {
                try {
                    if (gb == null) {
                        gb = new Ofk();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private void pFY(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListAx = ax(sQLiteDatabase);
        if (arrayListAx == null || arrayListAx.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListAx.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                pFY(sQLiteDatabase);
                gb(sQLiteDatabase);
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("DBBusHelper", "onUpgrade...Reverse installation. Database reset and create table.....");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(th.getMessage());
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("DBBusHelper", "onUpgrade....Database version upgrade.....old:" + i + ",new:" + i2);
            if (i <= i2) {
                gb(sQLiteDatabase);
                return;
            }
            pFY(sQLiteDatabase);
            gb(sQLiteDatabase);
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("DBBusHelper", "onUpgrade...Reverse installation. Database reset and create table.....");
        } catch (Throwable unused) {
        }
    }

    private Ofk() {
        super(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "pagme_bus.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.pFY = null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            gb(sQLiteDatabase);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("DBBusHelper", th.getMessage());
        }
    }

    private synchronized void pFY() {
        try {
            SQLiteDatabase sQLiteDatabase = this.pFY;
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                this.pFY = getWritableDatabase();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("DBBusHelper", th.getMessage());
            if (ax()) {
                throw th;
            }
        }
    }

    private void gb(SQLiteDatabase sQLiteDatabase) {
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb("DBBusHelper", "initDB........");
        sQLiteDatabase.execSQL(pn.gb());
    }

    private synchronized boolean ax() {
        SQLiteDatabase sQLiteDatabase = this.pFY;
        if (sQLiteDatabase != null) {
            if (sQLiteDatabase.inTransaction()) {
                return true;
            }
        }
        return false;
    }

    public synchronized Cursor gb(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        Cursor cursorQuery;
        try {
            pFY();
            cursorQuery = this.pFY.query(str, strArr, str2, strArr2, str3, str4, str5);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("DBBusHelper", th.getMessage());
            gb gbVar = new gb();
            if (ax()) {
                throw th;
            }
            cursorQuery = gbVar;
        }
        return cursorQuery;
    }

    public synchronized long gb(String str, String str2, ContentValues contentValues) {
        long jReplace;
        try {
            pFY();
            jReplace = this.pFY.replace(str, str2, contentValues);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("DBBusHelper", e.getMessage());
            if (ax()) {
                throw e;
            }
            jReplace = -1;
        }
        return jReplace;
    }

    public synchronized int gb(String str, String str2, String[] strArr) {
        int iDelete;
        try {
            pFY();
            iDelete = this.pFY.delete(str, str2, strArr);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gq("DBBusHelper", e.getMessage());
            if (ax()) {
                throw e;
            }
            iDelete = 0;
        }
        return iDelete;
    }
}
