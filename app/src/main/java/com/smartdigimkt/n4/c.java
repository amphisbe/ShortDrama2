package com.smartdigimkt.n4;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class c implements h {
    private final AssetManager b;
    private final a0<? super c> c;
    private Uri d;
    private InputStream e;
    private long f;
    private boolean g;

    public c(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.n4.h
    public long a(k kVar) throws a {
        try {
            Uri uri = kVar.a;
            this.d = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.b.open(path, 1);
            this.e = inputStreamOpen;
            if (inputStreamOpen.skip(kVar.d) < kVar.d) {
                throw new EOFException();
            }
            long j = kVar.e;
            if (j != -1) {
                this.f = j;
            } else {
                long jAvailable = this.e.available();
                this.f = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f = -1L;
                }
            }
            this.g = true;
            a0<? super c> a0Var = this.c;
            if (a0Var != null) {
                a0Var.a(this, kVar);
            }
            return this.f;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws a {
        this.d = null;
        try {
            try {
                InputStream inputStream = this.e;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new a(e);
            }
        } finally {
            this.e = null;
            if (this.g) {
                this.g = false;
                a0<? super c> a0Var = this.c;
                if (a0Var != null) {
                    a0Var.a(this);
                }
            }
        }
    }

    public static final class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public c(Context context, a0<? super c> a0Var) {
        this.b = context.getAssets();
        this.c = a0Var;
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
        long j = this.f;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new a(e);
            }
        }
        int i3 = this.e.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.f == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j2 = this.f;
        if (j2 != -1) {
            this.f = j2 - ((long) i3);
        }
        a0<? super c> a0Var = this.c;
        if (a0Var != null) {
            a0Var.a(this, i3);
        }
        return i3;
    }
}
