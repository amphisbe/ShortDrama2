package com.smartdigimkt.n4;

import android.net.Uri;
import com.smartdigimkt.n4.t;
import com.smartdigimkt.p4.f0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class v<T> implements t.c {
    public final k a;
    public final int b;
    private final h c;
    private final a<? extends T> d;
    private volatile T e;
    private volatile long f;

    public interface a<T> {
        T a(Uri uri, InputStream inputStream) throws IOException;
    }

    public v(h hVar, Uri uri, int i, a<? extends T> aVar) {
        this(hVar, new k(uri, 3), i, aVar);
    }

    public static <T> T a(h hVar, a<? extends T> aVar, Uri uri) throws IOException {
        v vVar = new v(hVar, uri, 0, aVar);
        vVar.a();
        return (T) vVar.d();
    }

    @Override // com.smartdigimkt.n4.t.c
    public final void b() {
    }

    public v(h hVar, k kVar, int i, a<? extends T> aVar) {
        this.c = hVar;
        this.a = kVar;
        this.b = i;
        this.d = aVar;
    }

    public long c() {
        return this.f;
    }

    public final T d() {
        return this.e;
    }

    @Override // com.smartdigimkt.n4.t.c
    public final void a() throws IOException {
        j jVar = new j(this.c, this.a);
        try {
            jVar.c();
            this.e = this.d.a(this.c.c(), jVar);
        } finally {
            this.f = jVar.a();
            f0.a((Closeable) jVar);
        }
    }
}
