package p092iIL;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: iIL丨.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Ll1 implements InterfaceC3357ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ ZipFile f29965I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ Set f29966IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ lL f29967ILil;

    @Override // p092iIL.InterfaceC3357ILl
    public final void IL1Iii(Lil lil, File file, boolean z) throws IllegalAccessException, IOException, InvocationTargetException {
        this.f29966IL1Iii.add(file);
        if (z) {
            return;
        }
        String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", this.f29967ILil.ILil(), lil.f29961IL1Iii, this.f29967ILil.IL1Iii().getAbsolutePath(), lil.f29962ILil.getName(), file.getAbsolutePath());
        ZipFile zipFile = this.f29965I1I;
        ZipEntry zipEntry = lil.f29962ILil;
        byte[] bArr = new byte[4096];
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                iILLL1.m10100lIiI(file);
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } finally {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
            }
            throw th;
        }
    }

    public Ll1(LlLI1 llLI1, Set set, lL lLVar, ZipFile zipFile) {
        this.f29966IL1Iii = set;
        this.f29967ILil = lLVar;
        this.f29965I1I = zipFile;
    }
}
