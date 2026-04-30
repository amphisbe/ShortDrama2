package com.smartdigimkt.q3;

import android.text.TextUtils;
import com.smartdigimkt.b8.n;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.u6.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c {
    public static final String f = "c";
    private static volatile c g;
    private Map<String, com.smartdigimkt.v3.e> a;
    private List<com.smartdigimkt.v3.e> b;
    private final int d = 5;
    private final int e = 500;
    private List<String> c = Collections.synchronizedList(new ArrayList(8));

    public class a implements com.smartdigimkt.w7.c {
        final /* synthetic */ com.smartdigimkt.v3.e a;
        final /* synthetic */ boolean b;

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            String str = c.f;
            this.a.a();
            synchronized (c.this) {
                try {
                    c.this.c.remove(this.a.a);
                    if (this.b) {
                        c.this.a(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
        }

        public a(com.smartdigimkt.v3.e eVar, boolean z) {
            this.a = eVar;
            this.b = z;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            String str2 = c.f;
            this.a.a();
            synchronized (c.this) {
                try {
                    c.this.c.remove(this.a.a);
                    if (!this.b) {
                        c.this.b(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            synchronized (c.this) {
                c.this.c.remove(this.a.a);
            }
        }
    }

    public boolean a(int i) {
        boolean z;
        switch (i) {
            case -1003:
            case -1002:
            case -1001:
            case -1000:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (z || ((i < -99 || i >= 200) && i < 400)) {
            return z;
        }
        return true;
    }

    public synchronized void c() {
        try {
            b();
            List<com.smartdigimkt.v3.e> listSynchronizedList = this.b != null ? Collections.synchronizedList(new ArrayList(this.b)) : null;
            if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
                for (com.smartdigimkt.v3.e eVar : listSynchronizedList) {
                    eVar.a();
                    a(eVar, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private synchronized void b() {
        try {
            try {
                if (this.a == null && this.b == null) {
                    k.a aVarD = k.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).d();
                    this.a = aVarD.b;
                    this.b = aVarD.a;
                }
            } finally {
            }
            if (this.a == null) {
                this.a = new ConcurrentHashMap();
            }
            if (this.b == null) {
                this.b = Collections.synchronizedList(new ArrayList());
            }
        } catch (Throwable th) {
        }
    }

    private c() {
    }

    public static c a() {
        if (g == null) {
            synchronized (c.class) {
                try {
                    if (g == null) {
                        g = new c();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public synchronized void a(int i, String str, String str2, long j) {
        com.smartdigimkt.v3.e eVar = new com.smartdigimkt.v3.e();
        eVar.b = i;
        eVar.d = str;
        eVar.c = str2;
        eVar.f = j;
        eVar.a();
        a(eVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(com.smartdigimkt.v3.e eVar) {
        try {
            if (TextUtils.isEmpty(eVar.a) && this.a != null && this.b != null) {
                eVar.e = System.currentTimeMillis();
                String strB = com.smartdigimkt.n8.e.b(eVar.d + eVar.e);
                eVar.a = strB;
                this.a.put(strB, eVar);
                this.b.add(eVar);
            }
            eVar.a();
            k.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).b(eVar);
            List<com.smartdigimkt.v3.e> list = this.b;
            if (list != null && list.size() > 500) {
                com.smartdigimkt.v3.e eVar2 = this.b.get(0);
                eVar.a();
                this.c.remove(eVar.a);
                a(eVar2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(com.smartdigimkt.v3.e eVar, boolean z) {
        if (System.currentTimeMillis() > eVar.f) {
            eVar.a();
            this.c.remove(eVar.a);
            if (z) {
                a(eVar);
            }
            return;
        }
        if (this.c.contains(eVar.a)) {
            eVar.a();
            return;
        }
        this.c.add(eVar.a);
        if (z) {
            int i = eVar.g + 1;
            eVar.g = i;
            if (i >= 5) {
                eVar.a();
                a(eVar);
            } else {
                b(eVar);
            }
        } else {
            int i2 = eVar.g + 1;
            eVar.g = i2;
            if (i2 >= 5) {
                eVar.a();
                this.c.remove(eVar.a);
                return;
            }
        }
        eVar.a();
        new n(eVar).a(0, (com.smartdigimkt.w7.c) new a(eVar, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(com.smartdigimkt.v3.e eVar) {
        try {
            eVar.a();
            Map<String, com.smartdigimkt.v3.e> map = this.a;
            if (map != null) {
                map.remove(eVar.a);
            }
            List<com.smartdigimkt.v3.e> list = this.b;
            if (list != null) {
                list.remove(eVar);
            }
            k.a(com.smartdigimkt.u6.d.a(com.smartdigimkt.m6.b.p().k())).a(eVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
