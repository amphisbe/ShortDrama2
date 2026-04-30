package org.apache.commons.io.output;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class CloseShieldOutputStream extends ProxyOutputStream {
    @Override // org.apache.commons.io.output.ProxyOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterOutputStream) this).out = new ClosedOutputStream();
    }

    public CloseShieldOutputStream(OutputStream outputStream) {
        super(outputStream);
    }
}
