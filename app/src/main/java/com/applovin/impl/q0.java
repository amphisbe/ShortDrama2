package com.applovin.impl;

import androidx.core.util.Consumer;
import com.applovin.impl.s4;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y3;
import com.applovin.sdk.AppLovinErrorCodes;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class q0 {
    private static final List e = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.o b;
    private final y3 c;
    private d d;

    public static class b {
        private long a;
        private long b;

        public long a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j) {
            this.a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(long j) {
            this.b = j;
        }
    }

    public class c implements Consumer {
        private final String a;
        private final com.applovin.impl.sdk.network.a b;
        private final String c;
        private final Object d;
        private final boolean e;
        private final b f;
        private final e g;

        private c(String str, com.applovin.impl.sdk.network.a aVar, String str2, Object obj, boolean z, b bVar, e eVar) {
            this.a = str;
            this.b = aVar;
            this.c = str2;
            this.d = obj;
            this.e = z;
            this.f = bVar;
            this.g = eVar;
        }

        /* JADX WARN: Not initialized variable reg: 6, insn: 0x004d: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:78), block:B:29:0x004c */
        @Override // androidx.core.util.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(y3.d dVar) {
            MalformedURLException malformedURLException;
            int iC;
            int i;
            String str;
            long jE = dVar.e();
            Object objA = null;
            try {
                try {
                    iC = dVar.c();
                    try {
                        if (iC <= 0) {
                            try {
                                q0.this.a(this.c, this.a, iC, jE, (Throwable) null);
                                this.g.a(this.a, iC, null, null);
                                return;
                            } catch (MalformedURLException e) {
                                e = e;
                                iC = iC;
                            }
                        } else {
                            try {
                                if (iC >= 200 && iC < 400) {
                                    try {
                                        b bVar = this.f;
                                        if (bVar != null) {
                                            bVar.a(jE);
                                        }
                                        q0.this.a(this.c, this.a, iC, jE);
                                        byte[] bArrD = dVar.d();
                                        if (k7.h(com.applovin.impl.sdk.k.o()) && (!this.e || s4.b(bArrD) != s4.a.V2)) {
                                            String string = "";
                                            if (bArrD == null) {
                                                str = "";
                                            } else {
                                                str = new String(dVar.d(), Charset.forName("UTF-8"));
                                            }
                                            if (this.b.b() != null) {
                                                string = this.b.b().toString();
                                            }
                                            q0.this.a.u().a(str, this.a, string);
                                        }
                                        if (bArrD != null) {
                                            String str2 = new String(dVar.d(), Charset.forName("UTF-8"));
                                            b bVar2 = this.f;
                                            if (bVar2 != null) {
                                                bVar2.b(bArrD.length);
                                                if (this.b.r()) {
                                                    q0.this.d = new d(this.b.f(), bArrD.length, jE);
                                                }
                                            }
                                            if (this.e) {
                                                String strB = s4.b(bArrD, q0.this.a.j0(), q0.this.a);
                                                if (strB == null) {
                                                    HashMap map = new HashMap(2);
                                                    map.put("request", StringUtils.getHostAndPath(this.a));
                                                    map.put("response", str2);
                                                    q0.this.a.G().trackEvent("rdf", map);
                                                }
                                                str2 = strB;
                                            }
                                            try {
                                                this.g.a(this.a, q0.this.a(str2, this.d), iC);
                                                return;
                                            } catch (Throwable th) {
                                                String str3 = "Unable to parse response from " + StringUtils.getHostAndPath(this.a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                                                com.applovin.impl.sdk.o unused = q0.this.b;
                                                if (com.applovin.impl.sdk.o.a()) {
                                                    q0.this.b.a("ConnectionManager", str3, th);
                                                }
                                                q0.this.a.E().a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.a)));
                                                this.g.a(this.a, AppLovinErrorCodes.INVALID_RESPONSE, str3, null);
                                                return;
                                            }
                                        }
                                        this.g.a(this.a, this.d, iC);
                                        return;
                                    } catch (MalformedURLException e2) {
                                        e = e2;
                                    }
                                } else {
                                    this.g.a(this.a, iC, null, null);
                                    return;
                                }
                            } catch (MalformedURLException e3) {
                                malformedURLException = e3;
                                iC = i;
                            }
                        }
                    } catch (MalformedURLException e4) {
                        e = e4;
                    }
                    malformedURLException = e;
                } catch (Throwable th2) {
                    int iB = dVar.b();
                    try {
                        byte[] bArrF = dVar.f();
                        String str4 = new String(bArrF);
                        if (bArrF != null) {
                            if (this.e) {
                                str4 = s4.b(bArrF, q0.this.a.j0(), q0.this.a);
                            }
                            objA = q0.this.a(str4, this.d);
                        }
                    } catch (Throwable unused2) {
                    }
                    q0.this.a(this.c, this.a, iB, jE, th2);
                    this.g.a(this.a, iB, th2.getMessage(), objA);
                    return;
                }
            } catch (MalformedURLException e5) {
                malformedURLException = e5;
                iC = 0;
            }
            MalformedURLException malformedURLException2 = malformedURLException;
            if (this.d == null) {
                q0.this.a(this.c, this.a, iC, jE);
                this.g.a(this.a, this.d, -901);
            } else {
                q0.this.a(this.c, this.a, iC, jE, malformedURLException2);
                this.g.a(this.a, -901, malformedURLException2.getMessage(), null);
            }
        }
    }

    public static class d {
        private final long a = System.currentTimeMillis();
        private final String b;
        private final long c;
        private final long d;

        public boolean a(Object obj) {
            return obj instanceof d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.a(this) || c() != dVar.c() || b() != dVar.b() || a() != dVar.a()) {
                return false;
            }
            String strD = d();
            String strD2 = dVar.d();
            return strD != null ? strD.equals(strD2) : strD2 == null;
        }

        public long a() {
            return this.d;
        }

        public long b() {
            return this.c;
        }

        public long c() {
            return this.a;
        }

        public String d() {
            return this.b;
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }

        public d(String str, long j, long j2) {
            this.b = str;
            this.c = j;
            this.d = j2;
        }

        public int hashCode() {
            int iHashCode;
            long jC = c();
            long jB = b();
            int i = ((((int) (jC ^ (jC >>> 32))) + 59) * 59) + ((int) (jB ^ (jB >>> 32)));
            long jA = a();
            String strD = d();
            int i2 = ((i * 59) + ((int) ((jA >>> 32) ^ jA))) * 59;
            if (strD == null) {
                iHashCode = 43;
            } else {
                iHashCode = strD.hashCode();
            }
            return i2 + iHashCode;
        }
    }

    public interface e {
        void a(String str, int i, String str2, Object obj);

        void a(String str, Object obj, int i);
    }

    public q0(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.O();
        y3 y3Var = new y3(kVar);
        this.c = y3Var;
        y3Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0217 A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:40:0x0106, B:44:0x0132, B:43:0x012e, B:51:0x016c, B:53:0x0184, B:59:0x01a6, B:74:0x01fd, B:77:0x020c, B:79:0x0217, B:61:0x01aa, B:64:0x01b2, B:69:0x01c9, B:71:0x01cf, B:72:0x01e9, B:55:0x0193, B:82:0x0220, B:66:0x01c3), top: B:107:0x0106, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.applovin.impl.sdk.network.a r20, com.applovin.impl.q0.b r21, com.applovin.impl.q0.e r22) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.q0.a(com.applovin.impl.sdk.network.a, com.applovin.impl.q0$b, com.applovin.impl.q0$e):void");
    }

    public d a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof m8) {
                return n8.a(str, this.a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i, long j) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.d("ConnectionManager", "Successful " + str + " returned " + i + " in " + (j / 1000.0f) + " s over " + r0.g(this.a) + " to " + a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i, long j, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("ConnectionManager", "Failed " + str + " returned " + i + " in " + (j / 1000.0f) + " s over " + r0.g(this.a) + " to " + a(str2), th);
        }
    }

    private String a(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }
}
