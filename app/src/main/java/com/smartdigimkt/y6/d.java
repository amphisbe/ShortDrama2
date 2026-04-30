package com.smartdigimkt.y6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d {
    HashMap<String, List<b>> a = new HashMap<>(2);

    public synchronized void a(String str, b bVar) {
        try {
            List<b> arrayList = this.a.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.a.put(str, arrayList);
            }
            arrayList.add(bVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized b a(String str) {
        try {
            HashMap<String, List<b>> map = this.a;
            b bVar = null;
            if (map == null) {
                return null;
            }
            List<b> list = map.get(str);
            if (list != null && list.size() != 0) {
                for (b bVar2 : list) {
                    double d = bVar2.c;
                    if (bVar == null || d > bVar.c) {
                        bVar = bVar2;
                    }
                }
                if (bVar != null) {
                    list.remove(bVar);
                }
                return bVar;
            }
            return null;
        } finally {
        }
    }
}
