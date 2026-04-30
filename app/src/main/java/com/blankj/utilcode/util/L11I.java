package com.blankj.utilcode.util;

import com.google.gson.IL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.blankj.utilcode.util.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Map f24816IL1Iii = new ConcurrentHashMap();

    public static com.google.gson.I1I IL1Iii() {
        Map map = f24816IL1Iii;
        com.google.gson.I1I i1i = (com.google.gson.I1I) map.get("logUtilsGson");
        if (i1i != null) {
            return i1i;
        }
        com.google.gson.I1I i1iILil = new IL().m6872lLi1LL().Ilil().ILil();
        map.put("logUtilsGson", i1iILil);
        return i1iILil;
    }
}
