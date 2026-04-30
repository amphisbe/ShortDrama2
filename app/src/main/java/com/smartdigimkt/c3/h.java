package com.smartdigimkt.c3;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class h {
    private com.smartdigimkt.s0.c a;

    public static h a() {
        return b.a;
    }

    public static class b {
        public static h a = new h();

        private b() {
        }
    }

    private h() {
        b();
    }

    public void a(com.smartdigimkt.s0.a aVar) {
        com.smartdigimkt.s0.c cVar = this.a;
        if (cVar != null) {
            cVar.b(aVar);
        }
    }

    private void b() {
        if (com.smartdigimkt.u.a.f().d() != null) {
            this.a = new com.smartdigimkt.s0.c(com.smartdigimkt.u.a.f().d());
        }
    }
}
