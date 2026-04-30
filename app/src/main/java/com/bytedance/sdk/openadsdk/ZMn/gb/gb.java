package com.bytedance.sdk.openadsdk.ZMn.gb;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.utils.CJb;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb extends SQLiteOpenHelper {
    private static volatile gb pFY;
    final Context gb;

    private gb(Context context) {
        super(context, "pag_monitor.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.gb = context;
    }

    public static SQLiteDatabase gb() {
        try {
            gb gbVarAx = ax();
            if (gbVarAx == null) {
                return null;
            }
            SQLiteDatabase writableDatabase = gbVarAx.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                return writableDatabase;
            }
            return null;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static SQLiteDatabase pFY() {
        try {
            gb gbVarAx = ax();
            if (gbVarAx == null) {
                return null;
            }
            SQLiteDatabase readableDatabase = gbVarAx.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                return readableDatabase;
            }
            return null;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private static gb ax() {
        if (pFY == null) {
            synchronized (gb.class) {
                try {
                    if (pFY == null) {
                        pFY = new gb(com.bytedance.sdk.openadsdk.ZMn.gb.gb());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(new StringBuilder("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )").toString());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            if (i <= i2) {
                onCreate(sQLiteDatabase);
            } else {
                gb(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    private void gb(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListPFY = pFY(sQLiteDatabase);
        if (arrayListPFY == null || arrayListPFY.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListPFY.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    private ArrayList<String> pFY(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
                return arrayList;
            }
        } catch (Exception e) {
            CJb.ax("MonitorSQLiteOpenHelper", e.getMessage());
        }
        return arrayList;
    }
}
