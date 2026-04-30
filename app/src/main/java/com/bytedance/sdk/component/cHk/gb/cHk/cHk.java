package com.bytedance.sdk.component.cHk.gb.cHk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk implements jK {
    private Context gb;

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.jK
    public List<gq> gb() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorGb = com.bytedance.sdk.component.cHk.gb.gb.gb.ax.gb(this.gb, "trackurl", null, null, null, null, null, null);
        if (cursorGb != null) {
            while (cursorGb.moveToNext()) {
                try {
                    try {
                        String string = cursorGb.getString(cursorGb.getColumnIndex("id"));
                        String string2 = cursorGb.getString(cursorGb.getColumnIndex("url"));
                        boolean z = cursorGb.getInt(cursorGb.getColumnIndex("replaceholder")) > 0;
                        int i = cursorGb.getInt(cursorGb.getColumnIndex("retry"));
                        int i2 = cursorGb.getInt(cursorGb.getColumnIndex("url_type"));
                        String string3 = cursorGb.getString(cursorGb.getColumnIndex(CreativeInfo.c));
                        String string4 = cursorGb.getString(cursorGb.getColumnIndex(NativeProtocol.BRIDGE_ARG_ERROR_CODE));
                        String string5 = cursorGb.getString(cursorGb.getColumnIndex("error_msg"));
                        gq gqVar = new gq(string, string2, z, i2, string3);
                        gqVar.gb(i);
                        if (!TextUtils.isEmpty(string4)) {
                            gqVar.gb(string4);
                        }
                        if (!TextUtils.isEmpty(string5)) {
                            gqVar.pFY(string5);
                        }
                        linkedList.add(gqVar);
                    } finally {
                        cursorGb.close();
                    }
                } catch (Throwable unused) {
                    return linkedList;
                }
            }
            return linkedList;
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.jK
    public void pFY(gq gqVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", gqVar.gb());
        contentValues.put("url", gqVar.pFY());
        contentValues.put("replaceholder", Integer.valueOf(gqVar.ax() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(gqVar.gq()));
        contentValues.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, gqVar.Czi());
        contentValues.put("error_msg", gqVar.id());
        contentValues.put("url_type", Integer.valueOf(gqVar.jK()));
        contentValues.put(CreativeInfo.c, gqVar.cHk());
        com.bytedance.sdk.component.cHk.gb.gb.gb.ax.gb(this.gb, "trackurl", contentValues, "id=?", new String[]{gqVar.gb()});
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.jK
    public void ax(gq gqVar) {
        com.bytedance.sdk.component.cHk.gb.gb.gb.ax.gb(this.gb, "trackurl", "id=?", new String[]{gqVar.gb()});
    }

    public cHk(Context context) {
        this.gb = context;
    }

    public static String pFY() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.jK
    public gq gb(String str) {
        Cursor cursorGb = com.bytedance.sdk.component.cHk.gb.gb.gb.ax.gb(this.gb, "trackurl", null, "id=?", new String[]{str}, null, null, null);
        if (cursorGb != null && cursorGb.moveToFirst()) {
            try {
                String string = cursorGb.getString(cursorGb.getColumnIndex("id"));
                String string2 = cursorGb.getString(cursorGb.getColumnIndex("url"));
                boolean z = cursorGb.getInt(cursorGb.getColumnIndex("replaceholder")) > 0;
                int i = cursorGb.getInt(cursorGb.getColumnIndex("retry"));
                int i2 = cursorGb.getInt(cursorGb.getColumnIndex("url_type"));
                String string3 = cursorGb.getString(cursorGb.getColumnIndex(CreativeInfo.c));
                String string4 = cursorGb.getString(cursorGb.getColumnIndex(NativeProtocol.BRIDGE_ARG_ERROR_CODE));
                String string5 = cursorGb.getString(cursorGb.getColumnIndex("error_msg"));
                gq gqVar = new gq(string, string2, z, i2, string3);
                gqVar.gb(i);
                if (!TextUtils.isEmpty(string4)) {
                    gqVar.gb(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    gqVar.pFY(string5);
                }
                return gqVar;
            } catch (Throwable th) {
                try {
                    th.getMessage();
                    cursorGb.close();
                    cursorGb = null;
                } finally {
                    cursorGb.close();
                }
            }
        }
        if (cursorGb != null) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk.jK
    public void gb(gq gqVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", gqVar.gb());
        contentValues.put("url", gqVar.pFY());
        contentValues.put("replaceholder", Integer.valueOf(gqVar.ax() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(gqVar.gq()));
        contentValues.put("url_type", Integer.valueOf(gqVar.jK()));
        contentValues.put(CreativeInfo.c, gqVar.cHk());
        contentValues.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, gqVar.Czi());
        contentValues.put("error_msg", gqVar.id());
        com.bytedance.sdk.component.cHk.gb.gb.gb.ax.gb(this.gb, "trackurl", contentValues);
    }
}
