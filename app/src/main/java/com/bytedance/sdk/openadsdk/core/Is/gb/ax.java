package com.bytedance.sdk.openadsdk.core.Is.gb;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax {
    public static int gb = 20;
    private static volatile ax pFY;
    private final Object ax = new Object();
    private final LruCache<String, gb> gq = new LruCache<String, gb>(gb) { // from class: com.bytedance.sdk.openadsdk.core.Is.gb.ax.1
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, gb gbVar) {
            return 1;
        }
    };

    public static ax gb() {
        if (pFY == null) {
            synchronized (ax.class) {
                try {
                    if (pFY == null) {
                        pFY = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public List<gb> pFY() {
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.multipro.aidl.ax axVar = new com.bytedance.sdk.openadsdk.multipro.aidl.ax(com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "ugen_template", null, null, null, null, null, null));
        try {
            if (axVar.moveToFirst()) {
                do {
                    int columnIndex = axVar.getColumnIndex("id");
                    int columnIndex2 = axVar.getColumnIndex("md5");
                    int columnIndex3 = axVar.getColumnIndex("url");
                    int columnIndex4 = axVar.getColumnIndex("data");
                    int columnIndex5 = axVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = axVar.getColumnIndex("rit");
                        String string = columnIndex6 != -1 ? axVar.getString(columnIndex6) : null;
                        String string2 = axVar.getString(columnIndex);
                        String string3 = axVar.getString(columnIndex2);
                        String string4 = axVar.getString(columnIndex3);
                        gb gbVarGb = new gb().gb(string2).pFY(string3).ax(string4).gq(axVar.getString(columnIndex4)).jK(string).gb(Long.valueOf(axVar.getLong(columnIndex5)));
                        arrayList.add(gbVarGb);
                        synchronized (this.ax) {
                            this.gq.put(string2, gbVarGb);
                        }
                    }
                } while (axVar.moveToNext());
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                CJb.gb("UGTmplDbHelper", "getUgenTemplate error", th);
                return arrayList;
            } finally {
                axVar.close();
            }
        }
    }

    public static String ax() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    public static String gq() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    private ax() {
    }

    public gb gb(String str, String str2) {
        gb gbVar;
        gb gbVarGb;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.ax) {
            gbVar = this.gq.get(str);
        }
        if (gbVar != null) {
            if (TextUtils.equals(str2, gbVar.pFY())) {
                return gbVar;
            }
            pFY(str2);
            return null;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.ax axVar = new com.bytedance.sdk.openadsdk.multipro.aidl.ax(com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null));
        try {
            if (axVar.moveToFirst()) {
                do {
                    int columnIndex = axVar.getColumnIndex("id");
                    int columnIndex2 = axVar.getColumnIndex("md5");
                    int columnIndex3 = axVar.getColumnIndex("url");
                    int columnIndex4 = axVar.getColumnIndex("data");
                    int columnIndex5 = axVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = axVar.getColumnIndex("rit");
                        String string = axVar.getString(columnIndex);
                        String string2 = axVar.getString(columnIndex2);
                        String string3 = axVar.getString(columnIndex3);
                        String string4 = axVar.getString(columnIndex4);
                        if (TextUtils.isEmpty(string4)) {
                            return null;
                        }
                        gbVarGb = new gb().gb(string).pFY(string2).gq(string4).ax(string3).jK(columnIndex6 != -1 ? axVar.getString(columnIndex6) : null).gb(Long.valueOf(axVar.getLong(columnIndex5)));
                        synchronized (this.ax) {
                            this.gq.put(string, gbVarGb);
                        }
                    }
                    return null;
                } while (axVar.moveToNext());
                return gbVarGb;
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    private void pFY(String str) {
        if (!TextUtils.isEmpty(str) && this.gq.size() > 0) {
            synchronized (this.ax) {
                this.gq.remove(str);
            }
        }
    }

    public void gb(gb gbVar) {
        if (gbVar == null || TextUtils.isEmpty(gbVar.gb())) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.ax axVar = new com.bytedance.sdk.openadsdk.multipro.aidl.ax(com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "ugen_template", null, "id=?", new String[]{gbVar.gb()}, null, null, null));
        boolean z = axVar.getCount() > 0;
        try {
            axVar.close();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", gbVar.gb());
            contentValues.put("md5", gbVar.pFY());
            contentValues.put("url", gbVar.ax());
            contentValues.put("data", gbVar.jK());
            contentValues.put("rit", gbVar.cHk());
            contentValues.put("update_time", gbVar.gq());
            if (z) {
                com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "ugen_template", contentValues, "id=?", new String[]{gbVar.gb()});
            } else {
                com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "ugen_template", contentValues);
            }
            synchronized (this.ax) {
                this.gq.put(gbVar.gb(), gbVar);
            }
        } catch (Throwable unused) {
        }
    }

    public Set<gb> gb(String str) {
        gb gbVar;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        com.bytedance.sdk.openadsdk.multipro.aidl.ax axVar = new com.bytedance.sdk.openadsdk.multipro.aidl.ax(com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null));
        try {
            if (axVar.moveToFirst()) {
                do {
                    int columnIndex = axVar.getColumnIndex("id");
                    if (columnIndex != -1) {
                        String string = axVar.getString(columnIndex);
                        if (!TextUtils.isEmpty(string)) {
                            synchronized (this.ax) {
                                gbVar = this.gq.get(string);
                            }
                            if (gbVar != null) {
                                hashSet.add(gbVar);
                            } else {
                                gb gbVar2 = new gb();
                                int columnIndex2 = axVar.getColumnIndex("data");
                                if (columnIndex2 != -1) {
                                    String string2 = axVar.getString(columnIndex2);
                                    if (!TextUtils.isEmpty(string2)) {
                                        gbVar2.gq(string2);
                                        gbVar2.gb(string);
                                        gbVar2.jK(str);
                                        int columnIndex3 = axVar.getColumnIndex("md5");
                                        int columnIndex4 = axVar.getColumnIndex("url");
                                        int columnIndex5 = axVar.getColumnIndex("update_time");
                                        if (columnIndex3 != -1) {
                                            gbVar2.pFY(axVar.getString(columnIndex3));
                                        }
                                        if (columnIndex4 != -1) {
                                            gbVar2.ax(axVar.getString(columnIndex4));
                                        }
                                        if (columnIndex5 != -1) {
                                            gbVar2.gb(Long.valueOf(axVar.getLong(columnIndex5)));
                                        }
                                        hashSet.add(gbVar2);
                                        synchronized (this.ax) {
                                            this.gq.put(string, gbVar2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } while (axVar.moveToNext());
            }
            return hashSet;
        } catch (Throwable th) {
            try {
                CJb.gb("UGTmplDbHelper", "getUgenTemplateFormRit error", th);
                return hashSet;
            } finally {
                axVar.close();
            }
        }
    }

    public void gb(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (String str : strArr) {
                pFY(str);
                com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb(), "ugen_template", "id=?", new String[]{str});
            }
        }
    }
}
