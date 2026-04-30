package LlIII;

import LlIII.lIiI;
import LlILli11.IiL;
import com.applovin.shadow.okio.L11I;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f23151IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f23152ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public FileSystem f23150I1I = null;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Path f2046IL = null;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f23153Ilil = null;

    public class IL1Iii extends lIiI.IL1Iii {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Path f23155ILil;

        public IL1Iii(Path path) {
            this.f23155ILil = path;
        }

        public FileVisitResult IL1Iii(Path path, BasicFileAttributes basicFileAttributes) {
            Path pathRelativize = this.f23155ILil.relativize(path);
            iIi1.this.ILil(pathRelativize.getParent().toString(), pathRelativize.getFileName().toString());
            return FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
            return IL1Iii(L11I.IL1Iii(obj), basicFileAttributes);
        }
    }

    public class ILil extends lIiI.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ lIiI.ILil f23156I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f23158ILil;

        public ILil(int i, lIiI.ILil iLil) {
            this.f23158ILil = i;
            this.f23156I1I = iLil;
        }

        public FileVisitResult ILil(Path path, BasicFileAttributes basicFileAttributes) {
            if ((this.f23158ILil & lIiI.f2052lLi1LL) == 0) {
                return FileVisitResult.CONTINUE;
            }
            if (path.getNameCount() == 3) {
                iIi1.this.ILil("", path.getName(1).toString());
            }
            return this.f23156I1I.IL1Iii(path.subpath(2, path.getNameCount()), path.getName(1), basicFileAttributes);
        }

        public FileVisitResult IL1Iii(Path path, BasicFileAttributes basicFileAttributes) {
            int nameCount = path.getNameCount();
            if (nameCount == 1) {
                return FileVisitResult.CONTINUE;
            }
            if (nameCount == 2) {
                Path name = path.getName(1);
                String str = lIiI.f2048IL;
                if (str != null && str.length() > 0 && lIiI.f2048IL.indexOf(name.toString()) == -1) {
                    return FileVisitResult.SKIP_SUBTREE;
                }
                if ((this.f23158ILil & lIiI.f2049IiL) == 0) {
                    return FileVisitResult.CONTINUE;
                }
                return this.f23156I1I.ILil(path, lIiI.m2498IiL(name));
            }
            if ((this.f23158ILil & lIiI.f2051iILLL1) == 0) {
                return FileVisitResult.CONTINUE;
            }
            return this.f23156I1I.I1I(path.subpath(2, nameCount), path.getName(1), basicFileAttributes);
        }

        @Override // LlIII.lIiI.IL1Iii, java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
            return IL1Iii(L11I.IL1Iii(obj), basicFileAttributes);
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
            return ILil(L11I.IL1Iii(obj), basicFileAttributes);
        }
    }

    public void ILL(File file) throws MalformedURLException {
        URL url;
        this.f23153Ilil = null;
        if (file.toString().endsWith("jrt-fs.jar")) {
            url = file.toPath().toUri().toURL();
            this.f23153Ilil = file.getParentFile().getParent();
        } else {
            String string = file.toPath().toString();
            this.f23153Ilil = string;
            url = Paths.get(string, "lib", "jrt-fs.jar").toUri().toURL();
        }
        lIiI.f2048IL = System.getProperty("modules.to.load");
        String property = System.getProperty("java.version");
        if (property == null || !property.startsWith("1.8")) {
            HashMap map = new HashMap();
            map.put("java.home", this.f23153Ilil);
            this.f23150I1I = FileSystems.newFileSystem(lIiI.f23166Ilil, (Map<String, ?>) map);
        } else {
            this.f23150I1I = FileSystems.newFileSystem(lIiI.f23166Ilil, new HashMap(), new URLClassLoader(new URL[]{url}));
        }
        this.f2046IL = this.f23150I1I.getPath("/modules", new String[0]);
        m2493Ll1();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m2496il(String str, String str2) {
        String str3;
        if (str2 != null && (str3 = (String) this.f23151IL1Iii.get(str)) != null && (str3 == "MU" || str3.equals(str2))) {
            Path path = this.f23150I1I.getPath("/modules", str2, str);
            if (!Files.exists(path, new LinkOption[0])) {
                return false;
            }
            try {
                return Files.list(path).anyMatch(new Predicate() { // from class: LlIII.lI丨lii
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return iIi1.IL1Iii((Path) obj);
                    }
                });
            } catch (IOException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static iIi1 m2490L11I(File file, String str) {
        return str == null ? new iIi1(file) : new I11li1(file, str);
    }

    public IiL I1I(String str, String str2, Predicate predicate) {
        if (str2 == null) {
            return m2491IL(str, predicate);
        }
        byte[] bArrIlil = Ilil(str, str2);
        if (bArrIlil == null) {
            return null;
        }
        IiL iiL = new IiL(bArrIlil, str.toCharArray());
        iiL.f23192i1 = str2.toCharArray();
        return iiL;
    }

    public final byte[] Ilil(String str, String str2) {
        return lIiI.m2500iILLL1(this.f23150I1I.getPath("/modules", str2, str));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List m2492IiL(String str, String str2) {
        String strReplace = str.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX);
        String str3 = (String) this.f23151IL1Iii.get(strReplace);
        if (str2 == null) {
            if (str3 == null) {
                return null;
            }
            return str3 == "MU" ? (List) this.f23152ILil.get(strReplace) : Collections.singletonList(str3);
        }
        if (str3 != null) {
            if (str3 == "MU") {
                if (((List) this.f23152ILil.get(strReplace)).contains(str2)) {
                    return Collections.singletonList(str2);
                }
            } else if (str3.equals(str2)) {
                return Collections.singletonList(str2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m2493Ll1() {
        Iterator it = this.f23150I1I.getRootDirectories().iterator();
        while (it.hasNext()) {
            Throwable th = null;
            try {
                DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(L11I.IL1Iii(it.next()));
                try {
                    Iterator it2 = directoryStreamNewDirectoryStream.iterator();
                    while (it2.hasNext()) {
                        Path pathIL1Iii = L11I.IL1Iii(it2.next());
                        if (!pathIL1Iii.toString().equals("/modules")) {
                            Files.walkFileTree(pathIL1Iii, new IL1Iii(pathIL1Iii));
                        }
                    }
                    if (directoryStreamNewDirectoryStream != null) {
                        directoryStreamNewDirectoryStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (directoryStreamNewDirectoryStream == null) {
                        throw th;
                    }
                    directoryStreamNewDirectoryStream.close();
                    throw th;
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String[] m2494iILLL1(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        String strSubstring = iLastIndexOf != -1 ? str.substring(0, iLastIndexOf) : "";
        String str2 = (String) this.f23151IL1Iii.get(strSubstring);
        if (str2 == null) {
            return lIiI.f23165ILil;
        }
        if (str2 != "MU") {
            return new String[]{str2};
        }
        List list = (List) this.f23152ILil.get(strSubstring);
        return (String[]) list.toArray(new String[list.size()]);
    }

    /* JADX INFO: renamed from: lIi丨I */
    public void mo2484lIiI(lIiI.ILil iLil, int i) throws IOException {
        Files.walkFileTree(this.f2046IL, new ILil(i, iLil));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public byte[] m2495lLi1LL(String str, String str2) {
        if (str2 != null) {
            return Ilil(str, str2);
        }
        byte[] bArrM2500iILLL1 = null;
        for (String str3 : m2494iILLL1(str)) {
            bArrM2500iILLL1 = lIiI.m2500iILLL1(this.f23150I1I.getPath("/modules", str3, str));
            if (bArrM2500iILLL1 != null) {
                return bArrM2500iILLL1;
            }
        }
        return bArrM2500iILLL1;
    }

    public iIi1(File file) throws MalformedURLException {
        ILL(file);
    }

    public static /* synthetic */ boolean IL1Iii(Path path) {
        if (!path.toString().endsWith(".class") && !path.toString().endsWith(".CLASS")) {
            return false;
        }
        return true;
    }

    public void ILil(String str, String str2) {
        String strIntern = str.intern();
        String strIntern2 = str2.intern();
        String strReplace = strIntern.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX);
        Object obj = this.f23151IL1Iii.get(strReplace);
        if (obj == null) {
            this.f23151IL1Iii.put(strReplace, strIntern2);
            return;
        }
        if (obj != strIntern2 && !obj.equals(strIntern2)) {
            if (obj == "MU") {
                List list = (List) this.f23152ILil.get(strReplace);
                if (!list.contains(strIntern2)) {
                    if ("java.base" != strIntern2 && !"java.base".equals(strIntern2)) {
                        list.add(strIntern2);
                        return;
                    } else {
                        list.add(0, "java.base");
                        return;
                    }
                }
                return;
            }
            String str3 = (String) obj;
            this.f23151IL1Iii.put(strReplace, "MU");
            ArrayList arrayList = new ArrayList();
            if ("java.base" != obj && !"java.base".equals(obj)) {
                arrayList.add(strIntern2);
                arrayList.add(str3);
            } else {
                arrayList.add(str3);
                arrayList.add(strIntern2);
            }
            this.f23152ILil.put(strReplace, arrayList);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IiL m2491IL(String str, Predicate predicate) {
        String str2;
        String[] strArrM2494iILLL1 = m2494iILLL1(str);
        int length = strArrM2494iILLL1.length;
        int i = 0;
        byte[] bArrM2500iILLL1 = null;
        while (true) {
            if (i >= length) {
                str2 = null;
                break;
            }
            str2 = strArrM2494iILLL1[i];
            if ((predicate == null || predicate.test(str2)) && (bArrM2500iILLL1 = lIiI.m2500iILLL1(this.f23150I1I.getPath("/modules", str2, str))) != null) {
                break;
            }
            i++;
        }
        if (bArrM2500iILLL1 == null) {
            return null;
        }
        IiL iiL = new IiL(bArrM2500iILLL1, str.toCharArray());
        iiL.f23192i1 = str2.toCharArray();
        return iiL;
    }
}
