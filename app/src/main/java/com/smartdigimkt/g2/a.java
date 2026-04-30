package com.smartdigimkt.g2;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a<K, V> extends HashMap<K, V> {
    private ReferenceQueue<V> a = new ReferenceQueue<>();
    private HashMap<K, a<K, V>.C0758a<K, V>> b = new HashMap<>();

    /* JADX INFO: renamed from: com.smartdigimkt.g2.a$a, reason: collision with other inner class name */
    public class C0758a<K, V> extends SoftReference<V> {
        K a;

        public C0758a(K k, V v, ReferenceQueue referenceQueue) {
            super(v, referenceQueue);
            this.a = k;
        }
    }

    private void b() {
        while (true) {
            C0758a c0758a = (C0758a) this.a.poll();
            if (c0758a == null) {
                return;
            } else {
                this.b.remove(c0758a.a);
            }
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        b();
        return this.b.containsKey(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        b();
        a<K, V>.C0758a<K, V> c0758a = this.b.get(obj);
        if (c0758a == null) {
            return null;
        }
        return c0758a.get();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        b();
        a<K, V>.C0758a<K, V> c0758aPut = this.b.put(k, new C0758a<>(k, v, this.a));
        if (c0758aPut == null) {
            return null;
        }
        return c0758aPut.get();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        b();
        a<K, V>.C0758a<K, V> c0758aRemove = this.b.remove(obj);
        if (c0758aRemove == null) {
            return null;
        }
        return c0758aRemove.get();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public int size() {
        b();
        return this.b.size();
    }
}
