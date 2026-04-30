package LlLI1;

import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: LlLI1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f23231IL1Iii;

    public Pair IL1Iii(String str) {
        try {
            File fileI1I = I1I(str);
            if (fileI1I == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileI1I);
            FileExtension fileExtension = fileI1I.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : FileExtension.JSON;
            iIi1.iILLL1.IL1Iii("Cache hit for " + str + " at " + fileI1I.getAbsolutePath());
            return new Pair(fileExtension, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public void Ilil(String str, FileExtension fileExtension) {
        File file = new File(m2642IL(), ILil(str, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        iIi1.iILLL1.IL1Iii("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        iIi1.iILLL1.I1I("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + mo.ono);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public File m2643lLi1LL(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(m2642IL(), ILil(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    public static String ILil(String str, FileExtension fileExtension, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? fileExtension.tempExtension() : fileExtension.extension);
        return sb.toString();
    }

    public final File I1I(String str) {
        File file = new File(m2642IL(), ILil(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m2642IL(), ILil(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final File m2642IL() {
        File fileIL1Iii = this.f23231IL1Iii.IL1Iii();
        if (fileIL1Iii.isFile()) {
            fileIL1Iii.delete();
        }
        if (!fileIL1Iii.exists()) {
            fileIL1Iii.mkdirs();
        }
        return fileIL1Iii;
    }

    public iILLL1(IL il2) {
        this.f23231IL1Iii = il2;
    }
}
