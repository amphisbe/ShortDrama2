package com.smartdigimkt.i7;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.smartdigimkt.b8.p;
import com.smartdigimkt.d8.c;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c extends g<com.smartdigimkt.a7.b> {
    private static volatile c h;

    public class a implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ com.smartdigimkt.a7.a Y;
        final /* synthetic */ long Z;

        public a(int i, com.smartdigimkt.a7.a aVar, long j) {
            this.X = i;
            this.Y = aVar;
            this.Z = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.a7.b bVarB = c.this.b(this.X, this.Y, this.Z);
            if (bVarB == null) {
                return;
            }
            c cVar = c.this;
            c.super.a(bVarB, cVar.c(this.X, this.Y));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.smartdigimkt.a7.b b(int i, com.smartdigimkt.a7.a aVar, long j) {
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        com.smartdigimkt.a7.b bVar = new com.smartdigimkt.a7.b();
        bVar.a = i;
        bVar.b = aVar;
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        bVar.c = j;
        if (a(i, aVar, aVarB)) {
            return null;
        }
        return bVar;
    }

    private c(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(int i, com.smartdigimkt.a7.a aVar) {
        if (aVar.W() == 67 || i == 4 || i == 6) {
            return true;
        }
        if (aVar.W() == 0 || TextUtils.isEmpty(aVar.I())) {
            return false;
        }
        if (!TextUtils.isEmpty(aVar.y()) || !TextUtils.isEmpty(aVar.x())) {
            return true;
        }
        Map<String, String> mapA = com.smartdigimkt.k8.a.e().b().a(i);
        if (mapA != null) {
            if (mapA.containsKey("0")) {
                String str = mapA.get("0");
                if (!TextUtils.isEmpty(str) && str.contains(aVar.I())) {
                    return true;
                }
                return false;
            }
            if (mapA.containsKey(String.valueOf(aVar.W()))) {
                String str2 = mapA.get(String.valueOf(aVar.W()));
                if (!TextUtils.isEmpty(str2) && str2.contains(aVar.I())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static c a(Context context) {
        if (h == null) {
            synchronized (c.class) {
                try {
                    if (h == null) {
                        h = new c(context);
                    }
                } finally {
                }
            }
        }
        return h;
    }

    private void b(int i, com.smartdigimkt.a7.a aVar) {
        if (i == 4) {
            aVar.i0();
        } else if (i == 6) {
            aVar.h0();
        }
        b.b().a(i, aVar);
    }

    public void a(int i, com.smartdigimkt.a7.a aVar) {
        a(i, aVar, -1L);
    }

    public void a(int i, com.smartdigimkt.a7.a aVar, long j) throws Throwable {
        if (aVar != null && aVar.W() == 66) {
            synchronized (aVar) {
                try {
                    b(i, aVar);
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            }
            Handler handler = this.e;
            if (handler != null) {
                handler.post(new a(i, aVar, j));
            }
        }
    }

    private boolean a(int i, com.smartdigimkt.a7.a aVar, com.smartdigimkt.l8.a aVar2) {
        if (com.smartdigimkt.m6.b.p().C()) {
            return true;
        }
        String strG0 = aVar2.G0();
        if (!TextUtils.isEmpty(strG0)) {
            try {
                JSONArray jSONArray = new JSONArray(strG0);
                int length = jSONArray.length();
                String strValueOf = String.valueOf(aVar.W());
                for (int i2 = 0; i2 < length; i2++) {
                    if (TextUtils.equals(strValueOf, jSONArray.optString(i2))) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        Map<String, String> mapF0 = aVar2.F0();
        if (mapF0 != null && mapF0.containsKey(String.valueOf(i))) {
            String str = mapF0.get(String.valueOf(i));
            if (!TextUtils.isEmpty(str)) {
                String strI = aVar.I();
                if (TextUtils.isEmpty(strI) || str.contains(strI)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.smartdigimkt.i7.g
    public void a(List<com.smartdigimkt.a7.b> list) {
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null) {
            int iA0 = aVarB.A0();
            if (iA0 == 1) {
                com.smartdigimkt.d8.e eVar = new com.smartdigimkt.d8.e(list);
                eVar.a(1, aVarB.z0());
                eVar.a((c.a) null);
                return;
            } else {
                if (iA0 != 2) {
                    new p(this.d, aVarB.A0(), list).a(0, (com.smartdigimkt.w7.c) null);
                    return;
                }
                new p(this.d, aVarB.A0(), list).a(0, (com.smartdigimkt.w7.c) null);
                com.smartdigimkt.d8.e eVar2 = new com.smartdigimkt.d8.e(list);
                eVar2.a(2, aVarB.z0());
                eVar2.a((c.a) null);
                return;
            }
        }
        new p(this.d, 0, list).a(0, (com.smartdigimkt.w7.c) null);
    }
}
