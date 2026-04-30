package com.bytedance.sdk.openadsdk.mediation.Ofk.gb;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class id {
    private static final ConcurrentHashMap<String, Object> gb = new ConcurrentHashMap<>();

    public static void gb(String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (gb(str)) {
            try {
                Ofk.gb().gb(str, (String) null, contentValues);
            } catch (Throwable unused) {
            }
        }
    }

    public static int gb(String str, String str2, String[] strArr) {
        int iGb;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (gb(str)) {
            try {
                iGb = Ofk.gb().gb(str, str2, strArr);
            } catch (Throwable unused) {
                return 0;
            }
        }
        return iGb;
    }

    public static Map<String, List<String>> gb(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        Map<String, List<String>> mapGb;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (gb(str)) {
            try {
                mapGb = gb(Ofk.gb().gb(str, strArr, str2, strArr2, str3, str4, str5));
            } catch (Throwable unused) {
                return null;
            }
        }
        return mapGb;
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
        ConcurrentHashMap<String, Object> concurrentHashMap = gb;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (id.class) {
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
