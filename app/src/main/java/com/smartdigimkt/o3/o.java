package com.smartdigimkt.o3;

import com.smartdigimkt.o3.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class o extends a {
    @Override // com.smartdigimkt.o3.a, com.smartdigimkt.o3.m
    public n a() {
        b bVar = this.f;
        if (bVar != null) {
            bVar.clickStartUI();
            this.f.clickCallback();
        }
        if (!com.smartdigimkt.q3.d.a(this.c, this.d)) {
            return n.a(false, "WXMiniClickAction execute fail");
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.b();
        }
        b bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.clickEndUI();
        }
        return n.a(true, "WXMiniClickAction execute success");
    }

    public o(a.C0825a c0825a) {
        super(c0825a);
    }
}
