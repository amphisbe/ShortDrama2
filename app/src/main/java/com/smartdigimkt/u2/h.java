package com.smartdigimkt.u2;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class h extends k {
    @Override // com.smartdigimkt.u2.k, com.smartdigimkt.u2.f, com.smartdigimkt.t2.a
    public void a(int i, Object obj) {
        if (i == 100) {
            j();
            h();
            i();
            b(2);
        } else if (i == 109) {
            a(2);
        } else if (i == 122) {
            g();
        } else if (i != 129) {
            String str = "";
            if (i == 118) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                a(3, str);
            } else if (i == 119) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                a(4, str);
            }
        } else {
            com.smartdigimkt.x.d dVar = this.X;
            if (dVar != null && dVar.B1() == 2) {
                j();
                h();
                i();
                b(1);
            }
        }
        super.a(i, obj);
    }

    public h(com.smartdigimkt.x.d dVar, com.smartdigimkt.c3.c cVar, com.smartdigimkt.d3.c cVar2, String str, String str2, com.smartdigimkt.t2.a aVar, int i, boolean z) {
        super(dVar, cVar, cVar2, str, str2, aVar, i, z);
    }
}
