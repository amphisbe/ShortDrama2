package com.smartdigimkt.y7;

import android.content.Context;
import com.smartdigimkt.y7.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e extends d {
    private static final int f = 5;
    private static final long g = 3600000;
    private volatile g e;

    @Override // com.smartdigimkt.y7.d, com.smartdigimkt.y7.h
    public com.smartdigimkt.x7.e a(com.smartdigimkt.x7.c cVar) {
        if (!c(cVar)) {
            return null;
        }
        if (this.e == null) {
            synchronized (this.c) {
                try {
                    if (this.e == null) {
                        this.e = new g(this.a, this.b, new g.a(5, 3600000L));
                    }
                } finally {
                }
            }
        }
        return this.e.a(cVar, super.a(cVar));
    }

    @Override // com.smartdigimkt.y7.d
    public String b(com.smartdigimkt.x7.c cVar) {
        return this.e != null ? this.e.e(cVar) : cVar.c();
    }

    @Override // com.smartdigimkt.y7.d
    public boolean c(com.smartdigimkt.x7.c cVar) {
        Context context = this.a;
        return context != null && cVar != null && com.smartdigimkt.n8.h.h(context) && "eu_traffic".equals(cVar.c());
    }

    public e(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.y7.h
    public void a(com.smartdigimkt.x7.e eVar, com.smartdigimkt.x7.c cVar) {
        if (c(cVar) && this.e != null) {
            this.e.a(eVar, cVar);
        }
    }
}
