package p077Li1;

import LlIII.lIiI;
import LlILli11.ILL;
import LlILli11.IiL;
import LlILli11.Ll1;
import com.applovin.shadow.okio.L11I;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.zip.ZipFile;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import p046LIIi.ILil;

/* JADX INFO: renamed from: L丨i1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class llL1ii extends I11li1 implements InterfaceC3740LLlI1 {

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static HashMap f2409li11 = new HashMap();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final Set f2410I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public List f2411ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ZipFile f23467LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f2412iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public File f2413lliiI1;

    /* JADX INFO: renamed from: L丨i1.ll丨L1ii$IL1Iii */
    public class IL1Iii implements lIiI.ILil {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ HashMap f23469ILil;

        public IL1Iii(HashMap map) {
            this.f23469ILil = map;
        }

        public FileVisitResult Ilil(Path path, String str) {
            try {
                llL1ii lll1ii = llL1ii.this;
                lll1ii.m2824lIiI(lIiI.ILil(lll1ii.f2413lliiI1, "module-info.class", str), this.f23469ILil);
                llL1ii.this.f2410I1L11L.add(str);
            } catch (ClassFormatException e) {
                e.printStackTrace();
            }
            return FileVisitResult.SKIP_SUBTREE;
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult I1I(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) {
            return m2826lLi1LL(L11I.IL1Iii(obj), L11I.IL1Iii(obj2), basicFileAttributes);
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult IL1Iii(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) {
            return m2825IL(L11I.IL1Iii(obj), L11I.IL1Iii(obj2), basicFileAttributes);
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult ILil(Object obj, String str) {
            return Ilil(L11I.IL1Iii(obj), str);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public FileVisitResult m2825IL(Path path, Path path2, BasicFileAttributes basicFileAttributes) {
            return FileVisitResult.CONTINUE;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public FileVisitResult m2826lLi1LL(Path path, Path path2, BasicFileAttributes basicFileAttributes) {
            return FileVisitResult.CONTINUE;
        }
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public LIll LL1IL(char[] cArr, String str, String str2, String str3) {
        return LLL(cArr, str, str2, str3, false);
    }

    @Override // p077Li1.I11li1
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo2783iILLL1() {
        return 2;
    }

    @Override // p077Li1.I11li1, p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: il丨l丨 */
    public boolean mo2785ill() {
        return true;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public boolean llI(String str) {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: I1L丨11L */
    public char[][] mo2791I1L11L(String str, String str2) {
        return ILil.m1944I(lIiI.Ilil(this.f2413lliiI1, str, str2));
    }

    public void ILL(IiL iiL, Map map) {
        org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI liiiM2584LIl;
        if (iiL == null || (liiiM2584LIl = iiL.m2584LIl()) == null) {
            return;
        }
        map.put(String.valueOf(liiiM2584LIl.name()), liiiM2584LIl);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m2823ILl() {
        Map map = (Map) f2409li11.get(this.f2413lliiI1.getPath());
        if (map != null) {
            this.f2410I1L11L.addAll(map.keySet());
            return;
        }
        try {
            HashMap map2 = new HashMap();
            lIiI.m2499L11I(this.f2413lliiI1, new IL1Iii(map2), lIiI.f2049IiL);
            synchronized (f2409li11) {
                try {
                    if (f2409li11.get(this.f2413lliiI1.getPath()) == null) {
                        f2409li11.put(this.f2413lliiI1.getPath(), Collections.unmodifiableMap(map2));
                    }
                } finally {
                }
            }
        } catch (IOException unused) {
        }
    }

    @Override // p077Li1.I11li1
    public List Ilil(Iterable iterable, Function function, Function function2) {
        boolean z;
        l lVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            String str = (String) function.apply(it.next());
            if ("java.se".equals(str)) {
                arrayList.add(str);
                z = true;
                break;
            }
        }
        for (Object obj : iterable) {
            String str2 = (String) function.apply(obj);
            boolean zStartsWith = str2.startsWith("java.");
            boolean z2 = !zStartsWith;
            if (!z) {
                z2 |= zStartsWith;
            }
            if (z2 && (lVar = (l) function2.apply(obj)) != null) {
                l.ILil[] iLilArrMo2631L11I = lVar.mo2631L11I();
                int length = iLilArrMo2631L11I.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (!iLilArrMo2631L11I[i].mo2638LlLiLL()) {
                            arrayList.add(str2);
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public boolean mo2792LIll(String str, String str2) {
        return lIiI.m2501lLi1LL(this.f2413lliiI1, str, str2);
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public char[] Liil1L1l() {
        if (this.f2363 == null) {
            char[] charArray = getPath().toCharArray();
            if (File.separatorChar == '\\') {
                ILil.m1942ILLIi(charArray, '\\', IOUtils.DIR_SEPARATOR_UNIX);
            }
            this.f2363 = ILil.iI(charArray, 0, ILil.m1972iILLl(FilenameUtils.EXTENSION_SEPARATOR, charArray));
        }
        return this.f2363;
    }

    @Override // p077Li1.I11li1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: Ll丨1 */
    public l mo2780Ll1(char[] cArr) {
        Map map = (Map) f2409li11.get(this.f2413lliiI1.getPath());
        if (map != null) {
            return (l) map.get(String.valueOf(cArr));
        }
        return null;
    }

    @Override // p077Li1.I11li1, p077Li1.l1IIi1.IL1Iii
    public String getPath() {
        if (this.f2362ill == null) {
            try {
                this.f2362ill = this.f2413lliiI1.getCanonicalPath();
            } catch (IOException unused) {
                this.f2362ill = this.f2413lliiI1.getAbsolutePath();
            }
        }
        return this.f2362ill;
    }

    @Override // p077Li1.I11li1, p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: iIl1il丨 */
    public Collection mo2782iIl1il(Collection collection, Function function) {
        return m2778IiL(((Map) f2409li11.get(this.f2413lliiI1.getPath())).keySet(), collection, function);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m2824lIiI(byte[] bArr, Map map) {
        IiL iiL;
        if (bArr == null) {
            return;
        }
        try {
            iiL = new IiL(bArr, "module-info.class".toCharArray());
        } catch (ClassFormatException e) {
            e.printStackTrace();
            iiL = null;
        }
        if (iiL != null) {
            ILL(iiL, map);
        }
    }

    public String toString() {
        return "Classpath for JRT System " + this.f2413lliiI1.getPath();
    }

    public llL1ii(File file, boolean z, I1I i1i, String str) {
        super(i1i, str);
        this.f2413lliiI1 = file;
        this.f2412iI1iI = z;
        this.f2410I1L11L = new HashSet();
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public LIll LLL(char[] cArr, String str, String str2, String str3, boolean z) {
        if (!mo2790LLlI1(str, str2)) {
            return null;
        }
        try {
            File file = this.f2413lliiI1;
            final Set set = this.f2410I1L11L;
            set.getClass();
            Lil lilLiL1 = IiL.LiL1(file, str2, str3, new Predicate() { // from class: L丨i1.LlLI1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return set.contains((String) obj);
                }
            });
            if (lilLiL1 != null) {
                if (this.f2411ILLIi != null) {
                    String strSubstring = str3.substring(0, str3.length() - 6);
                    Iterator it = this.f2411ILLIi.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            lilLiL1 = new ILL(lilLiL1, (Ll1) null);
                            break;
                        }
                        String str4 = (String) it.next();
                        try {
                            if (this.f23467LLL == null) {
                                this.f23467LLL = ILL.m2565IiL(str4, null);
                            }
                            lilLiL1 = ILL.IL1Iii(lilLiL1, str4, strSubstring, this.f23467LLL);
                        } catch (IOException unused) {
                        }
                        if (lilLiL1.mo2569iILiiLl() == BinaryTypeBinding.ExternalAnnotationStatus.TYPE_IS_ANNOTATED) {
                            break;
                        }
                    }
                }
                char[] module = lilLiL1.getModule();
                if (module == null && str2 != null) {
                    module = str2.toCharArray();
                }
                return new LIll(lilLiL1, m2788lLi1LL(str3), module);
            }
        } catch (IOException | ClassFormatException unused2) {
        }
        return null;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public void initialize() {
        m2823ILl();
    }
}
