package com.smartdigimkt.s8;

import android.content.Context;
import com.smartdigimkt.l8.e;
import com.smartdigimkt.l8.f;
import com.smartdigimkt.q8.k;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b implements com.smartdigimkt.t8.a {
    private final Context a;
    private final SDMAdRequest b;
    private final int c;
    private final k d;
    private final String e;
    private final AtomicBoolean f = new AtomicBoolean(false);
    private String g;
    private boolean h;
    private com.smartdigimkt.t8.b i;
    private com.smartdigimkt.h7.b j;
    private boolean k;
    private e l;
    private f m;
    private com.smartdigimkt.v6.a n;
    private com.smartdigimkt.y4.d o;
    private com.smartdigimkt.y6.b p;
    private com.smartdigimkt.v7.a q;
    private d r;
    private com.smartdigimkt.a7.a s;
    private final int t;

    public d a() {
        return this.r;
    }

    public void b(boolean z) {
        this.h = z;
    }

    public SDMAdRequest c() {
        return this.b;
    }

    @Override // com.smartdigimkt.t8.a
    public void d(long j) {
        com.smartdigimkt.t8.b bVar = this.i;
        if (bVar != null) {
            bVar.d(j);
        }
    }

    public com.smartdigimkt.v6.a e() {
        return this.n;
    }

    public com.smartdigimkt.y6.b f() {
        return this.p;
    }

    public Context g() {
        return this.a;
    }

    public void a(com.smartdigimkt.v7.a aVar) {
        this.q = aVar;
        if (aVar != null) {
            aVar.a(this.s);
        }
    }

    @Override // com.smartdigimkt.t8.a
    public void b(long j) {
        com.smartdigimkt.t8.b bVar = this.i;
        if (bVar != null) {
            bVar.b(j);
        }
    }

    public void c(boolean z) {
        this.k = z;
    }

    @Override // com.smartdigimkt.t8.a
    public void e(long j) {
        com.smartdigimkt.t8.b bVar = this.i;
        if (bVar != null) {
            bVar.e(j);
        }
    }

    @Override // com.smartdigimkt.t8.a
    public void f(long j) {
        com.smartdigimkt.t8.b bVar = this.i;
        if (bVar != null) {
            bVar.f(j);
        }
    }

    @Override // com.smartdigimkt.t8.a
    public void g(long j) {
        com.smartdigimkt.t8.b bVar = this.i;
        if (bVar != null) {
            bVar.g(j);
        }
    }

    public com.smartdigimkt.v7.a h() {
        return this.q;
    }

    public int i() {
        return this.c;
    }

    public k j() {
        return this.d;
    }

    public int k() {
        return this.t;
    }

    public com.smartdigimkt.y4.d l() {
        return this.o;
    }

    public e m() {
        return this.l;
    }

    public String n() {
        return this.e;
    }

    public String o() {
        return this.g;
    }

    public com.smartdigimkt.t8.b p() {
        return this.i;
    }

    public f q() {
        return this.m;
    }

    public boolean r() {
        return this.f.get();
    }

    public boolean s() {
        return this.h;
    }

    public boolean t() {
        return this.k;
    }

    public b(Context context, String str, int i, int i2, SDMAdRequest sDMAdRequest, k kVar) {
        this.a = context.getApplicationContext();
        this.b = sDMAdRequest;
        this.t = i2;
        this.d = kVar;
        this.e = str;
        this.c = i;
    }

    @Override // com.smartdigimkt.t8.a
    public void c(long j) {
        com.smartdigimkt.t8.b bVar = this.i;
        if (bVar != null) {
            bVar.c(j);
        }
    }

    public com.smartdigimkt.a7.a d() {
        return this.s;
    }

    public void a(e eVar) {
        this.l = eVar;
    }

    public com.smartdigimkt.h7.b b() {
        return this.j;
    }

    public void a(f fVar) {
        this.m = fVar;
    }

    public void a(d dVar) {
        this.r = dVar;
    }

    public void a(com.smartdigimkt.v6.a aVar) {
        this.n = aVar;
    }

    public void a(com.smartdigimkt.y6.b bVar) {
        this.p = bVar;
    }

    public void a(com.smartdigimkt.t8.b bVar) {
        this.i = bVar;
    }

    @Override // com.smartdigimkt.t8.a
    public void a(long j) {
        com.smartdigimkt.t8.b bVar = this.i;
        if (bVar != null) {
            bVar.a(j);
        }
    }

    public void a(com.smartdigimkt.h7.b bVar) {
        this.j = bVar;
    }

    public void a(String str) {
        this.g = str;
    }

    public void a(boolean z) {
        this.f.set(z);
    }

    public void a(com.smartdigimkt.y4.d dVar) {
        this.o = dVar;
    }

    public void a(com.smartdigimkt.a7.a aVar) {
        this.s = aVar;
    }
}
