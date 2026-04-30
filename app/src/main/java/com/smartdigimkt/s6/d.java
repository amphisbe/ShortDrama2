package com.smartdigimkt.s6;

import android.content.Context;
import com.smartdigimkt.n8.p;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class d {
    private static volatile d f;
    Context c;
    int d;
    private final String a = d.class.getSimpleName();
    final int b = -100;
    private ConcurrentHashMap<Integer, Boolean> e = new ConcurrentHashMap<>(5);

    public static d a(Context context) {
        if (f == null) {
            synchronized (d.class) {
                try {
                    if (f == null) {
                        f = new d(context);
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public int b() {
        return this.d;
    }

    public boolean c() {
        return p.a(this.c, "sdm_sdk", "EU_INFO", -100) == 1;
    }

    private d(Context context) {
        this.d = 2;
        if (context != null) {
            this.c = context.getApplicationContext();
        }
        this.d = p.a(this.c, "sdm_sdk", "UPLOAD_DATA_LEVEL", 2);
    }

    public boolean d() {
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null && !aVarB.M0()) {
            if (this.d == 2) {
                if (aVarB.O() != 0) {
                    return false;
                }
                return true;
            }
            if (aVarB.R() == 1) {
                if (aVarB.Q() != 0) {
                    return false;
                }
                return true;
            }
            if (this.d != 0 && aVarB.O() != 0) {
                return false;
            }
            return true;
        }
        if (this.d == 1) {
            return false;
        }
        return true;
    }

    public void a(int i) {
        this.d = i;
        p.b(this.c, "sdm_sdk", "UPLOAD_DATA_LEVEL", i);
    }

    public boolean a() {
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB == null || aVarB.M0()) {
            return this.d != 1;
        }
        if (aVarB.O() == 0) {
            return true;
        }
        int iQ = this.d;
        if (aVarB.R() == 1) {
            iQ = aVarB.Q();
        }
        return iQ == 0;
    }
}
