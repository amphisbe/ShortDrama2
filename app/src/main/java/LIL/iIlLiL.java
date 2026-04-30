package LIl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iIlLiL {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final List f1410IL = new ArrayList();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public iIlLiL f22514I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Object f22515IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public l f22516ILil;

    public static void ILil(iIlLiL iillil) {
        iillil.f22515IL1Iii = null;
        iillil.f22516ILil = null;
        iillil.f22514I1I = null;
        List list = f1410IL;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(iillil);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static iIlLiL IL1Iii(l lVar, Object obj) {
        List list = f1410IL;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new iIlLiL(obj, lVar);
                }
                iIlLiL iillil = (iIlLiL) list.remove(size - 1);
                iillil.f22515IL1Iii = obj;
                iillil.f22516ILil = lVar;
                iillil.f22514I1I = null;
                return iillil;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public iIlLiL(Object obj, l lVar) {
        this.f22515IL1Iii = obj;
        this.f22516ILil = lVar;
    }
}
