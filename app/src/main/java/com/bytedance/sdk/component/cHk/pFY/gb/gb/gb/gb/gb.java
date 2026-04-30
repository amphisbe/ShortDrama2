package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb extends ax {
    private final Context ax;
    protected List<String> gb;
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gq;

    public byte ax() {
        return (byte) 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0027 A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x0027: PHI (r0v3 int) = (r0v0 int), (r0v5 int) binds: [B:15:0x0031, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0027: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:15:0x0031, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int gb() {
        /*
            r10 = this;
            r1 = 0
            r0 = 0
            android.content.Context r2 = r10.jK()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            java.lang.String r3 = r10.pFY()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            r8 = 0
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            if (r1 == 0) goto L25
            r1.moveToFirst()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            goto L25
        L23:
            r0 = move-exception
            goto L2b
        L25:
            if (r1 == 0) goto L34
        L27:
            r1.close()     // Catch: java.lang.Exception -> L34
            goto L34
        L2b:
            if (r1 == 0) goto L30
            r1.close()     // Catch: java.lang.Exception -> L30
        L30:
            throw r0
        L31:
            if (r1 == 0) goto L34
            goto L27
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.gb.gb():int");
    }

    public byte gq() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.ax
    public String pFY() {
        com.bytedance.sdk.component.cHk.pFY.gb.gb.jK jKVarGq = Ofk.Czi().gq();
        if (jKVarGq != null) {
            return jKVarGq.pFY();
        }
        return null;
    }

    public gb(Context context, com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        super(context);
        this.gb = new ArrayList();
        this.ax = context;
        this.gq = gbVar;
        if (gbVar == null) {
            this.gq = com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb.ax();
        }
    }

    public void pFY(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar : list) {
            linkedList.add(gbVar.ax());
            com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.LQ(gbVar);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("PADLT", pFY() + " adevent repo delete: " + linkedList.size());
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), "DELETE FROM " + pFY() + " WHERE " + gb("id", linkedList, 1000, true));
        ax(linkedList);
    }

    public List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb(int i, String str) {
        String str2;
        String[] strArr;
        String str3;
        byte b;
        Cursor cursorGb;
        long jGb = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb(i, jK());
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax(pFY() + " query db max :" + jGb + " limit:" + i);
        if (jGb <= 0) {
            jGb = 1;
        } else if (jGb > 100) {
            jGb = 100;
        }
        String str4 = str + " DESC limit " + jGb;
        ArrayList arrayList = new ArrayList();
        this.gb.clear();
        long jZMn = Ofk.Czi().ZMn();
        if (jZMn > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - jZMn)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gq() && gq() == 3) {
            str3 = "id";
            b = 3;
            cursorGb = com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), pFY(), new String[]{"id", "value", "encrypt", "channel"}, str2, strArr, null, null, str4);
        } else {
            str3 = "id";
            b = 3;
            cursorGb = com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), pFY(), new String[]{str3, "value", "encrypt"}, str2, strArr, null, null, str4);
        }
        Cursor cursor = cursorGb;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.cHk.pFY.gb.jK jKVarYM = Ofk.Czi().YM();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i2 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i3 = (com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gq() && gq() == b) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i2 == 1) {
                            try {
                                string2 = jKVarYM.gb(string2);
                            } catch (Throwable th) {
                                th = th;
                                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq(th.getMessage());
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("log_show_query : value is null");
                            this.gb.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(string2);
                            com.bytedance.sdk.component.cHk.pFY.gb.gq.gb.gb gbVar = new com.bytedance.sdk.component.cHk.pFY.gb.gq.gb.gb(string, jSONObjectJsonObjectInit);
                            gbVar.gb(gq());
                            gbVar.pFY(ax());
                            if (com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gq() && gq() == b) {
                                gbVar.gb(i3);
                            }
                            com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb(jSONObjectJsonObjectInit, gbVar);
                            arrayList.add(gbVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } finally {
                try {
                    cursor.close();
                    if (!this.gb.isEmpty()) {
                        gb(this.gb);
                        this.gb.clear();
                    }
                } catch (Exception unused) {
                }
            }
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax(pFY() + " query db actually size :" + arrayList.size());
        return arrayList;
    }

    private void pFY(int i, long j) {
        if (j > 0 || i > 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("PADLT", pFY() + " delete expire item counts: " + com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), pFY(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)}) + ", exp inter is " + j);
        }
    }

    public static String pFY(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb(String str) {
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar = this.gq;
        if (gbVar == null) {
            return new ArrayList();
        }
        return gb(gbVar.pFY(), str);
    }

    public void gb(List<String> list) {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("PADLT", pFY() + " adevent repo delete: " + list.size());
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), "DELETE FROM " + pFY() + " WHERE " + gb("id", list, 1000, true));
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.VsY(), list.size());
        ax(list);
    }

    public void gb(int i, long j) {
        pFY(i, j);
    }

    public boolean gb(int i) {
        if (this.gq == null) {
            return false;
        }
        int iGb = gb();
        int iGb2 = this.gq.gb();
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax(pFY() + " check dbCount:" + iGb + " MaxCacheCount:" + iGb2 + " message:" + i);
        return (com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.ax() && (i == 1 || i == 2)) ? iGb > 0 : iGb >= iGb2;
    }

    private static String gb(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strGb = gb(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strGb);
            sb.append("')");
        }
        return gb(sb.toString(), str + str2 + "('')");
    }

    private static String gb(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
