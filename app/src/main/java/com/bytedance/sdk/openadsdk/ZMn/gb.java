package com.bytedance.sdk.openadsdk.ZMn;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.thinkup.core.common.oo.o;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private static Context gq;
    private static final long jK = System.currentTimeMillis();
    private Boolean ax;
    private pFY gb;
    private com.bytedance.sdk.openadsdk.ZMn.ax.gb pFY;
    private int cHk = 0;
    private final ArrayList<gq> Czi = new ArrayList<>();
    private Runnable Ofk = new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZMn.gb.2
        @Override // java.lang.Runnable
        public void run() {
            gb gbVar = gb.this;
            gbVar.ax = Boolean.valueOf(gbVar.gb.isMonitorOpen());
            if (gb.this.ax.booleanValue()) {
                gb gbVar2 = gb.this;
                gbVar2.gb(gbVar2.Czi);
                gb.this.Czi.clear();
            }
        }
    };
    private Runnable id = new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZMn.gb.4
        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            ArrayList arrayList;
            String str3 = "is_init";
            String str4 = "mediation";
            try {
                SQLiteDatabase sQLiteDatabasePFY = com.bytedance.sdk.openadsdk.ZMn.gb.gb.pFY();
                if (sQLiteDatabasePFY != null) {
                    String[] strArr = {"_id", "sdk_version", "scene", "start_count", "success_count", o.C0953o.o00, "rit", ViewHierarchyConstants.TAG_KEY, "label", "timestamp", "mediation", "is_init", "extra"};
                    String[] strArr2 = {String.valueOf(gb.jK)};
                    int iMax = Math.max(10, gb.this.gb.getOnceLogCount());
                    int i = iMax > 100 ? 10 : iMax;
                    int i2 = i;
                    Cursor cursorQuery = sQLiteDatabasePFY.query("monitor_table", strArr, "timestamp <= ?", strArr2, null, null, null, String.valueOf(i));
                    if (cursorQuery != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            try {
                                com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                                if (cursorQuery.getColumnIndex("_id") >= 0) {
                                    arrayList = arrayList2;
                                    str = str3;
                                    str2 = str4;
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                                    gbVar.gb(j);
                                    arrayList3.add(String.valueOf(j));
                                } else {
                                    str = str3;
                                    str2 = str4;
                                    arrayList = arrayList2;
                                }
                                if (cursorQuery.getColumnIndex("sdk_version") >= 0) {
                                    gbVar.gb(cursorQuery.getString(cursorQuery.getColumnIndex("sdk_version")));
                                }
                                if (cursorQuery.getColumnIndex("scene") >= 0) {
                                    gbVar.pFY(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                                }
                                if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                    gbVar.gb(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                                }
                                if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                    gbVar.pFY(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                                }
                                if (cursorQuery.getColumnIndex(o.C0953o.o00) >= 0) {
                                    gbVar.ax(cursorQuery.getInt(cursorQuery.getColumnIndex(o.C0953o.o00)));
                                }
                                if (cursorQuery.getColumnIndex("rit") >= 0) {
                                    gbVar.ax(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                                }
                                if (cursorQuery.getColumnIndex(ViewHierarchyConstants.TAG_KEY) >= 0) {
                                    gbVar.gq(cursorQuery.getString(cursorQuery.getColumnIndex(ViewHierarchyConstants.TAG_KEY)));
                                }
                                if (cursorQuery.getColumnIndex("label") >= 0) {
                                    gbVar.jK(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                                }
                                String str5 = str2;
                                if (cursorQuery.getColumnIndex(str5) >= 0) {
                                    gbVar.cHk(cursorQuery.getString(cursorQuery.getColumnIndex(str5)));
                                }
                                String str6 = str;
                                if (cursorQuery.getColumnIndex(str6) >= 0) {
                                    gbVar.gq(cursorQuery.getInt(cursorQuery.getColumnIndex(str6)));
                                }
                                if (cursorQuery.getColumnIndex("extra") >= 0) {
                                    gbVar.Czi(cursorQuery.getString(cursorQuery.getColumnIndex("extra")));
                                }
                                arrayList2 = arrayList;
                                arrayList2.add(gbVar);
                                str4 = str5;
                                str3 = str6;
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                        cursorQuery.close();
                        if (arrayList2.isEmpty()) {
                            return;
                        }
                        gb.this.gb.onMonitorUpload(arrayList2);
                        SQLiteDatabase sQLiteDatabaseGb = com.bytedance.sdk.openadsdk.ZMn.gb.gb.gb();
                        if (sQLiteDatabaseGb != null && sQLiteDatabaseGb.isOpen()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("_id IN (");
                            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                sb.append("?");
                                if (i3 < arrayList3.size() - 1) {
                                    sb.append(",");
                                }
                            }
                            sb.append(")");
                            sQLiteDatabaseGb.delete("monitor_table", sb.toString(), (String[]) arrayList3.toArray(new String[0]));
                            if (gb.this.pFY != null) {
                                gb.this.pFY.gb(gb.jK);
                            }
                        }
                        if (arrayList2.size() < i2 || gb.this.cHk > 1000) {
                            return;
                        }
                        gb.this.gb(false);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th2) {
                th = th2;
            }
            th.getMessage();
        }
    };

    private boolean ax() {
        if (this.ax == null) {
            pFY pfy = this.gb;
            return (pfy == null || pfy.getContext() == null || this.gb.getHandler() == null) ? false : true;
        }
        pFY pfy2 = this.gb;
        return (pfy2 == null || pfy2.getContext() == null || !this.gb.isMonitorOpen() || this.gb.getHandler() == null) ? false : true;
    }

    public static /* synthetic */ int gq(gb gbVar) {
        int i = gbVar.cHk;
        gbVar.cHk = i + 1;
        return i;
    }

    private gb(pFY pfy) {
        try {
            this.gb = new BusMonitorDependWrapper(pfy);
            this.pFY = new com.bytedance.sdk.openadsdk.ZMn.ax.gb(pfy.getContext());
            gq = pfy.getContext();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static gb gb(pFY pfy) {
        return new gb(pfy);
    }

    public static Context gb() {
        Context context = gq;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void gb(final gq gqVar) {
        if (gqVar == null || !ax()) {
            return;
        }
        this.gb.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZMn.gb.1
            @Override // java.lang.Runnable
            public void run() {
                gb gbVar = gb.this;
                gbVar.ax = Boolean.valueOf(gbVar.gb.isMonitorOpen());
                if (gb.this.ax.booleanValue()) {
                    gb.this.Czi.add(gqVar);
                    if (gb.this.Czi.size() >= 10) {
                        gb gbVar2 = gb.this;
                        gbVar2.gb(gbVar2.Czi);
                        gb.this.Czi.clear();
                    }
                }
            }
        });
        this.gb.getHandler().removeCallbacks(this.Ofk);
        this.gb.getHandler().postDelayed(this.Ofk, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(List<gq> list) {
        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVarGeneratorModel;
        SQLiteDatabase sQLiteDatabase = null;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    SQLiteDatabase sQLiteDatabaseGb = com.bytedance.sdk.openadsdk.ZMn.gb.gb.gb();
                    if (sQLiteDatabaseGb != null) {
                        try {
                            sQLiteDatabaseGb.beginTransaction();
                            for (int i = 0; i < list.size(); i++) {
                                gq gqVar = list.get(i);
                                if (gqVar != null && (gbVarGeneratorModel = gqVar.generatorModel()) != null) {
                                    Cursor cursorQuery = sQLiteDatabaseGb.query("monitor_table", new String[]{"_id", "sdk_version", "scene", "start_count", "success_count", o.C0953o.o00, "rit", ViewHierarchyConstants.TAG_KEY, "label", "timestamp", "mediation", "is_init", "extra"}, new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?").toString(), new String[]{gbVarGeneratorModel.pFY(), gbVarGeneratorModel.ax(), gbVarGeneratorModel.Czi(), gbVarGeneratorModel.Ofk(), gbVarGeneratorModel.id(), gbVarGeneratorModel.Is(), String.valueOf(gbVarGeneratorModel.Rct()), gbVarGeneratorModel.Db()}, null, null, null);
                                    if (cursorQuery != null) {
                                        if (cursorQuery.moveToNext()) {
                                            int columnIndex = cursorQuery.getColumnIndex("_id");
                                            if (columnIndex >= 0) {
                                                gbVarGeneratorModel.gb(cursorQuery.getLong(columnIndex));
                                            }
                                            int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                            if (columnIndex2 >= 0) {
                                                gbVarGeneratorModel.gb(cursorQuery.getInt(columnIndex2) + gbVarGeneratorModel.gq());
                                            }
                                            int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                            if (columnIndex3 >= 0) {
                                                gbVarGeneratorModel.pFY(cursorQuery.getInt(columnIndex3) + gbVarGeneratorModel.jK());
                                            }
                                            int columnIndex4 = cursorQuery.getColumnIndex(o.C0953o.o00);
                                            if (columnIndex4 >= 0) {
                                                gbVarGeneratorModel.ax(cursorQuery.getInt(columnIndex4) + gbVarGeneratorModel.cHk());
                                            }
                                            int columnIndex5 = cursorQuery.getColumnIndex("timestamp");
                                            if (columnIndex5 >= 0) {
                                                gbVarGeneratorModel.pFY(Math.min(cursorQuery.getLong(columnIndex5), gbVarGeneratorModel.LQ()));
                                            }
                                        }
                                        cursorQuery.close();
                                    }
                                    ContentValues contentValues = new ContentValues();
                                    if (gbVarGeneratorModel.gb() > 0) {
                                        contentValues.put("_id", Long.valueOf(gbVarGeneratorModel.gb()));
                                    }
                                    contentValues.put("sdk_version", gbVarGeneratorModel.pFY());
                                    contentValues.put("scene", gbVarGeneratorModel.ax());
                                    contentValues.put("start_count", Integer.valueOf(gbVarGeneratorModel.gq()));
                                    contentValues.put("success_count", Integer.valueOf(gbVarGeneratorModel.jK()));
                                    contentValues.put(o.C0953o.o00, Integer.valueOf(gbVarGeneratorModel.cHk()));
                                    contentValues.put("rit", gbVarGeneratorModel.Czi());
                                    contentValues.put(ViewHierarchyConstants.TAG_KEY, gbVarGeneratorModel.Ofk());
                                    contentValues.put("label", gbVarGeneratorModel.id());
                                    contentValues.put("timestamp", Long.valueOf(gbVarGeneratorModel.LQ()));
                                    contentValues.put("mediation", gbVarGeneratorModel.Is());
                                    contentValues.put("is_init", Integer.valueOf(gbVarGeneratorModel.Rct()));
                                    contentValues.put("extra", gbVarGeneratorModel.Db());
                                    sQLiteDatabaseGb.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                }
                            }
                            list.size();
                            sQLiteDatabaseGb.setTransactionSuccessful();
                        } catch (Throwable th) {
                            th = th;
                            sQLiteDatabase = sQLiteDatabaseGb;
                            try {
                                th.getMessage();
                                if (sQLiteDatabase != null) {
                                    try {
                                        sQLiteDatabase.endTransaction();
                                        return;
                                    } catch (Throwable th2) {
                                        th2.getMessage();
                                        return;
                                    }
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                    sQLiteDatabase = sQLiteDatabaseGb;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable th4) {
                th4.getMessage();
            }
        }
    }

    public void gb(final boolean z) {
        pFY pfy = this.gb;
        if (pfy == null || pfy.getHandler() == null || this.gb.getContext() == null || this.pFY == null || !this.gb.isMonitorOpen()) {
            return;
        }
        this.gb.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZMn.gb.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    gb.gq(gb.this);
                    if (z) {
                        long jGb = gb.this.pFY.gb();
                        if (jGb == 0) {
                            gb.this.pFY.gb(System.currentTimeMillis());
                            return;
                        } else if (gb.jK - jGb < gb.this.gb.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (gb.this.gb.getHandler() != null) {
                        gb.this.gb.getHandler().post(gb.this.id);
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }, Math.max(this.gb.getOnceLogInterval(), 10000));
    }
}
