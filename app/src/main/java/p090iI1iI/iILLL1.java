package p090iI1iI;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: iI1i丨I.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f29942IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: iI1i丨I.iI丨LLL1$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final lLi1LL f29943I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Class f29944IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Class f29945ILil;

        public boolean IL1Iii(Class cls, Class cls2) {
            return this.f29944IL1Iii.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f29945ILil);
        }

        public IL1Iii(Class cls, Class cls2, lLi1LL lli1ll) {
            this.f29944IL1Iii = cls;
            this.f29945ILil = cls2;
            this.f29943I1I = lli1ll;
        }
    }

    public synchronized void I1I(Class cls, Class cls2, lLi1LL lli1ll) {
        this.f29942IL1Iii.add(new IL1Iii(cls, cls2, lli1ll));
    }

    public synchronized lLi1LL IL1Iii(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return IiL.ILil();
        }
        for (IL1Iii iL1Iii : this.f29942IL1Iii) {
            if (iL1Iii.IL1Iii(cls, cls2)) {
                return iL1Iii.f29943I1I;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List ILil(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (IL1Iii iL1Iii : this.f29942IL1Iii) {
            if (iL1Iii.IL1Iii(cls, cls2) && !arrayList.contains(iL1Iii.f29945ILil)) {
                arrayList.add(iL1Iii.f29945ILil);
            }
        }
        return arrayList;
    }
}
