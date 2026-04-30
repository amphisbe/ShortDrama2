package p237i11i;

import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import com.thinkup.core.common.n.mo;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import l1Lll.I1I;
import l1Lll.IL;
import lL.Lil;
import lL.LlLI1;

/* JADX INFO: renamed from: 丨i1丨1i.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C3801il implements LlLI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final HostnameVerifier f33544I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f33545IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LlLI1 f33546ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public llL1ii f33547Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final TrustManager[] f19792IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public InputStream f19793iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public HttpURLConnection f19794lLi1LL;

    public C3801il(String str, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, IL.IL1Iii(), hostnameVerifier, trustManagerArr);
    }

    @Override // p237i11i.LlLI1
    public void IL1Iii(long j) throws ProxyCacheException {
        try {
            HttpURLConnection httpURLConnectionM16365iILLL1 = m16365iILLL1(j, -1);
            this.f19794lLi1LL = httpURLConnectionM16365iILLL1;
            String contentType = httpURLConnectionM16365iILLL1.getContentType();
            this.f19793iILLL1 = new BufferedInputStream(this.f19794lLi1LL.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f19794lLi1LL;
            llL1ii lll1ii = new llL1ii(this.f33547Ilil.f33541IL1Iii, m16364IiL(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.f33547Ilil = lll1ii;
            this.f33545IL1Iii.ILil(lll1ii.f33541IL1Iii, lll1ii);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.f33547Ilil.f33541IL1Iii + " with offset " + j, e);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized String m16363IL() {
        try {
            if (TextUtils.isEmpty(this.f33547Ilil.f33540I1I)) {
                ILil();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33547Ilil.f33540I1I;
    }

    @Override // p237i11i.LlLI1
    public synchronized long length() {
        try {
            if (this.f33547Ilil.f33542ILil == -2147483648L) {
                ILil();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33547Ilil.f33542ILil;
    }

    public C3801il(String str, I1I i1i, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, i1i, new Lil(), hostnameVerifier, trustManagerArr);
    }

    public final long I1I(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(RtspHeaders.CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ILil() throws java.lang.Throwable {
        /*
            r7 = this;
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r7.m16365iILLL1(r0, r2)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L35
            long r1 = r7.I1I(r0)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            java.lang.String r4 = r0.getContentType()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            丨i1丨1i.ll丨L1ii r5 = new 丨i1丨1i.ll丨L1ii     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            丨i1丨1i.ll丨L1ii r6 = r7.f33547Ilil     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            java.lang.String r6 = r6.f33541IL1Iii     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            r5.<init>(r6, r1, r4)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            r7.f33547Ilil = r5     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            l1Lll.I1I r1 = r7.f33545IL1Iii     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            java.lang.String r2 = r5.f33541IL1Iii     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            r1.ILil(r2, r5)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30
            p237i11i.Lil.I1I(r3)
            r0.disconnect()
            return
        L2e:
            r1 = move-exception
            goto L58
        L30:
            r1 = move-exception
            goto L37
        L32:
            r1 = move-exception
            r0 = r3
            goto L58
        L35:
            r1 = move-exception
            r0 = r3
        L37:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r2.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = "Error fetching info from "
            r2.append(r4)     // Catch: java.lang.Throwable -> L2e
            丨i1丨1i.ll丨L1ii r4 = r7.f33547Ilil     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = r4.f33541IL1Iii     // Catch: java.lang.Throwable -> L2e
            r2.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2e
            p237i11i.iILLL1.ILil(r2, r1)     // Catch: java.lang.Throwable -> L2e
            p237i11i.Lil.I1I(r3)
            if (r0 == 0) goto L57
            r0.disconnect()
        L57:
            return
        L58:
            p237i11i.Lil.I1I(r3)
            if (r0 == 0) goto L60
            r0.disconnect()
        L60:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p237i11i.C3801il.ILil():void");
    }

    public String Ilil() {
        return this.f33547Ilil.f33541IL1Iii;
    }

    @Override // p237i11i.LlLI1
    public void close() {
        HttpURLConnection httpURLConnection = this.f19794lLi1LL;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                iILLL1.ILil("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me https://github.com/danikula or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me https://github.com/danikula or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final HttpURLConnection m16365iILLL1(long j, int i) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.f33547Ilil.f33541IL1Iii;
        int i2 = 0;
        do {
            if (!headerField.startsWith("https") || this.f33544I1I == null || this.f19792IL == null) {
                httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f33544I1I);
                try {
                    SSLContext sSLContext = SSLContext.getInstance("SSL");
                    sSLContext.init(null, this.f19792IL, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f33544I1I);
                } catch (KeyManagementException | NoSuchAlgorithmException e) {
                    e.printStackTrace();
                }
            }
            m16366lLi1LL(httpURLConnection, headerField);
            if (j > 0) {
                if (j > 2147483647L) {
                    String strValueOf = String.valueOf(j);
                    httpURLConnection.setRequestProperty("Range", "bytes=" + (strValueOf.contains(mo.ono) ? Long.valueOf(strValueOf.substring(0, strValueOf.indexOf(mo.ono))).longValue() : j) + "-");
                } else {
                    httpURLConnection.setRequestProperty("Range", "bytes=" + ((int) j) + "-");
                }
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField(RtspHeaders.LOCATION);
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m16366lLi1LL(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> mapIL1Iii = this.f33546ILil.IL1Iii(str);
        if (mapIL1Iii == null) {
            return;
        }
        iILLL1.IL1Iii("****** injectCustomHeaders ****** :" + mapIL1Iii.size());
        for (Map.Entry<String, String> entry : mapIL1Iii.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    @Override // p237i11i.LlLI1
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f19793iILLL1;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.f33547Ilil.f33541IL1Iii + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new InterruptedProxyCacheException("Reading source " + this.f33547Ilil.f33541IL1Iii + " is interrupted", e);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading data from " + this.f33547Ilil.f33541IL1Iii, e2);
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f33547Ilil + "}";
    }

    public C3801il(String str, I1I i1i, LlLI1 llLI1, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f33545IL1Iii = (I1I) lIiI.m16359IL(i1i);
        this.f33546ILil = (LlLI1) lIiI.m16359IL(llLI1);
        this.f33544I1I = hostnameVerifier;
        this.f19792IL = trustManagerArr;
        llL1ii lll1ii = i1i.get(str);
        this.f33547Ilil = lll1ii == null ? new llL1ii(str, -2147483648L, Lil.m16350iILLL1(str)) : lll1ii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final long m16364IiL(HttpURLConnection httpURLConnection, long j, int i) {
        long jI1I = I1I(httpURLConnection);
        if (i == 200) {
            return jI1I;
        }
        if (i == 206) {
            return jI1I + j;
        }
        return this.f33547Ilil.f33542ILil;
    }

    public C3801il(C3801il c3801il) {
        this.f33547Ilil = c3801il.f33547Ilil;
        this.f33545IL1Iii = c3801il.f33545IL1Iii;
        this.f33546ILil = c3801il.f33546ILil;
        this.f19792IL = c3801il.f19792IL;
        this.f33544I1I = c3801il.f33544I1I;
    }
}
