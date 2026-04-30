package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LQ {
    private static final Object ax = new Object();
    private gb gb;
    private Context pFY;

    public class gb {
        private SQLiteDatabase pFY = null;

        private synchronized boolean ax() {
            SQLiteDatabase sQLiteDatabase = this.pFY;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized void pFY() {
            try {
                synchronized (LQ.ax) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.pFY;
                        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                            SQLiteDatabase writableDatabase = new Is(LQ.this.ax()).getWritableDatabase();
                            this.pFY = writableDatabase;
                            writableDatabase.setLockingEnabled(false);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("DBHelper", th.getMessage());
                if (ax()) {
                    throw th;
                }
            }
        }

        public gb() {
        }

        public SQLiteDatabase gb() {
            pFY();
            return this.pFY;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context ax() {
        Context context = this.pFY;
        return context == null ? com.bytedance.sdk.openadsdk.mediation.gq.gb.gb() : context;
    }

    public gb gb() {
        return this.gb;
    }

    public LQ(Context context) {
        Context applicationContext;
        try {
            if (context == null) {
                applicationContext = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.pFY = applicationContext;
            if (this.gb == null) {
                this.gb = new gb();
            }
        } catch (Throwable unused) {
        }
    }
}
