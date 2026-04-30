package com.smartdigimkt.sdk.basead.webtemplet;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class a {
    int a;
    Map<String, Object> b;

    public a(int i, Map<String, Object> map) {
        HashMap map2;
        this.a = i;
        if (map != null) {
            map2 = new HashMap(map);
        } else {
            map2 = null;
        }
        this.b = map2;
    }
}
