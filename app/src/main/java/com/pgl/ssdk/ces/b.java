package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.pgl.ssdk.a0;
import com.pgl.ssdk.b0;
import com.pgl.ssdk.c0;
import com.pgl.ssdk.d0;
import com.pgl.ssdk.e0;
import com.pgl.ssdk.f;
import com.pgl.ssdk.f0;
import com.pgl.ssdk.f1;
import com.pgl.ssdk.g0;
import com.pgl.ssdk.h0;
import com.pgl.ssdk.j0;
import com.pgl.ssdk.k0;
import com.pgl.ssdk.l0;
import com.pgl.ssdk.n0;
import com.pgl.ssdk.o0;
import com.pgl.ssdk.r0;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.w0;
import com.pgl.ssdk.x;
import com.pgl.ssdk.x0;
import com.pgl.ssdk.y;
import com.pgl.ssdk.y0;
import com.pgl.ssdk.z;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class b {
    private static volatile b a = null;
    private static boolean b = false;
    private static Map<String, Object> c = null;
    private static int d = 1;
    private static w0.a e;
    public Context g;
    private String h;
    private int i;
    private String j;
    private String n;
    public boolean f = false;
    private String k = null;
    private String l = null;
    private boolean m = false;
    private boolean o = false;
    public int p = 2;
    public boolean q = true;

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    public class RunnableC0683b implements Runnable {
        public RunnableC0683b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.a(b.this.g).a();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.b(b.this.g);
        }
    }

    public static b a(Context context, String str, int i, int i2, String str2) {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        if (context == null) {
                            context = b0.a().getApplicationContext();
                        }
                        if (context == null) {
                            d = 4;
                            return null;
                        }
                        a(i);
                        w0.a aVarB = w0.b(context, "nms");
                        if (aVarB != null) {
                            d = aVarB.a;
                            e = aVarB;
                            return null;
                        }
                        b bVar = new b(context, str);
                        a = bVar;
                        bVar.i = i2;
                        a.j = str2;
                        a.b(context);
                        a.d(a(context));
                        z.c(context);
                        d = 0;
                        r0.b(new a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private void b(Context context) {
        if (context == null || b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.h);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.i));
            StringBuilder sb = new StringBuilder();
            sb.append(b0.h(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb.toString());
            com.pgl.ssdk.ces.a.meta(152, null, b0.i(context));
            com.pgl.ssdk.ces.a.meta(153, null, b0.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, b0.f(context));
            com.pgl.ssdk.ces.a.meta(107, null, b0.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, b0.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, b0.d());
            com.pgl.ssdk.ces.a.meta(110, null, b0.c());
            com.pgl.ssdk.ces.a.meta(115, null, this.j);
            b = true;
        } catch (Throwable unused) {
        }
    }

    public static String c() {
        if (h() != null) {
            return h().h;
        }
        return null;
    }

    public static String d() {
        if (h() != null) {
            return h().k;
        }
        return null;
    }

    public void l() {
        this.o = true;
        f1.a(this.g, this.h);
        a("Start", (Map<String, Object>) null);
    }

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            z.b(z.b());
        }
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.n = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public static int g() {
        return d;
    }

    public static b h() {
        return a;
    }

    public static w0.a i() {
        return e;
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.l)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.l = str;
            f1.b();
        }
    }

    public long e() {
        return z.a(this.g);
    }

    private b(Context context, String str) {
        this.g = context;
        this.h = str;
    }

    public static String f() {
        b bVarH = h();
        if (bVarH != null && bVarH.m && !TextUtils.isEmpty(bVarH.l)) {
            return bVarH.l;
        }
        return null;
    }

    public String j() {
        return z.c();
    }

    public String k() {
        return f1.a();
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            this.k = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
            f1.b();
        }
    }

    public void b() {
        r0.b(new d());
    }

    private static String a(Context context) {
        String strA = x0.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        x0.b(context, "iid", string);
        return string;
    }

    public static void a(int i) {
        n0.a(i);
    }

    public void a(String str, String str2, String str3, String str4) {
        b(str2);
        c(str4);
        try {
            l();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.g, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j = "Start".equals(str) ? 10000L : 0L;
            Handler handlerB = r0.b();
            if (handlerB != null) {
                handlerB.postDelayed(new o0(this.g, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, new Object[]{str, map}), j);
                if (this.q && "Start".equals(str)) {
                    handlerB.postDelayed(new RunnableC0683b(), j * 2);
                }
            }
            a();
            z.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i, Object obj) {
        if (i == 123) {
            return f0.a(this.g);
        }
        if (i == 121) {
            return d0.a();
        }
        if (i == 122) {
            return d0.b();
        }
        if (i == 126) {
            return d0.b(this.g);
        }
        if (i == 128) {
            return d0.c(this.g);
        }
        if (i == 120) {
            return c0.c();
        }
        if (i == 124) {
            return g0.c(this.g);
        }
        if (i == 130) {
            return g0.a(this.g);
        }
        if (i == 145) {
            return h0.c(this.g);
        }
        if (i == 125) {
            return g0.b(this.g);
        }
        if (i == 129) {
            return e0.f(this.g);
        }
        if (i == 141) {
            return e0.e(this.g);
        }
        if (i == 134) {
            return k0.a(this.g).b();
        }
        if (i == 140) {
            return l0.a(this.g).e();
        }
        if (i == 144) {
            return l0.a(this.g).d();
        }
        if (i == 133) {
            return a(obj);
        }
        if (i == 135) {
            return v.f();
        }
        if (i == 201) {
            return d0.a(this.g);
        }
        if (i == 202) {
            return d0.c();
        }
        if (i == 236) {
            return y0.a((String) obj);
        }
        if (i == 142) {
            return b0.g(this.g);
        }
        if (i == 143) {
            return h0.a(this.g);
        }
        if (i == 146) {
            try {
                return v.b();
            } catch (Throwable unused) {
                return null;
            }
        }
        if (i == 147) {
            return Boolean.valueOf(b0.j(this.g));
        }
        if (i == 148) {
            return u.b(this.g);
        }
        if (i == 149) {
            return w.a(this.g);
        }
        if (i == 150) {
            return Integer.valueOf(x.a());
        }
        if (i == 151) {
            return w.c();
        }
        if (i == 161) {
            return Boolean.valueOf(v.g());
        }
        if (i == 163) {
            return j0.a();
        }
        if (i == 169) {
            return Boolean.valueOf(a0.a(this.g));
        }
        if (i == 170) {
            return Integer.valueOf(y.b((String) obj));
        }
        if (i == 203) {
            return b0.b();
        }
        if (i == 205) {
            return Integer.valueOf(b0.k(this.g));
        }
        if (i == 204) {
            return Integer.valueOf(e0.a(this.g));
        }
        if (i == 206) {
            return h0.b(this.g);
        }
        return null;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.g);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.a(java.util.Map):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.a(java.lang.String):void");
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = c) == null || map.isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        try {
            return new JSONObject(c).toString();
        } catch (Exception unused) {
            return JsonUtils.EMPTY_JSON;
        }
    }

    public void a() {
        r0.b(new c());
    }
}
