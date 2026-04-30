package com.smartdigimkt.n4;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class r implements h {
    private final a0<? super r> b;
    private RandomAccessFile c;
    private Uri d;
    private long e;
    private boolean f;

    public r() {
        this(null);
    }

    @Override // com.smartdigimkt.n4.h
    public long a(k kVar) throws a {
        try {
            this.d = kVar.a;
            RandomAccessFile randomAccessFile = new RandomAccessFile(kVar.a.getPath(), "r");
            this.c = randomAccessFile;
            randomAccessFile.seek(kVar.d);
            long length = kVar.e;
            if (length == -1) {
                length = this.c.length() - kVar.d;
            }
            this.e = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.f = true;
            a0<? super r> a0Var = this.b;
            if (a0Var != null) {
                a0Var.a(this, kVar);
            }
            return this.e;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws a {
        this.d = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.c;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new a(e);
            }
        } finally {
            this.c = null;
            if (this.f) {
                this.f = false;
                a0<? super r> a0Var = this.b;
                if (a0Var != null) {
                    a0Var.a(this);
                }
            }
        }
    }

    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public r(a0<? super r> a0Var) {
        this.b = a0Var;
    }

    @Override // com.smartdigimkt.n4.h
    public Uri c() {
        return this.d;
    }

    @Override // com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.e;
        if (j == 0) {
            return -1;
        }
        try {
            int i3 = this.c.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.e -= (long) i3;
                a0<? super r> a0Var = this.b;
                if (a0Var != null) {
                    a0Var.a(this, i3);
                }
            }
            return i3;
        } catch (IOException e) {
            throw new a(e);
        }
    }
}
