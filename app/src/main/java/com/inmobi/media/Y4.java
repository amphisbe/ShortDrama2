package com.inmobi.media;

import java.util.Calendar;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class Y4 {
    public static HashMap a() {
        String str;
        HashMap map = new HashMap();
        try {
            map.put("mk-version", Vc.a());
            Boolean boolC = C2426te.a.c();
            if (boolC != null) {
                map.put("u-id-adt", boolC.booleanValue() ? "1" : "0");
            }
            map.put("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar calendar = Calendar.getInstance();
            map.put(com.smartdigimkt.b0.a.Z, String.valueOf(calendar.get(16) + calendar.get(15)));
            Zc.a.getClass();
            HashMap map2 = new HashMap();
            if (Zc.e && (str = Zc.d) != null) {
                map2.put("u-s-id", str);
            }
            map.putAll(map2);
            return map;
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("Y4", "TAG");
            return map;
        }
    }
}
