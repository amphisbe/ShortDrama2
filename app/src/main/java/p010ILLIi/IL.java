package p010ILLIi;

import androidx.collection.ArrayMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p048LIl.C1258il;

/* JADX INFO: renamed from: ILL丨Ii.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AtomicReference f21358IL1Iii = new AtomicReference();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayMap f21359ILil = new ArrayMap();

    public List IL1Iii(Class cls, Class cls2, Class cls3) {
        List list;
        C1258il c1258il = (C1258il) this.f21358IL1Iii.getAndSet(null);
        if (c1258il == null) {
            c1258il = new C1258il(cls, cls2, cls3);
        } else {
            c1258il.IL1Iii(cls, cls2, cls3);
        }
        synchronized (this.f21359ILil) {
            list = (List) this.f21359ILil.get(c1258il);
        }
        this.f21358IL1Iii.set(c1258il);
        return list;
    }

    public void ILil(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f21359ILil) {
            this.f21359ILil.put(new C1258il(cls, cls2, cls3), list);
        }
    }
}
