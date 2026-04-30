package com.smartdigimkt.m3;

import com.smartdigimkt.r3.c;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class j {
    public static final String a = "j";
    private static volatile j b;

    public static j a() {
        if (b == null) {
            synchronized (j.class) {
                try {
                    if (b == null) {
                        b = new j();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private j() {
    }

    public FileInputStream b(int i, String str) {
        return com.smartdigimkt.d7.d.c().b(i, com.smartdigimkt.n8.l.b(str));
    }

    public boolean a(String str, InputStream inputStream) {
        return a(str, inputStream, 1);
    }

    public boolean a(String str, InputStream inputStream, int i) {
        if (str == null || inputStream == null) {
            return false;
        }
        return com.smartdigimkt.d7.d.c().a(i, com.smartdigimkt.n8.l.b(str), inputStream);
    }

    public void a(String str, List<com.smartdigimkt.z6.a> list, com.smartdigimkt.z6.c cVar) {
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            com.smartdigimkt.v6.a aVar = new com.smartdigimkt.v6.a();
            aVar.t = cVar;
            aVar.m = com.smartdigimkt.m6.b.p().j();
            a(str, true, list.get(i), aVar, null);
        }
    }

    public void a(String str, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, c.h hVar) {
        a(str, false, fVar, aVar, hVar);
    }

    public void a(String str, boolean z, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, c.h hVar) {
        new com.smartdigimkt.r3.c(str, z, fVar, aVar).a(hVar);
    }

    public boolean a(com.smartdigimkt.z6.a aVar, com.smartdigimkt.v6.a aVar2) {
        return com.smartdigimkt.r3.d.a(aVar, aVar2);
    }

    public boolean a(com.smartdigimkt.z6.a aVar, int i, com.smartdigimkt.w6.g gVar) {
        return com.smartdigimkt.r3.d.a(aVar, i, gVar);
    }

    public String a(int i, String str) {
        return com.smartdigimkt.d7.d.c().d(i, com.smartdigimkt.n8.l.b(str));
    }
}
