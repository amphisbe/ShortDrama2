package com.bytedance.adsdk.pFY.gq;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb implements gq, AutoCloseable {
    private final HttpURLConnection gb;

    @Override // com.bytedance.adsdk.pFY.gq.gq
    public boolean gb() {
        try {
            return this.gb.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    private String gb(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.adsdk.pFY.gq.gq
    public String ax() {
        return this.gb.getContentType();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.gb.disconnect();
    }

    @Override // com.bytedance.adsdk.pFY.gq.gq
    public InputStream pFY() throws IOException {
        return this.gb.getInputStream();
    }

    public gb(HttpURLConnection httpURLConnection) {
        this.gb = httpURLConnection;
    }

    @Override // com.bytedance.adsdk.pFY.gq.gq
    public String gq() {
        try {
            if (gb()) {
                return null;
            }
            return "Unable to fetch " + this.gb.getURL() + ". Failed with " + this.gb.getResponseCode() + IOUtils.LINE_SEPARATOR_UNIX + gb(this.gb);
        } catch (IOException e) {
            return e.getMessage();
        }
    }
}
