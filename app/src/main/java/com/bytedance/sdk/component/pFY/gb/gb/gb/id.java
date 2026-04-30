package com.bytedance.sdk.component.pFY.gb.gb.gb;

import com.bytedance.sdk.component.pFY.gb.kf;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class id extends kf {
    HttpURLConnection gb;
    InputStream pFY;

    public id(HttpURLConnection httpURLConnection) throws IOException {
        this.gb = httpURLConnection;
        this.pFY = new Czi(PangleNetworkBridge.urlConnectionGetInputStream(httpURLConnection), httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.pFY.gb.kf
    public InputStream ax() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.kf, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.pFY.close();
            PangleNetworkBridge.httpUrlConnectionDisconnect(this.gb);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.pFY.gb.kf
    public long gb() {
        try {
            return this.gb.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.pFY.gb.kf
    public byte[] gq() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = this.pFY.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.pFY.gb.kf
    public com.bytedance.sdk.component.pFY.gb.id jK() {
        if (this.gb.getContentType() != null) {
            return com.bytedance.sdk.component.pFY.gb.id.gb(this.gb.getContentType());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.kf
    public String pFY() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.pFY));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
                stringBuffer.append(line + IOUtils.LINE_SEPARATOR_UNIX);
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public id(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.gb = httpURLConnection;
        this.pFY = new Czi(inputStream, httpURLConnection);
    }
}
