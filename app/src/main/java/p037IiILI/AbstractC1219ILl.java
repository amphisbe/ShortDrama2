package p037IiILI;

import com.google.android.play.core.splitinstall.internal.zzbh;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: I丨丨iILI.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC1219ILl implements L11I {
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m1248IL(ClassLoader classLoader, File file, File file2, boolean z, lIiI liii, String str, Ll1 ll1) {
        ArrayList arrayList = new ArrayList();
        Object objI1I = I1I(classLoader);
        C1221lIII c1221lIIIIL1Iii = L111.IL1Iii(objI1I, "dexElements", Object.class);
        List listAsList = Arrays.asList((Object[]) c1221lIIIIL1Iii.IL1Iii());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) L111.ILil(it.next(), str, File.class).IL1Iii());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z && !ll1.IL1Iii(objI1I, file2, file)) {
            "Should be optimized ".concat(String.valueOf(file2.getPath()));
            return false;
        }
        c1221lIIIIL1Iii.m1267IL(Arrays.asList(liii.IL1Iii(objI1I, new ArrayList(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        zzbh zzbhVar = new zzbh("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, (IOException) arrayList.get(i));
            } catch (Exception unused) {
            }
        }
        L111.IL1Iii(objI1I, "dexElementsSuppressedExceptions", IOException.class).m1267IL(arrayList);
        throw zzbhVar;
    }

    public static Object I1I(ClassLoader classLoader) {
        return L111.ILil(classLoader, "pathList", Object.class).IL1Iii();
    }
}
