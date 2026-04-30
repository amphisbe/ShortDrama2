package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Czi extends ax {
    private com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb ax;
    protected List<String> gb;

    public byte ax() {
        return (byte) 2;
    }

    public byte gb() {
        return (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023 A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x0023: PHI (r0v2 int) = (r0v0 int), (r0v6 int) binds: [B:10:0x0028, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0023: PHI (r1v2 android.database.Cursor) = (r1v1 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:10:0x0028, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int gq() {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.jK()     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = r9.pFY()     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "count(1)"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L27
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L21
            r1.moveToFirst()     // Catch: java.lang.Throwable -> L28
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L28
        L21:
            if (r1 == 0) goto L2b
        L23:
            r1.close()     // Catch: java.lang.Exception -> L2b
            goto L2b
        L27:
            r1 = 0
        L28:
            if (r1 == 0) goto L2b
            goto L23
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.Czi.gq():int");
    }

    @Override // com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.ax
    public String pFY() {
        return Ofk.Czi().gq().gq();
    }

    public static String ax(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb(int i, String str) {
        long jGb = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb(i, jK());
        if (jGb <= 0) {
            jGb = 1;
        } else if (jGb > 100) {
            jGb = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.gb.clear();
        Cursor cursorGb = com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), pFY(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + jGb);
        if (cursorGb != null) {
            while (cursorGb.moveToNext()) {
                try {
                    try {
                        String string = cursorGb.getString(cursorGb.getColumnIndex("id"));
                        String string2 = cursorGb.getString(cursorGb.getColumnIndex("value"));
                        if (cursorGb.getInt(cursorGb.getColumnIndex("encrypt")) == 1) {
                            string2 = Ofk.Czi().YM().gb(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.gb.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            com.bytedance.sdk.component.cHk.pFY.gb.gq.gb.gb gbVar = new com.bytedance.sdk.component.cHk.pFY.gb.gq.gb.gb(string, PangleNetworkBridge.jsonObjectInit(string2));
                            gbVar.pFY(ax());
                            gbVar.gb(gb());
                            arrayList.add(gbVar);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                }
            }
            try {
                cursorGb.close();
                if (!this.gb.isEmpty()) {
                    gb(this.gb);
                    this.gb.clear();
                }
            } catch (Exception unused2) {
            }
        }
        return arrayList;
    }

    public List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> pFY(String str) {
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar = this.ax;
        return gbVar == null ? new ArrayList() : gb(gbVar.pFY(), str);
    }

    public Czi(Context context, com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb gbVar) {
        super(context);
        this.gb = new ArrayList();
        this.ax = gbVar;
        if (gbVar == null) {
            this.ax = com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY.gb.ax();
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
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("PADLT", pFY() + " stats repo delete: " + linkedList.size());
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), "DELETE FROM " + pFY() + " WHERE " + gb("id", linkedList, 1000, true));
        ax(linkedList);
    }

    private void pFY(int i, long j) {
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), pFY(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
    }

    public void gb(List<String> list) {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("PADLT", pFY() + " stats repo delete: " + list.size());
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), "DELETE FROM " + pFY() + " WHERE " + gb("id", list, 1000, true));
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.VsY(), list.size());
        ax(list);
    }

    public void gb(int i, long j) {
        pFY(i, j);
    }

    public boolean gb(int i) {
        return this.ax != null && gq() >= this.ax.gb();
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
