package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
class pFY {
    private C0222pFY gb;
    private Context pFY;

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

    /* JADX INFO: renamed from: com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.pFY$pFY, reason: collision with other inner class name */
    public class C0222pFY {
        private volatile SQLiteDatabase pFY = null;

        private void gb() {
            boolean zPFY;
            try {
                if (this.pFY != null && this.pFY.isOpen()) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.pFY == null || !this.pFY.isOpen()) {
                            this.pFY = Ofk.Czi().gq().gb(Ofk.Czi().cHk());
                            this.pFY.setLockingEnabled(false);
                            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("---------------DB CREATE  SUCCESS------------");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } finally {
                if (!zPFY) {
                }
            }
        }

        public C0222pFY() {
        }

        private boolean pFY() {
            SQLiteDatabase sQLiteDatabase = this.pFY;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        public void gb(String str) throws SQLException {
            try {
                gb();
                this.pFY.execSQL(str);
            } catch (Throwable th) {
                if (pFY()) {
                    throw th;
                }
            }
        }

        public Cursor gb(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                gb();
                return this.pFY.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                gb gbVar = new gb();
                if (pFY()) {
                    throw th;
                }
                return gbVar;
            }
        }

        public synchronized void gb(String str, String str2, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
            JSONObject jSONObjectCzi;
            try {
                try {
                    gb();
                    this.pFY.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    for (int i = 0; i < list.size(); i++) {
                        com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar = list.get(i);
                        if (gbVar != null && (jSONObjectCzi = gbVar.Czi()) != null) {
                            contentValues.put("id", gbVar.ax());
                            String strPFY = Ofk.Czi().YM().pFY(jSONObjectCzi.toString());
                            if (!TextUtils.isEmpty(strPFY)) {
                                contentValues.put("value", strPFY);
                                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                contentValues.put("retry", (Integer) 0);
                                contentValues.put("encrypt", (Integer) 1);
                                if (com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gq() && gbVar.LQ() > 0 && (gbVar.gq() == 0 || gbVar.gq() == 3)) {
                                    contentValues.put("channel", Integer.valueOf(gbVar.LQ()));
                                }
                                this.pFY.insert(str, str2, contentValues);
                            }
                            contentValues.clear();
                        }
                    }
                    this.pFY.setTransactionSuccessful();
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("DBHelper", str + " insert list size=" + list.size());
                    if (this.pFY != null) {
                        this.pFY.endTransaction();
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("DBHelper", str + " insert list error=" + list.size());
                    if (!pFY()) {
                        if (this.pFY != null) {
                            this.pFY.endTransaction();
                        }
                    } else {
                        throw e;
                    }
                }
            } catch (Throwable th) {
                if (this.pFY != null) {
                    this.pFY.endTransaction();
                }
                throw th;
            }
        }

        public int gb(String str, String str2, String[] strArr) throws Exception {
            try {
                gb();
                return this.pFY.delete(str, str2, strArr);
            } catch (Exception e) {
                if (pFY()) {
                    throw e;
                }
                return 0;
            }
        }
    }

    public C0222pFY gb() {
        return this.gb;
    }

    public pFY(Context context) {
        try {
            this.pFY = context.getApplicationContext();
            if (this.gb == null) {
                this.gb = new C0222pFY();
            }
        } catch (Throwable unused) {
        }
    }
}
