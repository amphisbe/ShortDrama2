package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq extends SQLiteOpenHelper {
    final Context gb;

    public gq(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.gb = context;
    }

    private ArrayList<String> ax(SQLiteDatabase sQLiteDatabase) {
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
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private void gb(SQLiteDatabase sQLiteDatabase) {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb(IDatabaseHelper.TAG, "initDB........");
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gb.pFY(Ofk.Czi().gq().pFY()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gq.ax(Ofk.Czi().gq().gb()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.Czi.ax(Ofk.Czi().gq().gq()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.cHk.gb(Ofk.Czi().gq().jK()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.cHk.pFY.gb.cHk.gb.gb());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb(IDatabaseHelper.TAG, "onUpgrade....Database version upgrade.....old:" + i + ",new:" + i2);
            if (i <= i2) {
                gb(sQLiteDatabase);
                return;
            }
            pFY(sQLiteDatabase);
            gb(sQLiteDatabase);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb(IDatabaseHelper.TAG, "onUpgrade...Reverse installation Database reset - create table.....");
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
        } catch (Throwable unused) {
        }
    }
}
