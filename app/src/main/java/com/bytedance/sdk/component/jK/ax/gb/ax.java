package com.bytedance.sdk.component.jK.ax.gb;

import com.safedk.android.analytics.brandsafety.m;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax<K, V> {
    private int Czi;
    private int Ofk;
    private int ax;
    private int cHk;
    private final LinkedHashMap<K, SoftReference<V>> gb;
    private int gq;
    private int jK;
    private int pFY;

    public final V gb(K k) {
        V v;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                SoftReference<V> softReference = this.gb.get(k);
                if (softReference != null) {
                    v = softReference.get();
                    if (v != null) {
                        this.Czi++;
                        return v;
                    }
                    this.gb.remove(k);
                } else {
                    v = null;
                }
                this.Ofk++;
                V vPFY = pFY(k);
                if (vPFY == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.jK++;
                        SoftReference<V> softReferencePut = this.gb.put(k, new SoftReference<>(vPFY));
                        if (softReferencePut != null) {
                            v = softReferencePut.get();
                        }
                        if (v != null) {
                            this.gb.put(k, softReferencePut);
                        } else {
                            this.pFY += ax(k, vPFY);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (v != null) {
                    return v;
                }
                gb(this.ax);
                return vPFY;
            } finally {
            }
        }
    }

    public int pFY(K k, V v) {
        return 1;
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.Czi;
            i2 = this.Ofk + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.ax), Integer.valueOf(this.Czi), Integer.valueOf(this.Ofk), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public V pFY(K k) {
        return null;
    }

    public ax(int i) {
        if (i > 0) {
            this.ax = i;
            this.gb = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int ax(K k, V v) {
        int iPFY = pFY(k, v);
        if (iPFY >= 0) {
            return iPFY;
        }
        throw new IllegalStateException("Negative size: " + k + m.ae + v);
    }

    public final V gb(K k, V v) {
        V v2;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.gq++;
                    this.pFY += ax(k, v);
                    SoftReference<V> softReferencePut = this.gb.put(k, new SoftReference<>(v));
                    if (softReferencePut != null) {
                        v2 = softReferencePut.get();
                        if (v2 != null) {
                            this.pFY -= ax(k, v2);
                        }
                    } else {
                        v2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            gb(this.ax);
            return v2;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        r3.pFY = 0;
        r3.gb.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.pFY     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L54
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.gb     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.pFY     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            goto L54
        L12:
            r4 = move-exception
            goto L5e
        L14:
            int r0 = r3.pFY     // Catch: java.lang.Throwable -> L12
            if (r0 > r4) goto L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L1a:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.gb     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L2e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L2e:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r3.gb     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            int r2 = r3.pFY     // Catch: java.lang.Throwable -> L12
            int r0 = r3.ax(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.pFY = r2     // Catch: java.lang.Throwable -> L12
        L4c:
            int r0 = r3.cHk     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.cHk = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L54:
            r4 = 0
            r3.pFY = r4     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r4 = r3.gb     // Catch: java.lang.Throwable -> L12
            r4.clear()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L5e:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.jK.ax.gb.ax.gb(int):void");
    }
}
