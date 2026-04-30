package com.smartdigimkt.p0;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.f1.l;
import com.smartdigimkt.h0.e;
import com.smartdigimkt.h0.j;
import com.smartdigimkt.h0.m;
import com.smartdigimkt.h0.n;
import com.smartdigimkt.l0.c;
import com.smartdigimkt.l0.d;
import com.smartdigimkt.l0.g;
import com.smartdigimkt.v0.s;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a {
    private static final String b = "a";
    protected Context a;

    public void a(String str, b bVar) {
        if (bVar != null) {
            bVar.a("open", com.smartdigimkt.b0.a.C2);
            bVar.a("band_width", com.smartdigimkt.h0.a.c().b() + "");
            String str2 = bVar.a().get("unit_id");
            if (str2 != null) {
                String strA = l.a().a(str2, str);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                bVar.a("ch_info", strA);
            }
        }
    }

    public void b(int i, String str, b bVar, e eVar) {
        b(i, str, bVar, new com.smartdigimkt.h0.b(), eVar);
    }

    private void b(int i, String str, b bVar, m mVar, e eVar) {
        j gVar;
        if (bVar == null) {
            try {
                bVar = new b();
            } catch (Exception e) {
                e.getMessage();
            }
        }
        a(str, bVar);
        if (i == 0) {
            gVar = new g(1, str, bVar.toString(), eVar);
            gVar.a("Content-Type", "application/x-www-form-urlencoded");
        } else if (i == 1) {
            gVar = new d(1, str, bVar.toString(), eVar);
            gVar.a("Content-Type", "application/x-www-form-urlencoded");
        } else if (i != 2) {
            gVar = null;
        } else {
            gVar = new c(1, str, bVar.toString(), eVar);
            gVar.a("Content-Type", "application/x-www-form-urlencoded");
        }
        if (gVar != null) {
            gVar.a(mVar);
            n.a(gVar);
        }
    }

    public a(Context context) {
        if (context == null) {
            this.a = com.smartdigimkt.u.a.f().d();
        } else {
            this.a = context.getApplicationContext();
        }
    }

    public void c(int i, String str, b bVar, e eVar) {
        String str2 = bVar.a().get("sign");
        if (str2 == null) {
            str2 = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        bVar.a("ts", jCurrentTimeMillis + "");
        bVar.a("st", s.a(str2 + jCurrentTimeMillis));
        b(i, str, bVar, new com.smartdigimkt.h0.b(), eVar);
    }

    public void a(int i, String str, b bVar, e eVar) {
        a(i, str, bVar, new com.smartdigimkt.h0.b(), eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r7, java.lang.String r8, com.smartdigimkt.p0.b r9, com.smartdigimkt.h0.m r10, com.smartdigimkt.h0.e r11) {
        /*
            r6 = this;
            if (r9 != 0) goto Lb
            com.smartdigimkt.p0.b r0 = new com.smartdigimkt.p0.b     // Catch: java.lang.Exception -> L9
            r0.<init>()     // Catch: java.lang.Exception -> L9
            r9 = r0
            goto Lb
        L9:
            r0 = move-exception
            goto L50
        Lb:
            r6.a(r8, r9)     // Catch: java.lang.Exception -> L9
            java.util.Map r0 = r9.a()     // Catch: java.lang.Exception -> L9
            java.lang.String r1 = "sign"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L9
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L9
            java.lang.String r1 = ""
            if (r0 != 0) goto L1f
            r0 = r1
        L1f:
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9
            java.lang.String r4 = "ts"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9
            r5.<init>()     // Catch: java.lang.Exception -> L9
            r5.append(r2)     // Catch: java.lang.Exception -> L9
            r5.append(r1)     // Catch: java.lang.Exception -> L9
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L9
            r9.a(r4, r1)     // Catch: java.lang.Exception -> L9
            java.lang.String r1 = "st"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9
            r4.<init>()     // Catch: java.lang.Exception -> L9
            r4.append(r0)     // Catch: java.lang.Exception -> L9
            r4.append(r2)     // Catch: java.lang.Exception -> L9
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L9
            java.lang.String r0 = com.smartdigimkt.v0.s.a(r0)     // Catch: java.lang.Exception -> L9
            r9.a(r1, r0)     // Catch: java.lang.Exception -> L9
            goto L53
        L50:
            r0.getMessage()
        L53:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r8 = "?"
            r0.append(r8)
            java.lang.String r8 = r9.toString()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r9 = 0
            r0 = 0
            if (r7 == 0) goto L83
            r1 = 1
            if (r7 == r1) goto L7d
            r1 = 2
            if (r7 == r1) goto L76
            goto L89
        L76:
            com.smartdigimkt.l0.c r7 = new com.smartdigimkt.l0.c
            r7.<init>(r9, r8, r0, r11)
        L7b:
            r0 = r7
            goto L89
        L7d:
            com.smartdigimkt.l0.d r7 = new com.smartdigimkt.l0.d
            r7.<init>(r9, r8, r0, r11)
            goto L7b
        L83:
            com.smartdigimkt.l0.g r7 = new com.smartdigimkt.l0.g
            r7.<init>(r9, r8, r0, r11)
            goto L7b
        L89:
            if (r0 == 0) goto L91
            r0.a(r10)
            com.smartdigimkt.h0.n.a(r0)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.p0.a.a(int, java.lang.String, com.smartdigimkt.p0.b, com.smartdigimkt.h0.m, com.smartdigimkt.h0.e):void");
    }

    public static void a(File file, String str, e eVar) {
        n.b().a(file, str, (e<Void>) eVar);
    }
}
