package p048LIl;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I1I extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final Queue f1436L11 = Ll1.m2071lLi1LL(0);

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public InputStream f1437ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public IOException f1438;

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f1437ill.read();
        } catch (IOException e) {
            this.f1438 = e;
            throw e;
        }
    }

    public void release() {
        this.f1438 = null;
        this.f1437ill = null;
        Queue queue = f1436L11;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f1437ill.reset();
    }

    public static I1I I1I(InputStream inputStream) {
        I1I i1i;
        Queue queue = f1436L11;
        synchronized (queue) {
            i1i = (I1I) queue.poll();
        }
        if (i1i == null) {
            i1i = new I1I();
        }
        i1i.m2050IL(inputStream);
        return i1i;
    }

    public IOException ILil() {
        return this.f1438;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2050IL(InputStream inputStream) {
        this.f1437ill = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f1437ill.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1437ill.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f1437ill.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f1437ill.markSupported();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return this.f1437ill.skip(j);
        } catch (IOException e) {
            this.f1438 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f1437ill.read(bArr);
        } catch (IOException e) {
            this.f1438 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f1437ill.read(bArr, i, i2);
        } catch (IOException e) {
            this.f1438 = e;
            throw e;
        }
    }
}
