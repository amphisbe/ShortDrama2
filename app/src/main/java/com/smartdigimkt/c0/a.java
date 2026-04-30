package com.smartdigimkt.c0;

import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class a<K, V> implements e<K, V> {
    protected static final String b = "cache";
    private final Map<K, Reference<V>> a = Collections.synchronizedMap(new HashMap());

    public abstract Reference<V> a(V v);

    @Override // com.smartdigimkt.c0.e
    public Collection<K> a() {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.a.keySet());
        }
        return hashSet;
    }

    @Override // com.smartdigimkt.c0.e
    public void clear() {
        this.a.clear();
    }

    @Override // com.smartdigimkt.c0.e
    public V get(K k) {
        Reference<V> reference = this.a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // com.smartdigimkt.c0.e
    public boolean put(K k, V v) {
        this.a.put(k, a(v));
        return true;
    }

    @Override // com.smartdigimkt.c0.e
    public void remove(K k) {
        this.a.remove(k);
    }
}
