package p037IiILI;

import LI1.lIiI;
import com.google.android.play.core.splitinstall.internal.zzbh;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: I丨丨iILI.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class lIlii implements L11I {
    public static void I1I(ClassLoader classLoader, Set set, llL1ii lll1ii) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((File) it.next()).getParentFile());
        }
        Object objI1I = AbstractC1219ILl.I1I(classLoader);
        LL1IL ll1ilILil = L111.ILil(objI1I, "nativeLibraryDirectories", List.class);
        synchronized (lIiI.class) {
            ArrayList arrayList = new ArrayList((Collection) ll1ilILil.IL1Iii());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            ll1ilILil.I1I(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrIL1Iii = lll1ii.IL1Iii(objI1I, new ArrayList(hashSet), null, arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (lIiI.class) {
                L111.IL1Iii(objI1I, "nativeLibraryPathElements", Object.class).Ilil(Arrays.asList(objArrIL1Iii));
            }
            return;
        }
        zzbh zzbhVar = new zzbh("Error in makePathElements");
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, (IOException) arrayList2.get(i));
            } catch (Exception unused) {
            }
        }
        throw zzbhVar;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1269IL(ClassLoader classLoader, File file, File file2, boolean z, String str) {
        return AbstractC1219ILl.m1248IL(classLoader, file, file2, z, new Lil(), "zip", new ILL());
    }

    @Override // p037IiILI.L11I
    public final void IL1Iii(ClassLoader classLoader, Set set) {
        I1I(classLoader, set, new LlLI1());
    }

    @Override // p037IiILI.L11I
    public final boolean ILil(ClassLoader classLoader, File file, File file2, boolean z) {
        return m1269IL(classLoader, file, file2, z, "zip");
    }
}
