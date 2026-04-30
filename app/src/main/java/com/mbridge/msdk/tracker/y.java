package com.mbridge.msdk.tracker;

import android.database.Cursor;
import android.text.TextUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.thinkup.core.common.oo.o;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class y {
    public static long a(int i, long j, long j2) {
        if (i <= 0 || j == 0 || i <= 10) {
            return j2;
        }
        if (i <= 20) {
            return 60000L;
        }
        if (i <= 30) {
            return 120000L;
        }
        if (i <= 40) {
            return 180000L;
        }
        return i <= 50 ? 240000L : 300000L;
    }

    public static boolean b(Object obj) {
        return obj == null;
    }

    public static boolean a(Object obj) {
        return obj != null;
    }

    public static boolean b(List<?> list) {
        return list == null || list.isEmpty();
    }

    public static boolean a(List<i> list) {
        if (b((List<?>) list)) {
            return false;
        }
        for (i iVar : list) {
            if (!b(iVar)) {
                e eVarA = iVar.a();
                if (!b(eVarA) && eVarA.c() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List<i> b(Cursor cursor) {
        int i;
        int i2;
        int i3;
        int i4;
        i iVar;
        ArrayList arrayList = new ArrayList();
        try {
            int columnIndex = cursor.getColumnIndex("name");
            int columnIndex2 = cursor.getColumnIndex("type");
            int columnIndex3 = cursor.getColumnIndex(o.C0953o.no);
            int columnIndex4 = cursor.getColumnIndex("properties");
            int columnIndex5 = cursor.getColumnIndex("priority");
            int columnIndex6 = cursor.getColumnIndex("uuid");
            int columnIndex7 = cursor.getColumnIndex("duration");
            int columnIndex8 = cursor.getColumnIndex("state");
            int columnIndex9 = cursor.getColumnIndex("report_count");
            int columnIndex10 = cursor.getColumnIndex("ignore_max_timeout");
            int columnIndex11 = cursor.getColumnIndex("ignore_max_retry_times");
            int columnIndex12 = cursor.getColumnIndex("invalid_time");
            int columnIndex13 = cursor.getColumnIndex("report_error_message");
            while (cursor.moveToNext()) {
                try {
                    i = columnIndex;
                } catch (JSONException unused) {
                    i = columnIndex;
                }
                try {
                    e eVar = new e(cursor.getString(columnIndex));
                    eVar.b(cursor.getInt(columnIndex2));
                    i4 = columnIndex13;
                    try {
                        eVar.c(cursor.getLong(columnIndex3));
                        eVar.a(MintegralNetworkBridge.jsonObjectInit(cursor.getString(columnIndex4)));
                        eVar.a(cursor.getInt(columnIndex5));
                        eVar.a(cursor.getString(columnIndex6));
                        eVar.a(cursor.getLong(columnIndex7));
                        iVar = new i(eVar);
                        iVar.b(cursor.getInt(columnIndex8));
                        iVar.a(cursor.getInt(columnIndex9));
                        iVar.b(cursor.getInt(columnIndex10) == 0);
                        iVar.a(cursor.getInt(columnIndex11) == 0);
                        i2 = columnIndex2;
                    } catch (JSONException unused2) {
                        i2 = columnIndex2;
                    }
                } catch (JSONException unused3) {
                    i2 = columnIndex2;
                    i3 = columnIndex13;
                    boolean z = a.a;
                    columnIndex13 = i3;
                    columnIndex2 = i2;
                    columnIndex = i;
                }
                try {
                    iVar.a(cursor.getLong(columnIndex12));
                    i3 = i4;
                } catch (JSONException unused4) {
                    i3 = i4;
                    boolean z2 = a.a;
                    columnIndex13 = i3;
                    columnIndex2 = i2;
                    columnIndex = i;
                }
                try {
                    String string = cursor.getString(i3);
                    if (TextUtils.isEmpty(string)) {
                        string = "";
                    }
                    iVar.a(string);
                    arrayList.add(iVar);
                } catch (JSONException unused5) {
                    boolean z22 = a.a;
                }
                columnIndex13 = i3;
                columnIndex2 = i2;
                columnIndex = i;
            }
        } catch (Exception unused6) {
        }
        return arrayList;
    }

    public static boolean a(e eVar) {
        return a((Object) eVar) && eVar.c() == 1;
    }

    public static void a(Cursor cursor) {
        try {
            if (!a((Object) cursor) || cursor.isClosed()) {
                return;
            }
            cursor.close();
        } catch (Exception unused) {
        }
    }
}
