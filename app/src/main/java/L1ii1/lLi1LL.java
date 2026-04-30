package L1iI1;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p237i11i.iILLL1;

/* JADX INFO: renamed from: L1iI1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class lLi1LL implements L1iI1.IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ExecutorService f22163IL1Iii = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: L1iI1.l丨Li1LL$IL1Iii */
    public class IL1Iii implements Callable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final File f1080ill;

        public IL1Iii(File file) {
            this.f1080ill = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Void call() throws IOException {
            lLi1LL.this.Ilil(this.f1080ill);
            return null;
        }
    }

    public abstract boolean ILil(File file, long j, int i);

    @Override // L1iI1.IL1Iii
    public void IL1Iii(File file) {
        this.f22163IL1Iii.submit(new IL1Iii(file));
    }

    public final void Ilil(File file) throws IOException {
        IL.Ilil(file);
        m1644lLi1LL(IL.IL1Iii(file.getParentFile()));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long m1643IL(List list) {
        Iterator it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        return length;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1644lLi1LL(List list) {
        long jM1643IL = m1643IL(list);
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (!ILil(file, jM1643IL, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jM1643IL -= length;
                    iILLL1.m16356IL("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    iILLL1.IL1Iii("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
