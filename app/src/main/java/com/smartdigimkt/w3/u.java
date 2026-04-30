package com.smartdigimkt.w3;

import androidx.annotation.Nullable;
import com.smartdigimkt.j4.f0;
import com.smartdigimkt.j4.s;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class u {
    public final e0 a;

    @Nullable
    public final Object b;
    public final s.a c;
    public final long d;
    public final long e;
    public final int f;
    public final boolean g;
    public final f0 h;
    public final com.smartdigimkt.m4.i i;
    public volatile long j;
    public volatile long k;

    public u(e0 e0Var, long j, f0 f0Var, com.smartdigimkt.m4.i iVar) {
        this(e0Var, null, new s.a(0), j, -9223372036854775807L, 1, false, f0Var, iVar);
    }

    public u a(s.a aVar, long j, long j2) {
        return new u(this.a, this.b, aVar, j, aVar.a() ? j2 : -9223372036854775807L, this.f, this.g, this.h, this.i);
    }

    public u(e0 e0Var, @Nullable Object obj, s.a aVar, long j, long j2, int i, boolean z, f0 f0Var, com.smartdigimkt.m4.i iVar) {
        this.a = e0Var;
        this.b = obj;
        this.c = aVar;
        this.d = j;
        this.e = j2;
        this.j = j;
        this.k = j;
        this.f = i;
        this.g = z;
        this.h = f0Var;
        this.i = iVar;
    }

    public u b(int i) {
        u uVar = new u(this.a, this.b, this.c, this.d, this.e, i, this.g, this.h, this.i);
        a(this, uVar);
        return uVar;
    }

    public u a(int i) {
        u uVar = new u(this.a, this.b, this.c.a(i), this.d, this.e, this.f, this.g, this.h, this.i);
        a(this, uVar);
        return uVar;
    }

    public u a(e0 e0Var, Object obj) {
        u uVar = new u(e0Var, obj, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        a(this, uVar);
        return uVar;
    }

    public u a(boolean z) {
        u uVar = new u(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i);
        a(this, uVar);
        return uVar;
    }

    public u a(f0 f0Var, com.smartdigimkt.m4.i iVar) {
        u uVar = new u(this.a, this.b, this.c, this.d, this.e, this.f, this.g, f0Var, iVar);
        a(this, uVar);
        return uVar;
    }

    private static void a(u uVar, u uVar2) {
        uVar2.j = uVar.j;
        uVar2.k = uVar.k;
    }
}
