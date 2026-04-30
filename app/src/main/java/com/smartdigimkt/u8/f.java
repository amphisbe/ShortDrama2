package com.smartdigimkt.u8;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class f extends com.smartdigimkt.s8.c {

    public class a implements com.smartdigimkt.h7.b {
        final /* synthetic */ com.smartdigimkt.s8.b X;

        @Override // com.smartdigimkt.h7.b
        public boolean a() {
            return false;
        }

        public a(com.smartdigimkt.s8.b bVar) {
            this.X = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.e));
            f.this.d(this.X);
        }
    }

    @Override // com.smartdigimkt.s8.c
    public boolean b(com.smartdigimkt.s8.b bVar) {
        com.smartdigimkt.t8.b bVarP;
        long J;
        if (!bVar.t() && (bVarP = bVar.p()) != null) {
            long jE = bVarP.e() - bVarP.g();
            if (jE <= 0) {
                jE = 0;
            }
            com.smartdigimkt.l8.e eVarM = bVar.m();
            if (eVarM != null) {
                J = eVarM.J();
            } else {
                J = 60000;
            }
            a aVar = new a(bVar);
            com.smartdigimkt.h7.e.b().a(aVar, J - jE);
            bVar.a(aVar);
        }
        return true;
    }
}
