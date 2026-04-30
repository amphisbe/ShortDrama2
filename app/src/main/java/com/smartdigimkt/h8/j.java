package com.smartdigimkt.h8;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.smartdigimkt.h8.b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class j extends com.smartdigimkt.h8.a {
    private static final String l0 = "j";
    private static final int m0 = 1;
    private static final int n0 = 2;
    private static final int o0 = 3000;
    private static final Random p0 = new Random();
    private final boolean U;
    private final File V;
    private final File W;
    private RandomAccessFile X;
    private RandomAccessFile Y;
    private FileChannel Z;
    private FileChannel a0;
    private MappedByteBuffer b0;
    private FileLock c0;
    private int[] d0;
    private int e0;
    private long f0;
    private boolean g0;
    private final Executor h0;
    private volatile d i0;
    private final Set<String> j0;
    private final Handler k0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.D();
        }
    }

    public class b extends Handler {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.x();
            }
        }

        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                j.this.h0.execute(new a());
            } else {
                if (i != 2) {
                    return;
                }
                j.this.apply();
            }
        }
    }

    public static class c {
        private static final Map<String, j> f = new ConcurrentHashMap();
        private String a;
        private String b;
        private com.smartdigimkt.i8.b[] c;
        private com.smartdigimkt.i8.a d;
        private boolean e = false;

        public c(Context context, String str) {
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.a = context.getFilesDir().getAbsolutePath() + "/tktp/";
            this.b = str;
        }

        public c a(com.smartdigimkt.i8.b[] bVarArr) {
            this.c = bVarArr;
            return this;
        }

        public c a(com.smartdigimkt.i8.a aVar) {
            this.d = aVar;
            return this;
        }

        public c a(boolean z) {
            this.e = z;
            return this;
        }

        public j a() {
            j jVar;
            String str = this.a + this.b;
            Map<String, j> map = f;
            j jVar2 = map.get(str);
            if (jVar2 != null) {
                return jVar2;
            }
            synchronized (c.class) {
                try {
                    jVar = map.get(str);
                    if (jVar == null) {
                        j jVar3 = new j(this.a, this.b, this.c, this.d, this.e);
                        map.put(str, jVar3);
                        jVar = jVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return jVar;
        }

        public c(String str, String str2) {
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

    public class d extends FileObserver {
        public d(String str) {
            super(str, 2);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if (j.this.k0.hasMessages(1)) {
                return;
            }
            j.this.k0.sendEmptyMessageDelayed(1, 30L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean D() {
        if (this.c0 == null) {
            return false;
        }
        if (this.k == null || (this.e0 == 0 && !this.g0)) {
            y();
            return false;
        }
        try {
            int iE = e(this.g - 12);
            this.k.b(0, iE);
            this.k.a(4, this.h);
            if (this.g0) {
                boolean zP = p();
                if (zP) {
                    this.g0 = false;
                }
                this.e0 = 0;
                if (!this.n.isEmpty()) {
                    this.n.clear();
                }
                E();
                y();
                w();
                return zP;
            }
            if (!l()) {
                if (this.b0 != null) {
                    A();
                } else {
                    this.g0 = true;
                }
                return false;
            }
            g(this.b0.capacity());
            this.b0.putInt(0, iE);
            this.b0.putLong(4, this.h);
            for (int i = 0; i < this.e0; i += 2) {
                int[] iArr = this.d0;
                e(iArr[i], iArr[i + 1]);
            }
            if (this.g + 8 < this.b0.capacity()) {
                long jNextLong = p0.nextLong() ^ System.nanoTime();
                this.f0 = jNextLong;
                this.b0.putLong(this.g, jNextLong);
            }
            d(0, 12);
            for (int i2 = 0; i2 < this.e0; i2 += 2) {
                int[] iArr2 = this.d0;
                d(iArr2[i2], iArr2[i2 + 1]);
            }
            if (!this.n.isEmpty()) {
                Iterator<String> it = this.n.iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
            }
            if (this.k.b.length - this.g > com.smartdigimkt.h8.a.R) {
                B();
            }
            this.e0 = 0;
            if (!this.n.isEmpty()) {
                this.n.clear();
            }
            E();
            y();
            w();
            return true;
        } catch (Throwable th) {
            try {
                if (th instanceof Exception) {
                    a(th);
                }
                this.g0 = true;
                this.e0 = 0;
                if (!this.n.isEmpty()) {
                    this.n.clear();
                }
                E();
                y();
                w();
                return false;
            } finally {
                this.e0 = 0;
                if (!this.n.isEmpty()) {
                    this.n.clear();
                }
                E();
                y();
                w();
            }
        }
    }

    private void e(int i, int i2) {
        byte[] bArr = this.k.b;
        this.b0.position(i);
        this.b0.put(bArr, i, i2);
    }

    private void q() {
        try {
            if (l.d(this.W)) {
                g(this.b0.capacity());
                d(0, this.g);
            }
        } catch (Exception e) {
            a(e);
        }
    }

    private synchronized void t() {
        try {
            long jNanoTime = System.nanoTime();
            if (!v()) {
                u();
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
            C();
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void w() {
        try {
            if (!this.j0.isEmpty()) {
                Iterator<String> it = this.j0.iterator();
                while (it.hasNext()) {
                    p(it.next());
                }
                this.j0.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void x() {
        e();
        y();
    }

    private synchronized void y() {
        FileLock fileLock = this.c0;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Exception e) {
                a(e);
            }
            this.c0 = null;
            this.k0.removeMessages(2);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor clear() {
        e();
        n();
        y();
        return this;
    }

    @Override // com.smartdigimkt.h8.a
    public void m(String str) {
        if (this.x.isEmpty()) {
            return;
        }
        this.j0.add(str);
    }

    public synchronized void o() {
        try {
            try {
                MappedByteBuffer mappedByteBuffer = this.b0;
                if (mappedByteBuffer != null) {
                    mappedByteBuffer.force();
                }
                FileChannel fileChannel = this.a0;
                if (fileChannel != null) {
                    fileChannel.force(true);
                }
            } catch (Exception e) {
                a(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor remove(String str) {
        try {
            e();
            m(str);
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
                if (str2 != null) {
                    this.n.add(str2);
                }
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void A() {
        if (this.b0 == null) {
            return;
        }
        z();
        s();
        f fVar = this.k;
        fVar.c = 0;
        int iB = fVar.b();
        int iF = com.smartdigimkt.h8.a.f(iB);
        boolean zD = com.smartdigimkt.h8.a.d(iB);
        long jC = this.k.c();
        this.h = jC;
        this.g = iF + 12;
        if (jC == this.k.a(12, iF) && a(zD)) {
            return;
        }
        n();
    }

    private void B() {
        int i = com.smartdigimkt.h8.a.Q;
        int iB = b(i, this.g + i);
        byte[] bArr = this.k.b;
        if (iB >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[iB];
        System.arraycopy(bArr, 0, bArr2, 0, this.g);
        this.k.b = bArr2;
        try {
            long j = iB;
            this.Z.truncate(j);
            MappedByteBuffer map = this.Z.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.b0 = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            this.Y.setLength(j);
            this.a0.truncate(j);
        } catch (Exception e) {
            a(new Exception("map failed", e));
            this.g0 = true;
        }
        n("truncate finish");
    }

    private void C() {
        File file;
        if (this.U && this.i0 == null && (file = this.W) != null && file.exists()) {
            this.i0 = new d(this.W.getPath());
            this.i0.startWatching();
        }
    }

    private void E() {
        while (this.t.a()) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
    }

    private void c(int i, int i2) {
        int i3 = this.e0;
        int[] iArr = this.d0;
        int length = iArr.length;
        if ((i3 << 1) >= length) {
            int[] iArr2 = new int[length << 1];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.d0 = iArr2;
        }
        int[] iArr3 = this.d0;
        iArr3[i3] = i;
        iArr3[i3 + 1] = i2;
        this.e0 = i3 + 2;
    }

    private void d(int i, int i2) throws IOException {
        MappedByteBuffer mappedByteBuffer = this.b0;
        mappedByteBuffer.position(i);
        mappedByteBuffer.limit(i2 + i);
        if (this.a0.size() != mappedByteBuffer.capacity()) {
            this.a0.truncate(mappedByteBuffer.capacity());
        }
        this.a0.position(i);
        while (mappedByteBuffer.hasRemaining()) {
            this.a0.write(mappedByteBuffer);
        }
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void g(int i) throws IOException {
        if (this.Y == null) {
            this.Y = new RandomAccessFile(this.W, "rw");
        }
        if (this.a0 == null) {
            this.a0 = this.Y.getChannel();
        }
        long j = i;
        if (this.a0.size() != j) {
            this.Y.setLength(j);
            this.a0.truncate(j);
        }
    }

    private boolean l() {
        int length = this.k.b.length;
        try {
            if (this.X == null) {
                if (!l.d(this.V)) {
                    return false;
                }
                this.X = new RandomAccessFile(this.V, "rw");
            }
            long j = length;
            if (this.X.length() != j) {
                this.X.setLength(j);
            }
            FileChannel fileChannel = this.Z;
            if (fileChannel == null) {
                this.Z = this.X.getChannel();
            } else if (fileChannel.size() != j) {
                this.Z.truncate(j);
            }
            MappedByteBuffer mappedByteBuffer = this.b0;
            if (mappedByteBuffer != null && mappedByteBuffer.capacity() == length) {
                return true;
            }
            MappedByteBuffer map = this.Z.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.b0 = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            return true;
        } catch (Exception e) {
            a(e);
            return false;
        }
    }

    private boolean p() {
        f fVar = this.k;
        fVar.c = 0;
        int iF = com.smartdigimkt.h8.a.f(fVar.b());
        long jC = this.k.c();
        this.h = jC;
        this.g = iF + 12;
        if (jC == this.k.a(12, iF)) {
            return a(this.k);
        }
        n();
        return true;
    }

    private void s() {
        MappedByteBuffer mappedByteBuffer = this.b0;
        if (mappedByteBuffer == null || this.g + 8 >= mappedByteBuffer.capacity()) {
            return;
        }
        this.f0 = this.b0.getLong(this.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8 A[Catch: all -> 0x009d, TryCatch #2 {all -> 0x009d, blocks: (B:19:0x0067, B:23:0x0077, B:28:0x008c, B:62:0x0163, B:31:0x00a0, B:35:0x00ac, B:37:0x00b9, B:38:0x00c6, B:40:0x00ca, B:43:0x00d1, B:46:0x00d8, B:47:0x00e7, B:49:0x00f0, B:52:0x0108, B:54:0x0118, B:56:0x0120, B:58:0x0145, B:60:0x014b, B:61:0x015b, B:51:0x00fb, B:22:0x0073, B:66:0x016b), top: B:77:0x0067, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015b A[Catch: all -> 0x009d, TryCatch #2 {all -> 0x009d, blocks: (B:19:0x0067, B:23:0x0077, B:28:0x008c, B:62:0x0163, B:31:0x00a0, B:35:0x00ac, B:37:0x00b9, B:38:0x00c6, B:40:0x00ca, B:43:0x00d1, B:46:0x00d8, B:47:0x00e7, B:49:0x00f0, B:52:0x0108, B:54:0x0118, B:56:0x0120, B:58:0x0145, B:60:0x014b, B:61:0x015b, B:51:0x00fb, B:22:0x0073, B:66:0x016b), top: B:77:0x0067, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void u() {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.h8.j.u():void");
    }

    private boolean v() {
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
                } else if (a(this.k)) {
                    n("recover from c file");
                    z = true;
                }
                d();
            }
            return z;
        } catch (Exception e) {
            a(e);
            return z;
        }
    }

    private void z() {
        this.i.clear();
        c();
        int iCapacity = this.b0.capacity();
        f fVar = this.k;
        if (fVar == null) {
            this.k = new f(iCapacity);
        } else if (fVar.b.length != iCapacity) {
            fVar.b = new byte[iCapacity];
        }
        this.b0.rewind();
        this.b0.get(this.k.b, 0, this.g);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(g gVar) {
        a(gVar.k);
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.u.execute(new a());
    }

    @Override // com.smartdigimkt.h8.a
    public void b(int i) {
        int length = this.k.b.length;
        int i2 = this.g + i + 8;
        if (i2 >= length) {
            byte[] bArr = new byte[b(length, i2)];
            System.arraycopy(this.k.b, 0, bArr, 0, this.g);
            this.k.b = bArr;
        }
    }

    @Override // com.smartdigimkt.h8.a
    public void k() {
        this.h ^= this.k.a(this.l, this.m);
        int i = this.m;
        if (i != 0) {
            c(this.l, i);
            this.m = 0;
        }
    }

    public String toString() {
        return "MPFastKV: path:" + this.b + " name:" + this.c;
    }

    public j(String str, String str2, com.smartdigimkt.i8.b[] bVarArr, com.smartdigimkt.i8.a aVar, boolean z) {
        super(str, str2, bVarArr, aVar);
        this.d0 = new int[16];
        this.e0 = 0;
        this.g0 = false;
        this.h0 = new i();
        this.j0 = new HashSet();
        this.k0 = new b(Looper.getMainLooper());
        this.V = new File(str, str2 + ".kva");
        this.W = new File(str, str2 + ".kvb");
        this.U = z;
        t();
    }

    private boolean a(f fVar) {
        int length = fVar.b.length;
        try {
            if (l.d(this.V) && l.d(this.W)) {
                if (this.Y == null) {
                    this.Y = new RandomAccessFile(this.W, "rw");
                }
                if (this.a0 == null) {
                    this.a0 = this.Y.getChannel();
                }
                FileLock fileLockLock = this.c0 == null ? this.a0.lock() : null;
                try {
                    l();
                    this.b0.put(fVar.b, 0, this.g);
                    s();
                    long j = length;
                    if (this.Y.length() != j) {
                        this.Y.setLength(j);
                    }
                    this.a0.truncate(j);
                    d(0, this.g);
                    this.a0.force(false);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    C();
                    return true;
                } catch (Throwable th) {
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    throw th;
                }
            }
            throw new Exception("open file failed");
        } catch (Exception e) {
            a(e);
            return false;
        }
    }

    private void m() throws IOException {
        File file;
        MappedByteBuffer map = this.b0;
        if (map == null || (file = this.V) == null) {
            return;
        }
        int length = (int) file.length();
        if (length <= 0) {
            c("invalid file length");
            return;
        }
        if (this.b0.capacity() != length) {
            long j = length;
            this.Z.truncate(j);
            map = this.Z.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            if (map == null) {
                return;
            }
            this.b0 = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
        }
        long j2 = length;
        if (this.a0.size() != j2) {
            this.a0.truncate(j2);
        }
        int iCapacity = map.capacity();
        int i = map.getInt(0);
        int iF = com.smartdigimkt.h8.a.f(i);
        boolean zD = com.smartdigimkt.h8.a.d(i);
        if (iF >= 0 && iF <= iCapacity) {
            long j3 = map.getLong(4);
            int i2 = iF + 12;
            long j4 = this.f0;
            if (i2 < map.capacity() - 8) {
                j4 = map.getLong(i2);
            }
            if (i2 == this.g && j3 == this.h && j4 == this.f0) {
                return;
            }
            this.g = i2;
            this.h = j3;
            this.f0 = j4;
            HashMap<String, b.AbstractC0772b> map2 = this.x.isEmpty() ? null : new HashMap<>(this.i);
            z();
            if (j3 != this.k.a(12, iF) || !a(zD)) {
                n();
                return;
            } else {
                if (map2 != null) {
                    a(map2);
                    return;
                }
                return;
            }
        }
        throw new IllegalStateException("Invalid file, dataSize:" + iF + ", capacity:" + iCapacity);
    }

    private void n() {
        i();
        try {
            l();
            this.b0.putInt(0, e(0));
            this.b0.putLong(4, 0L);
            s();
            if (l.d(this.W)) {
                g(com.smartdigimkt.h8.a.Q);
                d(0, 12);
                C();
            }
        } catch (Exception e) {
            a(e);
            this.g0 = true;
        }
        l.a(new File(this.b + this.c));
        p(null);
    }

    private void r() {
        try {
            if (l()) {
                this.b0.position(0);
                this.b0.put(this.k.b, 0, this.g);
            }
        } catch (Exception e) {
            a(e);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return D();
    }

    @Override // com.smartdigimkt.h8.a
    public void h() {
        super.h();
        this.f0 = 0L;
    }

    @Override // com.smartdigimkt.h8.a
    public void e() {
        if (this.c0 != null) {
            return;
        }
        if (this.a0 == null) {
            u();
            C();
        }
        FileChannel fileChannel = this.a0;
        if (fileChannel != null) {
            try {
                this.c0 = fileChannel.lock();
                try {
                    m();
                } finally {
                    this.k0.sendEmptyMessageDelayed(2, 3000L);
                }
            } catch (Exception e) {
                a(e);
            }
        }
    }

    @Override // com.smartdigimkt.h8.a
    public void q(String str) {
        this.n.add(str);
    }

    @Override // com.smartdigimkt.h8.a
    public void b() {
        if (this.v >= a() || this.w.size() >= 80) {
            c(0);
        }
    }

    private void a(HashMap<String, b.AbstractC0772b> map) {
        HashSet hashSet = new HashSet(this.i.keySet());
        HashSet hashSet2 = new HashSet(map.keySet());
        HashSet<String> hashSet3 = new HashSet(hashSet);
        hashSet3.retainAll(hashSet2);
        hashSet.removeAll(hashSet3);
        hashSet2.removeAll(hashSet3);
        this.j0.addAll(hashSet);
        this.j0.addAll(hashSet2);
        for (String str : hashSet3) {
            b.AbstractC0772b abstractC0772b = map.get(str);
            b.AbstractC0772b abstractC0772b2 = this.i.get(str);
            if (abstractC0772b != null && !abstractC0772b.a(abstractC0772b2)) {
                this.j0.add(str);
            }
        }
        if (this.j0.isEmpty()) {
            return;
        }
        w();
    }

    @Override // com.smartdigimkt.h8.a
    public void a(byte b2, int i) {
        this.h ^= a(1L, i);
        this.k.b[i] = b2;
        c(i, 1);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(int i, long j, int i2) {
        this.h = a(j, i2) ^ this.h;
        this.k.b(i2, i);
        c(i2, 4);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(long j, long j2, int i) {
        this.h = a(j2, i) ^ this.h;
        this.k.a(i, j);
        c(i, 8);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(int i, byte[] bArr) {
        super.a(i, bArr);
        c(i, bArr.length);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(byte b2, int i, int i2) {
        super.a(b2, i, i2);
        c(i, 1);
    }

    @Override // com.smartdigimkt.h8.a
    public void a(int i, int i2, int i3) {
        for (int i4 = 0; i4 < this.e0; i4 += 2) {
            int i5 = this.d0[i4];
            if (i5 < i) {
                i = i5;
            }
        }
        int[] iArr = this.d0;
        iArr[0] = i;
        iArr[1] = this.g - i;
        this.e0 = 2;
    }
}
