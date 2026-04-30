package com.smartdigimkt.a1;

import com.smartdigimkt.c3.i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class f implements i.c {
    private static final String d = "f";
    private com.smartdigimkt.b1.b a;
    private String b;
    private com.smartdigimkt.x.d c;

    @Override // com.smartdigimkt.c3.i.b
    public void a(String str, String str2, boolean z) {
        com.smartdigimkt.b1.b bVar = this.a;
        if (bVar != null) {
            bVar.a(this.b, 3, str, true, this.c);
        }
    }

    @Override // com.smartdigimkt.c3.i.b
    public void b(String str, String str2) {
        com.smartdigimkt.b1.b bVar = this.a;
        if (bVar != null) {
            bVar.a(this.b, 3, str, false, this.c);
        }
    }

    public f(com.smartdigimkt.b1.b bVar, String str, com.smartdigimkt.x.d dVar) {
        this.a = bVar;
        this.b = str;
        this.c = dVar;
    }
}
