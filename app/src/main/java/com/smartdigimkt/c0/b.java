package com.smartdigimkt.c0;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class b<K, V> extends a<K, V> {
    private static final int f = 16;
    private static final int g = 16777216;
    private final int c;
    private final List<V> e = Collections.synchronizedList(new LinkedList());
    private final AtomicInteger d = new AtomicInteger();

    public int b() {
        return this.c;
    }

    public abstract int b(V v);

    public abstract V c();

    @Override // com.smartdigimkt.c0.a, com.smartdigimkt.c0.e
    public void clear() {
        this.e.clear();
        this.d.set(0);
        super.clear();
    }

    public b(int i) {
        this.c = i;
        if (i > 16777216) {
            String.format("You set too large memory cache size (more than %1$d Mb)", 16);
        }
    }

    @Override // com.smartdigimkt.c0.a, com.smartdigimkt.c0.e
    public boolean put(K k, V v) {
        boolean z;
        int iB = b(v);
        int iB2 = b();
        int iAddAndGet = this.d.get();
        if (iB < iB2) {
            while (iAddAndGet + iB > iB2) {
                V vC = c();
                if (this.e.remove(vC)) {
                    iAddAndGet = this.d.addAndGet(-b(vC));
                }
            }
            this.e.add(v);
            this.d.addAndGet(iB);
            z = true;
        } else {
            z = false;
        }
        super.put(k, v);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.smartdigimkt.c0.a, com.smartdigimkt.c0.e
    public void remove(K k) {
        Object obj = super.get(k);
        if (obj != null && this.e.remove(obj)) {
            this.d.addAndGet(-b(obj));
        }
        super.remove(k);
    }
}
