package com.smartdigimkt.h0;

import android.content.Context;
import android.os.Process;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i {
    private static final String d = "i";
    private com.smartdigimkt.m0.a a;
    private h b;
    private c c;

    public i(Context context, SSLSocketFactory sSLSocketFactory, c cVar) {
        this.a = new com.smartdigimkt.m0.b(sSLSocketFactory, null);
        this.b = new com.smartdigimkt.n0.a(this.a, cVar);
        this.c = cVar;
    }

    private void a(j jVar) {
        try {
            this.c.c(jVar);
            if (jVar.p()) {
                jVar.a("network-discard-cancelled");
                this.c.b(jVar);
                this.c.a(jVar);
            } else {
                this.c.d(jVar);
                this.c.a((j<?>) jVar, jVar.a(this.b.a(jVar)));
            }
        } catch (com.smartdigimkt.i0.a e) {
            this.c.a((j<?>) jVar, jVar.b(e));
        } catch (Exception e2) {
            e2.getMessage();
            this.c.a((j<?>) jVar, new com.smartdigimkt.i0.a(4, null));
        }
    }

    public void b(j jVar) {
        Process.setThreadPriority(10);
        a(jVar);
    }

    public i(Context context, SSLSocketFactory sSLSocketFactory, c cVar, com.smartdigimkt.m0.a aVar) {
        if (aVar == null) {
            this.a = new com.smartdigimkt.m0.b(sSLSocketFactory, null);
        } else {
            this.a = aVar;
        }
        this.b = new com.smartdigimkt.n0.a(this.a, cVar);
        this.c = cVar;
    }
}
