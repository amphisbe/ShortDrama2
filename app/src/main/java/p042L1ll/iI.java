package p042L1ll;

import freemarker.core.BugException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class iI {

    public interface IL1Iii {
        iILLL1 IL1Iii(IiL iiL);
    }

    public static IiL IL1Iii(IiL iiL) {
        return (IiL) iiL.IL1Iii(true);
    }

    public static iILLL1 I1I(IiL iiL, Map map, ReferenceQueue referenceQueue, IL1Iii iL1Iii) {
        Map map2;
        iILLL1 iilll1;
        Reference reference;
        iILLL1 iilll12;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        synchronized (map) {
            try {
                map2 = (Map) map.get(contextClassLoader);
                iilll1 = null;
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(contextClassLoader, map2);
                    reference = null;
                } else {
                    reference = (Reference) map2.get(iiL);
                }
            } finally {
            }
        }
        if (reference != null) {
            iilll12 = (iILLL1) reference.get();
        } else {
            iilll12 = null;
        }
        if (iilll12 != null) {
            return iilll12;
        }
        IiL iiLIL1Iii = IL1Iii(iiL);
        iILLL1 iilll1IL1Iii = iL1Iii.IL1Iii(iiLIL1Iii);
        if (iilll1IL1Iii.m1770L111()) {
            synchronized (map) {
                try {
                    Reference reference2 = (Reference) map2.get(iiLIL1Iii);
                    if (reference2 != null) {
                        iilll1 = (iILLL1) reference2.get();
                    }
                    if (iilll1 == null) {
                        map2.put(iiLIL1Iii, new WeakReference(iilll1IL1Iii, referenceQueue));
                    } else {
                        iilll1IL1Iii = iilll1;
                    }
                } finally {
                }
            }
            Ilil(map, referenceQueue);
            return iilll1IL1Iii;
        }
        throw new BugException();
    }

    public static String ILil(IL il2) {
        return il2.I1I();
    }

    public static void Ilil(Map map, ReferenceQueue referenceQueue) {
        while (true) {
            Reference referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                synchronized (map) {
                    try {
                        Iterator it = map.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Iterator it2 = ((Map) it.next()).values().iterator();
                            while (it2.hasNext()) {
                                if (it2.next() == referencePoll) {
                                    it2.remove();
                                    break;
                                }
                            }
                        }
                    } finally {
                    }
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static LlLI1 m1757IL(IiL iiL) {
        return iiL.ILil();
    }
}
