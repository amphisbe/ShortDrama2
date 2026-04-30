package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb extends InputStream implements AutoCloseable {
    private InterfaceC0334gb ax;
    private final InputStream gb;
    private long gq = -1;
    private boolean jK = false;
    private final ByteArrayOutputStream pFY = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.adr.utils.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0334gb {
        void onString(String str);
    }

    public gb gb(InterfaceC0334gb interfaceC0334gb) {
        this.ax = interfaceC0334gb;
        return this;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.gb.mark(i);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.gb.read();
        if (i >= 0) {
            try {
                this.pFY.write(i);
                gb();
            } catch (Throwable unused) {
            }
        }
        return i;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.gb.reset();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.gb.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.gb.close();
        try {
            gb();
        } catch (Throwable unused) {
        }
    }

    public gb gb(long j) {
        this.gq = j;
        return this;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.gb.markSupported();
    }

    public String pFY() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(this.pFY.toByteArray())), StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        return this.gb.skip(j);
    }

    public gb(InputStream inputStream) {
        this.gb = inputStream;
    }

    public gb gb(boolean z) {
        this.jK = z;
        return this;
    }

    public String gb() {
        String string;
        if (this.gq > 0 && this.pFY.size() >= this.gq) {
            if (this.jK) {
                string = pFY();
            } else {
                string = this.pFY.toString();
            }
            InterfaceC0334gb interfaceC0334gb = this.ax;
            if (interfaceC0334gb != null) {
                interfaceC0334gb.onString(string);
            }
            return string;
        }
        return "";
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i = this.gb.read(bArr);
        try {
            this.pFY.write(bArr, 0, i);
            gb();
        } catch (Throwable unused) {
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.gb.read(bArr, i, i2);
        try {
            this.pFY.write(bArr, i, i3);
            gb();
        } catch (Throwable unused) {
        }
        return i3;
    }
}
