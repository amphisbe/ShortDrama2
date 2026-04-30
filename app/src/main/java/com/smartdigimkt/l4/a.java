package com.smartdigimkt.l4;

import com.smartdigimkt.n4.k;
import com.smartdigimkt.w3.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class a extends i {
    public final long j;
    private b k;
    private int[] l;

    public a(com.smartdigimkt.n4.h hVar, k kVar, m mVar, int i, Object obj, long j, long j2, long j3, long j4) {
        super(hVar, kVar, mVar, i, obj, j, j2, j4);
        this.j = j3;
    }

    public void a(b bVar) {
        this.k = bVar;
        this.l = bVar.a();
    }

    public final b g() {
        return this.k;
    }

    public final int a(int i) {
        return this.l[i];
    }
}
