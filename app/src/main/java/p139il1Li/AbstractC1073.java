package p139il1Li;

import com.smartdigimkt.o0.b;
import io.adjoe.core.net.x;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: i丨l1Li.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC1073 {

    /* JADX INFO: renamed from: i丨l1Li.丨丨$IL1Iii */
    public class IL1Iii implements LIll {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1074 f30857IL1Iii;

        @Override // p139il1Li.LIll
        public final void a(Object obj) {
            IIi iIi = (IIi) obj;
            InterfaceC1074 interfaceC1074 = this.f30857IL1Iii;
            if (interfaceC1074 != null) {
                interfaceC1074.IL1Iii(iIi);
            }
        }

        public IL1Iii(InterfaceC1074 interfaceC1074) {
            this.f30857IL1Iii = interfaceC1074;
        }

        @Override // p139il1Li.LIll
        public final void a(Exception exc) {
            InterfaceC1074 interfaceC1074 = this.f30857IL1Iii;
            if (interfaceC1074 != null) {
                interfaceC1074.onError(exc);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p139il1Li.IIi ILil(p139il1Li.I r8, java.lang.String r9, java.lang.String r10, p139il1Li.llI r11) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p139il1Li.AbstractC1073.ILil(i丨l1Li.I丨, java.lang.String, java.lang.String, i丨l1Li.llI):i丨l1Li.I丨Ii");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static URLConnection m11106IL(I i) throws x, IOException {
        if (!i.f30780ILil.startsWith("http")) {
            StringBuilder sbIL1Iii = L111.IL1Iii("There is no HOST for the provided url: ");
            sbIL1Iii.append(i.f30780ILil);
            throw new x(sbIL1Iii.toString(), 700);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i.f30780ILil);
        Map map = i.f30781Ilil;
        if (map != null && !map.isEmpty()) {
            int i2 = 0;
            for (Map.Entry entry : i.f30781Ilil.entrySet()) {
                if (i2 == 0) {
                    try {
                        sb.append("?");
                    } catch (UnsupportedEncodingException unused) {
                    }
                } else {
                    sb.append("&");
                }
                sb.append(String.format("%s=%s", entry.getKey(), URLEncoder.encode((String) entry.getValue(), "UTF-8")));
                i2++;
            }
        }
        URLConnection uRLConnectionOpenConnection = new URL(sb.toString()).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(60000);
        uRLConnectionOpenConnection.setReadTimeout(60000);
        uRLConnectionOpenConnection.setDoInput(true);
        uRLConnectionOpenConnection.setUseCaches(i.f16558lLi1LL);
        return uRLConnectionOpenConnection;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0030: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:49), block:B:12:0x0030 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p139il1Li.IIi m11107iILLL1(p139il1Li.I r6) throws java.lang.Throwable {
        /*
            r0 = 0
            java.net.URLConnection r1 = m11106IL(r6)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            boolean r2 = r1 instanceof javax.net.ssl.HttpsURLConnection     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            if (r2 == 0) goto L51
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.lang.String r2 = r6.f30779IL1Iii     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r1.setRequestMethod(r2)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            p139il1Li.LlLLL.m11099IL(r6, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            p139il1Li.LlLLL.ILil(r6, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r1.connect()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            int r6 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2 = 200(0xc8, float:2.8E-43)
            if (r6 < r2) goto L34
            r2 = 300(0x12c, float:4.2E-43)
            if (r6 >= r2) goto L34
            i丨l1Li.I丨Ii r2 = new i丨l1Li.I丨Ii     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r3 = I1I(r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.<init>(r6, r3, r0)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L48
        L2f:
            r6 = move-exception
            r0 = r1
            goto L6d
        L32:
            r6 = move-exception
            goto L59
        L34:
            i丨l1Li.I丨Ii r2 = new i丨l1Li.I丨Ii     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            io.adjoe.core.net.x r3 = new io.adjoe.core.net.x     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r4 = "Http Error"
            java.io.InputStream r5 = r1.getErrorStream()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r5 = p139il1Li.LlLLL.IL1Iii(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r3.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.<init>(r6, r0, r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
        L48:
            r1.disconnect()
            return r2
        L4c:
            r6 = move-exception
            goto L6d
        L4e:
            r6 = move-exception
            r1 = r0
            goto L59
        L51:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.lang.String r1 = "Only Https connection allowed or set allowHttp in the HttpRequest"
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            throw r6     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
        L59:
            i丨l1Li.I丨Ii r2 = new i丨l1Li.I丨Ii     // Catch: java.lang.Throwable -> L2f
            io.adjoe.core.net.x r3 = new io.adjoe.core.net.x     // Catch: java.lang.Throwable -> L2f
            java.lang.String r4 = "HTTP request failed"
            r5 = 702(0x2be, float:9.84E-43)
            r3.<init>(r4, r6, r5)     // Catch: java.lang.Throwable -> L2f
            r2.<init>(r5, r0, r3)     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L6c
            r1.disconnect()
        L6c:
            return r2
        L6d:
            if (r0 == 0) goto L72
            r0.disconnect()
        L72:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p139il1Li.AbstractC1073.m11107iILLL1(i丨l1Li.I丨):i丨l1Li.I丨Ii");
    }

    public static String I1I(HttpURLConnection httpURLConnection) {
        if (b.d.equals(httpURLConnection.getContentEncoding())) {
            return LlLLL.IL1Iii(new GZIPInputStream(httpURLConnection.getInputStream()));
        }
        return LlLLL.IL1Iii(httpURLConnection.getInputStream());
    }

    public static void Ilil(final I i, InterfaceC1074 interfaceC1074) {
        try {
            LlLI1.m11093IL().Ilil(new Callable() { // from class: i丨l1Li.丨丨LLlI1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return AbstractC1073.m11107iILLL1(i);
                }
            }, new IL1Iii(interfaceC1074));
        } catch (Exception e) {
            interfaceC1074.onError(e);
        }
    }
}
