package com.smartdigimkt.n4;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.smartdigimkt.n4.s;
import com.smartdigimkt.p4.f0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class p implements s {
    public static final int r = 8000;
    public static final int s = 8000;
    private static final String t = "DefaultHttpDataSource";
    private static final int u = 20;
    private static final long v = 2048;
    private static final Pattern w = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private static final AtomicReference<byte[]> x = new AtomicReference<>();
    private final boolean b;
    private final int c;
    private final int d;
    private final String e;
    private final com.smartdigimkt.p4.u<String> f;
    private final s.g g;
    private final s.g h;
    private final a0<? super p> i;
    private k j;
    private HttpURLConnection k;
    private InputStream l;
    private boolean m;
    private long n;
    private long o;
    private long p;
    private long q;

    public p(String str, com.smartdigimkt.p4.u<String> uVar) {
        this(str, uVar, null);
    }

    @Override // com.smartdigimkt.n4.s
    public Map<String, List<String>> a() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.smartdigimkt.n4.s
    public void b() {
        this.h.a();
    }

    @Override // com.smartdigimkt.n4.s, com.smartdigimkt.n4.h
    public void close() throws s.d {
        try {
            if (this.l != null) {
                a(this.k, e());
                try {
                    this.l.close();
                } catch (IOException e) {
                    throw new s.d(e, this.j, 3);
                }
            }
        } finally {
            this.l = null;
            g();
            if (this.m) {
                this.m = false;
                a0<? super p> a0Var = this.i;
                if (a0Var != null) {
                    a0Var.a(this);
                }
            }
        }
    }

    public p(String str, com.smartdigimkt.p4.u<String> uVar, a0<? super p> a0Var) {
        this(str, uVar, a0Var, 8000, 8000);
    }

    private HttpURLConnection b(k kVar) throws IOException {
        HttpURLConnection httpURLConnectionA;
        URL url = new URL(kVar.a.toString());
        byte[] bArr = kVar.b;
        long j = kVar.d;
        long j2 = kVar.e;
        boolean zA = kVar.a(1);
        if (!this.b) {
            return a(url, bArr, j, j2, zA, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 20) {
                throw new NoRouteToHostException("Too many redirects: " + i2);
            }
            long j3 = j2;
            boolean z = zA;
            long j4 = j;
            httpURLConnectionA = a(url, bArr, j4, j3, z, false);
            j = j4;
            j2 = j3;
            zA = z;
            int responseCode = httpURLConnectionA.getResponseCode();
            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && (bArr != null || (responseCode != 307 && responseCode != 308))) {
                break;
            }
            String headerField = httpURLConnectionA.getHeaderField(RtspHeaders.LOCATION);
            httpURLConnectionA.disconnect();
            url = a(url, headerField);
            bArr = null;
            i = i2;
        }
        return httpURLConnectionA;
    }

    private void g() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused) {
            }
            this.k = null;
        }
    }

    private void i() throws IOException {
        if (this.p == this.n) {
            return;
        }
        byte[] andSet = x.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j = this.p;
            long j2 = this.n;
            if (j == j2) {
                x.set(andSet);
                return;
            }
            int i = this.l.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (i == -1) {
                throw new EOFException();
            }
            this.p += (long) i;
            a0<? super p> a0Var = this.i;
            if (a0Var != null) {
                a0Var.a(this, i);
            }
        }
    }

    @Override // com.smartdigimkt.n4.s
    public void a(String str, String str2) {
        com.smartdigimkt.p4.a.a(str);
        com.smartdigimkt.p4.a.a(str2);
        this.h.a(str, str2);
    }

    @Override // com.smartdigimkt.n4.h
    public Uri c() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final long d() {
        return this.q;
    }

    public final long e() {
        long j = this.o;
        return j == -1 ? j : j - this.q;
    }

    public final long f() {
        return this.p;
    }

    public final HttpURLConnection h() {
        return this.k;
    }

    public p(String str, com.smartdigimkt.p4.u<String> uVar, a0<? super p> a0Var, int i, int i2) {
        this(str, uVar, a0Var, i, i2, false, null);
    }

    public p(String str, com.smartdigimkt.p4.u<String> uVar, a0<? super p> a0Var, int i, int i2, boolean z, s.g gVar) {
        this.e = com.smartdigimkt.p4.a.a(str);
        this.f = uVar;
        this.i = a0Var;
        this.h = new s.g();
        this.c = i;
        this.d = i2;
        this.b = z;
        this.g = gVar;
    }

    @Override // com.smartdigimkt.n4.s
    public void a(String str) {
        com.smartdigimkt.p4.a.a(str);
        this.h.a(str);
    }

    @Override // com.smartdigimkt.n4.s, com.smartdigimkt.n4.h
    public long a(k kVar) throws s.d {
        this.j = kVar;
        long j = 0;
        this.q = 0L;
        this.p = 0L;
        try {
            HttpURLConnection httpURLConnectionB = b(kVar);
            this.k = httpURLConnectionB;
            try {
                int responseCode = httpURLConnectionB.getResponseCode();
                if (responseCode >= 200 && responseCode <= 299) {
                    String contentType = this.k.getContentType();
                    com.smartdigimkt.p4.u<String> uVar = this.f;
                    if (uVar != null && !uVar.a(contentType)) {
                        g();
                        throw new s.e(contentType, kVar);
                    }
                    if (responseCode == 200) {
                        long j2 = kVar.d;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.n = j;
                    if (!kVar.a(1)) {
                        long j3 = kVar.e;
                        if (j3 != -1) {
                            this.o = j3;
                        } else {
                            long jA = a(this.k);
                            this.o = jA != -1 ? jA - this.n : -1L;
                        }
                    } else {
                        this.o = kVar.e;
                    }
                    try {
                        this.l = this.k.getInputStream();
                        this.m = true;
                        a0<? super p> a0Var = this.i;
                        if (a0Var != null) {
                            a0Var.a(this, kVar);
                        }
                        return this.o;
                    } catch (IOException e) {
                        g();
                        throw new s.d(e, kVar, 1);
                    }
                }
                Map<String, List<String>> headerFields = this.k.getHeaderFields();
                g();
                s.f fVar = new s.f(responseCode, headerFields, kVar);
                if (responseCode == 416) {
                    fVar.initCause(new i(0));
                    throw fVar;
                }
                throw fVar;
            } catch (IOException e2) {
                g();
                throw new s.d("Unable to connect to " + kVar.a.toString(), e2, kVar, 1);
            }
        } catch (IOException e3) {
            throw new s.d("Unable to connect to " + kVar.a.toString(), e3, kVar, 1);
        }
    }

    private int b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.o;
        if (j != -1) {
            long j2 = j - this.q;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = this.l.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.o == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.q += (long) i3;
        a0<? super p> a0Var = this.i;
        if (a0Var != null) {
            a0Var.a(this, i3);
        }
        return i3;
    }

    @Override // com.smartdigimkt.n4.s, com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) throws s.d {
        try {
            i();
            return b(bArr, i, i2);
        } catch (IOException e) {
            throw new s.d(e, this.j, 2);
        }
    }

    private HttpURLConnection a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.c);
        httpURLConnection.setReadTimeout(this.d);
        s.g gVar = this.g;
        if (gVar != null) {
            for (Map.Entry<String, String> entry : gVar.b().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.h.b().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.e);
        if (!z) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod("POST");
            if (bArr.length == 0) {
                httpURLConnection.connect();
                return httpURLConnection;
            }
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            return httpURLConnection;
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    private static URL a(URL url, String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if ("https".equals(protocol) || "http".equals(protocol)) {
                return url2;
            }
            throw new ProtocolException("Unsupported protocol redirect: " + protocol);
        }
        throw new ProtocolException("Null location redirect");
    }

    private static long a(HttpURLConnection httpURLConnection) {
        long j;
        String headerField = httpURLConnection.getHeaderField(RtspHeaders.CONTENT_LENGTH);
        if (TextUtils.isEmpty(headerField)) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(headerField);
            } catch (NumberFormatException unused) {
                j = -1;
            }
        }
        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(headerField2)) {
            return j;
        }
        Matcher matcher = w.matcher(headerField2);
        if (!matcher.find()) {
            return j;
        }
        try {
            long j2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            return j < 0 ? j2 : j != j2 ? Math.max(j, j2) : j;
        } catch (NumberFormatException unused2) {
            return j;
        }
    }

    private static void a(HttpURLConnection httpURLConnection, long j) {
        int i = f0.a;
        if (i == 19 || i == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", null);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, null);
                }
            } catch (Exception unused) {
            }
        }
    }
}
