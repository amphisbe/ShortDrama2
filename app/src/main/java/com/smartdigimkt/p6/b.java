package com.smartdigimkt.p6;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class b {
    private static volatile b c;
    private com.smartdigimkt.u6.m a;
    ConcurrentHashMap<String, com.smartdigimkt.y6.d> b;

    public class a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ com.smartdigimkt.y6.b Y;

        public a(String str, com.smartdigimkt.y6.b bVar) {
            this.X = str;
            this.Y = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.a == null) {
                b.this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
            }
            b.this.a.a(this.X, this.Y);
            b.this.a(this.Y);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.p6.b$b, reason: collision with other inner class name */
    public class RunnableC0834b implements Runnable {
        final /* synthetic */ com.smartdigimkt.y6.b X;

        public RunnableC0834b(com.smartdigimkt.y6.b bVar) {
            this.X = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.a == null) {
                b.this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
            }
            b.this.a.a(this.X);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ String Z;
        final /* synthetic */ String e0;

        public c(String str, String str2, String str3, String str4) {
            this.X = str;
            this.Y = str2;
            this.Z = str3;
            this.e0 = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a.a(this.X, this.Y, this.Z, this.e0);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ Context X;
        final /* synthetic */ String Y;

        public d(Context context, String str) {
            this.X = context;
            this.Y = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.a == null) {
                b.this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(this.X.getApplicationContext()));
            }
            b.this.a.e(this.Y);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.a == null) {
                b.this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
            }
            b.this.a.c();
        }
    }

    public static b b() {
        if (c == null) {
            synchronized (b.class) {
                try {
                    if (c == null) {
                        c = new b();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void d(Context context, String str) {
    }

    private b() {
        if (com.smartdigimkt.m6.b.p().k() != null) {
            this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k()));
        }
        this.b = new ConcurrentHashMap<>(3);
    }

    public void c(Context context, String str) {
        com.smartdigimkt.l7.b.a().g(new d(context, str));
    }

    public com.smartdigimkt.y6.b a(String str, String str2) {
        com.smartdigimkt.y6.d dVarD = this.b.get(str);
        if (dVarD == null) {
            dVarD = this.a.d(str);
            this.b.put(str, dVarD);
        }
        return dVarD.a(str2);
    }

    public void b(com.smartdigimkt.y6.b bVar) {
        com.smartdigimkt.l7.b.a().g(new RunnableC0834b(bVar));
    }

    public void a(String str, com.smartdigimkt.y6.b bVar) {
        com.smartdigimkt.l7.b.a().g(new a(str, bVar));
    }

    public String b(Context context, String str) {
        if (this.a == null) {
            this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(context.getApplicationContext()));
        }
        return this.a.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.y6.b bVar) {
        if (bVar == null || TextUtils.isEmpty(bVar.B)) {
            return;
        }
        try {
            if (bVar.s == 67) {
                JSONObject jSONObject = bVar.V;
                if (jSONObject == null) {
                    jSONObject = new JSONObject(bVar.B);
                }
                com.smartdigimkt.w6.d dVarA = com.smartdigimkt.p6.e.a(bVar.e, jSONObject, bVar.B, bVar.s, true);
                if (dVarA == null) {
                    return;
                }
                com.smartdigimkt.q6.c.a(com.smartdigimkt.m6.b.p().k()).a(dVarA.L(), bVar.u);
                com.smartdigimkt.q6.b.a(com.smartdigimkt.m6.b.p().k()).a(dVarA.m(), bVar.u);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, String str, String str2, String str3, String str4) {
        if (this.a == null) {
            this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(context.getApplicationContext()));
        }
        com.smartdigimkt.l7.b.a().g(new c(str, str2, str3, str4));
    }

    public m a(Context context, String str) {
        if (this.a == null) {
            this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(context.getApplicationContext()));
        }
        return this.a.a(str);
    }

    public void a() {
        com.smartdigimkt.l7.b.a().g(new e());
    }

    public void a(Context context, String str, String str2) {
        if (this.a == null) {
            this.a = com.smartdigimkt.u6.m.a(com.smartdigimkt.u6.d.a(context.getApplicationContext()));
        }
        this.a.a(str, str2);
    }
}
