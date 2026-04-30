package IllIli1;

import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import li1.IIi;
import li1.L1l;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: IllIli1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class L11I implements iIlLiL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final boolean f21811Ilil;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final iL.I1I f627iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final boolean f628lLi1LL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f21812I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final File f21813IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21814ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Ll1 f629IL;

    /* JADX INFO: renamed from: IllIli1.L丨1丨1丨I$I1I */
    public class I1I implements PrivilegedAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Object f21815IL1Iii;

        public I1I(Object obj) {
            this.f21815IL1Iii = obj;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Long run() {
            return Long.valueOf(((File) this.f21815IL1Iii).lastModified());
        }
    }

    /* JADX INFO: renamed from: IllIli1.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements PrivilegedExceptionAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ File f21818IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ boolean f21819ILil;

        public IL1Iii(File file, boolean z) {
            this.f21818IL1Iii = file;
            this.f21819ILil = z;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Object[] run() throws IOException {
            if (!this.f21818IL1Iii.exists()) {
                throw new FileNotFoundException(this.f21818IL1Iii + " does not exist.");
            }
            if (!this.f21818IL1Iii.isDirectory()) {
                throw new IOException(this.f21818IL1Iii + " is not a directory.");
            }
            Object[] objArr = new Object[2];
            if (this.f21819ILil) {
                objArr[0] = this.f21818IL1Iii;
                objArr[1] = null;
                return objArr;
            }
            File canonicalFile = this.f21818IL1Iii.getCanonicalFile();
            objArr[0] = canonicalFile;
            String path = canonicalFile.getPath();
            if (!path.endsWith(File.separator)) {
                path = path + File.separatorChar;
            }
            objArr[1] = path;
            return objArr;
        }
    }

    /* JADX INFO: renamed from: IllIli1.L丨1丨1丨I$ILil */
    public class ILil implements PrivilegedExceptionAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f21820IL1Iii;

        public ILil(String str) {
            this.f21820IL1Iii = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public File run() throws IOException {
            File file = new File(L11I.this.f21813IL1Iii, L11I.f628lLi1LL ? this.f21820IL1Iii : this.f21820IL1Iii.replace(IOUtils.DIR_SEPARATOR_UNIX, File.separatorChar));
            if (!file.isFile()) {
                return null;
            }
            if (L11I.this.f21814ILil != null) {
                String canonicalPath = file.getCanonicalPath();
                if (!canonicalPath.startsWith(L11I.this.f21814ILil)) {
                    throw new SecurityException(file.getAbsolutePath() + " resolves to " + canonicalPath + " which  doesn't start with " + L11I.this.f21814ILil);
                }
            }
            if (!L11I.this.f21812I1I || L11I.this.m1063il(file)) {
                return file;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: IllIli1.L丨1丨1丨I$I丨L, reason: invalid class name */
    public class IL implements PrivilegedExceptionAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Object f21823IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f21824ILil;

        public IL(Object obj, String str) {
            this.f21823IL1Iii = obj;
            this.f21824ILil = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Reader run() {
            if (this.f21823IL1Iii instanceof File) {
                return new InputStreamReader(new FileInputStream((File) this.f21823IL1Iii), this.f21824ILil);
            }
            throw new IllegalArgumentException("templateSource wasn't a File, but a: " + this.f21823IL1Iii.getClass().getName());
        }
    }

    public L11I() {
        this(new File(L1l.ILil("user.dir")));
    }

    @Override // IllIli1.iIlLiL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo1061IL(Object obj) {
    }

    static {
        boolean zM13057l;
        try {
            zM13057l = IIi.m13057l(L1l.I1I("org.freemarker.emulateCaseSensitiveFileSystem", TJAdUnitConstants.String.FALSE));
        } catch (Exception unused) {
            zM13057l = false;
        }
        f21811Ilil = zM13057l;
        f628lLi1LL = File.separatorChar == '/';
        f627iILLL1 = iL.I1I.m10239il("freemarker.cache");
    }

    public L11I(File file) {
        this(file, false);
    }

    @Override // IllIli1.iIlLiL
    public long I1I(Object obj) {
        return ((Long) AccessController.doPrivileged(new I1I(obj))).longValue();
    }

    @Override // IllIli1.iIlLiL
    public Object IL1Iii(String str) throws IOException {
        try {
            return AccessController.doPrivileged(new ILil(str));
        } catch (PrivilegedActionException e) {
            throw ((IOException) e.getException());
        }
    }

    public void ILL(boolean z) {
        if (!z) {
            this.f629IL = null;
        } else if (this.f629IL == null) {
            this.f629IL = new Ll1(50, 1000);
        }
        this.f21812I1I = z;
    }

    @Override // IllIli1.iIlLiL
    public Reader ILil(Object obj, String str) throws IOException {
        try {
            return (Reader) AccessController.doPrivileged(new IL(obj, str));
        } catch (PrivilegedActionException e) {
            throw ((IOException) e.getException());
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m1062L11I() {
        return f21811Ilil;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(I11li1.IL1Iii(this));
        sb.append("(baseDir=\"");
        sb.append(this.f21813IL1Iii);
        sb.append("\"");
        if (this.f21814ILil != null) {
            str = ", canonicalBasePath=\"" + this.f21814ILil + "\"";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(this.f21812I1I ? ", emulateCaseSensitiveFileSystem=true" : "");
        sb.append(")");
        return sb.toString();
    }

    public L11I(File file, boolean z) throws IOException {
        try {
            Object[] objArr = (Object[]) AccessController.doPrivileged(new IL1Iii(file, z));
            this.f21813IL1Iii = (File) objArr[0];
            this.f21814ILil = (String) objArr[1];
            ILL(m1062L11I());
        } catch (PrivilegedActionException e) {
            throw ((IOException) e.getException());
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m1063il(File file) {
        String path = file.getPath();
        synchronized (this.f629IL) {
            try {
                if (this.f629IL.get(path) != null) {
                    return true;
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    if (!this.f21813IL1Iii.equals(parentFile) && !m1063il(parentFile)) {
                        return false;
                    }
                    String[] list = parentFile.list();
                    if (list != null) {
                        String name = file.getName();
                        boolean z = false;
                        for (int i = 0; !z && i < list.length; i++) {
                            if (name.equals(list[i])) {
                                z = true;
                            }
                        }
                        if (!z) {
                            for (String str : list) {
                                if (name.equalsIgnoreCase(str)) {
                                    iL.I1I i1i = f627iILLL1;
                                    if (i1i.LlLI1()) {
                                        i1i.I1I("Emulating file-not-found because of letter case differences to the real file, for: " + path);
                                    }
                                    return false;
                                }
                            }
                        }
                    }
                }
                synchronized (this.f629IL) {
                    this.f629IL.put(path, Boolean.TRUE);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
