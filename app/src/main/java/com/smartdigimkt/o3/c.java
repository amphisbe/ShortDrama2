package com.smartdigimkt.o3;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.smartdigimkt.o3.a;
import com.smartdigimkt.sdk.basead.ui.web.WebLandPageActivity;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c extends com.smartdigimkt.o3.a {
    private final String h;
    int i;
    boolean j;
    private final int k;
    a l;
    com.smartdigimkt.v3.l m;
    d n;

    private String b(String str, com.smartdigimkt.v3.g gVar) throws Throwable {
        String strE;
        if (!com.smartdigimkt.m3.i.b(this.c) || TextUtils.isEmpty(this.c.q())) {
            strE = "";
        } else {
            strE = e(str);
            String strA = com.smartdigimkt.d5.a.a(strE);
            gVar.b = strE;
            gVar.c = strA;
            a(gVar);
        }
        return TextUtils.isEmpty(strE) ? gVar.a : strE;
    }

    public void a(d dVar) {
        this.n = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.o3.c.c():java.lang.String");
    }

    public static class a {
        long a;
        long b;
        String c;

        public boolean a() {
            if (System.currentTimeMillis() - this.a <= this.b) {
                return true;
            }
            return false;
        }
    }

    private String e(String str) throws Throwable {
        String str2;
        boolean z = false;
        String headerField = str;
        for (int i = 0; i < 10; i++) {
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(headerField).openConnection();
                    try {
                        try {
                            httpURLConnection2.setRequestMethod(ShareTarget.METHOD_GET);
                            httpURLConnection2.setInstanceFollowRedirects(false);
                            com.smartdigimkt.w6.g gVar = this.d.t;
                            if (gVar != null && com.smartdigimkt.m3.f.a(9, gVar)) {
                                String strW = com.smartdigimkt.n8.c.w();
                                if (!TextUtils.isEmpty(strW)) {
                                    httpURLConnection2.addRequestProperty("User-Agent", strW);
                                }
                            }
                            httpURLConnection2.setConnectTimeout(30000);
                            httpURLConnection2.connect();
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                                headerField = httpURLConnection2.getHeaderField(RtspHeaders.LOCATION);
                                if (!com.smartdigimkt.q3.d.d(headerField) && !headerField.contains(".apk") && headerField.startsWith("http")) {
                                    httpURLConnection2.disconnect();
                                    httpURLConnection2.disconnect();
                                }
                                z = true;
                            }
                            String str3 = headerField;
                            if (z || responseCode == 200) {
                                httpURLConnection2.disconnect();
                                return str3;
                            }
                            try {
                                com.smartdigimkt.i7.d.a(this.d, this.c, str, str3, responseCode + "", "");
                                httpURLConnection2.disconnect();
                                return "";
                            } catch (Exception e) {
                                e = e;
                                httpURLConnection = httpURLConnection2;
                                str2 = str3;
                                com.smartdigimkt.i7.d.a(this.d, this.c, str, str2, "", e.getMessage());
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return "";
                            }
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = headerField;
                        httpURLConnection = httpURLConnection2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
                str2 = headerField;
            }
        }
        return "";
    }

    @Override // com.smartdigimkt.o3.a, com.smartdigimkt.o3.m
    public n a(String str, e eVar) {
        b bVar;
        n nVarA;
        d dVar;
        Objects.toString(eVar);
        if (eVar == e.HANDLE_SUCCESS) {
            return n.a(true, "ClickUrlClickAction execute success with DeeplinkHandleType.HANDLE_SUCCESS before");
        }
        if (eVar == e.NO_HANDLE && (dVar = this.n) != null) {
            n nVarA2 = dVar.a();
            if (nVarA2.a()) {
                return nVarA2;
            }
            eVar = e.HANDLE_FAIL;
        }
        if ((!TextUtils.isEmpty(this.c.A()) || !TextUtils.isEmpty(this.c.q())) && (bVar = this.f) != null && eVar == e.HANDLE_FAIL) {
            bVar.deeplinkCallback(false);
        }
        if (!TextUtils.isEmpty(this.c.X()) && this.c.j() == 4 && (nVarA = a(this.m)) != null) {
            return nVarA;
        }
        com.smartdigimkt.v3.l lVar = this.m;
        if (lVar != null && lVar.i != null && this.c.j() == 4) {
            com.smartdigimkt.v3.l lVar2 = this.m;
            if (lVar2.l) {
                com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
                boolean z = cVarB != null && cVarB.a();
                com.smartdigimkt.v3.a aVar = this.m.i;
                aVar.j = z ? cVarB.checkDataFetchType(this.c, this.d) : aVar.j;
            } else {
                lVar2.i.j = 3;
            }
        }
        k kVar = this.e;
        if (kVar != null) {
            kVar.b();
        }
        if (TextUtils.isEmpty(str)) {
            str = this.c.Y();
        }
        if (TextUtils.isEmpty(str)) {
            b bVar2 = this.f;
            if (bVar2 != null) {
                bVar2.clickEndUI();
            }
            return n.a(false, "ClickUrlClickAction execute fail with empty url");
        }
        com.smartdigimkt.v6.a aVar2 = this.d;
        if (aVar2 == null || !com.smartdigimkt.q3.d.a(str, aVar2.t)) {
            n nVarB = b(str, eVar);
            b bVar3 = this.f;
            if (bVar3 != null) {
                bVar3.clickEndUI();
            }
            return nVarB;
        }
        com.smartdigimkt.i7.d.b(this.c, this.d, 3);
        b bVar4 = this.f;
        if (bVar4 != null) {
            bVar4.clickEndUI();
        }
        return n.a(false, "ClickUrlClickAction execute fail by FilterDeeplinkByScheme");
    }

    public n d(String str) {
        n nVarA = n.a(true, "ClickUrlClickAction execute success with MARKET_TYPE");
        boolean z = (str == null || str.startsWith("http")) ? false : true;
        if (!com.smartdigimkt.q3.d.b(this.b, str, this.c, this.d) && !z) {
            if (this.d.t.u0() == 2) {
                com.smartdigimkt.w6.c cVar = new com.smartdigimkt.w6.c();
                cVar.c = this.c;
                cVar.h = this.d;
                cVar.f = str;
                cVar.g = this.g;
                WebLandPageActivity.a(this.b, cVar);
                return nVarA;
            }
            com.smartdigimkt.q3.d.f(str);
        }
        return nVarA;
    }

    public c(a.C0825a c0825a) {
        super(c0825a);
        this.h = c.class.getSimpleName();
        this.k = 10;
        this.m = null;
        com.smartdigimkt.w6.f fVar = this.c;
        if (fVar != null) {
            this.i = fVar.j();
            com.smartdigimkt.v6.a aVar = this.d;
            if (aVar != null) {
                this.j = com.smartdigimkt.m3.f.a(this.c, aVar.t);
            }
        }
    }

    private n f(String str) {
        return c(str);
    }

    private n b(String str, e eVar) {
        int iJ = this.c.j();
        if (iJ != 1) {
            if (iJ != 2) {
                if (iJ != 3) {
                    if (iJ == 4) {
                        return b(str);
                    }
                    if (iJ != 6) {
                        return c(str);
                    }
                    return f(str);
                }
            } else if (eVar != e.HANDLE_SUCCESS_WITH_WEB_CLICK) {
                com.smartdigimkt.q3.d.f(str);
                return n.a(true, "ClickUrlClickAction execute success with BROWSER_TYPE");
            }
            return c(str, eVar);
        }
        return d(str);
    }

    private n b(String str) {
        com.smartdigimkt.v3.l lVar = this.m;
        if (lVar == null || !lVar.l || TextUtils.isEmpty(str) || !com.smartdigimkt.m3.f.a(this.b, this.d, this.c, b(), str, new com.smartdigimkt.m3.m())) {
            com.smartdigimkt.q3.d.f(str);
        }
        return n.a(true, "ClickUrlClickAction execute success with APK_TYPE");
    }

    private n c(String str, e eVar) {
        b bVar = this.f;
        if (bVar != null && !bVar.openInternalWebView(str, this.g)) {
            com.smartdigimkt.w6.c cVar = new com.smartdigimkt.w6.c();
            cVar.c = this.c;
            cVar.h = this.d;
            cVar.f = str;
            cVar.g = this.g;
            cVar.k = (eVar == e.HANDLE_SUCCESS_WITH_WEB_CLICK || eVar == e.HANDLE_DEEPLINK_REFUSE) ? false : true;
            WebLandPageActivity.a(this.b, cVar);
        }
        return n.a(true, "ClickUrlClickAction execute success with INNER_BROWSER_TYPE");
    }

    private String a(String str, com.smartdigimkt.v3.g gVar) throws Throwable {
        String strE;
        com.smartdigimkt.v3.g gVarA;
        if (com.smartdigimkt.m3.i.b(this.c) && TextUtils.isEmpty(gVar.a) && (gVarA = com.smartdigimkt.d5.a.a(this.d, this.c, str)) != null) {
            gVar.a = gVarA.a;
            gVar.c = gVarA.c;
        }
        a aVar = this.l;
        if (aVar != null && aVar.a()) {
            strE = this.l.c;
        } else {
            strE = e(gVar.a);
            if (!TextUtils.isEmpty(strE)) {
                this.l = a(strE);
            }
        }
        gVar.b = strE;
        a(gVar);
        if (TextUtils.isEmpty(strE)) {
            return gVar.a;
        }
        this.m.l = true;
        return strE;
    }

    private n c(String str) {
        if (this.d.t.u0() == 2) {
            com.smartdigimkt.w6.c cVar = new com.smartdigimkt.w6.c();
            cVar.c = this.c;
            cVar.h = this.d;
            cVar.f = str;
            cVar.g = this.g;
            WebLandPageActivity.a(this.b, cVar);
        } else {
            com.smartdigimkt.q3.d.f(str);
        }
        return n.a(true, "ClickUrlClickAction execute success with DEFAULT");
    }

    private void a(com.smartdigimkt.v3.g gVar) {
        com.smartdigimkt.m3.h.a().a(this.c.O(), this.c.L(), gVar);
    }

    private synchronized a a(String str) {
        a aVar;
        aVar = new a();
        aVar.c = str;
        aVar.b = this.d.t.z();
        aVar.a = System.currentTimeMillis();
        return aVar;
    }
}
