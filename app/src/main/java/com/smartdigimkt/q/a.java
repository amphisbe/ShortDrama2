package com.smartdigimkt.q;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.smartdigimkt.v0.z;
import com.smartdigimkt.x.d;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    private static String e = "RetryReportControl";
    public static String f = "mtg_retry_report=1";
    public static int g = 10000;
    public static final int h = 1;
    public static final int i = 2;
    public static int j = 3;
    public static int k = 50;
    public static int l = 600000;
    private static int m = 0;
    private static int n = 0;
    public static int o = 0;
    public static int p = 1;
    public static int q = 2;
    public static int r = 3;
    public static int s = 4;
    public static int t = 5;
    private ConcurrentHashMap<String, com.smartdigimkt.q.b> a;
    private com.smartdigimkt.q.c b;
    private BroadcastReceiver c;
    private final Handler d;

    /* JADX INFO: renamed from: com.smartdigimkt.q.a$a, reason: collision with other inner class name */
    public class C0837a extends BroadcastReceiver {
        public C0837a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                a.this.d.sendEmptyMessage(2);
            }
        }
    }

    public static class b {
        private static a a = new a(null);

        private b() {
        }
    }

    public static class c extends Handler {
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                a.b().c();
            } else {
                Object obj = message.obj;
                if (obj instanceof String) {
                    a.b().a((String) obj, com.smartdigimkt.q.b.k);
                }
            }
        }

        public c(Looper looper) {
            super(looper);
        }
    }

    public /* synthetic */ a(C0837a c0837a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.smartdigimkt.q.c cVar = this.b;
        if (cVar != null) {
            Iterator<String> it = cVar.a().iterator();
            while (it.hasNext()) {
                a(it.next(), com.smartdigimkt.q.b.l);
            }
        }
    }

    private a() {
        this.a = new ConcurrentHashMap<>();
        this.b = new com.smartdigimkt.q.c(k);
        this.d = new c(Looper.getMainLooper());
        com.smartdigimkt.n1.a aVarC = com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a());
        j = aVarC.M0();
        g = aVarC.O0() * 1000;
        l = aVarC.P0() * 1000;
        m = aVarC.L0();
        n = aVarC.N0();
        a();
    }

    public static a b() {
        return b.a;
    }

    public void d() {
        Context contextK;
        if (this.c == null || (contextK = com.smartdigimkt.m6.b.p().k()) == null) {
            return;
        }
        contextK.unregisterReceiver(this.c);
    }

    private boolean b(int i2) {
        return i2 == p || i2 == q;
    }

    public void a(String str, String str2, d dVar, String str3, boolean z, boolean z2, int i2) {
        if (!c(i2) || TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = str.replace("?" + f, "").replace("&" + f, "");
        if (this.a == null) {
            this.a = new ConcurrentHashMap<>();
        }
        com.smartdigimkt.q.b bVarRemove = this.a.remove(strReplace);
        if (bVarRemove == null) {
            bVarRemove = new com.smartdigimkt.q.b(str, str2);
            bVarRemove.b(i2);
            bVarRemove.a(z);
            bVarRemove.b(z2);
            bVarRemove.a(dVar);
            bVarRemove.b(str3);
        } else if (bVarRemove.d() != com.smartdigimkt.q.b.l) {
            bVarRemove.a(str2);
        }
        if ((!a(i2) || m == 0) && ((!b(i2) || n == 0) && i2 != t)) {
            return;
        }
        if (System.currentTimeMillis() < bVarRemove.c() + ((long) l)) {
            a(strReplace, bVarRemove);
            if (bVarRemove.d() != com.smartdigimkt.q.b.k || bVarRemove.e() > j) {
                return;
            }
            a(strReplace);
            return;
        }
        bVarRemove.d();
    }

    private boolean c(int i2) {
        return a(i2) || b(i2) || i2 == t;
    }

    private void a(String str, com.smartdigimkt.q.b bVar) {
        if (this.b == null) {
            this.b = new com.smartdigimkt.q.c(k);
        }
        this.b.put(str, bVar);
    }

    private void a(String str) {
        Message messageObtainMessage = this.d.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = str;
        this.d.sendMessageDelayed(messageObtainMessage, g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2) {
        String str2;
        com.smartdigimkt.q.c cVar = this.b;
        if (cVar != null) {
            com.smartdigimkt.q.b bVar = cVar.get(str);
            this.b.remove(str);
            if (bVar == null) {
                com.smartdigimkt.q.b bVar2 = this.a.get(str);
                if (bVar2 == null || System.currentTimeMillis() > bVar2.c() + ((long) l) || bVar2.e() >= j || i2 == com.smartdigimkt.q.b.l) {
                    return;
                }
                a(str);
                return;
            }
            if (System.currentTimeMillis() <= bVar.c() + ((long) l)) {
                bVar.a(i2);
                this.a.put(str, bVar);
                if (z.c(str) == 0) {
                    str2 = str + "?" + f;
                } else {
                    str2 = str + "&" + f;
                }
                com.smartdigimkt.o.a.a(com.smartdigimkt.m6.b.p().k(), bVar.a(), bVar.f(), str2, bVar.i(), bVar.j(), bVar.h());
                return;
            }
            int i3 = com.smartdigimkt.q.b.k;
        }
    }

    private void a() {
        try {
            if (this.c == null) {
                this.c = new C0837a();
                Context contextK = com.smartdigimkt.m6.b.p().k();
                if (contextK != null) {
                    contextK.registerReceiver(this.c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean a(int i2) {
        return i2 == s || i2 == r;
    }
}
