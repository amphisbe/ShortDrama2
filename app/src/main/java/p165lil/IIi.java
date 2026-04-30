package p165lil;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;

/* JADX INFO: renamed from: li丨l.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IIi implements Iterable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final Object[] f17200L11 = new Object[0];

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean f17201ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public volatile Object[] f17202;

    /* JADX INFO: renamed from: li丨l.I丨Ii$IL1Iii */
    public static class IL1Iii implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Object[] f17203ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f17204;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f17204 < this.f17203ill.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            int i = this.f17204;
            Object[] objArr = this.f17203ill;
            if (i >= objArr.length) {
                throw new NoSuchElementException();
            }
            this.f17204 = i + 1;
            return objArr[i];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public IL1Iii(Object[] objArr) {
            this.f17203ill = objArr;
        }
    }

    public IIi() {
        this(0);
    }

    public synchronized void IL1Iii(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException();
        }
        int length = this.f17202.length;
        for (int i = 0; i < length; i++) {
            Object obj2 = this.f17202[i];
            if (this.f17201ill) {
                if (obj == obj2) {
                    return;
                }
            } else {
                if (obj.equals(obj2)) {
                    return;
                }
            }
        }
        Object[] objArr = new Object[length + 1];
        System.arraycopy(this.f17202, 0, objArr, 0, length);
        objArr[length] = obj;
        this.f17202 = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0020 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:4:0x0003, B:9:0x000c, B:17:0x0020, B:20:0x0027, B:13:0x0017, B:24:0x0040, B:25:0x0045), top: B:28:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0027 A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:4:0x0003, B:9:0x000c, B:17:0x0020, B:20:0x0027, B:13:0x0017, B:24:0x0040, B:25:0x0045), top: B:28:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void ILil(java.lang.Object r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            if (r6 == 0) goto L40
            java.lang.Object[] r0 = r5.f17202     // Catch: java.lang.Throwable -> L25
            int r0 = r0.length     // Catch: java.lang.Throwable -> L25
            r1 = 0
            r2 = r1
        L8:
            if (r2 < r0) goto Lc
            monitor-exit(r5)
            return
        Lc:
            java.lang.Object[] r3 = r5.f17202     // Catch: java.lang.Throwable -> L25
            r3 = r3[r2]     // Catch: java.lang.Throwable -> L25
            boolean r4 = r5.f17201ill     // Catch: java.lang.Throwable -> L25
            if (r4 == 0) goto L17
            if (r6 != r3) goto L3d
            goto L1d
        L17:
            boolean r3 = r6.equals(r3)     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L3d
        L1d:
            r6 = 1
            if (r0 != r6) goto L27
            java.lang.Object[] r6 = p165lil.IIi.f17200L11     // Catch: java.lang.Throwable -> L25
            r5.f17202 = r6     // Catch: java.lang.Throwable -> L25
            goto L3b
        L25:
            r6 = move-exception
            goto L46
        L27:
            int r3 = r0 + (-1)
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L25
            java.lang.Object[] r4 = r5.f17202     // Catch: java.lang.Throwable -> L25
            java.lang.System.arraycopy(r4, r1, r3, r1, r2)     // Catch: java.lang.Throwable -> L25
            java.lang.Object[] r1 = r5.f17202     // Catch: java.lang.Throwable -> L25
            int r4 = r2 + 1
            int r0 = r0 - r2
            int r0 = r0 - r6
            java.lang.System.arraycopy(r1, r4, r3, r2, r0)     // Catch: java.lang.Throwable -> L25
            r5.f17202 = r3     // Catch: java.lang.Throwable -> L25
        L3b:
            monitor-exit(r5)
            return
        L3d:
            int r2 = r2 + 1
            goto L8
        L40:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L25
            r6.<init>()     // Catch: java.lang.Throwable -> L25
            throw r6     // Catch: java.lang.Throwable -> L25
        L46:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L25
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p165lil.IIi.ILil(java.lang.Object):void");
    }

    public IIi(int i) {
        this.f17202 = f17200L11;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException();
        }
        this.f17201ill = i == 1;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new IL1Iii(this.f17202);
    }

    public int size() {
        return this.f17202.length;
    }

    @Override // java.lang.Iterable
    public Spliterator spliterator() {
        return Arrays.spliterator(this.f17202);
    }

    public String toString() {
        return Arrays.toString(this.f17202);
    }
}
