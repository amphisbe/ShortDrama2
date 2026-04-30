package p010ILLIi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p266.iILLL1;

/* JADX INFO: renamed from: ILL丨Ii.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f21363IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f21364ILil = new HashMap();

    /* JADX INFO: renamed from: ILL丨Ii.l丨Li1LL$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final iILLL1 f21365I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Class f21366IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Class f21367ILil;

        public boolean IL1Iii(Class cls, Class cls2) {
            return this.f21366IL1Iii.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f21367ILil);
        }

        public IL1Iii(Class cls, Class cls2, iILLL1 iilll1) {
            this.f21366IL1Iii = cls;
            this.f21367ILil = cls2;
            this.f21365I1I = iilll1;
        }
    }

    public final synchronized List I1I(String str) {
        List arrayList;
        try {
            if (!this.f21363IL1Iii.contains(str)) {
                this.f21363IL1Iii.add(str);
            }
            arrayList = (List) this.f21364ILil.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f21364ILil.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void IL1Iii(String str, iILLL1 iilll1, Class cls, Class cls2) {
        I1I(str).add(new IL1Iii(cls, cls2, iilll1));
    }

    public synchronized List ILil(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f21363IL1Iii.iterator();
        while (it.hasNext()) {
            List<IL1Iii> list = (List) this.f21364ILil.get((String) it.next());
            if (list != null) {
                for (IL1Iii iL1Iii : list) {
                    if (iL1Iii.IL1Iii(cls, cls2)) {
                        arrayList.add(iL1Iii.f21365I1I);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void Ilil(List list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f21363IL1Iii);
            this.f21363IL1Iii.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f21363IL1Iii.add((String) it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f21363IL1Iii.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized List m332IL(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f21363IL1Iii.iterator();
        while (it.hasNext()) {
            List<IL1Iii> list = (List) this.f21364ILil.get((String) it.next());
            if (list != null) {
                for (IL1Iii iL1Iii : list) {
                    if (iL1Iii.IL1Iii(cls, cls2) && !arrayList.contains(iL1Iii.f21367ILil)) {
                        arrayList.add(iL1Iii.f21367ILil);
                    }
                }
            }
        }
        return arrayList;
    }
}
