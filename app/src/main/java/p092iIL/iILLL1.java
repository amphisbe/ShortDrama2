package p092iIL;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: iIL丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public File f29969I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f29970IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Context f29971ILil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m10099Ll1(File file) throws IOException {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m10099Ll1(file2);
            }
        }
        if (file.exists() && !file.delete()) {
            throw new IOException(String.format("Failed to delete '%s'", file.getAbsolutePath()));
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m10100lIiI(File file) {
        file.setWritable(false, true);
        file.setWritable(false, false);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static File m10101llL1ii(File file, String str) {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            return file2;
        }
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    public final File I11L() throws IOException {
        File file = new File(m10110lL(), Long.toString(this.f29970IL1Iii));
        I11li1(file);
        return file;
    }

    public final File IL1Iii(String str) throws IOException {
        File file = new File(I11L(), "dex");
        I11li1(file);
        File fileM10101llL1ii = m10101llL1ii(file, str);
        I11li1(fileM10101llL1ii);
        return fileM10101llL1ii;
    }

    public final File ILil() throws IOException {
        File file = new File(I11L(), "unverified-splits");
        I11li1(file);
        return file;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final File m10103IL() {
        return new File(I11L(), "lock.tmp");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final List m10104IiL() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = m10107lIlii().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file.getName());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Set m10105L11I(String str) {
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = iIi1(str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    hashSet.add(file);
                }
            }
        }
        return hashSet;
    }

    public final File iIlLiL() throws IOException {
        File file = new File(I11L(), "verified-splits");
        I11li1(file);
        return file;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final File m10107lIlii() throws IOException {
        File file = new File(I11L(), "native-libraries");
        I11li1(file);
        return file;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final File m10110lL() throws IOException {
        if (this.f29969I1I == null) {
            Context context = this.f29971ILil;
            if (context == null) {
                throw new IllegalStateException("context must be non-null to populate null filesDir");
            }
            this.f29969I1I = context.getFilesDir();
        }
        File file = new File(this.f29969I1I, "splitcompat");
        I11li1(file);
        return file;
    }

    public iILLL1(Context context) {
        this.f29971ILil = context;
        this.f29970IL1Iii = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    public static File I11li1(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IllegalArgumentException("File input must be directory when it exists.");
            }
        } else {
            file.mkdirs();
            if (!file.isDirectory()) {
                throw new IOException("Unable to create directory: ".concat(String.valueOf(file.getAbsolutePath())));
            }
        }
        return file;
    }

    public static boolean LlLI1(File file) {
        if (!file.canWrite()) {
            return true;
        }
        return false;
    }

    public static String llliI(String str) {
        return String.valueOf(str).concat(".apk");
    }

    public final File I1I(String str, String str2) {
        return m10101llL1ii(iIi1(str), str2);
    }

    public final void ILL() throws IOException {
        File fileM10110lL = m10110lL();
        String[] list = fileM10110lL.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals(Long.toString(this.f29970IL1Iii))) {
                    File file = new File(fileM10110lL, str);
                    file.toString();
                    m10099Ll1(file);
                }
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m10102ILl(String str) throws IOException {
        m10099Ll1(iIi1(str));
    }

    public final File Ilil(String str) {
        return m10101llL1ii(ILil(), llliI(str));
    }

    public final void Lil(File file) throws IOException {
        if (file.getParentFile().getParentFile().equals(m10107lIlii())) {
            m10099Ll1(file);
            return;
        }
        throw new IllegalStateException("File to remove is not a native library");
    }

    public final File iIi1(String str) throws IOException {
        File fileM10101llL1ii = m10101llL1ii(m10107lIlii(), str);
        I11li1(fileM10101llL1ii);
        return fileM10101llL1ii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final File m10106iILLL1(String str) {
        return m10101llL1ii(iIlLiL(), llliI(str));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final File m10108lLi1LL(File file) {
        return m10101llL1ii(iIlLiL(), file.getName());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Set m10109il() throws IOException {
        File fileIIlLiL = iIlLiL();
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = fileIIlLiL.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.getName().endsWith(".apk") && LlLI1(file)) {
                    hashSet.add(new I1I(file, file.getName().substring(0, r5.length() - 4)));
                }
            }
        }
        return hashSet;
    }
}
