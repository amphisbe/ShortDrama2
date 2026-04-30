package com.bytedance.sdk.component.pFY.gb.gb.gb;

import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Czi extends InputStream implements AutoCloseable {
    InputStream gb;
    HttpURLConnection pFY;

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            inputStream.mark(i);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            inputStream.close();
            this.gb = null;
        }
        HttpURLConnection httpURLConnection = this.pFY;
        if (httpURLConnection != null) {
            PangleNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            this.pFY = null;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            return inputStream.skip(j);
        }
        return 0L;
    }

    public Czi(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.gb = inputStream;
        this.pFY = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        InputStream inputStream = this.gb;
        if (inputStream != null) {
            return inputStream.read(bArr, i, i2);
        }
        return 0;
    }
}
