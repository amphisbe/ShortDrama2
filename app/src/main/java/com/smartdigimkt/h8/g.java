package com.smartdigimkt.h8;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.smartdigimkt.h8.b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class g extends com.smartdigimkt.h8.a {
    private static final String b0 = "g";
    public static final int c0 = 0;
    public static final int d0 = 1;
    public static final int e0 = 2;
    private FileChannel U;
    private FileChannel V;
    private MappedByteBuffer W;
    private MappedByteBuffer X;
    private int Y;
    private int Z;
    boolean a0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.y();
        }
    }

    public static final class b {
        static final Map<String, g> f = new ConcurrentHashMap();
        private String a;
        private String b;
        private com.smartdigimkt.i8.b[] c;
        private com.smartdigimkt.i8.a d;
        private int e = 0;

        public b(Context context, String str) {
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.a = context.getFilesDir().getAbsolutePath() + "/tktp/";
            this.b = str;
        }

        public b a(com.smartdigimkt.i8.b[] bVarArr) {
            this.c = bVarArr;
            return this;
        }

        public b b() {
            this.e = 2;
            return this;
        }

        public b a(com.smartdigimkt.i8.a aVar) {
            this.d = aVar;
            return this;
        }

        public g c() {
            g gVar;
            String str = this.a + this.b;
            Map<String, g> map = f;
            g gVar2 = map.get(str);
            if (gVar2 != null) {
                return gVar2;
            }
            synchronized (b.class) {
                try {
                    gVar = map.get(str);
                    if (gVar == null) {
                        g gVar3 = new g(this.a, this.b, this.c, this.d, this.e);
                        map.put(str, gVar3);
                        gVar = gVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return gVar;
        }

        public b a() {
            this.e = 1;
            return this;
        }

        public b(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (!str.endsWith("/")) {
                str = str + IOUtils.DIR_SEPARATOR_UNIX;
            }
            this.a = str;
            this.b = str2;
        }
    }

    private synchronized void u() {
        try {
            long jNanoTime = System.nanoTime();
            if (!w() && this.Z == 0) {
                v();
            }
            if (this.k == null) {
                this.k = new f(com.smartdigimkt.h8.a.Q);
            }
            if (this.g == 0) {
                this.g = 12;
            }
            if (this.o) {
                j();
                n("rewrite data");
            }
            if (this.e != null) {
                n("loading finish, data len:" + this.g + ", get keys:" + this.i.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / 1000000) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void x() {
        this.Z = 1;
        l.a(this.U);
        l.a(this.V);
        this.U = null;
        this.V = null;
        this.W = null;
        this.X = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean y() {
        try {
            File file = new File(this.b, this.c + ".tmp");
            if (l.d(file)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    randomAccessFile.setLength(this.g);
                    randomAccessFile.write(this.k.b, 0, this.g);
                    randomAccessFile.getFD().sync();
                    randomAccessFile.close();
                    if (l.b(file, new File(this.b, this.c + ".kvc"))) {
                        n();
                        return true;
                    }
                    b(new Exception("rename failed"));
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Exception e) {
            a(e);
        }
        return false;
    }

    @Override // com.smartdigimkt.h8.a
    public void a(g gVar) {
        MappedByteBuffer mappedByteBuffer;
        f fVar = gVar.k;
        if (this.Z == 0) {
            int length = fVar.b.length;
            MappedByteBuffer mappedByteBuffer2 = this.W;
            if (mappedByteBuffer2 != null && mappedByteBuffer2.capacity() == length && (mappedByteBuffer = this.X) != null && mappedByteBuffer.capacity() == length) {
                this.W.position(0);
                this.W.put(fVar.b, 0, this.g);
                this.X.position(0);
                this.X.put(fVar.b, 0, this.g);
            } else if (!a(fVar)) {
                this.Z = 1;
            }
        }
        if (this.Z != 0) {
            y();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized void apply() {
        if (this.p) {
            return;
        }
        this.a0 = true;
        p();
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor clear() {
        try {
            if (this.p) {
                return this;
            }
            m();
            if (this.Z != 0) {
                d();
            }
            p(null);
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized boolean commit() {
        if (this.p) {
            return false;
        }
        this.a0 = true;
        return p();
    }

    @Override // com.smartdigimkt.h8.a
    public void m(String str) {
        l();
        p(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void o() {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.p     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L7
            monitor-exit(r4)
            return
        L7:
            r0 = 1
            r4.p = r0     // Catch: java.lang.Throwable -> L23
            int r1 = r4.Z     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L29
            java.nio.channels.FileChannel r1 = r4.U     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r1.force(r0)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.nio.channels.FileChannel r1 = r4.U     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r1.close()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.nio.channels.FileChannel r1 = r4.V     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r1.force(r0)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.nio.channels.FileChannel r0 = r4.V     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r0.close()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            goto L29
        L23:
            r0 = move-exception
            goto L4a
        L25:
            r0 = move-exception
            r4.a(r0)     // Catch: java.lang.Throwable -> L23
        L29:
            java.lang.Class<com.smartdigimkt.h8.g$b> r0 = com.smartdigimkt.h8.g.b.class
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L23
            java.util.Map<java.lang.String, com.smartdigimkt.h8.g> r1 = com.smartdigimkt.h8.g.b.f     // Catch: java.lang.Throwable -> L47
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L47
            r2.<init>()     // Catch: java.lang.Throwable -> L47
            java.lang.String r3 = r4.b     // Catch: java.lang.Throwable -> L47
            r2.append(r3)     // Catch: java.lang.Throwable -> L47
            java.lang.String r3 = r4.c     // Catch: java.lang.Throwable -> L47
            r2.append(r3)     // Catch: java.lang.Throwable -> L47
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L47
            r1.remove(r2)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r4)
            return
        L47:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r1     // Catch: java.lang.Throwable -> L23
        L4a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.h8.g.o():void");
    }

    public synchronized void q() {
        this.a0 = false;
    }

    public synchronized void r() {
        if (this.p) {
            return;
        }
        if (this.Z == 0) {
            this.W.force();
            this.X.force();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor remove(String str) {
        try {
            if (this.p) {
                return this;
            }
            b.AbstractC0772b abstractC0772b = this.i.get(str);
            if (abstractC0772b != null) {
                this.i.remove(str);
                this.s.b(str);
                this.r.b(str);
                byte bA = abstractC0772b.a();
                String str2 = null;
                if (bA <= 5) {
                    int iB = f.b(str);
                    int i = abstractC0772b.a;
                    a(bA, i - (iB + 2), i + com.smartdigimkt.h8.a.O[bA]);
                } else {
                    b.j jVar = (b.j) abstractC0772b;
                    a(bA, jVar.c, jVar.a + jVar.d);
                    if (jVar.e) {
                        str2 = (String) jVar.b;
                    }
                }
                byte b2 = (byte) (bA | (-128));
                if (this.Z == 0) {
                    this.W.putLong(4, this.h);
                    this.W.put(this.Y, b2);
                    this.X.putLong(4, this.h);
                    this.X.put(this.Y, b2);
                } else {
                    this.k.a(4, this.h);
                }
                this.Y = 0;
                if (str2 != null) {
                    if (this.Z == 0) {
                        b(str2);
                    } else {
                        this.n.add(str2);
                    }
                }
                b();
                l();
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(MappedByteBuffer mappedByteBuffer) {
        try {
            if (mappedByteBuffer.capacity() < 12) {
                throw new IllegalArgumentException("Buffer capacity too small for checksum");
            }
            mappedByteBuffer.putLong(4, this.h);
            int i = this.Y;
            if (i != 0) {
                if (i < 0 || i >= mappedByteBuffer.capacity()) {
                    throw new IllegalArgumentException("removeStart out of bounds: " + this.Y);
                }
                int i2 = this.Y;
                byte[] bArr = this.k.b;
                if (i2 >= bArr.length) {
                    throw new IllegalArgumentException("fastBuffer.hb index out of bounds: " + this.Y);
                }
                mappedByteBuffer.put(i2, bArr[i2]);
            }
            int i3 = this.m;
            if (i3 != 0) {
                int i4 = this.l;
                if (i4 < 0 || i3 < 0 || i3 + i4 > this.k.b.length) {
                    throw new IllegalArgumentException("Invalid update range");
                }
                if (i4 <= mappedByteBuffer.capacity()) {
                    int iCapacity = mappedByteBuffer.capacity();
                    int i5 = this.l;
                    if (iCapacity - i5 >= this.m) {
                        mappedByteBuffer.position(i5);
                        mappedByteBuffer.put(this.k.b, this.l, this.m);
                        return;
                    }
                }
                throw new IllegalArgumentException("buffer capacity overflow");
            }
        } catch (Throwable unused) {
        }
    }

    private void g(int i) {
        int i2 = com.smartdigimkt.h8.a.Q;
        int iB = b(i2, i + i2);
        byte[] bArr = this.k.b;
        if (iB >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[iB];
        System.arraycopy(bArr, 0, bArr2, 0, this.g);
        this.k.b = bArr2;
        if (this.Z == 0) {
            try {
                long j = iB;
                this.U.truncate(j);
                FileChannel fileChannel = this.U;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.W = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.V.truncate(j);
                MappedByteBuffer map2 = this.V.map(mapMode, 0L, j);
                this.X = map2;
                map2.order(byteOrder);
            } catch (Exception e) {
                a(new Exception("map failed", e));
                x();
            }
        }
        n("truncate finish");
    }

    private void l() {
        if (this.Z == 0 || !this.a0) {
            return;
        }
        p();
    }

    private void n() {
        if (this.n.isEmpty()) {
            return;
        }
        Iterator<String> it = this.n.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
        this.n.clear();
    }

    private boolean p() {
        int i = this.Z;
        if (i == 1) {
            this.u.execute(new a());
        } else if (i == 2) {
            return y();
        }
        return true;
    }

    private boolean t() {
        f fVar = new f(this.g);
        this.X.rewind();
        this.X.get(fVar.b, 0, this.g);
        byte[] bArr = this.k.b;
        byte[] bArr2 = fVar.b;
        for (int i = 0; i < this.g; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private void v() {
        File file = new File(this.b, this.c + ".kva");
        File file2 = new File(this.b, this.c + ".kvb");
        try {
            if (l.d(file) && l.d(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                this.U = randomAccessFile.getChannel();
                this.V = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = this.U;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : com.smartdigimkt.h8.a.Q);
                    this.W = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.V.map(mapMode, 0L, length2 > 0 ? length2 : com.smartdigimkt.h8.a.Q);
                    this.X = map2;
                    map2.order(byteOrder);
                    this.k = new f(this.W.capacity());
                    if (length == 0 && length2 == 0) {
                        this.g = 12;
                        return;
                    }
                    int i = this.W.getInt();
                    int iF = com.smartdigimkt.h8.a.f(i);
                    boolean zD = com.smartdigimkt.h8.a.d(i);
                    long j = this.W.getLong();
                    int i2 = this.X.getInt();
                    int iF2 = com.smartdigimkt.h8.a.f(i2);
                    boolean zD2 = com.smartdigimkt.h8.a.d(i2);
                    long j2 = this.X.getLong();
                    if (iF >= 0 && iF <= length - 12) {
                        this.g = iF + 12;
                        this.W.rewind();
                        this.W.get(this.k.b, 0, this.g);
                        if (j == this.k.a(12, iF) && a(zD)) {
                            this.h = j;
                            if (length == length2 && t()) {
                                return;
                            }
                            b(new Exception("B file error"));
                            a(this.W, this.X, this.g);
                            return;
                        }
                    }
                    if (iF2 >= 0 && iF2 <= length2 - 12) {
                        this.i.clear();
                        c();
                        this.g = iF2 + 12;
                        if (this.k.b.length != this.X.capacity()) {
                            this.k = new f(this.X.capacity());
                        }
                        this.X.rewind();
                        this.X.get(this.k.b, 0, this.g);
                        if (j2 == this.k.a(12, iF2) && a(zD2)) {
                            b(new Exception("A file error"));
                            a(this.X, this.W, this.g);
                            this.h = j2;
                            return;
                        }
                    }
                    c("both files error");
                    m();
                    return;
                } catch (IOException e) {
                    a(e);
                    x();
                    a(file, file2);
                    return;
                }
            }
            a(new Exception("open file failed"));
            x();
        } catch (Exception e2) {
            a(e2);
            i();
            x();
        }
    }

    private boolean w() {
        File file = new File(this.b, this.c + ".kvc");
        File file2 = new File(this.b, this.c + ".tmp");
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!a(file)) {
                    i();
                    d();
                    return false;
                }
                if (this.Z == 0) {
                    if (!a(this.k)) {
                        this.Z = 1;
                        return false;
                    }
                    n("recover from c file");
                    try {
                        d();
                        return true;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        a(e);
                        return z;
                    }
                }
            } else if (this.Z != 0) {
                File file3 = new File(this.b, this.c + ".kva");
                File file4 = new File(this.b, this.c + ".kvb");
                if (file3.exists() && file4.exists()) {
                    a(file3, file4);
                }
            }
            return false;
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.smartdigimkt.h8.a
    public void k() {
        this.h ^= this.k.a(this.l, this.m);
        int iE = e(this.g - 12);
        if (this.Z == 0) {
            this.W.putInt(0, -1);
            b(this.W);
            this.W.putInt(0, iE);
            this.X.putInt(0, iE);
            b(this.X);
        } else {
            this.k.b(0, iE);
            this.k.a(4, this.h);
        }
        this.Y = 0;
        this.m = 0;
    }

    @Override // com.smartdigimkt.h8.a
    public void q(String str) {
        if (this.Z == 0) {
            b(str);
        } else {
            this.n.add(str);
        }
    }

    public int s() {
        return this.Z;
    }

    public String toString() {
        return "FastKV: path:" + this.b + " name:" + this.c;
    }

    public g(String str, String str2, com.smartdigimkt.i8.b[] bVarArr, com.smartdigimkt.i8.a aVar, int i) {
        super(str, str2, bVarArr, aVar);
        this.a0 = true;
        this.Z = i;
        u();
    }

    private void m() {
        if (this.Z == 0) {
            try {
                a(this.W);
                a(this.X);
            } catch (Exception unused) {
                x();
            }
        }
        i();
        l.a(new File(this.b + this.c));
    }

    private boolean a(f fVar) {
        Exception exc;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        try {
            int length = fVar.b.length;
            File file = new File(this.b, this.c + ".kva");
            File file2 = new File(this.b, this.c + ".kvb");
            if (l.d(file) && l.d(file2)) {
                randomAccessFile2 = new RandomAccessFile(file, "rw");
                long j = length;
                try {
                    randomAccessFile2.setLength(j);
                    FileChannel channel = randomAccessFile2.getChannel();
                    this.U = channel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = channel.map(mapMode, 0L, j);
                    this.W = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    this.W.put(fVar.b, 0, this.g);
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        randomAccessFile.setLength(j);
                        FileChannel channel2 = randomAccessFile.getChannel();
                        this.V = channel2;
                        MappedByteBuffer map2 = channel2.map(mapMode, 0L, j);
                        this.X = map2;
                        map2.order(byteOrder);
                        this.X.put(fVar.b, 0, this.g);
                        return true;
                    } catch (Exception e) {
                        exc = e;
                        l.a(randomAccessFile2);
                        l.a(randomAccessFile);
                        this.U = null;
                        this.V = null;
                        this.W = null;
                        this.X = null;
                        a(exc);
                        return false;
                    }
                } catch (Exception e2) {
                    exc = e2;
                    randomAccessFile = null;
                }
            } else {
                throw new Exception("open file failed");
            }
        } catch (Exception e3) {
            exc = e3;
            randomAccessFile = null;
            randomAccessFile2 = null;
        }
    }

    @Override // com.smartdigimkt.h8.a
    public void b(int i) {
        int length = this.k.b.length;
        int i2 = this.g + i;
        if (i2 >= length) {
            int i3 = this.v;
            if (i3 > i && i3 > a()) {
                c(i);
                return;
            }
            int iB = b(length, i2);
            byte[] bArr = new byte[iB];
            System.arraycopy(this.k.b, 0, bArr, 0, this.g);
            this.k.b = bArr;
            if (this.Z == 0) {
                try {
                    FileChannel fileChannel = this.U;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = iB;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.W = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.V.map(mapMode, 0L, j);
                    this.X = map2;
                    map2.order(byteOrder);
                } catch (IOException e) {
                    a(new Exception("map failed", e));
                    this.k.b(0, e(this.g - 12));
                    this.k.a(4, this.h);
                    x();
                }
            }
        }
    }

    @Override // com.smartdigimkt.h8.a
    public void b() {
        if (this.v < (a() << 1)) {
            if (this.w.size() < (this.g < 16384 ? 80 : 160)) {
                return;
            }
        }
        c(0);
    }

    private void a(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.X ? this.V : this.U).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.X) {
                    this.X = map;
                } else {
                    this.W = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e) {
                a(e);
                x();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    @Override // com.smartdigimkt.h8.a
    public synchronized void a(Map<String, Object> map, Map<Class, com.smartdigimkt.i8.b> map2) {
        try {
            if (this.p) {
                return;
            }
            if (this.Z != 0) {
                this.a0 = false;
            }
            super.a(map, map2);
            if (this.Z != 0) {
                commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(MappedByteBuffer mappedByteBuffer) throws IOException {
        int iCapacity = mappedByteBuffer.capacity();
        int i = com.smartdigimkt.h8.a.Q;
        if (iCapacity != i) {
            FileChannel fileChannel = mappedByteBuffer == this.W ? this.U : this.V;
            long j = i;
            fileChannel.truncate(j);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.W) {
                this.W = map;
            } else {
                this.X = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, e(0));
        mappedByteBuffer.putLong(4, 0L);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(byte b2, int i) {
        long jA = this.h ^ a(1L, i);
        this.h = jA;
        if (this.Z == 0) {
            this.W.putLong(4, jA);
            this.W.put(i, b2);
            this.X.putLong(4, this.h);
            this.X.put(i, b2);
        } else {
            this.k.a(4, jA);
        }
        this.k.b[i] = b2;
    }

    @Override // com.smartdigimkt.h8.a
    public void a(int i, long j, int i2) {
        long jA = a(j, i2) ^ this.h;
        this.h = jA;
        if (this.Z == 0) {
            this.W.putLong(4, jA);
            this.W.putInt(i2, i);
            this.X.putLong(4, this.h);
            this.X.putInt(i2, i);
        } else {
            this.k.a(4, jA);
        }
        this.k.b(i2, i);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(long j, long j2, int i) {
        long jA = a(j2, i) ^ this.h;
        this.h = jA;
        if (this.Z == 0) {
            this.W.putLong(4, jA);
            this.W.putLong(i, j);
            this.X.putLong(4, this.h);
            this.X.putLong(i, j);
        } else {
            this.k.a(4, jA);
        }
        this.k.a(i, j);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(int i, byte[] bArr) {
        super.a(i, bArr);
        if (this.Z == 0) {
            this.W.putInt(0, -1);
            this.W.putLong(4, this.h);
            this.W.position(i);
            this.W.put(bArr);
            this.W.putInt(0, e(this.g - 12));
            this.X.putLong(4, this.h);
            this.X.position(i);
            this.X.put(bArr);
            return;
        }
        this.k.a(4, this.h);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(byte b2, int i, int i2) {
        super.a(b2, i, i2);
        this.Y = i;
    }

    @Override // com.smartdigimkt.h8.a
    public void a(int i, int i2, int i3) {
        int iE = e(this.g - 12);
        if (this.Z == 0) {
            this.W.putInt(0, -1);
            this.W.putLong(4, this.h);
            this.W.position(i);
            this.W.put(this.k.b, i, i3);
            this.W.putInt(0, iE);
            this.X.putInt(0, iE);
            this.X.putLong(4, this.h);
            this.X.position(i);
            this.X.put(this.k.b, i, i3);
        } else {
            this.k.b(0, iE);
            this.k.a(4, this.h);
        }
        int i4 = this.g + i2;
        if (this.k.b.length - i4 > com.smartdigimkt.h8.a.R) {
            g(i4);
        }
    }
}
