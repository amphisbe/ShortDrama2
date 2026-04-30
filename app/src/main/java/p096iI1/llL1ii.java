package p096iI1;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* JADX INFO: renamed from: iI丨1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class llL1ii extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public OutputStream f15308L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f15309LlIl = false;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public File f15310ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public File f15311;

    public void ILil() throws Throwable {
        if (this.f15310ill.exists()) {
            this.f15311.delete();
            I1I(this.f15310ill, this.f15311);
            this.f15310ill.delete();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m10226IL(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        try {
            this.f15308L11.close();
            if (this.f15309LlIl) {
                this.f15310ill.delete();
            } else {
                ILil();
            }
        } catch (IOException e) {
            this.f15309LlIl = true;
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f15308L11.flush();
        } catch (IOException e) {
            this.f15309LlIl = true;
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        try {
            this.f15308L11.write(i);
        } catch (IOException e) {
            this.f15309LlIl = true;
            throw e;
        }
    }

    public llL1ii(File file) throws Throwable {
        this.f15311 = file;
        this.f15310ill = new File(String.valueOf(this.f15311.getAbsolutePath()) + ".bak");
        if (!this.f15311.exists()) {
            if (!this.f15310ill.exists()) {
                this.f15308L11 = new BufferedOutputStream(new FileOutputStream(this.f15311));
                return;
            }
            I1I(this.f15310ill, this.f15311);
        }
        this.f15308L11 = new BufferedOutputStream(new FileOutputStream(this.f15310ill));
    }

    public void I1I(File file, File file2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        if (file.exists()) {
            try {
                Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException unused) {
                if (file.exists() || !file2.exists()) {
                    BufferedInputStream bufferedInputStream2 = null;
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = null;
                    }
                    try {
                        m10226IL(bufferedInputStream, bufferedOutputStream);
                        bufferedInputStream.close();
                        bufferedOutputStream.close();
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                        }
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        throw th;
                    }
                }
            }
        }
    }
}
