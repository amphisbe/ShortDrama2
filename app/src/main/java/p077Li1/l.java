package p077Li1;

import LlIII.InterfaceC0066;
import LlIII.llI;
import LlILli11.ILL;
import LlILli11.IiL;
import LlILli11.Ll1;
import com.applovin.shadow.okio.L11I;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;

/* JADX INFO: renamed from: L丨i1.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class l extends C1307ILl {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Path f23473i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public FileSystem f23474iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f2414ili11;

    /* JADX INFO: renamed from: L丨i1.丨l丨$IL1Iii */
    public class IL1Iii implements FileVisitor {
        public IL1Iii() {
        }

        public FileVisitResult I1I(Path path, BasicFileAttributes basicFileAttributes) {
            l.this.m2793lIiI(l.this.f23473i1.relativize(path).toString(), false);
            return FileVisitResult.CONTINUE;
        }

        public FileVisitResult IL1Iii(Path path, IOException iOException) {
            return FileVisitResult.CONTINUE;
        }

        public FileVisitResult ILil(Path path, BasicFileAttributes basicFileAttributes) {
            return FileVisitResult.CONTINUE;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public FileVisitResult m2827IL(Path path, IOException iOException) {
            return FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
            return IL1Iii(L11I.IL1Iii(obj), iOException);
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
            return ILil(L11I.IL1Iii(obj), basicFileAttributes);
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
            return I1I(L11I.IL1Iii(obj), basicFileAttributes);
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Object obj, IOException iOException) {
            return m2827IL(L11I.IL1Iii(obj), iOException);
        }
    }

    @Override // p077Li1.C1307ILl, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: I1L丨11L */
    public synchronized char[][] mo2791I1L11L(String str, String str2) {
        if (this.f23473i1 == null) {
            return super.mo2791I1L11L(str, str2);
        }
        Set set = this.f2365ILLIi;
        if (set != null) {
            return m2789il(set.contains(str));
        }
        HashSet hashSet = new HashSet(41);
        this.f2365ILLIi = hashSet;
        hashSet.add(llI.f2057);
        Enumeration<? extends ZipEntry> enumerationEntries = this.f23440LLL.entries();
        while (enumerationEntries.hasMoreElements()) {
            m2793lIiI(enumerationEntries.nextElement().getName(), false);
        }
        try {
            Path path = this.f23473i1;
            if (path != null && Files.exists(path, new LinkOption[0])) {
                Throwable th = null;
                try {
                    DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(this.f23473i1);
                    try {
                        Iterator it = directoryStreamNewDirectoryStream.iterator();
                        while (it.hasNext()) {
                            Files.walkFileTree(L11I.IL1Iii(it.next()), new IL1Iii());
                        }
                    } finally {
                        if (directoryStreamNewDirectoryStream != null) {
                            directoryStreamNewDirectoryStream.close();
                        }
                    }
                } catch (Throwable th2) {
                    if (0 == 0) {
                        throw th2;
                    }
                    if (null == th2) {
                        throw null;
                    }
                    th.addSuppressed(th2);
                    throw null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return m2789il(this.f2365ILLIi.contains(str));
    }

    public l(File file, boolean z, I1I i1i, String str, String str2) {
        super(file, z, i1i, str);
        this.f23474iIilII1 = null;
        this.f23473i1 = null;
        this.f2414ili11 = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [LlILli11.I丨iL] */
    /* JADX WARN: Type inference failed for: r2v2, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    /* JADX WARN: Type inference failed for: r2v3, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [org.greenrobot.eclipse.jdt.internal.compiler.env.Lil] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // p077Li1.C1307ILl, p077Li1.l1IIi1.IL1Iii
    public LIll LLL(char[] cArr, String str, String str2, String str3, boolean z) {
        ?? ill;
        char[] cArrName;
        if (!mo2790LLlI1(str, str2)) {
            return null;
        }
        Path path = this.f23473i1;
        if (path != null) {
            try {
                byte[] allBytes = Files.readAllBytes(path.resolve(str3));
                if (allBytes != null) {
                    ill = new IiL(allBytes, str3.toCharArray());
                } else {
                    ill = 0;
                }
                if (ill != 0) {
                    org.greenrobot.eclipse.jdt.internal.compiler.env.l lVar = this.f2361LlIl;
                    if (lVar == null) {
                        cArrName = null;
                    } else {
                        cArrName = lVar.name();
                    }
                    char[] cArr2 = ill.f23192i1;
                    if (cArr2 == null) {
                        ill.f23192i1 = cArrName;
                    } else {
                        cArrName = cArr2;
                    }
                    String strSubstring = str3.substring(0, str3.length() - InterfaceC0066.f23175ILil.length);
                    if (this.f2368li11 != null) {
                        String strSubstring2 = str3.substring(0, str3.length() - 6);
                        Iterator it = this.f2368li11.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                ill = new ILL((Lil) ill, (Ll1) null);
                                break;
                            }
                            String str4 = (String) it.next();
                            try {
                                if (this.f2366iI1iI == null) {
                                    this.f2366iI1iI = ILL.m2565IiL(str4, null);
                                }
                                ill = ILL.IL1Iii(ill, str4, strSubstring2, this.f2366iI1iI);
                            } catch (IOException unused) {
                            }
                            if (ill.mo2569iILiiLl() == BinaryTypeBinding.ExternalAnnotationStatus.TYPE_IS_ANNOTATED) {
                                break;
                            }
                        }
                    }
                    I1I i1i = this.f2360L11;
                    if (i1i == null) {
                        return new LIll((Lil) ill, (org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii) null, cArrName);
                    }
                    return new LIll((Lil) ill, i1i.ILil(strSubstring.toCharArray()), cArrName);
                }
            } catch (IOException | ClassFormatException unused2) {
            }
        }
        return super.LLL(cArr, str, str2, str3, z);
    }

    @Override // p077Li1.C1307ILl, p077Li1.l1IIi1.IL1Iii
    public void initialize() {
        super.initialize();
        URI uri = this.f2367lliiI1.toURI();
        if (this.f2367lliiI1.exists()) {
            URI uriCreate = URI.create("jar:file:" + uri.getRawPath());
            try {
                this.f23474iIilII1 = FileSystems.getFileSystem(uriCreate);
            } catch (FileSystemNotFoundException unused) {
            }
            if (this.f23474iIilII1 == null) {
                try {
                    this.f23474iIilII1 = FileSystems.newFileSystem(uriCreate, (Map<String, ?>) new HashMap());
                } catch (IOException unused2) {
                }
            }
            Path path = this.f23474iIilII1.getPath("/", "META-INF", "versions", this.f2414ili11);
            this.f23473i1 = path;
            if (!Files.exists(path, new LinkOption[0])) {
                this.f23473i1 = null;
            }
        }
    }
}
