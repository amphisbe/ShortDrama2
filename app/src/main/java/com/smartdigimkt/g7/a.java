package com.smartdigimkt.g7;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.text.TextUtils;
import com.smartdigimkt.d7.d;
import com.smartdigimkt.n8.l;
import com.smartdigimkt.p6.p;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a extends com.smartdigimkt.f7.b {
    final String i;
    public com.smartdigimkt.g7.b j;
    public List<b> k;
    public c l;
    private final int m;
    private final int n;
    private int o;
    private int p;
    private long q;
    private String r;
    private boolean s;
    private final long t;
    private long u;
    private MediaMetadataRetriever v;
    private Object w;
    int x;

    /* JADX INFO: renamed from: com.smartdigimkt.g7.a$a, reason: collision with other inner class name */
    public class C0762a {
        long a;
        long b;
        long c;
        int d;

        public C0762a(long j, long j2, long j3, int i) {
            this.a = j;
            this.b = j2;
            this.c = j3;
            this.d = i;
        }

        public long a() {
            return this.c;
        }

        public int b() {
            return this.d;
        }

        public long c() {
            return this.a;
        }

        public long d() {
            return this.b;
        }
    }

    public static abstract class b {
        public abstract void a(C0762a c0762a);

        public abstract void a(String str, String str2);

        public abstract boolean a(int i, long j, long j2);
    }

    public static abstract class c {
        public abstract void a(long j, long j2, long j3, long j4, long j5);

        public abstract void a(String str, String str2, long j, long j2, long j3, long j4);
    }

    private void b(int i) {
        this.o = i;
    }

    private synchronized void c(String str, String str2) {
        try {
            b(0);
            Iterator<b> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(str, str2);
            }
            l();
            c cVar = this.l;
            if (cVar != null) {
                cVar.a(str, str2, this.h, this.d, this.e, this.g);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void l() {
        this.k.clear();
    }

    @Override // com.smartdigimkt.f7.b
    public void a(String str, String str2) {
    }

    @Override // com.smartdigimkt.f7.b
    public void d() {
        b(0);
    }

    @Override // com.smartdigimkt.f7.b
    public Map<String, String> e() {
        return null;
    }

    public void k() {
        this.s = false;
        b(0);
    }

    private synchronized void b(int i, long j) {
        try {
            if (this.x != i) {
                this.x = i;
            }
            p.c().a(this.b, this.r, this.h, j, i, false);
            Iterator<b> it = this.k.iterator();
            if (this.h > 512000 || i == 100) {
                boolean z = false;
                while (it.hasNext()) {
                    if (it.next().a(i, j, this.h)) {
                        z = i != 100;
                        it.remove();
                    }
                }
                if (z) {
                    p.c().a(this.b, this.r, this.h, j, i);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean h() {
        int i = this.p;
        if (i != 100) {
            return this.o == 0 && i < 100;
        }
        b(i, this.q);
        a(this.p, this.q);
        return false;
    }

    private void o() {
        long j;
        if (this.u > 0 && this.v == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            this.v = mediaMetadataRetriever;
            int i = this.j.a;
            try {
                mediaMetadataRetriever.setDataSource(this.r);
                j = Long.parseLong(this.v.extractMetadata(9));
                if (j > 0) {
                    try {
                        int i2 = (int) (((this.u + 500) * 100) / j);
                        i = i2 > 100 ? 100 : i2;
                        com.smartdigimkt.g7.b bVar = this.j;
                        if (bVar.a < i) {
                            bVar.a = i;
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                j = -1;
            }
            try {
                this.v.release();
            } catch (Throwable unused3) {
            }
            int i3 = i;
            a(new C0762a(this.u, j, System.currentTimeMillis() - jCurrentTimeMillis, i3));
            int i4 = this.j.a;
        }
    }

    public void a(com.smartdigimkt.g7.b bVar) {
        synchronized (this.w) {
            try {
                int i = bVar.a;
                int i2 = bVar.c;
                long j = bVar.d;
                com.smartdigimkt.g7.b bVar2 = this.j;
                if (bVar2.a < i) {
                    bVar2.a = i;
                }
                if (j > this.u) {
                    this.u = j;
                }
                if (Build.VERSION.SDK_INT <= 24) {
                    bVar2.c = 1;
                } else if (bVar2.c != 1) {
                    bVar2.c = i2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int i() {
        return this.o;
    }

    public a(String str) {
        super(str);
        this.i = a.class.getSimpleName();
        this.m = 0;
        this.n = 1;
        this.t = 512000L;
        this.w = new Object();
        this.x = -1;
        this.k = new ArrayList();
        this.j = new com.smartdigimkt.g7.b();
        this.p = 0;
        this.q = 0L;
        this.s = false;
        this.u = 0L;
        b(0);
    }

    private void j() {
        String strB = d.c().b(4);
        if (TextUtils.isEmpty(strB)) {
            c("", "without saveDirectory");
            return;
        }
        File file = new File(strB);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.r = d.c().d(4, l.b(this.b));
        File file2 = new File(this.r);
        if (file2.exists()) {
            this.q = file2.length();
        }
    }

    public void m() {
        h();
        this.s = true;
        if (h()) {
            j();
            b(1);
            f();
        }
    }

    public void n() {
        h();
        if (h()) {
            j();
            b(1);
            f();
        }
    }

    @Override // com.smartdigimkt.f7.b
    public void b(String str, String str2) {
        c(str, str2);
    }

    public synchronized void a(b bVar) {
        if (!this.k.contains(bVar)) {
            this.k.add(bVar);
        }
    }

    public void a(c cVar) {
        this.l = cVar;
    }

    private boolean a(int i) {
        synchronized (this.w) {
            try {
                if (this.s) {
                    return true;
                }
                if (this.h < 512000) {
                    return true;
                }
                com.smartdigimkt.g7.b bVar = this.j;
                int i2 = bVar.c;
                if (i2 == 2 && i >= bVar.a) {
                    return false;
                }
                if (i2 == 1) {
                    return true;
                }
                List<b> list = this.k;
                return list == null || list.size() != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i, long j) {
        if (i == 100) {
            p.c().a(this.b, this.r, this.h, j, i, true);
            c cVar = this.l;
            if (cVar != null) {
                cVar.a(this.h, this.d, this.f, this.e, this.g);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v14 */
    @Override // com.smartdigimkt.f7.b
    public boolean a(InputStream inputStream) {
        ?? r6;
        double d;
        FileOutputStream fileOutputStream;
        boolean z = false;
        if (!TextUtils.isEmpty(this.r)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                long j = this.q;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                try {
                    if (i > 0) {
                        long jSkip = inputStream.skip(j);
                        fileOutputStream = new FileOutputStream(this.r, true);
                        long j2 = this.q;
                        d = 100.0d;
                        int i2 = (int) (((j2 * 1.0d) / this.h) * 100.0d);
                        this.p = i2;
                        if (j2 == jSkip) {
                            b(i2, j2);
                        } else {
                            throw new Exception("countinu download video fail with skip error");
                        }
                    } else {
                        d = 100.0d;
                        fileOutputStream = new FileOutputStream(this.r);
                        this.p = 0;
                    }
                    fileOutputStream2 = fileOutputStream;
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i3 = inputStream.read(bArr);
                        if (i3 == -1 || !a(this.p)) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i3);
                        long j3 = this.q + ((long) i3);
                        this.q = j3;
                        int i4 = (int) (((j3 * 1.0d) / this.h) * d);
                        this.p = i4;
                        if (i4 >= 5) {
                            o();
                        }
                        b(this.p, this.q);
                    }
                    fileOutputStream2.close();
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable unused) {
                    }
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    r6 = i;
                    try {
                        th.printStackTrace();
                        if (r6 != 0) {
                            try {
                                r6.close();
                            } catch (Throwable unused2) {
                            }
                        }
                    } catch (Throwable th2) {
                        if (r6 != 0) {
                            try {
                                r6.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r6 = fileOutputStream2;
            }
        }
        a(this.p, this.q);
        return z;
    }

    @Override // com.smartdigimkt.f7.b
    public void a(com.smartdigimkt.l7.d dVar) {
        com.smartdigimkt.l7.b.a().a(dVar, 4);
    }

    private synchronized void a(C0762a c0762a) {
        c0762a.d();
        c0762a.b();
        Iterator<b> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().a(c0762a);
        }
    }
}
