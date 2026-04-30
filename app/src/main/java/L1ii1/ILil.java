package L1iI1;

import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ILil implements p237i11i.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public RandomAccessFile f22159I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f22160IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public File f22161ILil;

    @Override // p237i11i.IL1Iii
    public synchronized void IL1Iii(byte[] bArr, int i) {
        try {
            if (isCompleted()) {
                throw new ProxyCacheException("Error append cache: cache file " + this.f22161ILil + " is completed!");
            }
            this.f22159I1I.seek(available());
            this.f22159I1I.write(bArr, 0, i);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f22159I1I, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // p237i11i.IL1Iii
    public synchronized int ILil(byte[] bArr, long j, int i) {
        try {
            this.f22159I1I.seek(j);
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f22159I1I.read(bArr, 0, i);
    }

    @Override // p237i11i.IL1Iii
    public synchronized long available() {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.f22161ILil, e);
        }
        return (int) this.f22159I1I.length();
    }

    @Override // p237i11i.IL1Iii
    public synchronized void close() {
        try {
            this.f22159I1I.close();
            this.f22160IL1Iii.IL1Iii(this.f22161ILil);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.f22161ILil, e);
        }
    }

    @Override // p237i11i.IL1Iii
    public synchronized void complete() {
        if (isCompleted()) {
            return;
        }
        close();
        File file = new File(this.f22161ILil.getParentFile(), this.f22161ILil.getName().substring(0, this.f22161ILil.getName().length() - 9));
        if (!this.f22161ILil.renameTo(file)) {
            throw new ProxyCacheException("Error renaming file " + this.f22161ILil + " to " + file + " for completion!");
        }
        this.f22161ILil = file;
        try {
            this.f22159I1I = new RandomAccessFile(this.f22161ILil, "r");
            this.f22160IL1Iii.IL1Iii(this.f22161ILil);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening " + this.f22161ILil + " as disc cache", e);
        }
    }

    @Override // p237i11i.IL1Iii
    public synchronized boolean isCompleted() {
        return !I1I(this.f22161ILil);
    }

    public ILil(File file, IL1Iii iL1Iii) throws ProxyCacheException {
        File file2;
        String str;
        try {
            if (iL1Iii != null) {
                this.f22160IL1Iii = iL1Iii;
                IL.ILil(file.getParentFile());
                boolean zExists = file.exists();
                if (zExists) {
                    file2 = file;
                } else {
                    file2 = new File(file.getParentFile(), file.getName() + ".download");
                }
                this.f22161ILil = file2;
                File file3 = this.f22161ILil;
                if (zExists) {
                    str = "r";
                } else {
                    str = "rw";
                }
                this.f22159I1I = new RandomAccessFile(file3, str);
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        }
    }

    public final boolean I1I(File file) {
        return file.getName().endsWith(".download");
    }
}
