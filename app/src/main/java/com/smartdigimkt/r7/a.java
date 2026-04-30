package com.smartdigimkt.r7;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a {
    private static volatile a j;
    private final String a = a.class.getSimpleName();
    private String b = "";
    private final int c = 2;
    private final int d = 60000;
    private final AtomicLong e = new AtomicLong(0);
    private final AtomicLong f = new AtomicLong(0);
    private final AtomicBoolean g = new AtomicBoolean(false);
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final AtomicBoolean i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.smartdigimkt.r7.a$a, reason: collision with other inner class name */
    public class RunnableC0846a implements Runnable {
        final /* synthetic */ Context X;

        public RunnableC0846a(Context context) {
            this.X = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
                if (cVarB != null) {
                    a.this.g.set(cVarB.initPlugin(this.X));
                    a.this.a(this.X);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Context X;

        public b(Context context) {
            this.X = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = a.this.a;
                a.this.g.get();
                a.this.h.get();
                a.this.i.get();
                if (a.this.g.get() && a.this.i.get() && a.this.h.get()) {
                    Intent intentB = a.this.b(this.X);
                    intentB.putExtra("a", 1);
                    com.smartdigimkt.s6.b.a(this.X).a(intentB);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Context X;
        final /* synthetic */ String Y;

        public c(Context context, String str) {
            this.X = context;
            this.Y = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intentB = a.this.b(this.X);
                intentB.putExtra("a", 2);
                intentB.putExtra("d", this.Y);
                com.smartdigimkt.s6.b.a(this.X).a(intentB);
            } catch (Throwable unused) {
            }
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
            try {
                Intent intentB = a.this.b(this.X);
                intentB.putExtra("a", 3);
                intentB.putExtra("d", this.Y);
                com.smartdigimkt.s6.b.a(this.X).a(intentB);
            } catch (Throwable unused) {
            }
        }
    }

    public class e implements Runnable {
        final /* synthetic */ Context X;
        final /* synthetic */ boolean Y;

        public e(Context context, boolean z) {
            this.X = context;
            this.Y = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.g.get()) {
                try {
                    Intent intentB = a.this.b(this.X);
                    intentB.putExtra("a", 4);
                    intentB.putExtra("d", this.Y ? "1" : "2");
                    com.smartdigimkt.s6.b.a(this.X).a(intentB);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public class f implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ Context Y;
        final /* synthetic */ Bundle Z;

        public f(int i, Context context, Bundle bundle) {
            this.X = i;
            this.Y = context;
            this.Z = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.g.get() && a.this.i.get()) {
                    int i = this.X;
                    if (i == 5 || i == 6 || i == 7) {
                        Intent intentB = a.this.b(this.Y);
                        intentB.putExtra("a", this.X);
                        intentB.putExtra("b", this.Z);
                        com.smartdigimkt.s6.b.a(this.Y).a(intentB);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void c(Context context) {
        com.smartdigimkt.l7.b.a().b((Runnable) new RunnableC0846a(context), 7);
    }

    public void d(Context context) {
        com.smartdigimkt.l8.a aVarB;
        if (context == null || (aVarB = com.smartdigimkt.k8.a.e().b()) == null || aVarB.M0()) {
            return;
        }
        this.i.set(aVarB.i0() != 2);
        this.h.set(true);
        a(context);
    }

    private a() {
    }

    public static a a() {
        if (j == null) {
            synchronized (a.class) {
                try {
                    if (j == null) {
                        j = new a();
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public void b(Context context, JSONObject jSONObject) {
        String string;
        if (context == null || jSONObject == null || !this.g.get()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.e.get();
        if (jCurrentTimeMillis - j2 <= 60000 || !this.e.compareAndSet(j2, jCurrentTimeMillis)) {
            return;
        }
        try {
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        com.smartdigimkt.l7.b.a().g(new c(context, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context) {
        com.smartdigimkt.l7.b.a().g(new b(context));
    }

    public void a(Context context, JSONObject jSONObject) {
        String string;
        if (context == null || jSONObject == null || !this.g.get()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f.get();
        if (jCurrentTimeMillis - j2 <= 60000 || !this.f.compareAndSet(j2, jCurrentTimeMillis)) {
            return;
        }
        try {
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        com.smartdigimkt.l7.b.a().g(new d(context, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent b(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(this.b)) {
            String str = "";
            for (int i = 0; i < 2; i++) {
                str = str + packageName;
            }
            this.b = com.smartdigimkt.n8.e.a(com.smartdigimkt.n8.b.f(str));
        }
        Intent intent = new Intent(this.b);
        intent.setPackage(packageName);
        intent.putExtra(CmcdData.STREAMING_FORMAT_SS, 2);
        return intent;
    }

    public void a(Context context, boolean z) {
        com.smartdigimkt.l7.b.a().g(new e(context, z));
    }

    public void a(Context context, int i, Bundle bundle) {
        com.smartdigimkt.l7.b.a().g(new f(i, context, bundle));
    }
}
