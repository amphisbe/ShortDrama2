package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class D3 {
    public static final HashMap a = new HashMap();

    public static Config a(String str, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String strB = b(str, type);
        HashMap map = a;
        Object objA = map.get(strB);
        if (objA == null) {
            Config.Companion.getClass();
            objA = G2.a(type, str);
            map.put(strB, objA);
        }
        return (Config) objA;
    }

    public static String b(String str, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return str + '-' + type;
    }
}
