package com.smartdigimkt.n4;

import com.smartdigimkt.n4.s;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class q extends s.b {
    private final String b;
    private final a0<? super h> c;
    private final int d;
    private final int e;
    private final boolean f;

    public q(String str) {
        this(str, null);
    }

    public q(String str, a0<? super h> a0Var) {
        this(str, a0Var, 8000, 8000, false);
    }

    @Override // com.smartdigimkt.n4.s.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p a(s.g gVar) {
        return new p(this.b, null, this.c, this.d, this.e, this.f, gVar);
    }

    public q(String str, a0<? super h> a0Var, int i, int i2, boolean z) {
        this.b = str;
        this.c = a0Var;
        this.d = i;
        this.e = i2;
        this.f = z;
    }
}
