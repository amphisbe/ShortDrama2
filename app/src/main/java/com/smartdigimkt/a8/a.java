package com.smartdigimkt.a8;

import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.smartdigimkt.z7.c;
import com.smartdigimkt.z7.f;
import com.smartdigimkt.z7.i;
import com.smartdigimkt.z7.j;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a extends com.smartdigimkt.z7.a {
    private static final String c = "POST";
    private static final String d = "GET";
    private boolean b;

    @Override // com.smartdigimkt.z7.b
    public void a(i iVar, c cVar) {
    }

    @Override // com.smartdigimkt.z7.b
    public void cancel() {
        this.b = true;
    }

    private j b(i iVar) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        byte[] bArr;
        j.b bVarA = new j.b().a(iVar);
        InputStream inputStream = null;
        try {
        } catch (Throwable th) {
            th = th;
            httpURLConnection = null;
        }
        if (this.b) {
            bVarA.a(new InterruptedException("canceled"));
            return bVarA.a();
        }
        httpURLConnection = (HttpURLConnection) new URL(iVar.a).openConnection();
        try {
            String str = iVar.b;
            if (TextUtils.isEmpty(str)) {
                str = "GET";
            }
            httpURLConnection.setRequestMethod(str);
            if ("POST".equals(str)) {
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
            } else if ("GET".equals(str)) {
                httpURLConnection.setInstanceFollowRedirects(false);
            }
            httpURLConnection.setConnectTimeout((int) this.a.e);
            httpURLConnection.setReadTimeout((int) this.a.a);
            Map<String, String> map = iVar.e;
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : iVar.e.entrySet()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            httpURLConnection.connect();
            if ("POST".equals(str) && (bArr = iVar.c) != null) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.close();
            }
            responseCode = httpURLConnection.getResponseCode();
            bVarA.a(responseCode);
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Throwable unused) {
                    bVarA.a(th);
                    return bVarA.a();
                }
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            bVarA.a(th);
        }
        if (responseCode == 200) {
            if (!this.b) {
                bVarA.a(new b(httpURLConnection, a(httpURLConnection)));
                return bVarA.a();
            }
            bVarA.a(new InterruptedException("canceled"));
            httpURLConnection.disconnect();
            return bVarA.a();
        }
        if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
            bVarA.a(httpURLConnection.getHeaderFields());
        } else if (this.b) {
            bVarA.a(new InterruptedException("canceled"));
        } else {
            String headerField = httpURLConnection.getHeaderField(RtspHeaders.LOCATION);
            if (headerField != null && headerField.toLowerCase().startsWith("http")) {
                iVar.a = headerField;
                httpURLConnection.disconnect();
                return b(iVar);
            }
        }
        httpURLConnection.disconnect();
        return bVarA.a();
    }

    @Override // com.smartdigimkt.z7.b
    public j a(i iVar) {
        return b(iVar);
    }

    public a(f fVar) {
        super(fVar);
    }

    public InputStream a(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception unused) {
        }
        if (!com.smartdigimkt.o0.b.d.equalsIgnoreCase(httpURLConnection.getHeaderField(RtspHeaders.CONTENT_ENCODING))) {
            return inputStream;
        }
        try {
            byte[] bArr = new byte[2];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedInputStream.mark(2);
            int i = bufferedInputStream.read(bArr);
            bufferedInputStream.reset();
            return (i == -1 || (((bArr[1] & 255) << 8) | (bArr[0] & 255)) != 35615) ? bufferedInputStream : new GZIPInputStream(bufferedInputStream);
        } catch (Exception unused2) {
            return inputStream;
        }
    }
}
