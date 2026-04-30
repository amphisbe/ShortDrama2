package com.smartdigimkt.o3;

import android.text.TextUtils;
import com.smartdigimkt.o3.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class g extends a {
    @Override // com.smartdigimkt.o3.a, com.smartdigimkt.o3.m
    public n a() {
        com.smartdigimkt.w6.f fVar = this.c;
        String strT = fVar != null ? fVar.t() : "";
        if (TextUtils.isEmpty(strT)) {
            return n.a(false, "FastUrlClickAction execute fail with empty url");
        }
        b bVar = this.f;
        if (bVar != null) {
            bVar.clickStartUI();
            this.f.clickCallback();
        }
        if (!com.smartdigimkt.q3.d.b(this.b, strT, this.c, this.d)) {
            com.smartdigimkt.i7.d.a(this.d, this.c, strT, "0", 3, 0);
            return n.a(false, "FastUrlClickAction execute fail");
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.b();
        }
        b bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.clickEndUI();
        }
        com.smartdigimkt.i7.d.a(this.d, this.c, strT, "1", 3, 0);
        return n.a(true, "FastUrlClickAction execute success");
    }

    public g(a.C0825a c0825a) {
        super(c0825a);
    }
}
