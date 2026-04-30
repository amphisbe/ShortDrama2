package com.smartdigimkt.u;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.smartdigimkt.v0.n;
import com.smartdigimkt.v0.t;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class b {
    private static final String m = "SDKController";
    private static volatile b n;
    private Context a;
    private String e;
    private int l;
    private String b = "";
    private String c = "";
    private boolean d = false;
    public final int f = 1;
    public final int g = 2;
    public final int h = 3;
    public final int i = 4;
    public final int j = 5;
    public final int k = 6;

    public class a implements Runnable {
        final /* synthetic */ Context X;

        public a(Context context) {
            this.X = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.e(this.X);
        }
    }

    public static b a() {
        if (n == null) {
            synchronized (b.class) {
                try {
                    if (n == null) {
                        n = new b();
                    }
                } finally {
                }
            }
        }
        return n;
    }

    public void e() {
    }

    public String b() {
        return com.smartdigimkt.f1.b.a;
    }

    private b() {
    }

    private void d() {
        com.smartdigimkt.u.a.f().b(this.b);
        com.smartdigimkt.u.a.f().c(this.c);
        com.smartdigimkt.u.a.f().j();
    }

    public void c() {
        d();
        a(this.a.getApplicationContext());
        t.c(this.a);
        this.d = true;
    }

    public void a(Map map, Context context) {
        if (context != null) {
            this.a = context.getApplicationContext();
            com.smartdigimkt.u.a.f().b(this.a);
            try {
                com.smartdigimkt.h0.n.a(this.a);
            } catch (Exception unused) {
            }
            com.smartdigimkt.l7.b.a().b((Runnable) new a(context), 300L);
            if (map != null) {
                if (map.containsKey(com.smartdigimkt.b.b.d)) {
                    this.b = (String) map.get(com.smartdigimkt.b.b.d);
                }
                if (map.containsKey(com.smartdigimkt.b.b.e)) {
                    this.c = (String) map.get(com.smartdigimkt.b.b.e);
                }
                c();
            }
        }
    }

    private void a(Context context) {
        String string;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("exc_log", 0);
            String string2 = "";
            if (sharedPreferences != null) {
                string = sharedPreferences.getString("exc_sys", "");
                string2 = sharedPreferences.getString("exc_bk", "");
            } else {
                string = "";
            }
            if (TextUtils.isEmpty(com.smartdigimkt.b0.a.s2) && TextUtils.isEmpty(com.smartdigimkt.b0.a.t2)) {
                com.smartdigimkt.b0.a.s2 = string;
                com.smartdigimkt.b0.a.t2 = string2;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
