package com.bytedance.sdk.openadsdk.multipro.gb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.gb.cHk;
import com.bytedance.sdk.openadsdk.core.jK;
import com.bytedance.sdk.openadsdk.multipro.gq;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    public static cHk gb;
    private static final ConcurrentHashMap<String, Object> pFY = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0002, B:4:0x0005, B:6:0x0009, B:8:0x000f, B:9:0x001f), top: B:14:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.component.cHk.gb.cHk gb(android.content.Context r1) {
        /*
            if (r1 != 0) goto L5
            com.bytedance.sdk.openadsdk.core.ZMn.gb()     // Catch: java.lang.Throwable -> L26
        L5:
            com.bytedance.sdk.component.cHk.gb.cHk r1 = com.bytedance.sdk.openadsdk.multipro.gb.gb.gb     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L2b
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.pFY.ax()     // Catch: java.lang.Throwable -> L26
            if (r1 == 0) goto L1f
            com.bytedance.sdk.openadsdk.multipro.aidl.gb r1 = com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb()     // Catch: java.lang.Throwable -> L26
            r0 = 5
            android.os.IBinder r1 = r1.gb(r0)     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.component.cHk.gb.cHk r1 = com.bytedance.sdk.component.cHk.gb.cHk.gb.gb(r1)     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.openadsdk.multipro.gb.gb.gb = r1     // Catch: java.lang.Throwable -> L26
            goto L2b
        L1f:
            com.bytedance.sdk.openadsdk.multipro.aidl.gb.cHk r1 = com.bytedance.sdk.openadsdk.multipro.aidl.gb.cHk.pFY()     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.openadsdk.multipro.gb.gb.gb = r1     // Catch: java.lang.Throwable -> L26
            goto L2b
        L26:
            java.lang.String r1 = "binder error"
            com.bytedance.sdk.openadsdk.utils.iwK.Ofk(r1)
        L2b:
            com.bytedance.sdk.component.cHk.gb.cHk r1 = com.bytedance.sdk.openadsdk.multipro.gb.gb.gb
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(android.content.Context):com.bytedance.sdk.component.cHk.gb.cHk");
    }

    private static String gb() {
        return gq.pFY + "/t_db/ttopensdk.db/";
    }

    public static void gb(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (gb(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                jK.gb(context).gb().gb(str, (String) null, contentValues);
                return;
            }
            cHk chkGb = gb(context);
            if (chkGb != null) {
                chkGb.gb(Uri.parse(gb() + str), contentValues);
            }
        }
    }

    public static int gb(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (gb(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                return jK.gb(context).gb().gb(str, str2, strArr);
            }
            cHk chkGb = gb(context);
            if (chkGb != null) {
                return chkGb.gb(Uri.parse(gb() + str), str2, strArr);
            }
            return 0;
        }
    }

    public static int gb(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (gb(str)) {
                if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                    return jK.gb(context).gb().gb(str, contentValues, str2, strArr);
                }
                cHk chkGb = gb(context);
                if (chkGb != null) {
                    return chkGb.gb(Uri.parse(gb() + str), contentValues, str2, strArr);
                }
            }
        }
        return 0;
    }

    public static Map<String, List<String>> gb(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (gb(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                return gb(jK.gb(context).gb().gb(str, strArr, str2, strArr2, str3, str4, str5));
            }
            cHk chkGb = gb(context);
            if (chkGb != null) {
                return chkGb.gb(Uri.parse(gb() + str), strArr, str2, strArr2, str5);
            }
            return null;
        }
    }

    public static Map<String, List<String>> gb(Cursor cursor) {
        HashMap map = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!map.containsKey(str)) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
                cursor.close();
                return map;
            } catch (Throwable unused) {
                cursor.close();
            }
        }
        return map;
    }

    private static Object gb(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = pFY;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (gb.class) {
            try {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
