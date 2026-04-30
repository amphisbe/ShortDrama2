package LlIII;

import LlIII.lIiI;
import com.applovin.shadow.okio.L11I;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I11li1 extends iIi1 {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String[] f2021IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Path f2022L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f2023iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f2024lLi1LL;

    public class IL1Iii extends lIiI.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ lIiI.ILil f23136I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int f23138ILil;

        public IL1Iii(int i, lIiI.ILil iLil) {
            this.f23138ILil = i;
            this.f23136I1I = iLil;
        }

        public FileVisitResult ILil(Path path, BasicFileAttributes basicFileAttributes) {
            if ((this.f23138ILil & lIiI.f2052lLi1LL) == 0) {
                return FileVisitResult.CONTINUE;
            }
            if (path.getNameCount() == 3) {
                I11li1.this.ILil("", path.getName(1).toString());
            }
            return this.f23136I1I.IL1Iii(path.subpath(2, path.getNameCount()), path.getName(1), basicFileAttributes);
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
                if ((this.f23138ILil & lIiI.f2049IiL) == 0) {
                    return FileVisitResult.CONTINUE;
                }
                return this.f23136I1I.ILil(path, lIiI.m2498IiL(name));
            }
            if ((this.f23138ILil & lIiI.f2051iILLL1) == 0) {
                return FileVisitResult.CONTINUE;
            }
            return this.f23136I1I.I1I(path.subpath(2, nameCount), path.getName(1), basicFileAttributes);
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

    @Override // LlIII.iIi1
    public void ILL(File file) {
    }

    @Override // LlIII.iIi1
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void mo2484lIiI(lIiI.ILil iLil, int i) throws IOException {
        String[] strArr = this.f2021IiL;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str : strArr) {
            Files.walkFileTree(this.f23150I1I.getPath(str, new String[0]), new IL1Iii(i, iLil));
        }
    }

    public I11li1(File file, String str) throws MalformedURLException {
        super(file);
        this.f2023iILLL1 = null;
        this.f2021IiL = null;
        this.f2022L11I = null;
        this.f2024lLi1LL = str;
        m2483ILl(file, str);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m2483ILl(File file, String str) throws MalformedURLException {
        super.ILL(file);
        Throwable th = null;
        this.f23150I1I = null;
        this.f2023iILLL1 = Integer.toHexString(Integer.parseInt(this.f2024lLi1LL)).toUpperCase();
        Path path = Paths.get(this.f23153Ilil, "lib", "ct.sym");
        if (Files.exists(path, new LinkOption[0])) {
            URI uriCreate = URI.create("jar:file:" + path.toUri().getRawPath());
            try {
                this.f23150I1I = FileSystems.getFileSystem(uriCreate);
            } catch (FileSystemNotFoundException unused) {
            }
            if (this.f23150I1I == null) {
                try {
                    this.f23150I1I = FileSystems.newFileSystem(uriCreate, (Map<String, ?>) new HashMap());
                } catch (IOException unused2) {
                    return;
                }
            }
            Path path2 = this.f23150I1I.getPath("/", new String[0]);
            if (!Files.exists(this.f23150I1I.getPath(this.f2023iILLL1, new String[0]), new LinkOption[0]) || Files.exists(this.f23150I1I.getPath(this.f2023iILLL1, "system-modules"), new LinkOption[0])) {
                this.f23150I1I = null;
            }
            if (this.f2024lLi1LL != null) {
                ArrayList arrayList = new ArrayList();
                try {
                    DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path2);
                    try {
                        Iterator it = directoryStreamNewDirectoryStream.iterator();
                        while (it.hasNext()) {
                            String strM2498IiL = lIiI.m2498IiL(L11I.IL1Iii(it.next()));
                            if (strM2498IiL.contains(this.f2023iILLL1)) {
                                arrayList.add(strM2498IiL);
                            }
                        }
                        this.f2021IiL = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    } finally {
                        if (directoryStreamNewDirectoryStream != null) {
                            directoryStreamNewDirectoryStream.close();
                        }
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        if (null != th2) {
                            try {
                                th.addSuppressed(th2);
                                throw null;
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        } else {
                            throw null;
                        }
                    } else {
                        throw th2;
                    }
                    e.printStackTrace();
                }
            }
        }
    }
}
