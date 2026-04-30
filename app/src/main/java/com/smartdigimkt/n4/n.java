package com.smartdigimkt.n4;

import android.content.Context;
import android.net.Uri;
import com.smartdigimkt.p4.f0;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class n implements h {
    private static final String l = "DefaultDataSource";
    private static final String m = "asset";
    private static final String n = "content";
    private static final String o = "rtmp";
    private static final String p = "rawresource";
    private final Context b;
    private final a0<? super h> c;
    private final h d;
    private h e;
    private h f;
    private h g;
    private h h;
    private h i;
    private h j;
    private h k;

    public n(Context context, a0<? super h> a0Var, String str, boolean z) {
        this(context, a0Var, str, 8000, 8000, z);
    }

    @Override // com.smartdigimkt.n4.h
    public long a(k kVar) throws IOException {
        com.smartdigimkt.p4.a.b(this.k == null);
        String scheme = kVar.a.getScheme();
        if (f0.b(kVar.a)) {
            if (kVar.a.getPath().startsWith("/android_asset/")) {
                this.k = d();
            } else {
                this.k = g();
            }
        } else if (m.equals(scheme)) {
            this.k = d();
        } else if ("content".equals(scheme)) {
            this.k = e();
        } else if (o.equals(scheme)) {
            this.k = i();
        } else if ("data".equals(scheme)) {
            this.k = f();
        } else if ("rawresource".equals(scheme)) {
            this.k = h();
        } else {
            this.k = this.d;
        }
        return this.k.a(kVar);
    }

    public n(Context context, a0<? super h> a0Var, String str, int i, int i2, boolean z) {
        this(context, a0Var, new p(str, null, a0Var, i, i2, z, null));
    }

    private h d() {
        if (this.f == null) {
            this.f = new c(this.b, this.c);
        }
        return this.f;
    }

    private h e() {
        if (this.g == null) {
            this.g = new e(this.b, this.c);
        }
        return this.g;
    }

    private h f() {
        if (this.i == null) {
            this.i = new f();
        }
        return this.i;
    }

    private h g() {
        if (this.e == null) {
            this.e = new r(this.c);
        }
        return this.e;
    }

    private h h() {
        if (this.j == null) {
            this.j = new y(this.b, this.c);
        }
        return this.j;
    }

    private h i() {
        h hVar = this.h;
        if (hVar == null && hVar == null) {
            this.h = this.d;
        }
        return this.h;
    }

    @Override // com.smartdigimkt.n4.h
    public Uri c() {
        h hVar = this.k;
        if (hVar == null) {
            return null;
        }
        return hVar.c();
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws IOException {
        h hVar = this.k;
        if (hVar != null) {
            try {
                hVar.close();
            } finally {
                this.k = null;
            }
        }
    }

    public n(Context context, a0<? super h> a0Var, h hVar) {
        this.b = context.getApplicationContext();
        this.c = a0Var;
        this.d = (h) com.smartdigimkt.p4.a.a(hVar);
    }

    @Override // com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) throws IOException {
        return this.k.a(bArr, i, i2);
    }
}
