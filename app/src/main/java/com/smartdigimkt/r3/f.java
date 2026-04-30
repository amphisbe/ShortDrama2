package com.smartdigimkt.r3;

import com.smartdigimkt.m3.j;
import com.smartdigimkt.v3.i;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
class f extends com.smartdigimkt.f7.b {
    private String i;
    private boolean j;
    private String k;
    private int l;
    private com.smartdigimkt.w6.f m;

    @Override // com.smartdigimkt.f7.b
    public void a(String str, String str2) {
    }

    @Override // com.smartdigimkt.f7.b
    public Map<String, String> e() {
        return null;
    }

    @Override // com.smartdigimkt.f7.b
    public boolean a(InputStream inputStream) {
        return j.a().a(this.b, inputStream);
    }

    public f(String str, boolean z, com.smartdigimkt.w6.f fVar, String str2) {
        super(str2);
        this.m = fVar;
        this.i = str;
        this.j = z;
        this.k = fVar.L();
        this.l = fVar.O();
    }

    @Override // com.smartdigimkt.f7.b
    public void a(com.smartdigimkt.l7.d dVar) {
        if (this.j) {
            com.smartdigimkt.l7.b.a().a(dVar, 5);
        } else {
            com.smartdigimkt.l7.b.a().a(dVar, 4);
        }
    }

    @Override // com.smartdigimkt.f7.b
    public void b(String str, String str2) {
        e.a().a(this.b, i.a(str, str2));
    }

    @Override // com.smartdigimkt.f7.b
    public void d() {
        e.a().a(this.b, 100);
    }
}
