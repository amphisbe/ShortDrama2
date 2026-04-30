package com.smartdigimkt.k1;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.h0.l;
import com.smartdigimkt.o0.e;
import com.smartdigimkt.v0.z;
import com.smartdigimkt.x.d;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class c implements Serializable {
    private static String n = "AppletsModel";
    private static final int o = 44993;
    private static final String p = "UTF-8";
    private static final String q = "install_callback";
    private static final String r = "event_callback";
    private static final String s = "wx_miniprogram";
    private static final String t = "0";
    private static final String u = "1";
    public static final int v = 0;
    public static final int w = 1;
    private final com.smartdigimkt.x.d a;
    private final String b;
    private final String c;
    private String d;
    private volatile d e;
    private boolean f = false;
    private volatile boolean g = false;
    private volatile boolean h = false;
    private int i = -1;
    private boolean j = false;
    private boolean k = false;
    private String l = "";
    private Map<String, String> m;

    private void b(String str) {
        if (this.e == null) {
            return;
        }
        boolean z = com.smartdigimkt.b.b.a;
        try {
            this.l = str;
            this.e.a(str);
        } catch (Exception unused) {
            boolean z2 = com.smartdigimkt.b.b.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.e == null) {
            return;
        }
        boolean z = com.smartdigimkt.b.b.a;
        try {
            this.e.b(1, "response or result is null", this.d);
        } catch (Exception unused) {
            boolean z2 = com.smartdigimkt.b.b.a;
        }
    }

    public String c() {
        return this.l;
    }

    public String d() {
        return this.d;
    }

    public void l() {
        this.g = false;
    }

    public static final class a extends com.smartdigimkt.m1.a {
        private c e;

        @Override // com.smartdigimkt.m1.a, com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
        public void a(l<JSONObject> lVar) {
            super.a(lVar);
            c cVar = this.e;
            if (cVar == null) {
                return;
            }
            cVar.a(false);
            if (lVar == null || lVar.a == null) {
                this.e.e();
                return;
            }
            try {
                this.e.a(lVar);
            } catch (b e) {
                this.e.a(-2, e.getMessage());
            }
        }

        public a(c cVar) {
            this.e = cVar;
        }

        @Override // com.smartdigimkt.m1.a, com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
        public void a(com.smartdigimkt.i0.a aVar) {
            super.a(aVar);
            c cVar = this.e;
            if (cVar == null) {
                return;
            }
            cVar.a(false);
            this.e.a(aVar);
        }
    }

    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    private boolean c(String str) {
        try {
            com.smartdigimkt.x.d dVar = this.a;
            if (dVar == null) {
                return false;
            }
            String strP0 = dVar.p0();
            if (TextUtils.isEmpty(strP0)) {
                return false;
            }
            return TextUtils.equals(z.a(strP0, "wx_miniprogram"), str);
        } catch (Exception unused) {
            boolean z = com.smartdigimkt.b.b.a;
            return false;
        }
    }

    private boolean d(String str) {
        d.c cVarU1;
        try {
            com.smartdigimkt.x.d dVar = this.a;
            if (dVar != null && (cVarU1 = dVar.U1()) != null && !TextUtils.isEmpty(cVarU1.f())) {
                return TextUtils.equals(z.a(cVarU1.f(), "reqwxurl"), str);
            }
            return false;
        } catch (Exception unused) {
            boolean z = com.smartdigimkt.b.b.a;
            return false;
        }
    }

    private void f() {
        if (this.e == null) {
            return;
        }
        try {
            this.e.a();
        } catch (Exception unused) {
            boolean z = com.smartdigimkt.b.b.a;
        }
    }

    private boolean g() {
        com.smartdigimkt.x.d dVar = this.a;
        if (dVar == null) {
            return false;
        }
        int iE1 = dVar.e1();
        return iE1 == 8 || iE1 == 9;
    }

    public boolean h() {
        return this.h;
    }

    public boolean i() {
        return this.f;
    }

    public boolean j() {
        return this.g;
    }

    public boolean k() {
        if (!this.j) {
            this.j = c("1") && g();
        }
        return this.j;
    }

    public c(com.smartdigimkt.x.d dVar, String str, String str2) {
        this.a = dVar;
        this.b = str;
        this.c = str2;
    }

    private String e(String str) {
        return e.a().a + "?" + str;
    }

    public void a(int i, d dVar) {
        if (this.a == null || TextUtils.isEmpty(this.b)) {
            return;
        }
        boolean z = com.smartdigimkt.b.b.a;
        this.g = true;
        if (dVar != null) {
            this.e = dVar;
        }
        f();
        com.smartdigimkt.l1.a aVar = new com.smartdigimkt.l1.a(com.smartdigimkt.m6.b.p().k());
        if (this.m == null) {
            this.m = a(this.a);
        }
        if (this.m == null) {
            return;
        }
        if (i()) {
            a(o, "get wxscheme failed : request times is max");
            return;
        }
        this.i = i;
        aVar.a(1, e.a().a, new com.smartdigimkt.p0.b(this.m), new com.smartdigimkt.h0.b(5000, 5000, 5000, 6000, 0), new a(this));
    }

    public boolean b(int i) {
        if (!k()) {
            return false;
        }
        if (i != 0) {
            return i == 1;
        }
        return d("2");
    }

    public void b(boolean z) {
        this.k = z;
    }

    public void b() {
        this.h = false;
        this.g = false;
        this.e = null;
    }

    public void a(d dVar) {
        this.e = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.i0.a aVar) {
        int i;
        String message;
        if (this.e == null) {
            return;
        }
        if (aVar != null) {
            i = aVar.a;
            message = aVar.getMessage();
            if (i == 10) {
                message = "request timeout";
            }
        } else {
            i = -1;
            message = "unKnown";
        }
        if (com.smartdigimkt.b.b.a) {
            String.format("handlerSchemeRequestNetworkError network error by code %s and %s", String.valueOf(i), message);
        }
        try {
            this.e.b(i, "network error: " + message, this.d);
        } catch (Exception unused) {
            boolean z = com.smartdigimkt.b.b.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(l<JSONObject> lVar) throws b {
        JSONObject jSONObject = lVar.a;
        if (com.smartdigimkt.b.b.a) {
            jSONObject.toString();
        }
        if (jSONObject.has("wx_scheme")) {
            String strOptString = jSONObject.optString("wx_scheme", "");
            if (!TextUtils.isEmpty(strOptString)) {
                this.h = true;
                b(strOptString);
                return;
            }
            throw new b("wx_scheme value is null");
        }
        int iOptInt = jSONObject.optInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, -1);
        String strOptString2 = jSONObject.optString("error_msg", "");
        if (iOptInt == o) {
            this.f = true;
        }
        a(iOptInt, strOptString2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        if (this.e == null) {
            return;
        }
        if (com.smartdigimkt.b.b.a) {
            String.format("handlerSchemeRequestFailed network error by code %s and %s", String.valueOf(i), str);
        }
        try {
            this.e.a(i, str, this.d);
        } catch (Exception unused) {
            boolean z = com.smartdigimkt.b.b.a;
        }
    }

    private Map<String, String> a(com.smartdigimkt.x.d dVar) {
        Uri uri;
        String strEncode;
        String queryParameter;
        String queryParameter2;
        Iterator<String> it;
        HashMap map = new HashMap();
        if (dVar != null) {
            try {
                uri = Uri.parse(dVar.p0());
            } catch (Exception unused) {
                boolean z = com.smartdigimkt.b.b.a;
            }
            if (uri != null && uri.getQueryParameterNames() != null) {
                StringBuilder sb = new StringBuilder();
                Iterator<String> it2 = uri.getQueryParameterNames().iterator();
                int i = 0;
                while (true) {
                    strEncode = "";
                    if (it2.hasNext()) {
                        String next = it2.next();
                        if (TextUtils.isEmpty(next)) {
                            it = it2;
                        } else {
                            it = it2;
                            if (!TextUtils.equals(next, "wx_miniprogram")) {
                                try {
                                    strEncode = uri.getQueryParameter(next);
                                } catch (Exception unused2) {
                                }
                                if (TextUtils.equals(next, r) || TextUtils.equals(next, q)) {
                                    try {
                                        strEncode = URLEncoder.encode(strEncode, "UTF-8");
                                    } catch (Exception unused3) {
                                        boolean z2 = com.smartdigimkt.b.b.a;
                                    }
                                }
                                sb.append(next);
                                sb.append(m.ae);
                                sb.append(strEncode);
                                if (i < uri.getQueryParameterNames().size()) {
                                    sb.append("&");
                                }
                                i++;
                            }
                        }
                        it2 = it;
                    } else {
                        try {
                            break;
                        } catch (Exception unused4) {
                            boolean z3 = com.smartdigimkt.b.b.a;
                        }
                    }
                    boolean z4 = com.smartdigimkt.b.b.a;
                }
                String queryParameter3 = uri.getQueryParameter("app");
                if (queryParameter3 == null) {
                    queryParameter3 = "";
                }
                map.put("app", queryParameter3);
                try {
                    queryParameter = uri.getQueryParameter("path");
                } catch (Exception unused5) {
                    boolean z5 = com.smartdigimkt.b.b.a;
                }
                if (queryParameter == null) {
                    queryParameter = "";
                }
                map.put("path", queryParameter);
                try {
                    queryParameter2 = uri.getQueryParameter("clickid");
                } catch (Exception unused6) {
                    boolean z6 = com.smartdigimkt.b.b.a;
                }
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                map.put("clickid", queryParameter2);
                try {
                    String strEncode2 = URLEncoder.encode(sb.toString(), "UTF-8");
                    if (strEncode2 != null) {
                        strEncode = strEncode2;
                    }
                } catch (UnsupportedEncodingException unused7) {
                    boolean z7 = com.smartdigimkt.b.b.a;
                }
                map.put("query", strEncode);
                map.put("is_redirect", "0");
                boolean z8 = com.smartdigimkt.b.b.a;
                this.d = e("app" + m.ae + queryParameter3 + "&path" + m.ae + queryParameter + "&query" + m.ae + strEncode + "&clickid" + m.ae + queryParameter2 + "&is_redirect" + m.ae + "1");
            }
        }
        return map;
    }

    public boolean a(int i) {
        if (j() || !b(i)) {
            return false;
        }
        if (this.i == -1) {
            return true;
        }
        if (h()) {
            return false;
        }
        int i2 = this.i;
        return (i2 == 0 && i == 1) || (i2 == 1 && i == 1 && this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        this.g = z;
    }
}
