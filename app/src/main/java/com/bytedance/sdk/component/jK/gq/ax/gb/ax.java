package com.bytedance.sdk.component.jK.gq.ax.gb;

import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> gb = new LinkedHashMap<>(0, 0.75f, true);
    private int pFY;

    public synchronized V gb(K k) {
        V v = null;
        if (k == null) {
            return null;
        }
        if (this.pFY <= 0) {
            return null;
        }
        SoftReference<V> softReference = this.gb.get(k);
        if (softReference != null) {
            v = softReference.get();
            if (v != null) {
                return v;
            }
            this.gb.remove(k);
        }
        return v;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxCount=%d,size=%d]", Integer.valueOf(this.pFY), Integer.valueOf(this.gb.size()));
    }

    public ax(int i) {
        this.pFY = i;
    }

    public synchronized void gb(K k, V v) {
        if (this.pFY <= 0) {
            return;
        }
        if (k == null || v == null) {
            return;
        }
        this.gb.put(k, new SoftReference<>(v));
        int size = this.gb.size();
        int i = this.pFY;
        if (size > i) {
            gb((int) (((double) i) * 0.7d));
        }
    }

    public synchronized void gb(int i) {
        int size = this.gb.size() - i;
        if (size > 0) {
            Iterator<Map.Entry<K, SoftReference<V>>> it = this.gb.entrySet().iterator();
            for (int i2 = 0; i2 < size; i2++) {
                it.next();
                it.remove();
            }
        }
        if (i == 0) {
            return;
        }
        Iterator<Map.Entry<K, SoftReference<V>>> it2 = this.gb.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getValue().get() == null) {
                it2.remove();
            }
        }
    }
}
