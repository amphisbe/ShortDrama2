package com.smartdigimkt.r6;

import android.content.Context;
import com.smartdigimkt.u6.j;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class c extends d {
    private boolean h;

    public c(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }

    @Override // com.smartdigimkt.r6.e
    public int a() {
        return 2;
    }

    public c(Context context, String str, String str2, long j, boolean z) {
        this(context, str, str2, j);
        this.h = z;
    }

    @Override // com.smartdigimkt.r6.e
    public b c() {
        boolean z;
        boolean zB = this.h;
        if (System.currentTimeMillis() - this.d > h.e().i()) {
            zB = com.smartdigimkt.n8.h.b(this.b, this.a);
            j.a(com.smartdigimkt.u6.d.a(this.b)).a(this.c, zB, this.a);
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        return new b(this.a, this.c, z2, z2 ? System.currentTimeMillis() : this.d, zB);
    }
}
