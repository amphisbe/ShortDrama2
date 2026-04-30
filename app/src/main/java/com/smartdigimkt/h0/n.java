package com.smartdigimkt.h0;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class n {
    private static n c;
    private k a;
    private com.smartdigimkt.l0.b b;

    public static void a(Context context) {
        if (c == null) {
            n nVar = new n();
            c = nVar;
            nVar.a = new k(context.getApplicationContext());
            c.b = new com.smartdigimkt.l0.b(c(), 3);
        }
    }

    public static com.smartdigimkt.l0.b b() {
        n nVar = c;
        if (nVar != null) {
            com.smartdigimkt.l0.b bVar = nVar.b;
            if (bVar != null) {
                return bVar;
            }
            nVar.b = new com.smartdigimkt.l0.b(c(), 3);
            return c.b;
        }
        n nVar2 = new n();
        c = nVar2;
        if (nVar2.b == null) {
            nVar2.b = new com.smartdigimkt.l0.b(c(), 3);
        }
        return c.b;
    }

    public static k c() {
        n nVar = c;
        if (nVar != null) {
            k kVar = nVar.a;
            if (kVar != null) {
                return kVar;
            }
            nVar.a = new k(com.smartdigimkt.m6.b.p().k());
            return c.a;
        }
        n nVar2 = new n();
        c = nVar2;
        if (nVar2.a == null) {
            nVar2.a = new k(com.smartdigimkt.m6.b.p().k());
        }
        return c.a;
    }

    private n() {
    }

    public static void a(j jVar) {
        c().a(jVar);
    }

    public static void a() {
        com.smartdigimkt.l0.b bVar;
        n nVar = c;
        if (nVar == null || (bVar = nVar.b) == null) {
            return;
        }
        bVar.a();
        c.b = null;
    }
}
