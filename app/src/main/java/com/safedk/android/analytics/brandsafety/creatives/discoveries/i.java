package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class i {
    private static final String a = "eventname";
    private static final String b = "adId";
    private HashMap<String, String> c;

    i(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        this.c = map;
        map.put(a, str);
        this.c.put(b, str2);
    }

    void a(String str, String str2) {
        this.c.put(str, str2);
    }

    String a(String str) {
        return this.c.get(str);
    }

    String a() {
        return this.c.get(a);
    }

    String b() {
        return this.c.get(b);
    }
}
