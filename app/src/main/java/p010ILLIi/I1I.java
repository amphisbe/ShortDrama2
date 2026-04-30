package p010ILLIi;

import androidx.collection.ArrayMap;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p048LIl.C1258il;
import p090iI1iI.IiL;
import p143l1IIi1.C3647il;
import p143l1IIi1.iIlLiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final iIlLiL f21351I1I = new iIlLiL(Object.class, Object.class, Object.class, Collections.singletonList(new C3647il(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new IiL(), null)), null);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ArrayMap f21352IL1Iii = new ArrayMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final AtomicReference f21353ILil = new AtomicReference();

    public boolean I1I(iIlLiL iillil) {
        return f21351I1I.equals(iillil);
    }

    public final C1258il ILil(Class cls, Class cls2, Class cls3) {
        C1258il c1258il = (C1258il) this.f21353ILil.getAndSet(null);
        if (c1258il == null) {
            c1258il = new C1258il();
        }
        c1258il.IL1Iii(cls, cls2, cls3);
        return c1258il;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m331IL(Class cls, Class cls2, Class cls3, iIlLiL iillil) {
        synchronized (this.f21352IL1Iii) {
            ArrayMap arrayMap = this.f21352IL1Iii;
            C1258il c1258il = new C1258il(cls, cls2, cls3);
            if (iillil == null) {
                iillil = f21351I1I;
            }
            arrayMap.put(c1258il, iillil);
        }
    }

    public iIlLiL IL1Iii(Class cls, Class cls2, Class cls3) {
        iIlLiL iillil;
        C1258il c1258ilILil = ILil(cls, cls2, cls3);
        synchronized (this.f21352IL1Iii) {
            iillil = (iIlLiL) this.f21352IL1Iii.get(c1258ilILil);
        }
        this.f21353ILil.set(c1258ilILil);
        return iillil;
    }
}
