package com.tapjoy;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class TJMemoryDataStorage {
    public static TJMemoryDataStorage b;
    public final WeakHashMap a = new WeakHashMap();

    public static TJMemoryDataStorage getInstance() {
        if (b == null) {
            synchronized (TJMemoryDataStorage.class) {
                try {
                    if (b == null) {
                        b = new TJMemoryDataStorage();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public Object get(String str) {
        return this.a.get(str);
    }

    public void put(String str, Object obj) {
        this.a.put(str, obj);
    }

    public Object remove(String str) {
        return this.a.remove(str);
    }
}
