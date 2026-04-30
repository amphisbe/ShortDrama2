package com.tramini.plugin.o.m0;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class on {
    public static String o(com.tramini.plugin.m.m mVar) {
        com.tramini.plugin.o.o0.n nVar;
        ConcurrentHashMap<String, com.tramini.plugin.o.o0.n> concurrentHashMapOm = mVar.om();
        if (concurrentHashMapOm == null) {
            return "";
        }
        for (String str : concurrentHashMapOm.keySet()) {
            if (!TextUtils.isEmpty(str) && (nVar = concurrentHashMapOm.get(str)) != null && !TextUtils.isEmpty(nVar.o) && nVar.o.startsWith("http")) {
                return str;
            }
        }
        return "";
    }

    private static void o(String str, String str2) {
        int length = 2001 - str.length();
        while (str2.length() > length) {
            str2.substring(0, length);
            str2 = str2.substring(length);
        }
    }
}
