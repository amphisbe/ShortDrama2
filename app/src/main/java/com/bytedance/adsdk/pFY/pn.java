package com.bytedance.adsdk.pFY;

import com.safedk.android.analytics.brandsafety.m;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pn<K, V> {
    private int Czi;
    private int Ofk;
    private int ax;
    private int cHk;
    private final LinkedHashMap<K, V> gb;
    private int gq;
    private int jK;
    private int pFY;

    public final V gb(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v = this.gb.get(k);
                if (v != null) {
                    this.Czi++;
                    return v;
                }
                this.Ofk++;
                V vPFY = pFY(k);
                if (vPFY == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.jK++;
                        vPut = this.gb.put(k, vPFY);
                        if (vPut != null) {
                            this.gb.put(k, vPut);
                        } else {
                            this.pFY += ax(k, vPFY);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (vPut != null) {
                    return vPut;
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
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.ax), Integer.valueOf(this.Czi), Integer.valueOf(this.Ofk), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public V pFY(K k) {
        return null;
    }

    public pn(int i) {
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
        V vPut;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.gq++;
                    this.pFY += ax(k, v);
                    vPut = this.gb.put(k, v);
                    if (vPut != null) {
                        this.pFY -= ax(k, vPut);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            gb(this.ax);
            return vPut;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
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
            if (r0 < 0) goto L51
            java.util.LinkedHashMap<K, V> r0 = r3.gb     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.pFY     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L51
            goto L14
        L12:
            r4 = move-exception
            goto L70
        L14:
            int r0 = r3.pFY     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L4f
            java.util.LinkedHashMap<K, V> r0 = r3.gb     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L4f
        L21:
            java.util.LinkedHashMap<K, V> r0 = r3.gb     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r2 = r3.gb     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.pFY     // Catch: java.lang.Throwable -> L12
            int r0 = r3.ax(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.pFY = r2     // Catch: java.lang.Throwable -> L12
            int r0 = r3.cHk     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.cHk = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L4f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L51:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L70:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.pFY.pn.gb(int):void");
    }
}
