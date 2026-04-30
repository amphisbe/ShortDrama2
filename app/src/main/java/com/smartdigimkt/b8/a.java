package com.smartdigimkt.b8;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.z7.f;
import com.smartdigimkt.z7.i;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class a {
    private static final String k = "AbsHttpLoader";
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 699;
    public static final int p = 700;
    public static final int q = 200;
    public static final String r = "Content-Type";
    public static final String s = "application/json";
    protected boolean a;
    protected String b;
    private com.smartdigimkt.w7.c c;
    private final com.smartdigimkt.y7.h d = com.smartdigimkt.m6.b.p().n();
    protected final com.smartdigimkt.c8.d e;
    private com.smartdigimkt.x7.c f;
    private com.smartdigimkt.z7.b g;
    private long h;
    private boolean i;
    protected long j;

    /* JADX INFO: renamed from: com.smartdigimkt.b8.a$a, reason: collision with other inner class name */
    public class C0714a extends com.smartdigimkt.l7.d {
        final /* synthetic */ int j0;

        public C0714a(int i) {
            this.j0 = i;
        }

        @Override // com.smartdigimkt.l7.d
        public void d() {
            com.smartdigimkt.x7.e eVarA;
            try {
                byte[] bArrJ = a.this.e.j();
                a aVar = a.this;
                aVar.a(aVar.e, bArrJ);
                a aVar2 = a.this;
                if (aVar2.a) {
                    aVar2.c(this.j0);
                    return;
                }
                aVar2.i = false;
                a aVar3 = a.this;
                aVar3.b = aVar3.e.m();
                String strF = a.this.f();
                a.this.getClass();
                a aVar4 = a.this;
                String str = aVar4.b;
                if (aVar4.c != null) {
                    a.this.c.b(this.j0);
                }
                if (a.this.f == null) {
                    a aVar5 = a.this;
                    aVar5.f = aVar5.e();
                }
                if (a.this.f != null && a.this.d != null && (eVarA = a.this.d.a(a.this.f)) != null && eVarA.g()) {
                    int iD = eVarA.d();
                    String strValueOf = String.valueOf(iD);
                    if (iD != 200) {
                        a.this.a(this.j0, iD, "", com.smartdigimkt.v7.b.a(strValueOf, iD == 699 ? "Your App or Placement has been suspended or deleted and no longer obtains strategy." : iD == 700 ? "API access restricted due to too many requests. Please reduce requests or try again later." : ""), false);
                        return;
                    } else {
                        a.this.a(this.j0, eVarA.c(), false);
                        return;
                    }
                }
                com.smartdigimkt.z7.b bVarA = a.this.g;
                if (bVarA == null) {
                    f.b bVar = new f.b();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    bVarA = com.smartdigimkt.z7.g.a(bVar.b(60000L, timeUnit).a(60000L, timeUnit).c(60000L, timeUnit).a(1).a());
                    a.this.g = bVarA;
                }
                com.smartdigimkt.z7.j jVarA = bVarA.a(new i.b().c(a.this.b).b(strF).a(a.this.c()).a(bArrJ).a(a.this.d()).a());
                if (!jVarA.a() && !a.this.d(jVarA.b)) {
                    a.this.a(jVarA, this.j0);
                    return;
                }
                a.this.b(jVarA, this.j0);
            } catch (Throwable th) {
                a.this.a(0, 0, th.getMessage(), com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.o, "" + th));
            }
        }
    }

    public Object a(Map<String, List<String>> map, Object obj) {
        return obj;
    }

    public boolean d(int i) {
        return false;
    }

    public boolean g() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        Map<String, String> mapJ = j();
        return (mapJ == null || !mapJ.containsKey("Content-Type")) ? "application/json" : mapJ.get("Content-Type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String f() {
        com.smartdigimkt.c8.d dVar = this.e;
        int iL2 = dVar != null ? dVar.l() : 2;
        return ((iL2 == 1 || iL2 == 2) && iL2 != 2) ? "POST" : ShareTarget.METHOD_GET;
    }

    private Map<String, String> j() {
        com.smartdigimkt.c8.d dVar = this.e;
        return dVar != null ? dVar.g() : new HashMap();
    }

    public void a(int i) {
    }

    public void e(int i) {
        this.a = true;
        com.smartdigimkt.z7.b bVar = this.g;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public a(com.smartdigimkt.c8.d dVar) {
        this.e = dVar;
    }

    private void b(int i) {
        C0714a c0714a = new C0714a(i);
        if (g()) {
            com.smartdigimkt.l7.b.a().a((com.smartdigimkt.l7.d) c0714a, 1);
        } else {
            com.smartdigimkt.l7.b.a().a((com.smartdigimkt.l7.d) c0714a, 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> d() {
        Map<String, String> mapJ = j();
        if (mapJ == null) {
            mapJ = new HashMap<>();
        }
        if (!mapJ.containsKey("User-Agent") && com.smartdigimkt.m6.b.p().a("ua")) {
            mapJ.put("User-Agent", com.smartdigimkt.n8.f.a());
        }
        return mapJ;
    }

    public void a(AdError adError) {
    }

    public void a(String str, AdError adError) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.smartdigimkt.x7.c e() {
        com.smartdigimkt.c8.d dVar = this.e;
        if (dVar != null) {
            return dVar.h();
        }
        return null;
    }

    public void c(int i) {
        com.smartdigimkt.w7.c cVar = this.c;
        if (cVar != null) {
            cVar.a(i);
        }
    }

    public void b(int i, Object obj) {
        a(i, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.smartdigimkt.z7.j jVar, int i) {
        String strB;
        JSONObject jSONObject;
        String strTrim;
        int i2 = jVar.b;
        try {
            com.smartdigimkt.z7.k kVar = jVar.e;
            if (kVar == null) {
                strB = "";
            } else if (i()) {
                strB = kVar.c();
            } else {
                strB = kVar.b();
            }
            if (!d(i2) && (i2 == 201 || i2 == 204)) {
                b(i, a(jVar.f, (Object) null));
                return;
            }
            if (h()) {
                if (!TextUtils.isEmpty(strB)) {
                    strTrim = strB.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                    strTrim = "";
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(a.e.e);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    b(i, a(jVar.f, jSONObjectOptJSONObject));
                    return;
                }
                a(i, -10000, strTrim, com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.n, a(String.valueOf(iOptInt), jSONObject.optString(a.e.f))));
                return;
            }
            b(i, a(jVar.f, strB != null ? strB.trim() : null));
        } catch (Throwable th) {
            a(i, i2, th.getMessage(), com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.o, th + ""));
        }
    }

    public void a(int i, com.smartdigimkt.w7.c cVar) {
        this.j = System.currentTimeMillis();
        this.a = false;
        this.c = cVar;
        b(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.c8.d dVar, byte[] bArr) throws IllegalArgumentException {
        if (dVar != null) {
            if (!TextUtils.isEmpty(dVar.m())) {
                if (f().equals("POST") && bArr == null) {
                    throw new IllegalArgumentException("req content is null when request method is POST.");
                }
                return;
            }
            throw new IllegalArgumentException("req url is null or empty.");
        }
        throw new IllegalArgumentException("reqEntity is null.");
    }

    public void a(int i, int i2, String str, AdError adError) {
        a(i, i2, str, adError, true);
    }

    public void a(int i, int i2, String str, AdError adError, boolean z) {
        a(i, i2, str, adError, z, false, false);
    }

    private void a(int i, int i2, String str, AdError adError, boolean z, boolean z2, boolean z3) {
        if (this.i) {
            return;
        }
        this.i = true;
        if (adError == null) {
            adError = com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.o, str);
        }
        com.smartdigimkt.w7.c cVar = this.c;
        if (cVar != null) {
            cVar.a(i, str, adError);
        }
        a(i2);
        if (z) {
            a(i2, (Object) null);
        }
        if (z2) {
            a(adError);
        }
        a(str, adError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Object obj, boolean z) {
        if (this.i) {
            return;
        }
        this.i = true;
        com.smartdigimkt.w7.c cVar = this.c;
        if (cVar != null) {
            cVar.a(i, obj);
        }
        if (z) {
            a(200, obj);
        }
    }

    public String b() {
        com.smartdigimkt.c8.d dVar = this.e;
        return dVar != null ? dVar.c() : "";
    }

    private void a(int i, Object obj) {
        com.smartdigimkt.x7.c cVar;
        if (this.d == null || (cVar = this.f) == null) {
            return;
        }
        String strB = cVar.b();
        String strC = this.f.c();
        com.smartdigimkt.x7.e eVarA = com.smartdigimkt.x7.e.a();
        if (obj != null && ("eu_traffic".equals(strC) || "get_area".equals(strC))) {
            eVarA.a(obj);
        }
        long j = this.h;
        if (j > 0) {
            eVarA.a(j);
        }
        eVarA.a(i);
        eVarA.a(strB);
        this.d.a(eVarA, this.f);
    }

    private void a(com.smartdigimkt.z7.j jVar) {
        Map<String, List<String>> map = jVar.f;
        if (map == null || map.isEmpty() || jVar.b != 699) {
            return;
        }
        try {
            List<String> list = map.get("Req-Next-Time");
            String str = (list == null || list.isEmpty()) ? "" : list.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.h = Long.parseLong(str) * 1000;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.z7.j jVar, int i) {
        String strA;
        boolean z;
        boolean z2;
        Throwable th = jVar.d;
        int i2 = jVar.b;
        if (i2 != 0) {
            strA = a(String.valueOf(i2), th + "");
        } else {
            strA = th + "";
        }
        String str = strA;
        if (th instanceof UnknownHostException) {
            z2 = false;
            z = true;
        } else {
            if (th instanceof ConnectException) {
                z = true;
            } else if ((th instanceof SSLException) || (th instanceof SocketException) || (th instanceof SocketTimeoutException) || (th instanceof ConnectTimeoutException)) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
            z2 = z;
        }
        com.smartdigimkt.v7.a aVarA = com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.o, str);
        a(jVar);
        a(i, i2, str, aVarA, true, z, z2);
    }

    public String a() {
        com.smartdigimkt.c8.d dVar = this.e;
        return dVar != null ? dVar.b() : "";
    }

    private String a(String str, String str2) {
        return "code='" + str + "', msg='" + str2 + "'";
    }
}
