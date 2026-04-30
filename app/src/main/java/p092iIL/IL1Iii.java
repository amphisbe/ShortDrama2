package p092iIL;

import LI1.L11I;
import LI1.Lil;
import LI1.LlLI1;
import LI1.iIi1;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.zzo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p037IiILI.AbstractC1222il;
import p037IiILI.ILil;
import p037IiILI.IiL;
import p037IiILI.LlIl;
import p037IiILI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final AtomicReference f29953Ilil = new AtomicReference(null);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Set f29954I1I = new HashSet();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f29955IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final L11I f29956ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f15208IL;

    public static boolean IL1Iii(Context context) {
        return m10093IiL(context, false);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m10092IL(Context context) {
        return m10093IiL(context, true);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m10094L11I() {
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final synchronized void m10095iILLL1(Context context, boolean z) {
        ZipFile zipFile;
        try {
            if (z) {
                this.f29955IL1Iii.ILL();
            } else {
                lLi1LL.IL1Iii().execute(new iIi1(this));
            }
            String packageName = context.getPackageName();
            try {
                String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                Set<lL> setM10109il = this.f29955IL1Iii.m10109il();
                Set setIL1Iii = this.f29956ILil.IL1Iii();
                HashSet hashSet = new HashSet();
                Iterator it = setM10109il.iterator();
                while (it.hasNext()) {
                    String strILil = ((lL) it.next()).ILil();
                    if (arrayList.contains(strILil) || setIL1Iii.contains(LlLI1.IL1Iii(strILil))) {
                        hashSet.add(strILil);
                        it.remove();
                    }
                }
                if (z) {
                    m10096lLi1LL(hashSet);
                } else if (!hashSet.isEmpty()) {
                    lLi1LL.IL1Iii().execute(new iIlLiL(this, hashSet));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = setM10109il.iterator();
                while (it2.hasNext()) {
                    String strILil2 = ((lL) it2.next()).ILil();
                    if (!LlLI1.ILil(strILil2)) {
                        hashSet2.add(strILil2);
                    }
                }
                for (String str : arrayList) {
                    if (!LlLI1.ILil(str)) {
                        hashSet2.add(str);
                    }
                }
                HashSet<lL> hashSet3 = new HashSet(setM10109il.size());
                for (lL lLVar : setM10109il) {
                    String strILil3 = lLVar.ILil();
                    LlIl llIl2 = LlLI1.f22369IL1Iii;
                    if (strILil3.startsWith("config.") || hashSet2.contains(LlLI1.IL1Iii(lLVar.ILil()))) {
                        hashSet3.add(lLVar);
                    }
                }
                LlLI1 llLI1 = new LlLI1(this.f29955IL1Iii);
                p037IiILI.L11I l11iIL1Iii = AbstractC1222il.IL1Iii();
                ClassLoader classLoader = context.getClassLoader();
                if (z) {
                    l11iIL1Iii.IL1Iii(classLoader, llLI1.I1I());
                } else {
                    Iterator it3 = hashSet3.iterator();
                    while (it3.hasNext()) {
                        Set setILil = llLI1.ILil((lL) it3.next());
                        if (setILil == null) {
                            it3.remove();
                        } else {
                            l11iIL1Iii.IL1Iii(classLoader, setILil);
                        }
                    }
                }
                HashSet hashSet4 = new HashSet();
                for (lL lLVar2 : hashSet3) {
                    try {
                        zipFile = new ZipFile(lLVar2.IL1Iii());
                        try {
                            ZipEntry entry = zipFile.getEntry("classes.dex");
                            zipFile.close();
                            if (entry == null || l11iIL1Iii.ILil(classLoader, this.f29955IL1Iii.IL1Iii(lLVar2.ILil()), lLVar2.IL1Iii(), z)) {
                                hashSet4.add(lLVar2.IL1Iii());
                            } else {
                                "split was not installed ".concat(lLVar2.IL1Iii().toString());
                            }
                        } catch (IOException e) {
                            e = e;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e2) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e2);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        zipFile = null;
                    }
                }
                this.f15208IL.IL1Iii(context, hashSet4);
                HashSet hashSet5 = new HashSet();
                for (lL lLVar3 : hashSet3) {
                    if (hashSet4.contains(lLVar3.IL1Iii())) {
                        lLVar3.ILil();
                        hashSet5.add(lLVar3.ILil());
                    } else {
                        lLVar3.ILil();
                    }
                }
                synchronized (this.f29954I1I) {
                    this.f29954I1I.addAll(hashSet5);
                }
            } catch (PackageManager.NameNotFoundException e4) {
                throw new IOException(String.format("Cannot load data for application '%s'", packageName), e4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean Ilil() {
        return f29953Ilil.get() != null;
    }

    public IL1Iii(Context context) {
        try {
            iILLL1 iilll1 = new iILLL1(context);
            this.f29955IL1Iii = iilll1;
            this.f15208IL = new ILil(iilll1);
            this.f29956ILil = new L11I(context);
        } catch (PackageManager.NameNotFoundException e) {
            throw new zzbh("Failed to initialize FileStorage", e);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m10093IiL(Context context, boolean z) {
        boolean z2;
        final Context context2;
        if (m10094L11I()) {
            return false;
        }
        AtomicReference atomicReference = f29953Ilil;
        IL1Iii iL1Iii = new IL1Iii(context);
        while (true) {
            if (androidx.lifecycle.L11I.IL1Iii(atomicReference, null, iL1Iii)) {
                z2 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z2 = false;
                break;
            }
        }
        IL1Iii iL1Iii2 = (IL1Iii) f29953Ilil.get();
        if (z2) {
            context2 = context;
            zzo.INSTANCE.zzb(new lLi1LL(context2, lLi1LL.IL1Iii(), new IiL(context, iL1Iii2.f29955IL1Iii, new ILil()), iL1Iii2.f29955IL1Iii, new I11li1()));
            Lil.IL1Iii(new lIlii(iL1Iii2));
            lLi1LL.IL1Iii().execute(new Runnable() { // from class: iIL丨.ll丨L1ii
                @Override // java.lang.Runnable
                public final void run() {
                    Context context3 = context2;
                    AtomicReference atomicReference2 = IL1Iii.f29953Ilil;
                    try {
                        iIi1.m1820lLi1LL(context3).ILil(true);
                    } catch (SecurityException unused) {
                    }
                }
            });
        } else {
            context2 = context;
        }
        try {
            iL1Iii2.m10095iILLL1(context2, z);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10096lLi1LL(Set set) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            iILLL1.m10099Ll1(this.f29955IL1Iii.m10106iILLL1((String) it.next()));
        }
        this.f29956ILil.ILil();
    }
}
