package com.smartdigimkt.o4;

import com.smartdigimkt.o4.a;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.x;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class b implements com.smartdigimkt.n4.g {
    public static final int l = 20480;
    private final com.smartdigimkt.o4.a a;
    private final long b;
    private final int c;
    private final boolean d;
    private com.smartdigimkt.n4.k e;
    private File f;
    private OutputStream g;
    private FileOutputStream h;
    private long i;
    private long j;
    private x k;

    public b(com.smartdigimkt.o4.a aVar, long j) {
        this(aVar, j, 20480, true);
    }

    @Override // com.smartdigimkt.n4.g
    public void a(com.smartdigimkt.n4.k kVar) throws a {
        if (kVar.e == -1 && !kVar.a(2)) {
            this.e = null;
            return;
        }
        this.e = kVar;
        this.j = 0L;
        try {
            b();
        } catch (IOException e) {
            throw new a(e);
        }
    }

    public static class a extends a.C0827a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public b(com.smartdigimkt.o4.a aVar, long j, boolean z) {
        this(aVar, j, 20480, z);
    }

    private void b() throws IOException {
        long j = this.e.e;
        long jMin = j == -1 ? this.b : Math.min(j - this.j, this.b);
        com.smartdigimkt.o4.a aVar = this.a;
        com.smartdigimkt.n4.k kVar = this.e;
        this.f = aVar.a(kVar.f, this.j + kVar.c, jMin);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f);
        this.h = fileOutputStream;
        if (this.c > 0) {
            x xVar = this.k;
            if (xVar == null) {
                this.k = new x(this.h, this.c);
            } else {
                xVar.a(fileOutputStream);
            }
            this.g = this.k;
        } else {
            this.g = fileOutputStream;
        }
        this.i = 0L;
    }

    @Override // com.smartdigimkt.n4.g
    public void close() throws a {
        if (this.e == null) {
            return;
        }
        try {
            a();
        } catch (IOException e) {
            throw new a(e);
        }
    }

    public b(com.smartdigimkt.o4.a aVar, long j, int i) {
        this(aVar, j, i, true);
    }

    public b(com.smartdigimkt.o4.a aVar, long j, int i, boolean z) {
        this.a = (com.smartdigimkt.o4.a) com.smartdigimkt.p4.a.a(aVar);
        this.b = j;
        this.c = i;
        this.d = z;
    }

    @Override // com.smartdigimkt.n4.g
    public void a(byte[] bArr, int i, int i2) throws a {
        if (this.e == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.i == this.b) {
                    a();
                    b();
                }
                int iMin = (int) Math.min(i2 - i3, this.b - this.i);
                this.g.write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.i += j;
                this.j += j;
            } catch (IOException e) {
                throw new a(e);
            }
        }
    }

    private void a() throws IOException {
        OutputStream outputStream = this.g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            if (this.d) {
                this.h.getFD().sync();
            }
            f0.a(this.g);
            this.g = null;
            File file = this.f;
            this.f = null;
            this.a.a(file);
        } catch (Throwable th) {
            f0.a(this.g);
            this.g = null;
            File file2 = this.f;
            this.f = null;
            file2.delete();
            throw th;
        }
    }
}
