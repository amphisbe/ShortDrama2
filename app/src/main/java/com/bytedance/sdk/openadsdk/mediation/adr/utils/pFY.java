package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import android.os.Build;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY extends Reader implements AutoCloseable {
    private gb ax;
    private final Reader gb;
    private final CharArrayWriter pFY = new CharArrayWriter();

    public interface gb {
        void onString(String str);
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        gb gbVar;
        Reader reader = this.gb;
        boolean z = false;
        if (reader == null) {
            return 0;
        }
        int i3 = reader.read(cArr, i, i2);
        try {
            this.pFY.write(cArr, i, i3);
            if (cArr.length > 0 && i3 > 0 && cArr[i3 - 1] == '}') {
                z = true;
            }
            if ((i3 == -1 || i3 < cArr.length || z) && (gbVar = this.ax) != null) {
                gbVar.onString(this.pFY.toString());
            }
        } catch (Throwable unused) {
        }
        return i3;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Reader reader = this.gb;
        if (reader != null) {
            reader.close();
        }
    }

    public pFY gb(gb gbVar) {
        this.ax = gbVar;
        return this;
    }

    @Override // java.io.Reader
    public void mark(int i) throws IOException {
        Reader reader = this.gb;
        if (reader != null) {
            reader.mark(i);
        }
        super.mark(i);
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        Reader reader = this.gb;
        return reader != null ? reader.markSupported() : super.markSupported();
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        Reader reader = this.gb;
        return reader != null ? reader.ready() : super.ready();
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        Reader reader = this.gb;
        if (reader != null) {
            reader.reset();
        }
        super.reset();
    }

    @Override // java.io.Reader
    public long skip(long j) throws IOException {
        Reader reader = this.gb;
        return reader != null ? reader.skip(j) : super.skip(j);
    }

    @Override // java.io.Reader
    public long transferTo(Writer writer) throws IOException {
        Reader reader = this.gb;
        return (reader == null || Build.VERSION.SDK_INT < 33) ? super.transferTo(writer) : reader.transferTo(writer);
    }

    public pFY(Reader reader) {
        this.gb = reader;
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        Reader reader = this.gb;
        if (reader != null) {
            return reader.read(charBuffer);
        }
        return super.read(charBuffer);
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        Reader reader = this.gb;
        if (reader != null) {
            return reader.read();
        }
        return super.read();
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        Reader reader = this.gb;
        if (reader != null) {
            return reader.read(cArr);
        }
        return super.read(cArr);
    }
}
