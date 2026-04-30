package com.smartdigimkt.o;

import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class f {
    private static final String f = "f";
    private static final int g = 60000;
    private com.smartdigimkt.n1.a a;
    private String b;
    private boolean c = true;
    private final int d = 3145728;
    private com.smartdigimkt.p.a e;

    public void a(boolean z) {
        this.c = z;
    }

    public com.smartdigimkt.p.a a(String str, boolean z, boolean z2, com.smartdigimkt.x.d dVar) {
        HttpURLConnection httpURLConnection;
        int i;
        HttpURLConnection httpURLConnection2 = null;
        if (!URLUtil.isNetworkUrl(str)) {
            return null;
        }
        String strReplace = str.replace(" ", "%20");
        this.e = new com.smartdigimkt.p.a();
        try {
            httpURLConnection = (HttpURLConnection) new URL(strReplace).openConnection();
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
            if ((!z && !z2) || dVar == null) {
                httpURLConnection.setRequestProperty("User-Agent", com.smartdigimkt.n8.c.w());
            }
            if (z && dVar != null && dVar.z2() == 1) {
                httpURLConnection.setRequestProperty("User-Agent", com.smartdigimkt.n8.c.w());
            }
            if (z2 && dVar != null && dVar.O0() == 1) {
                httpURLConnection.setRequestProperty("User-Agent", com.smartdigimkt.n8.c.w());
            }
            httpURLConnection.setRequestProperty("Accept-Encoding", com.smartdigimkt.o0.b.d);
            if (this.a.u1() && !TextUtils.isEmpty(this.b)) {
                httpURLConnection.setRequestProperty("referer", this.b);
            }
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.connect();
            this.e.a = httpURLConnection.getHeaderField(RtspHeaders.LOCATION);
            this.e.d = httpURLConnection.getHeaderField("Referer");
            this.e.f = httpURLConnection.getResponseCode();
            this.e.b = httpURLConnection.getContentType();
            this.e.e = httpURLConnection.getContentLength();
            this.e.c = httpURLConnection.getContentEncoding();
            boolean zEqualsIgnoreCase = com.smartdigimkt.o0.b.d.equalsIgnoreCase(this.e.c);
            com.smartdigimkt.p.a aVar = this.e;
            if (aVar.f == 200 && this.c && (i = aVar.e) > 0 && i < 3145728 && !TextUtils.isEmpty(strReplace)) {
                try {
                    String strA = a(httpURLConnection.getInputStream(), zEqualsIgnoreCase);
                    if (!TextUtils.isEmpty(strA)) {
                        byte[] bytes = strA.getBytes();
                        if (bytes.length > 0 && bytes.length < 3145728) {
                            this.e.g = strA.trim();
                        }
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
            this.b = strReplace;
            httpURLConnection.disconnect();
            return this.e;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection2 = httpURLConnection;
            try {
                this.e.h = th.getMessage();
                return this.e;
            } finally {
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            }
        }
    }

    public f() {
        com.smartdigimkt.n1.a aVarC = com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a());
        this.a = aVarC;
        if (aVarC == null) {
            this.a = com.smartdigimkt.n1.b.b().a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0036 A[Catch: all -> 0x000f, TryCatch #5 {all -> 0x000f, blocks: (B:4:0x0008, B:9:0x0013, B:23:0x0032, B:25:0x0036, B:26:0x0043), top: B:45:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048 A[Catch: Exception -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x002f, blocks: (B:18:0x002b, B:28:0x0048), top: B:41:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.io.InputStream r4, boolean r5) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            if (r5 == 0) goto L13
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r5.<init>(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r4 = r5
            goto L13
        Lf:
            r4 = move-exception
            goto L54
        L11:
            r4 = move-exception
            goto L32
        L13:
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r2.<init>(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
        L1d:
            java.lang.String r4 = r5.readLine()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            if (r4 == 0) goto L2b
            r0.append(r4)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            goto L1d
        L27:
            r4 = move-exception
            goto L55
        L29:
            r4 = move-exception
            goto L31
        L2b:
            r5.close()     // Catch: java.lang.Exception -> L2f
            goto L4f
        L2f:
            r4 = move-exception
            goto L4c
        L31:
            r1 = r5
        L32:
            com.smartdigimkt.p.a r5 = r3.e     // Catch: java.lang.Throwable -> Lf
            if (r5 != 0) goto L43
            com.smartdigimkt.p.a r5 = new com.smartdigimkt.p.a     // Catch: java.lang.Throwable -> Lf
            r5.<init>()     // Catch: java.lang.Throwable -> Lf
            r3.e = r5     // Catch: java.lang.Throwable -> Lf
            java.lang.String r2 = r4.getMessage()     // Catch: java.lang.Throwable -> Lf
            r5.h = r2     // Catch: java.lang.Throwable -> Lf
        L43:
            r4.getMessage()     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto L4f
            r1.close()     // Catch: java.lang.Exception -> L2f
            goto L4f
        L4c:
            r4.getMessage()
        L4f:
            java.lang.String r4 = r0.toString()
            return r4
        L54:
            r5 = r1
        L55:
            if (r5 == 0) goto L5f
            r5.close()     // Catch: java.lang.Exception -> L5b
            goto L5f
        L5b:
            r5 = move-exception
            r5.getMessage()
        L5f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.o.f.a(java.io.InputStream, boolean):java.lang.String");
    }
}
