package com.inmobi.media;

import com.safedk.android.internal.partials.InMobiFilesBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class P3 {
    public final Q3 a;
    public final boolean[] b;
    public boolean c;
    public final /* synthetic */ S3 d;

    public final OutputStream a(int i) {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        O3 o3;
        synchronized (this.d) {
            try {
                Q3 q3 = this.a;
                if (q3.d != this) {
                    throw new IllegalStateException();
                }
                if (!q3.c) {
                    this.b[i] = true;
                }
                File fileB = q3.b(i);
                try {
                    fileOutputStreamFileOutputStreamCtor = InMobiFilesBridge.fileOutputStreamCtor(fileB);
                } catch (FileNotFoundException unused) {
                    this.d.a.mkdirs();
                    try {
                        fileOutputStreamFileOutputStreamCtor = InMobiFilesBridge.fileOutputStreamCtor(fileB);
                    } catch (FileNotFoundException unused2) {
                        return S3.q;
                    }
                }
                o3 = new O3(this, fileOutputStreamFileOutputStreamCtor);
            } catch (Throwable th) {
                throw th;
            }
        }
        return o3;
    }

    public P3(S3 s3, Q3 q3) {
        this.d = s3;
        this.a = q3;
        this.b = q3.c ? null : new boolean[s3.h];
    }

    public final void a(String str, int i) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        OutputStreamWriter outputStreamWriter2 = null;
        try {
            outputStreamWriter = new OutputStreamWriter(a(i), Ge.b);
        } catch (Throwable th) {
            th = th;
        }
        try {
            outputStreamWriter.write(str);
            Ge.a(outputStreamWriter);
        } catch (Throwable th2) {
            th = th2;
            outputStreamWriter2 = outputStreamWriter;
            Ge.a(outputStreamWriter2);
            throw th;
        }
    }
}
