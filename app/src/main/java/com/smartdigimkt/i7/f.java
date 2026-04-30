package com.smartdigimkt.i7;

import android.content.Context;
import com.smartdigimkt.d8.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class f extends g<com.smartdigimkt.a7.c> {
    private static volatile f h;

    public static f a(Context context) {
        if (h == null) {
            synchronized (f.class) {
                try {
                    if (h == null) {
                        h = new f(context);
                    }
                } finally {
                }
            }
        }
        return h;
    }

    private f(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.i7.g
    public void a(List<com.smartdigimkt.a7.c> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<com.smartdigimkt.a7.c> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a().toString());
        }
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null) {
            if (aVarB.A0() != 1) {
                com.smartdigimkt.b8.c cVar = new com.smartdigimkt.b8.c(this.d, aVarB.A0(), arrayList);
                cVar.a(true);
                cVar.a(0, (com.smartdigimkt.w7.c) null);
                return;
            } else {
                com.smartdigimkt.d8.a aVar = new com.smartdigimkt.d8.a(arrayList);
                aVar.a(1, aVarB.z0());
                aVar.a(true);
                aVar.a((c.a) null);
                return;
            }
        }
        com.smartdigimkt.b8.c cVar2 = new com.smartdigimkt.b8.c(this.d, 0, arrayList);
        cVar2.a(true);
        cVar2.a(0, (com.smartdigimkt.w7.c) null);
    }
}
