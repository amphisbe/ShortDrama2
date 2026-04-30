package com.inmobi.media;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class N9 {
    public final String a;
    public final String b;
    public final C2442ue c;
    public boolean d;
    public final InterfaceC2513z5 e;
    public final String f;
    public final boolean g;
    public final String h;
    public final HashMap i;
    public final HashMap j;
    public final HashMap k;
    public JSONObject l;
    public String m;
    public P9 n;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public C2424tc w;
    public boolean x;

    public N9(String requestType, String str, C2442ue c2442ue, boolean z, InterfaceC2513z5 interfaceC2513z5, String requestContentType, boolean z2) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(requestContentType, "requestContentType");
        this.a = requestType;
        this.b = str;
        this.c = c2442ue;
        this.d = z;
        this.e = interfaceC2513z5;
        this.f = requestContentType;
        this.g = z2;
        this.h = N9.class.getSimpleName();
        this.i = new HashMap();
        this.m = Uc.b();
        this.p = 60000;
        this.q = 60000;
        this.r = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.x = true;
        if (Intrinsics.areEqual(ShareTarget.METHOD_GET, requestType)) {
            this.j = new HashMap();
        } else if (Intrinsics.areEqual("POST", requestType)) {
            this.k = new HashMap();
            this.l = new JSONObject();
        }
    }

    public final void a(Function1 onResponse) {
        Intrinsics.checkNotNullParameter(onResponse, "onResponse");
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            StringBuilder sbA = H6.a(str, "TAG", "executeAsync: ");
            sbA.append(this.b);
            ((A5) interfaceC2513z5).a(str, sbA.toString());
        }
        e();
        if (!this.d) {
            InterfaceC2513z5 interfaceC2513z52 = this.e;
            if (interfaceC2513z52 != null) {
                String TAG = this.h;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z52).c(TAG, "Dropping REQUEST FOR GDPR");
            }
            P9 p9 = new P9();
            p9.d = new I9(EnumC2337o4.j, "Network Request dropped as current request is not GDPR compliant.");
            onResponse.invoke(p9);
            return;
        }
        C2440uc request = a();
        M9 responseListener = new M9(this, onResponse);
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        request.l = responseListener;
        Set set = AbstractC2472wc.a;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(request, "request");
        AbstractC2472wc.a.add(request);
        AbstractC2472wc.a(request, 0L);
    }

    public final P9 b() {
        C2504yc c2504ycA;
        I9 i9;
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            String str = this.h;
            StringBuilder sbA = H6.a(str, "TAG", "Executing network request to URL: ");
            sbA.append(this.b);
            ((A5) interfaceC2513z5).c(str, sbA.toString());
        }
        e();
        if (!this.d) {
            InterfaceC2513z5 interfaceC2513z52 = this.e;
            if (interfaceC2513z52 != null) {
                String TAG = this.h;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z52).c(TAG, "Dropping REQUEST FOR GDPR");
            }
            P9 p9 = new P9();
            p9.d = new I9(EnumC2337o4.j, "Network Request dropped as current request is not GDPR compliant.");
            return p9;
        }
        if (this.n != null) {
            InterfaceC2513z5 interfaceC2513z53 = this.e;
            if (interfaceC2513z53 != null) {
                String str2 = this.h;
                StringBuilder sbA2 = H6.a(str2, "TAG", "response has been failed before execute - ");
                P9 p92 = this.n;
                sbA2.append(p92 != null ? p92.d : null);
                ((A5) interfaceC2513z53).c(str2, sbA2.toString());
            }
            P9 p93 = this.n;
            Intrinsics.checkNotNull(p93);
            return p93;
        }
        C2440uc request = a();
        InterfaceC2513z5 interfaceC2513z54 = this.e;
        if (interfaceC2513z54 != null) {
            String str3 = this.h;
            StringBuilder sbA3 = H6.a(str3, "TAG", "Making network request to: ");
            sbA3.append(request.a);
            ((A5) interfaceC2513z54).c(str3, sbA3.toString());
        }
        Intrinsics.checkNotNullParameter(request, "request");
        do {
            c2504ycA = H9.a(request, (Function2) null);
            i9 = c2504ycA.a;
        } while ((i9 != null ? i9.a : null) == EnumC2337o4.m);
        P9 response = D4.a(c2504ycA);
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(this, "request");
        return response;
    }

    public final String c() {
        String str = this.f;
        if (Intrinsics.areEqual(str, "application/json")) {
            return String.valueOf(this.l);
        }
        if (!Intrinsics.areEqual(str, "application/x-www-form-urlencoded")) {
            return "";
        }
        boolean z = T9.a;
        T9.a(this.k);
        return T9.a("&", (Map) this.k);
    }

    public final String d() {
        String strConcat = this.b;
        HashMap map = this.j;
        if (map != null) {
            T9.a(map);
            String strA = T9.a("&", (Map) this.j);
            InterfaceC2513z5 interfaceC2513z5 = this.e;
            if (interfaceC2513z5 != null) {
                String str = this.h;
                ((A5) interfaceC2513z5).c(str, I6.a(str, "TAG", "Get params: ", strA));
            }
            int length = strA.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) strA.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (strA.subSequence(i, length + 1).toString().length() > 0) {
                if (strConcat != null && !StringsKt.contains$default((CharSequence) strConcat, (CharSequence) "?", false, 2, (Object) null)) {
                    strConcat = strConcat.concat("?");
                }
                if (strConcat != null && !StringsKt.endsWith$default(strConcat, "&", false, 2, (Object) null) && !StringsKt.endsWith$default(strConcat, "?", false, 2, (Object) null)) {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat + strA;
            }
        }
        Intrinsics.checkNotNull(strConcat);
        return strConcat;
    }

    public void f() {
        HashMap map;
        JSONObject jSONObjectC;
        HashMap map2;
        G4 g4 = G4.a;
        g4.j();
        this.d = g4.a(this.d);
        if (Intrinsics.areEqual(ShareTarget.METHOD_GET, this.a)) {
            HashMap map3 = this.j;
            if (this.t) {
                if (map3 != null) {
                    map3.putAll(C2174e1.e);
                }
                if (map3 != null) {
                    map3.putAll(L3.a.a(this.o));
                }
                if (map3 != null) {
                    map3.putAll(Y4.a());
                }
            }
            HashMap map4 = this.j;
            if (this.u) {
                a(map4);
            }
        } else if (Intrinsics.areEqual("POST", this.a)) {
            HashMap map5 = this.k;
            if (this.t) {
                if (map5 != null) {
                    map5.putAll(C2174e1.e);
                }
                if (map5 != null) {
                    map5.putAll(L3.a.a(this.o));
                }
                if (map5 != null) {
                    map5.putAll(Y4.a());
                }
            }
            HashMap map6 = this.k;
            if (this.u) {
                a(map6);
            }
        }
        if (this.v && (jSONObjectC = G4.c()) != null) {
            if (Intrinsics.areEqual(ShareTarget.METHOD_GET, this.a)) {
                HashMap map7 = this.j;
                if (map7 != null) {
                    String string = jSONObjectC.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
            } else if (Intrinsics.areEqual("POST", this.a) && (map2 = this.k) != null) {
                String string2 = jSONObjectC.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            }
        }
        if (this.x) {
            if (Intrinsics.areEqual(ShareTarget.METHOD_GET, this.a)) {
                HashMap map8 = this.j;
                if (map8 != null) {
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual("POST", this.a) || (map = this.k) == null) {
                return;
            }
        }
    }

    public final void e() {
        f();
        this.i.put("User-Agent", Uc.k());
        if (Intrinsics.areEqual("POST", this.a)) {
            this.i.put("Content-Type", this.f);
            if (this.g) {
                this.i.put(RtspHeaders.CONTENT_ENCODING, com.smartdigimkt.o0.b.d);
            } else {
                this.i.put(RtspHeaders.CONTENT_LENGTH, String.valueOf(c().length()));
            }
        }
    }

    public final C2440uc a() {
        String type = this.a;
        Intrinsics.checkNotNullParameter(type, "type");
        EnumC2392rc method = (!Intrinsics.areEqual(type, ShareTarget.METHOD_GET) && Intrinsics.areEqual(type, "POST")) ? EnumC2392rc.b : EnumC2392rc.a;
        String url = this.b;
        Intrinsics.checkNotNull(url);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        C2377qc c2377qc = new C2377qc(url, method);
        boolean z = T9.a;
        T9.a(this.i);
        HashMap header = this.i;
        Intrinsics.checkNotNullParameter(header, "header");
        c2377qc.c = header;
        c2377qc.h = Integer.valueOf(this.p);
        c2377qc.i = Integer.valueOf(this.q);
        c2377qc.f = Boolean.valueOf(this.r);
        c2377qc.j = Boolean.valueOf(this.s);
        C2424tc retryPolicy = this.w;
        if (retryPolicy != null) {
            Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
            c2377qc.g = retryPolicy;
        }
        int iOrdinal = method.ordinal();
        if (iOrdinal == 0) {
            HashMap queryParams = this.j;
            if (queryParams != null) {
                InterfaceC2513z5 interfaceC2513z5 = this.e;
                if (interfaceC2513z5 != null) {
                    String TAG = this.h;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).c(TAG, "getParams " + queryParams);
                }
                Intrinsics.checkNotNullParameter(queryParams, "queryParams");
                c2377qc.d = queryParams;
            }
        } else if (iOrdinal == 1) {
            String postBody = c();
            InterfaceC2513z5 interfaceC2513z52 = this.e;
            if (interfaceC2513z52 != null) {
                String str = this.h;
                ((A5) interfaceC2513z52).c(str, I6.a(str, "TAG", "httpPostBody ", postBody));
            }
            Intrinsics.checkNotNullParameter(postBody, "postBody");
            c2377qc.e = postBody;
        }
        return new C2440uc(c2377qc);
    }

    public /* synthetic */ N9(String str, String str2, C2442ue c2442ue, boolean z, InterfaceC2513z5 interfaceC2513z5, String str3, int i) {
        this(str, str2, c2442ue, (i & 8) != 0 ? false : z, interfaceC2513z5, (i & 32) != 0 ? "application/x-www-form-urlencoded" : str3, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N9(String url, InterfaceC2513z5 interfaceC2513z5) {
        this(ShareTarget.METHOD_GET, url, (C2442ue) null, false, interfaceC2513z5, "application/x-www-form-urlencoded", 64);
        Intrinsics.checkNotNullParameter(ShareTarget.METHOD_GET, "requestType");
        Intrinsics.checkNotNullParameter(url, "url");
        this.v = false;
    }

    public final void a(HashMap map) {
        V0 v0B;
        String strA;
        C2442ue c2442ue = this.c;
        if (c2442ue == null || map == null) {
            return;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        try {
            if (c2442ue.a.a() && (v0B = C2426te.a.b()) != null && (strA = v0B.a()) != null) {
                Intrinsics.checkNotNull(strA);
                map3.put("GPID", strA);
            }
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue(C2442ue.class.getSimpleName(), "getSimpleName(...)");
        }
        String string = new JSONObject(map3).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        map2.put("u-id-map", string);
        map.putAll(map2);
    }
}
