package p270I11;

import android.content.Context;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import lILi1lLl.iILLL1;
import p116il1L.AbstractC3393il;

/* JADX INFO: renamed from: 丨丨I11.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final File f33988I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33989IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final File f33990ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final File f33991Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final File f20344IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final File f20345iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final File f20346lLi1LL;

    public static synchronized File iIi1(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                iILLL1.m12885lLi1LL().ILil("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                iILLL1.m12885lLi1LL().m12886IL("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static List m17024lL(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public final void I1I(final String str) {
        String[] list;
        if (!this.f33990ILil.exists() || (list = this.f33990ILil.list(new FilenameFilter() { // from class: 丨丨I11.iI丨LLL1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            ILil(str2);
        }
    }

    public File ILL(String str) {
        return iIlLiL(new File(LlLI1(str), "native"));
    }

    public final void ILil(String str) {
        File file = new File(this.f33990ILil, str);
        if (file.exists() && I11li1(file)) {
            iILLL1.m12885lLi1LL().ILil("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public File m17025ILl(String str) {
        return new File(this.f33991Ilil, str);
    }

    public boolean Ilil(String str) {
        return I11li1(new File(this.f20344IL, str));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m17026IL() {
        ILil(".com.google.firebase.crashlytics");
        ILil(".com.google.firebase.crashlytics-ndk");
        if (llliI()) {
            ILil(".com.google.firebase.crashlytics.files.v1");
            I1I(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List m17027IiL(FilenameFilter filenameFilter) {
        return m17024lL(this.f33988I1I.listFiles(filenameFilter));
    }

    public List Lil() {
        return m17024lL(this.f33991Ilil.listFiles());
    }

    public final File LlLI1(String str) {
        return iIlLiL(new File(this.f20344IL, str));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public File m17028Ll1(String str) {
        return new File(this.f20346lLi1LL, str);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public File m17029L11I(String str) {
        return new File(this.f20345iILLL1, str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public File m17030iILLL1(String str) {
        return new File(this.f33988I1I, str);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public List m17031lIiI() {
        return m17024lL(this.f20346lLi1LL.listFiles());
    }

    public final boolean llliI() {
        return !this.f33989IL1Iii.isEmpty();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public File m17033llL1ii(String str, String str2) {
        return new File(LlLI1(str), str2);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List m17034lLi1LL() {
        return m17024lL(this.f20344IL.list());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m17035il() {
        return m17024lL(this.f20345iILLL1.listFiles());
    }

    public IiL(Context context) {
        String str;
        String strMo6630IL = ProcessDetailsProvider.INSTANCE.getCurrentProcessDetails(context).mo6630IL();
        this.f33989IL1Iii = strMo6630IL;
        File filesDir = context.getFilesDir();
        this.f33990ILil = filesDir;
        if (llliI()) {
            str = ".crashlytics.v3" + File.separator + I11L(strMo6630IL);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileIIi1 = iIi1(new File(filesDir, str));
        this.f33988I1I = fileIIi1;
        this.f20344IL = iIi1(new File(fileIIi1, "open-sessions"));
        this.f33991Ilil = iIi1(new File(fileIIi1, "reports"));
        this.f20346lLi1LL = iIi1(new File(fileIIi1, "priority-reports"));
        this.f20345iILLL1 = iIi1(new File(fileIIi1, "native-reports"));
    }

    public static String I11L(String str) {
        if (str.length() > 40) {
            return AbstractC3393il.m106671(str);
        }
        return str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    public static boolean I11li1(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                I11li1(file2);
            }
        }
        return file.delete();
    }

    public static File iIlLiL(File file) {
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public List m17032lIlii(String str, FilenameFilter filenameFilter) {
        return m17024lL(LlLI1(str).listFiles(filenameFilter));
    }
}
