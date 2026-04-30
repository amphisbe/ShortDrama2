package p049LIll;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: LI丨丨l丨l.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llL1ii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iIi1 f22629IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f22630ILil;

    /* JADX INFO: renamed from: LI丨丨l丨l.ll丨L1ii$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Map f22631IL1Iii = new HashMap();

        /* JADX INFO: renamed from: LI丨丨l丨l.ll丨L1ii$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static class C0051IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final List f22632IL1Iii;

            public C0051IL1Iii(List list) {
                this.f22632IL1Iii = list;
            }
        }

        public void I1I(Class cls, List list) {
            if (((C0051IL1Iii) this.f22631IL1Iii.put(cls, new C0051IL1Iii(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }

        public void IL1Iii() {
            this.f22631IL1Iii.clear();
        }

        public List ILil(Class cls) {
            C0051IL1Iii c0051IL1Iii = (C0051IL1Iii) this.f22631IL1Iii.get(cls);
            if (c0051IL1Iii == null) {
                return null;
            }
            return c0051IL1Iii.f22632IL1Iii;
        }
    }

    public llL1ii(Pools.Pool pool) {
        this(new iIi1(pool));
    }

    public synchronized List I1I(Class cls) {
        return this.f22629IL1Iii.m2095iILLL1(cls);
    }

    public synchronized void IL1Iii(Class cls, Class cls2, LlLI1 llLI1) {
        this.f22629IL1Iii.ILil(cls, cls2, llLI1);
        this.f22630ILil.IL1Iii();
    }

    public final synchronized List Ilil(Class cls) {
        List listILil;
        listILil = this.f22630ILil.ILil(cls);
        if (listILil == null) {
            listILil = Collections.unmodifiableList(this.f22629IL1Iii.Ilil(cls));
            this.f22630ILil.I1I(cls, listILil);
        }
        return listILil;
    }

    public llL1ii(iIi1 iii1) {
        this.f22630ILil = new IL1Iii();
        this.f22629IL1Iii = iii1;
    }

    public static Class ILil(Object obj) {
        return obj.getClass();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List m2106IL(Object obj) {
        List listIlil = Ilil(ILil(obj));
        if (!listIlil.isEmpty()) {
            int size = listIlil.size();
            List arrayList = Collections.EMPTY_LIST;
            boolean z = true;
            for (int i = 0; i < size; i++) {
                Lil lil = (Lil) listIlil.get(i);
                if (lil.ILil(obj)) {
                    if (z) {
                        arrayList = new ArrayList(size - i);
                        z = false;
                    }
                    arrayList.add(lil);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            throw new Registry.NoModelLoaderAvailableException(obj, (List<Lil>) listIlil);
        }
        throw new Registry.NoModelLoaderAvailableException(obj);
    }
}
