package com.smartdigimkt.m3;

import android.content.Context;
import android.content.IntentFilter;
import com.smartdigimkt.p6.c;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class l {
    private static volatile l e;
    private Context b;
    k d;
    private final String a = l.class.getSimpleName();
    private ConcurrentHashMap<String, com.smartdigimkt.w6.f> c = new ConcurrentHashMap<>();

    public static l a(Context context) {
        if (e == null) {
            synchronized (l.class) {
                try {
                    if (e == null) {
                        e = new l(context);
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public void b() {
        if (this.d != null) {
            com.smartdigimkt.t6.a.a(this.b).a(this.d);
            this.d = null;
        }
    }

    public void c(String str, String str2) {
        com.smartdigimkt.w6.f fVar = this.c.get(str);
        if (fVar != null) {
            com.smartdigimkt.v3.l lVar = new com.smartdigimkt.v3.l("", "", "");
            com.smartdigimkt.v3.b bVar = new com.smartdigimkt.v3.b();
            lVar.k = bVar;
            bVar.a = str2;
            f.a(18, fVar, lVar);
        }
    }

    public void d(String str, String str2) {
        com.smartdigimkt.w6.f fVar = this.c.get(str);
        if (fVar != null) {
            com.smartdigimkt.v3.l lVar = new com.smartdigimkt.v3.l("", "", "");
            com.smartdigimkt.v3.b bVar = new com.smartdigimkt.v3.b();
            lVar.k = bVar;
            bVar.a = str2;
            f.a(20, fVar, lVar);
        }
    }

    public void e(String str, String str2) {
        com.smartdigimkt.w6.f fVarRemove = this.c.remove(str);
        if (fVarRemove != null) {
            com.smartdigimkt.v3.l lVar = new com.smartdigimkt.v3.l("", "", "");
            com.smartdigimkt.v3.b bVar = new com.smartdigimkt.v3.b();
            lVar.k = bVar;
            bVar.a = str2;
            f.a(21, fVarRemove, lVar);
            a(fVarRemove, lVar);
        }
        if (this.c.size() == 0) {
            b();
        }
    }

    private l(Context context) {
        this.b = context;
    }

    public void b(String str, String str2) {
        com.smartdigimkt.w6.f fVar = this.c.get(str);
        if (fVar != null) {
            com.smartdigimkt.v3.l lVar = new com.smartdigimkt.v3.l("", "", "");
            com.smartdigimkt.v3.b bVar = new com.smartdigimkt.v3.b();
            lVar.k = bVar;
            bVar.a = str2;
            f.a(19, fVar, lVar);
        }
    }

    public void a() {
        if (this.b != null && this.d == null) {
            this.d = new k();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(c.C0835c.a);
            intentFilter.addAction(c.C0835c.b);
            intentFilter.addAction(c.C0835c.c);
            intentFilter.addAction(c.C0835c.d);
            intentFilter.addAction(c.C0835c.e);
            com.smartdigimkt.t6.a.a(this.b).a(this.d, intentFilter);
        }
    }

    public void a(String str, com.smartdigimkt.w6.f fVar) {
        this.c.put(str, fVar);
    }

    public void a(String str, String str2) {
        com.smartdigimkt.w6.f fVarRemove = this.c.remove(str);
        this.c.size();
        if (fVarRemove != null) {
            a(fVarRemove, new com.smartdigimkt.v3.l("", "", ""));
        }
        if (this.c.size() == 0) {
            b();
        }
    }

    public void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v3.l lVar) {
        if (fVar != null) {
            fVar.i();
        }
        if (fVar == null || fVar.i() == null) {
            return;
        }
        fVar.i().H1();
        if (fVar.i().H1() == 1) {
            if (lVar == null) {
                lVar = new com.smartdigimkt.v3.l("", "", "");
            }
            if (lVar.k == null) {
                lVar.k = new com.smartdigimkt.v3.b();
            }
            lVar.k.c = 1001;
            f.a(9, fVar, lVar);
        }
    }
}
