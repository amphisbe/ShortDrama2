package com.smartdigimkt.l4;

import com.smartdigimkt.n4.k;
import com.smartdigimkt.w3.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class i extends c {
    public final long i;

    public i(com.smartdigimkt.n4.h hVar, k kVar, m mVar, int i, Object obj, long j, long j2, long j3) {
        super(hVar, kVar, 1, mVar, i, obj, j, j2);
        com.smartdigimkt.p4.a.a(mVar);
        this.i = j3;
    }

    public abstract boolean f();

    public long e() {
        long j = this.i;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }
}
