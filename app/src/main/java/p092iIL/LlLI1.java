package p092iIL;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class LlLI1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Pattern f29963ILil = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f29964IL1Iii;

    public static void Ilil(lL lLVar, lIiI liii) throws IllegalAccessException, IOException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(lLVar.IL1Iii());
        } catch (IOException e) {
            e = e;
            zipFile = null;
        }
        try {
            String strILil = lLVar.ILil();
            HashMap map = new HashMap();
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                Matcher matcher = f29963ILil.matcher(zipEntryNextElement.getName());
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    String.format("NativeLibraryExtractor: split '%s' has native library '%s' for ABI '%s'", strILil, strGroup2, strGroup);
                    Set hashSet = (Set) map.get(strGroup);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(strGroup, hashSet);
                    }
                    hashSet.add(new Lil(zipEntryNextElement, strGroup2));
                }
            }
            HashMap map2 = new HashMap();
            for (String str : Build.SUPPORTED_ABIS) {
                if (map.containsKey(str)) {
                    String.format("NativeLibraryExtractor: there are native libraries for supported ABI %s; will use this ABI", str);
                    for (Lil lil : (Set) map.get(str)) {
                        if (map2.containsKey(lil.f29961IL1Iii)) {
                            String.format("NativeLibraryExtractor: skipping library %s for ABI %s; already present for a better ABI", lil.f29961IL1Iii, str);
                        } else {
                            map2.put(lil.f29961IL1Iii, lil);
                            String.format("NativeLibraryExtractor: using library %s for ABI %s", lil.f29961IL1Iii, str);
                        }
                    }
                } else {
                    String.format("NativeLibraryExtractor: there are no native libraries for supported ABI %s", str);
                }
            }
            liii.IL1Iii(zipFile, new HashSet(map2.values()));
            zipFile.close();
        } catch (IOException e2) {
            e = e2;
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException e3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e3);
                }
            }
            throw e;
        }
    }

    public final Set I1I() throws IllegalAccessException, IOException, InvocationTargetException {
        Set<lL> setM10109il = this.f29964IL1Iii.m10109il();
        for (String str : this.f29964IL1Iii.m10104IiL()) {
            Iterator it = setM10109il.iterator();
            while (true) {
                if (!it.hasNext()) {
                    String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", str);
                    this.f29964IL1Iii.m10102ILl(str);
                    break;
                }
                if (((lL) it.next()).ILil().equals(str)) {
                    break;
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (lL lLVar : setM10109il) {
            HashSet hashSet2 = new HashSet();
            Ilil(lLVar, new ILL(this, hashSet2, lLVar));
            for (File file : this.f29964IL1Iii.m10105L11I(lLVar.ILil())) {
                if (!hashSet2.contains(file)) {
                    String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", file.getAbsolutePath(), lLVar.ILil(), lLVar.IL1Iii().getAbsolutePath());
                    this.f29964IL1Iii.Lil(file);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Set IL1Iii(LlLI1 llLI1, Set set, lL lLVar, ZipFile zipFile) throws IOException {
        HashSet hashSet = new HashSet();
        llLI1.m10098lLi1LL(lLVar, set, new Ll1(llLI1, hashSet, lLVar, zipFile));
        return hashSet;
    }

    public final Set ILil(lL lLVar) throws IllegalAccessException, IOException, InvocationTargetException {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        HashSet hashSet = new HashSet();
        Ilil(lLVar, new C3358il(this, lLVar, hashSet, atomicBoolean));
        if (atomicBoolean.get()) {
            return hashSet;
        }
        return null;
    }

    public LlLI1(iILLL1 iilll1) {
        this.f29964IL1Iii = iilll1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10098lLi1LL(lL lLVar, Set set, InterfaceC3357ILl interfaceC3357ILl) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Lil lil = (Lil) it.next();
            File fileI1I = this.f29964IL1Iii.I1I(lLVar.ILil(), lil.f29961IL1Iii);
            boolean z = false;
            if (fileI1I.exists() && fileI1I.length() == lil.f29962ILil.getSize() && iILLL1.LlLI1(fileI1I)) {
                z = true;
            }
            interfaceC3357ILl.IL1Iii(lil, fileI1I, z);
        }
    }
}
