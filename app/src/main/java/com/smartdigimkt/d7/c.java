package com.smartdigimkt.d7;

import com.safedk.android.analytics.brandsafety.m;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class c<K, V> {
    private final LinkedHashMap<K, V> a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public V a(K k) {
        return null;
    }

    public final V b(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v = this.a.get(k);
                if (v != null) {
                    this.g++;
                    return v;
                }
                this.h++;
                V vA = a(k);
                if (vA == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.e++;
                        vPut = this.a.put(k, vA);
                        if (vPut != null) {
                            this.a.put(k, vPut);
                        } else {
                            this.b += b(k, vA);
                        }
                    } finally {
                    }
                }
                if (vPut != null) {
                    a(false, k, vA, vPut);
                    return vPut;
                }
                b(this.c);
                return vA;
            } finally {
            }
        }
    }

    public int c(K k, V v) {
        return 1;
    }

    public final synchronized int d() {
        return this.f;
    }

    public final synchronized int e() {
        return this.g;
    }

    public final synchronized int f() {
        return this.c;
    }

    public final synchronized int g() {
        return this.h;
    }

    public final synchronized int h() {
        return this.d;
    }

    public final synchronized int i() {
        return this.b;
    }

    public final synchronized Map<K, V> j() {
        return new LinkedHashMap(this.a);
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.g;
            i2 = this.h + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.c), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public void a(boolean z, K k, V v, V v2) {
    }

    public final V c(K k) {
        V vRemove;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                vRemove = this.a.remove(k);
                if (vRemove != null) {
                    this.b -= b(k, vRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vRemove != null) {
            a(false, k, vRemove, null);
        }
        return vRemove;
    }

    public c(int i) {
        if (i > 0) {
            this.c = i;
            this.a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public void a(int i) {
        if (i > 0) {
            synchronized (this) {
                this.c = i;
            }
            b(i);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final V a(K k, V v) {
        V vPut;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.d++;
                    this.b += b(k, v);
                    vPut = this.a.put(k, v);
                    if (vPut != null) {
                        this.b -= b(k, vPut);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (vPut != null) {
                a(false, k, vPut, v);
            }
            b(this.c);
            return vPut;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public final void c() {
        b(-1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        r5.b = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results! --> size: " + r5.b + ", map.isEmpty(): " + r5.a.isEmpty());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(int r6) {
        /*
            r5 = this;
        L0:
            monitor-enter(r5)
            int r0 = r5.b     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r0 < 0) goto L62
            java.util.LinkedHashMap<K, V> r0 = r5.a     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r0 == 0) goto L18
            int r0 = r5.b     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r0 != 0) goto L62
            goto L18
        L12:
            r6 = move-exception
            goto L9c
        L15:
            r6 = move-exception
            goto L97
        L18:
            int r0 = r5.b     // Catch: java.lang.Throwable -> L12
            if (r0 > r6) goto L1e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r5.a     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L12
            r1 = 0
            if (r0 <= 0) goto L3c
            java.util.LinkedHashMap<K, V> r0 = r5.a     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            goto L3d
        L3c:
            r0 = r1
        L3d:
            if (r0 != 0) goto L41
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L41:
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r3 = r5.a     // Catch: java.lang.Throwable -> L12
            r3.remove(r2)     // Catch: java.lang.Throwable -> L12
            int r3 = r5.b     // Catch: java.lang.Throwable -> L12
            int r4 = r5.b(r2, r0)     // Catch: java.lang.Throwable -> L12
            int r3 = r3 - r4
            r5.b = r3     // Catch: java.lang.Throwable -> L12
            int r3 = r5.f     // Catch: java.lang.Throwable -> L12
            r4 = 1
            int r3 = r3 + r4
            r5.f = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            r5.a(r4, r2, r0, r1)
            goto L0
        L62:
            r6 = 0
            r5.b = r6     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.<init>()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.Class r1 = r5.getClass()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results! --> size: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            int r1 = r5.b     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r1 = ", map.isEmpty(): "
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.util.LinkedHashMap<K, V> r1 = r5.a     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            throw r6     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
        L97:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L9c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.d7.c.b(int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r6 = this;
            java.util.LinkedHashMap<K, V> r0 = r6.a
            monitor-enter(r0)
        L3:
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L47
            int r1 = r6.b     // Catch: java.lang.Throwable -> L15
            if (r1 < 0) goto L6a
            java.util.LinkedHashMap<K, V> r1 = r6.a     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L18
            int r1 = r6.b     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L6a
            goto L18
        L15:
            r1 = move-exception
            goto L89
        L18:
            int r1 = r6.b     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L1e
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L15
            goto L40
        L1e:
            java.util.LinkedHashMap<K, V> r1 = r6.a     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L15
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L15
            r2 = 0
            if (r1 <= 0) goto L3c
            java.util.LinkedHashMap<K, V> r1 = r6.a     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L15
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L15
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L15
            goto L3d
        L3c:
            r1 = r2
        L3d:
            if (r1 != 0) goto L49
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L15
        L40:
            java.util.LinkedHashMap<K, V> r1 = r6.a     // Catch: java.lang.Throwable -> L47
            r1.clear()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L47:
            r1 = move-exception
            goto L8b
        L49:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L15
            java.util.LinkedHashMap<K, V> r4 = r6.a     // Catch: java.lang.Throwable -> L15
            r4.remove(r3)     // Catch: java.lang.Throwable -> L15
            int r4 = r6.b     // Catch: java.lang.Throwable -> L15
            int r5 = r6.b(r3, r1)     // Catch: java.lang.Throwable -> L15
            int r4 = r4 - r5
            r6.b = r4     // Catch: java.lang.Throwable -> L15
            int r4 = r6.f     // Catch: java.lang.Throwable -> L15
            r5 = 1
            int r4 = r4 + r5
            r6.f = r4     // Catch: java.lang.Throwable -> L15
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L15
            r6.a(r5, r3, r1, r2)     // Catch: java.lang.Throwable -> L47
            goto L3
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L15
            r2.<init>()     // Catch: java.lang.Throwable -> L15
            java.lang.Class r3 = r6.getClass()     // Catch: java.lang.Throwable -> L15
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L15
            r2.append(r3)     // Catch: java.lang.Throwable -> L15
            java.lang.String r3 = ".sizeOf() is reporting inconsistent results!"
            r2.append(r3)     // Catch: java.lang.Throwable -> L15
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L15
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L15
            throw r1     // Catch: java.lang.Throwable -> L15
        L89:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L15
            throw r1     // Catch: java.lang.Throwable -> L47
        L8b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.d7.c.a():void");
    }

    private int b(K k, V v) {
        int iC = c(k, v);
        if (iC >= 0) {
            return iC;
        }
        throw new IllegalStateException("Negative size: " + k + m.ae + v);
    }

    public final synchronized int b() {
        return this.e;
    }
}
