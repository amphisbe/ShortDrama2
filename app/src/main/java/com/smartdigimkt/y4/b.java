package com.smartdigimkt.y4;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.y4.c;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class b extends c {
    private final String p;

    public View p() {
        com.smartdigimkt.a5.c cVar = this.k;
        if (cVar != null) {
            return cVar.a(this.c);
        }
        return null;
    }

    public b(Context context, c.g gVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.l8.f fVar) {
        super(context, gVar, aVar, fVar);
        this.p = getClass().getSimpleName();
    }

    @Override // com.smartdigimkt.y4.c
    public void c() {
        super.c();
        this.g = null;
    }
}
