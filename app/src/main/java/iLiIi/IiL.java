package iLiIi;

import com.smartdigimkt.o0.b;
import io.adjoe.protection.core.m;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: iLiIi.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IiL {

    /* JADX INFO: renamed from: iLiIi.I丨iL$IL1Iii */
    public class IL1Iii implements ILL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Ll1 f30090IL1Iii;

        public IL1Iii(Ll1 ll1) {
            this.f30090IL1Iii = ll1;
        }

        @Override // iLiIi.ILL
        public final void a(Object obj) {
            I11L i11l = (I11L) obj;
            Ll1 ll1 = this.f30090IL1Iii;
            if (ll1 != null) {
                ll1.IL1Iii(i11l);
            }
        }

        @Override // iLiIi.ILL
        public final void onFailure(Exception exc) {
            Ll1 ll1 = this.f30090IL1Iii;
            if (ll1 != null) {
                ll1.onError(exc);
            }
        }
    }

    public static URLConnection I1I(lIlii lilii) throws m, IOException {
        if (!lilii.f30100ILil.startsWith("http")) {
            throw new m("There is no HOST for the provided url: " + lilii.f30100ILil, 700);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lilii.f30100ILil);
        Map map = lilii.f30101Ilil;
        if (map != null && !map.isEmpty()) {
            int i = 0;
            for (Map.Entry entry : lilii.f30101Ilil.entrySet()) {
                if (i == 0) {
                    try {
                        sb.append("?");
                    } catch (UnsupportedEncodingException unused) {
                    }
                } else {
                    sb.append("&");
                }
                sb.append(String.format("%s=%s", entry.getKey(), URLEncoder.encode((String) entry.getValue(), "UTF-8")));
                i++;
            }
        }
        URLConnection uRLConnectionOpenConnection = new URL(sb.toString()).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(lilii.f15409iILLL1);
        uRLConnectionOpenConnection.setReadTimeout(lilii.f15410lLi1LL);
        uRLConnectionOpenConnection.setDoInput(true);
        uRLConnectionOpenConnection.setUseCaches(true);
        return uRLConnectionOpenConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static iLiIi.I11L Ilil(iLiIi.lIlii r6) throws java.lang.Throwable {
        /*
            r0 = 0
            java.net.URLConnection r1 = I1I(r6)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            boolean r2 = r1 instanceof javax.net.ssl.HttpsURLConnection     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            if (r2 == 0) goto L4e
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.lang.String r2 = r6.f30099IL1Iii     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r1.setRequestMethod(r2)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            iLiIi.I11li1.m10250IL(r6, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            iLiIi.I11li1.ILil(r6, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r1.connect()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            int r6 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2 = 200(0xc8, float:2.8E-43)
            if (r6 < r2) goto L34
            r2 = 300(0x12c, float:4.2E-43)
            if (r6 >= r2) goto L34
            iLiIi.I11L r2 = new iLiIi.I11L     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r3 = ILil(r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.<init>(r6, r3, r0)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L64
        L2f:
            r6 = move-exception
            r0 = r1
            goto L68
        L32:
            r6 = move-exception
            goto L56
        L34:
            iLiIi.I11L r2 = new iLiIi.I11L     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            io.adjoe.protection.core.m r3 = new io.adjoe.protection.core.m     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r4 = "Http Error"
            java.io.InputStream r5 = r1.getErrorStream()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r5 = iLiIi.I11li1.IL1Iii(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r3.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.<init>(r6, r0, r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L64
        L49:
            r6 = move-exception
            goto L68
        L4b:
            r6 = move-exception
            r1 = r0
            goto L56
        L4e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.lang.String r1 = "Only Https connection allowed or set allowHttp in the HttpRequest"
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            throw r6     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
        L56:
            iLiIi.I11L r2 = new iLiIi.I11L     // Catch: java.lang.Throwable -> L2f
            io.adjoe.protection.core.m r3 = new io.adjoe.protection.core.m     // Catch: java.lang.Throwable -> L2f
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L2f
            r6 = 702(0x2be, float:9.84E-43)
            r2.<init>(r6, r0, r3)     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L67
        L64:
            r1.disconnect()
        L67:
            return r2
        L68:
            if (r0 == 0) goto L6d
            r0.disconnect()
        L6d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: iLiIi.IiL.Ilil(iLiIi.lI丨lii):iLiIi.I11L");
    }

    public static String ILil(HttpURLConnection httpURLConnection) {
        if (b.d.equals(httpURLConnection.getContentEncoding())) {
            return I11li1.IL1Iii(new GZIPInputStream(httpURLConnection.getInputStream()));
        }
        return I11li1.IL1Iii(httpURLConnection.getInputStream());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m10260IL(final lIlii lilii, Ll1 ll1) {
        try {
            IL.m10251IL().m10258lLi1LL(new Callable() { // from class: iLiIi.iI丨LLL1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return IiL.Ilil(lilii);
                }
            }, new IL1Iii(ll1));
        } catch (Exception e) {
            ll1.onError(e);
        }
    }
}
