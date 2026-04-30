package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Is extends SQLiteOpenHelper {
    public Is(Context context) {
        super(context, "pagmesdk.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    private ArrayList<String> ax(SQLiteDatabase sQLiteDatabase) {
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

    private void gb(SQLiteDatabase sQLiteDatabase) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(IDatabaseHelper.TAG, "initDB........");
        sQLiteDatabase.execSQL(gb.gb());
        sQLiteDatabase.execSQL(Rct.gb());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                pFY(sQLiteDatabase);
                gb(sQLiteDatabase);
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(IDatabaseHelper.TAG, "onUpgrade...Reverse installation. Database reset and create table.....");
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(th.getMessage());
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(IDatabaseHelper.TAG, "onUpgrade....Database version upgrade.....old:" + i + ",new:" + i2);
            if (i <= i2) {
                gb(sQLiteDatabase);
                return;
            }
            pFY(sQLiteDatabase);
            gb(sQLiteDatabase);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(IDatabaseHelper.TAG, "onUpgrade...Reverse installation. Database reset and create table.....");
        } catch (Throwable unused) {
        }
    }

    private void pFY(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListAx = ax(sQLiteDatabase);
        if (arrayListAx != null && arrayListAx.size() > 0) {
            Iterator<String> it = arrayListAx.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            gb(sQLiteDatabase);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(IDatabaseHelper.TAG, th.getMessage());
        }
    }
}
