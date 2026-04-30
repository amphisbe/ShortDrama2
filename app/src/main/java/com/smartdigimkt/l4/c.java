package com.smartdigimkt.l4;

import androidx.annotation.Nullable;
import com.smartdigimkt.n4.k;
import com.smartdigimkt.n4.t;
import com.smartdigimkt.w3.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class c implements t.c {
    public final k a;
    public final int b;
    public final m c;
    public final int d;

    @Nullable
    public final Object e;
    public final long f;
    public final long g;
    protected final com.smartdigimkt.n4.h h;

    public abstract long c();

    public final long d() {
        return this.g - this.f;
    }

    public c(com.smartdigimkt.n4.h hVar, k kVar, int i, m mVar, int i2, @Nullable Object obj, long j, long j2) {
        this.h = (com.smartdigimkt.n4.h) com.smartdigimkt.p4.a.a(hVar);
        this.a = (k) com.smartdigimkt.p4.a.a(kVar);
        this.b = i;
        this.c = mVar;
        this.d = i2;
        this.e = obj;
        this.f = j;
        this.g = j2;
    }
}
