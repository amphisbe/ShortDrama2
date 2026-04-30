package com.smartdigimkt.j8;

import com.smartdigimkt.h8.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class c {
    private static volatile boolean a;

    public static class a implements com.smartdigimkt.i8.c {
        @Override // com.smartdigimkt.i8.c
        public void a(String str, String str2) {
        }

        @Override // com.smartdigimkt.i8.c
        public void a(String str, Exception exc) {
            exc.getMessage();
        }

        @Override // com.smartdigimkt.i8.c
        public void b(String str, Exception exc) {
            exc.getMessage();
        }
    }

    private static void a() {
        if (a) {
            return;
        }
        a = true;
        h.a(com.smartdigimkt.l7.b.a().b());
        h.a(new a());
    }

    public static com.smartdigimkt.g8.a b(com.smartdigimkt.g8.d dVar) {
        if (dVar != null) {
            return new d(dVar);
        }
        return null;
    }

    public static e c(com.smartdigimkt.g8.d dVar) {
        if (dVar != null) {
            return new e(dVar);
        }
        return null;
    }

    public static b a(com.smartdigimkt.g8.d dVar) {
        if (dVar == null) {
            return null;
        }
        a();
        return new b(dVar);
    }
}
