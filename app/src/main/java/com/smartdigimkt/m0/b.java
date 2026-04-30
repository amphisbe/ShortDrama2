package com.smartdigimkt.m0;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.safedk.android.a.g;
import com.smartdigimkt.h0.j;
import com.smartdigimkt.k0.c;
import com.smartdigimkt.l0.f;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b implements com.smartdigimkt.m0.a {
    private static final int c = 100;
    private com.smartdigimkt.k0.a a;
    private SSLSocketFactory b;

    private static boolean a(int i, int i2) {
        if (i != 4) {
            return ((100 <= i2 && i2 < 200) || i2 == 204 || i2 == 304) ? false : true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    public static class a extends FilterInputStream implements AutoCloseable {
        private final HttpURLConnection a;

        public a(HttpURLConnection httpURLConnection) {
            super(b.b(httpURLConnection));
            this.a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.a.disconnect();
        }
    }

    public b(SSLSocketFactory sSLSocketFactory, com.smartdigimkt.k0.a aVar) {
        this.b = sSLSocketFactory;
        this.a = aVar;
    }

    private static void b(HttpURLConnection httpURLConnection, j<?> jVar) throws IOException {
        switch (jVar.i()) {
            case 0:
                httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                return;
            case 1:
                httpURLConnection.setRequestMethod("POST");
                a(httpURLConnection, jVar);
                return;
            case 2:
                httpURLConnection.setRequestMethod(g.f);
                a(httpURLConnection, jVar);
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                a(httpURLConnection, jVar);
                httpURLConnection.setRequestMethod("PATCH");
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    @Override // com.smartdigimkt.m0.a
    public com.smartdigimkt.n0.b a(j<?> jVar) throws IOException {
        HttpURLConnection httpURLConnectionA = a(new URL(jVar.o()), jVar);
        try {
            for (Map.Entry<String, String> entry : jVar.h().entrySet()) {
                httpURLConnectionA.setRequestProperty(entry.getKey(), entry.getValue());
            }
            b(httpURLConnectionA, jVar);
            int responseCode = httpURLConnectionA.getResponseCode();
            if (responseCode != -1) {
                if (!a(jVar.i(), responseCode)) {
                    com.smartdigimkt.n0.b bVar = new com.smartdigimkt.n0.b(responseCode, a(httpURLConnectionA.getHeaderFields()));
                    httpURLConnectionA.disconnect();
                    return bVar;
                }
                return new com.smartdigimkt.n0.b(responseCode, a(httpURLConnectionA.getHeaderFields()), new a(httpURLConnectionA));
            }
            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
        } catch (Throwable th) {
            if (0 == 0) {
                httpURLConnectionA.disconnect();
            }
            throw th;
        }
    }

    public static List<c> a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new c(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    public HttpURLConnection a(URL url) throws IOException {
        HttpURLConnection httpURLConnection;
        com.smartdigimkt.k0.a aVar = this.a;
        if (aVar != null && !TextUtils.isEmpty(aVar.b) && !TextUtils.isEmpty(this.a.c)) {
            Proxy.Type type = Proxy.Type.HTTP;
            com.smartdigimkt.k0.a aVar2 = this.a;
            httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(type, new InetSocketAddress(aVar2.b, Integer.valueOf(aVar2.c).intValue())));
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }

    private HttpURLConnection a(URL url, j<?> jVar) throws IOException {
        SSLSocketFactory sSLSocketFactory;
        HttpURLConnection httpURLConnectionA = a(url);
        int iN = jVar.n();
        httpURLConnectionA.setConnectTimeout(iN);
        httpURLConnectionA.setReadTimeout(iN);
        httpURLConnectionA.setUseCaches(false);
        httpURLConnectionA.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.b) != null) {
            ((HttpsURLConnection) httpURLConnectionA).setSSLSocketFactory(sSLSocketFactory);
        }
        return httpURLConnectionA;
    }

    private static void a(HttpURLConnection httpURLConnection, j<?> jVar) throws IOException {
        byte[] bArrG = jVar.g();
        if (bArrG != null) {
            boolean z = jVar instanceof f;
            if (z) {
                httpURLConnection.setChunkedStreamingMode(2048);
            }
            httpURLConnection.setDoOutput(true);
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.write(bArrG);
            if (z) {
                jVar.a((OutputStream) dataOutputStream);
            }
            dataOutputStream.close();
        }
    }
}
