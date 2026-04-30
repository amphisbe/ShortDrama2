package com.smartdigimkt.o4;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.smartdigimkt.n4.r;
import com.smartdigimkt.n4.z;
import com.smartdigimkt.o4.a;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class c implements com.smartdigimkt.n4.h {
    private static final int A = -1;
    public static final int B = 0;
    public static final int C = 1;
    private static final long D = 102400;
    public static final long w = 2097152;
    public static final int x = 1;
    public static final int y = 2;
    public static final int z = 4;
    private final com.smartdigimkt.o4.a b;
    private final com.smartdigimkt.n4.h c;
    private final com.smartdigimkt.n4.h d;
    private final com.smartdigimkt.n4.h e;

    @Nullable
    private final b f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private com.smartdigimkt.n4.h j;
    private boolean k;
    private Uri l;
    private Uri m;
    private int n;
    private String o;
    private long p;
    private long q;
    private e r;
    private boolean s;
    private boolean t;
    private long u;
    private long v;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public interface b {
        void a(int i);

        void a(long j, long j2);
    }

    /* JADX INFO: renamed from: com.smartdigimkt.o4.c$c, reason: collision with other inner class name */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0828c {
    }

    public c(com.smartdigimkt.o4.a aVar, com.smartdigimkt.n4.h hVar) {
        this(aVar, hVar, 0, 2097152L);
    }

    private static boolean b(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof com.smartdigimkt.n4.i) && ((com.smartdigimkt.n4.i) cause).a == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.smartdigimkt.n4.h
    public long a(com.smartdigimkt.n4.k kVar) throws IOException {
        try {
            String strA = f.a(kVar);
            this.o = strA;
            Uri uri = kVar.a;
            this.l = uri;
            this.m = a(this.b, strA, uri);
            this.n = kVar.g;
            this.p = kVar.d;
            int iB = b(kVar);
            boolean z2 = iB != -1;
            this.t = z2;
            if (z2) {
                a(iB);
            }
            long j = kVar.e;
            if (j != -1 || this.t) {
                this.q = j;
            } else {
                long jB = this.b.b(this.o);
                this.q = jB;
                if (jB != -1) {
                    long j2 = jB - kVar.d;
                    this.q = j2;
                    if (j2 <= 0) {
                        throw new com.smartdigimkt.n4.i(0);
                    }
                }
            }
            a(false);
            return this.q;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws IOException {
        this.l = null;
        this.m = null;
        i();
        try {
            d();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    public c(com.smartdigimkt.o4.a aVar, com.smartdigimkt.n4.h hVar, int i) {
        this(aVar, hVar, i, 2097152L);
    }

    private void d() throws IOException {
        com.smartdigimkt.n4.h hVar = this.j;
        if (hVar == null) {
            return;
        }
        try {
            hVar.close();
        } finally {
            this.j = null;
            this.k = false;
            e eVar = this.r;
            if (eVar != null) {
                this.b.b(eVar);
                this.r = null;
            }
        }
    }

    private boolean e() {
        return this.j == this.e;
    }

    private boolean f() {
        return this.j == this.c;
    }

    private boolean h() {
        return this.j == this.d;
    }

    private void i() {
        b bVar = this.f;
        if (bVar == null || this.u <= 0) {
            return;
        }
        bVar.a(this.b.a(), this.u);
        this.u = 0L;
    }

    private void j() throws IOException {
        this.q = 0L;
        if (h()) {
            this.b.a(this.o, this.p);
        }
    }

    @Override // com.smartdigimkt.n4.h
    public Uri c() {
        return this.m;
    }

    public c(com.smartdigimkt.o4.a aVar, com.smartdigimkt.n4.h hVar, int i, long j) {
        this(aVar, hVar, new r(), new com.smartdigimkt.o4.b(aVar, j), i, null);
    }

    private boolean g() {
        return !f();
    }

    public c(com.smartdigimkt.o4.a aVar, com.smartdigimkt.n4.h hVar, com.smartdigimkt.n4.h hVar2, com.smartdigimkt.n4.g gVar, int i, @Nullable b bVar) {
        this.b = aVar;
        this.c = hVar2;
        this.g = (i & 1) != 0;
        this.h = (i & 2) != 0;
        this.i = (i & 4) != 0;
        this.e = hVar;
        if (gVar != null) {
            this.d = new z(hVar, gVar);
        } else {
            this.d = null;
        }
        this.f = bVar;
    }

    private int b(com.smartdigimkt.n4.k kVar) {
        if (this.h && this.s) {
            return 0;
        }
        return (this.i && kVar.e == -1) ? 1 : -1;
    }

    @Override // com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.q == 0) {
            return -1;
        }
        try {
            if (this.p >= this.v) {
                a(true);
            }
            int iA = this.j.a(bArr, i, i2);
            if (iA != -1) {
                if (f()) {
                    this.u += (long) iA;
                }
                long j = iA;
                this.p += j;
                long j2 = this.q;
                if (j2 != -1) {
                    this.q = j2 - j;
                    return iA;
                }
            } else {
                if (this.k) {
                    j();
                    return iA;
                }
                long j3 = this.q;
                if (j3 <= 0) {
                    if (j3 == -1) {
                    }
                }
                d();
                a(false);
                return a(bArr, i, i2);
            }
            return iA;
        } catch (IOException e) {
            if (this.k && b(e)) {
                j();
                return -1;
            }
            a(e);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(boolean r17) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.o4.c.a(boolean):void");
    }

    private static Uri a(com.smartdigimkt.o4.a aVar, String str, Uri uri) {
        Uri uriB = j.b(aVar.a(str));
        return uriB == null ? uri : uriB;
    }

    private void a(IOException iOException) {
        if (f() || (iOException instanceof a.C0827a)) {
            this.s = true;
        }
    }

    private void a(int i) {
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(i);
        }
    }
}
