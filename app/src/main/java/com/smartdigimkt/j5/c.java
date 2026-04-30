package com.smartdigimkt.j5;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.b8.f;
import com.smartdigimkt.n8.l;
import com.smartdigimkt.n8.p;
import com.smartdigimkt.sdk.api.AdError;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class c {
    private static volatile c u;
    private volatile String f;
    private volatile String g;
    private volatile String h;
    private volatile String i;
    private File k;
    private final String a = c.class.getSimpleName();
    private final String b = com.smartdigimkt.n8.b.a("aHR0cHM6Ly9kMnExeTd0aXIyODF4Ni5jbG91ZGZyb250Lm5ldC9vbXNkay9vbXNka192MS41LjIuanM=");
    private final String c = com.smartdigimkt.n8.b.a("aHR0cHM6Ly9kMnExeTd0aXIyODF4Ni5jbG91ZGZyb250Lm5ldC9vbXNkay9vbXNka193ZWJ2aWV3X2luamVjdGlvbl9jb250ZW50LnR4dA==");
    private final String d = "omsdk_sdk_js.txt";
    private final String e = "omsdk_webview_injection_content.txt";
    private final String j = "sdm_omsdk/";
    boolean l = false;
    boolean m = false;
    final String n = "omsdk_sdk_js_url";
    final String o = "omsdk_webview_injection_content_url";
    private final Object p = new Object();
    private String q = "";
    private String r = "";
    private String s = "";
    private String t = "";

    public class a implements Runnable {
        final /* synthetic */ Context X;

        public a(Context context) {
            this.X = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f(this.X);
            c.this.g(this.X);
            c cVar = c.this;
            cVar.g = cVar.a("omsdk_sdk_js.txt");
            c cVar2 = c.this;
            cVar2.i = cVar2.a("omsdk_webview_injection_content.txt");
        }
    }

    public class b implements com.smartdigimkt.w7.c {
        final /* synthetic */ Context a;

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            String string = obj != null ? obj.toString() : "";
            String unused = c.this.a;
            String unused2 = c.this.f;
            string.length();
            if (!TextUtils.isEmpty(string)) {
                c cVar = c.this;
                cVar.a(this.a, cVar.f);
                c.this.g = string;
                c.this.a(string, "omsdk_sdk_js.txt");
            }
            c.this.l = false;
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
        }

        public b(Context context) {
            this.a = context;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            c cVar = c.this;
            cVar.r = cVar.f;
            c cVar2 = c.this;
            cVar2.l = false;
            com.smartdigimkt.i7.d.a(1, cVar2.f, adError != null ? adError.getErrorInfo() : "");
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            c.this.l = false;
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.j5.c$c, reason: collision with other inner class name */
    public class C0782c implements com.smartdigimkt.w7.c {
        final /* synthetic */ Context a;

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            String string = obj != null ? obj.toString() : "";
            String unused = c.this.a;
            String unused2 = c.this.h;
            string.length();
            if (!TextUtils.isEmpty(string)) {
                c cVar = c.this;
                cVar.b(this.a, cVar.h);
                c.this.i = string;
                c.this.a(string, "omsdk_webview_injection_content.txt");
            }
            c.this.m = false;
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
        }

        public C0782c(Context context) {
            this.a = context;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            c cVar = c.this;
            cVar.t = cVar.h;
            c cVar2 = c.this;
            cVar2.m = false;
            com.smartdigimkt.i7.d.a(2, cVar2.h, adError != null ? adError.getErrorInfo() : "");
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            c.this.m = false;
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;

        public d(String str, String str2) {
            this.X = str;
            this.Y = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this.p) {
                try {
                    if (!c.this.k.exists()) {
                        c.this.k.mkdirs();
                    }
                    File file = new File(c.this.k, this.X);
                    if (file.exists()) {
                        file.delete();
                    }
                    l.a(this.Y.getBytes(), file);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g(Context context) {
        if (context == null) {
            try {
                context = com.smartdigimkt.m6.b.p().k();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.s = p.a(context, "sdm_sdk", "omsdk_webview_injection_content_url", "");
    }

    public boolean f() {
        return com.smartdigimkt.k8.a.e().b().b0() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f(Context context) {
        if (context == null) {
            try {
                context = com.smartdigimkt.m6.b.p().k();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.q = p.a(context, "sdm_sdk", "omsdk_sdk_js_url", "");
    }

    public void c(Context context) {
        try {
            this.k = new File(com.smartdigimkt.m6.b.p().k().getFilesDir().getAbsoluteFile().getAbsolutePath() + "/sdm_omsdk/");
        } catch (Throwable unused) {
        }
        com.smartdigimkt.l7.b.a().g(new a(context));
    }

    public boolean d(Context context) {
        boolean zF;
        String strA0;
        if (this.l) {
            return false;
        }
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null && !aVarB.M0()) {
            zF = f();
        } else {
            zF = !com.smartdigimkt.m6.b.p().y();
        }
        if (!zF) {
            return false;
        }
        if (aVarB != null && !aVarB.M0()) {
            strA0 = aVarB.a0();
        } else {
            strA0 = "";
        }
        if (TextUtils.isEmpty(strA0)) {
            strA0 = this.b;
        }
        if (TextUtils.isEmpty(strA0) || TextUtils.equals(this.r, strA0)) {
            return false;
        }
        String strB = b();
        if (!TextUtils.isEmpty(strB) && TextUtils.equals(strB, strA0)) {
            if (TextUtils.isEmpty(this.g)) {
                this.g = a("omsdk_sdk_js.txt");
            }
            return false;
        }
        this.f = strA0;
        return true;
    }

    public boolean e(Context context) {
        boolean zF;
        String strC0;
        if (this.m) {
            return false;
        }
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null && !aVarB.M0()) {
            zF = f();
        } else {
            zF = !com.smartdigimkt.m6.b.p().y();
        }
        if (!zF) {
            return false;
        }
        if (aVarB != null && !aVarB.M0()) {
            strC0 = aVarB.c0();
        } else {
            strC0 = "";
        }
        if (TextUtils.isEmpty(strC0)) {
            strC0 = this.c;
        }
        if (TextUtils.isEmpty(strC0) || TextUtils.equals(this.t, strC0)) {
            return false;
        }
        String strC = c();
        if (!TextUtils.isEmpty(strC) && TextUtils.equals(strC, strC0)) {
            if (TextUtils.isEmpty(this.i)) {
                this.i = a("omsdk_webview_injection_content.txt");
            }
            return false;
        }
        this.h = strC0;
        return true;
    }

    private synchronized String c() {
        return this.s;
    }

    public void b(Context context) {
        if (e(context)) {
            this.m = true;
            try {
                new f(this.h).a(1, (com.smartdigimkt.w7.c) new C0782c(context));
            } catch (Throwable unused) {
                this.m = false;
            }
        }
    }

    public static c a() {
        if (u == null) {
            synchronized (c.class) {
                try {
                    if (u == null) {
                        u = new c();
                    }
                } finally {
                }
            }
        }
        return u;
    }

    private synchronized String b() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(Context context, String str) {
        this.s = str;
        p.b(context, "sdm_sdk", "omsdk_webview_injection_content_url", str);
    }

    public void a(Context context) {
        if (d(context)) {
            this.l = true;
            try {
                new f(this.f).a(1, (com.smartdigimkt.w7.c) new b(context));
            } catch (Throwable unused) {
                this.l = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized String a(String str) {
        String strD;
        synchronized (this.p) {
            strD = "";
            try {
                File file = new File(this.k, str);
                if (file.exists() && file.canRead()) {
                    strD = l.d(file);
                }
            } catch (Throwable unused) {
            }
        }
        return strD;
    }

    public String d() {
        if (!f()) {
            return "";
        }
        return this.g;
    }

    public String e() {
        if (!f()) {
            return "";
        }
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        com.smartdigimkt.l7.b.a().g(new d(str2, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Context context, String str) {
        this.q = str;
        p.b(context, "sdm_sdk", "omsdk_sdk_js_url", str);
    }
}
