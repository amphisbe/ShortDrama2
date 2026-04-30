package com.smartdigimkt.i5;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.l8.e;
import com.smartdigimkt.v3.c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b {
    private static volatile b d;
    private Context a;
    private ConcurrentHashMap<String, c> c = new ConcurrentHashMap<>();
    private SimpleDateFormat b = new SimpleDateFormat("yyyyMMdd");

    public class a implements Runnable {
        final /* synthetic */ c X;

        public a(c cVar) {
            this.X = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.u3.a.a(b.this.a).a(this.X.f);
            com.smartdigimkt.u3.a.a(b.this.a).a(this.X);
        }
    }

    public static b a(Context context) {
        if (d == null) {
            synchronized (b.class) {
                try {
                    if (d == null) {
                        d = new b(context);
                    }
                } finally {
                }
            }
        }
        return d;
    }

    private b(Context context) {
        this.a = context.getApplicationContext();
    }

    public boolean b(com.smartdigimkt.z6.a aVar) {
        c cVarA = a(aVar);
        if (aVar.I0() == -1 || cVarA.d < aVar.I0()) {
            return false;
        }
        return true;
    }

    public boolean c(com.smartdigimkt.z6.a aVar) {
        if (System.currentTimeMillis() - a(aVar).e <= aVar.J0()) {
            return true;
        }
        return false;
    }

    public void d(com.smartdigimkt.z6.a aVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.b.format(new Date(jCurrentTimeMillis));
        c cVarA = a(aVar);
        if (cVarA.f.equals(str)) {
            cVarA.d++;
        } else {
            cVarA.d = 1;
            cVarA.f = str;
        }
        cVarA.e = jCurrentTimeMillis;
        com.smartdigimkt.l7.b.a().g(new a(cVarA));
    }

    public String a() {
        List<c> listD = com.smartdigimkt.u3.a.a(this.a).d(this.b.format(new Date(System.currentTimeMillis())));
        JSONArray jSONArray = new JSONArray();
        if (listD != null) {
            Iterator<c> it = listD.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a);
            }
        }
        return jSONArray.toString();
    }

    public boolean a(String str) {
        List<com.smartdigimkt.z6.a> listC;
        e eVarA = com.smartdigimkt.k8.c.a().a(str);
        if (eVarA != null && (listC = eVarA.C()) != null && listC.size() > 0) {
            Iterator<com.smartdigimkt.z6.a> it = listC.iterator();
            while (it.hasNext()) {
                if (!b(it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public c a(com.smartdigimkt.z6.a aVar) {
        String str = this.b.format(new Date(System.currentTimeMillis()));
        c cVarC = this.c.get(aVar.L());
        if (cVarC == null) {
            cVarC = com.smartdigimkt.u3.a.a(this.a).c(aVar.L());
            if (cVarC == null) {
                cVarC = new c();
                cVarC.a = aVar.L();
                cVarC.b = aVar.I0();
                cVarC.c = aVar.J0();
                cVarC.e = 0L;
                cVarC.d = 0;
                cVarC.f = str;
            }
            this.c.put(aVar.L(), cVarC);
        }
        if (!TextUtils.equals(str, cVarC.f)) {
            cVarC.f = str;
            cVarC.d = 0;
        }
        return cVarC;
    }
}
