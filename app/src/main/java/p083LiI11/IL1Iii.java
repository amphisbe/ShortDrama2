package p083LiI11;

import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f23519I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final org.greenrobot.greendao.IL1Iii f23520IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f23521ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Thread f23522Ilil = Thread.currentThread();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String[] f2431IL;

    public static String[] ILil(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        return strArr;
    }

    public IL1Iii(org.greenrobot.greendao.IL1Iii iL1Iii, String str, String[] strArr) {
        this.f23520IL1Iii = iL1Iii;
        this.f23521ILil = new lLi1LL(iL1Iii);
        this.f23519I1I = str;
        this.f2431IL = strArr;
    }

    public void IL1Iii() {
        if (Thread.currentThread() == this.f23522Ilil) {
        } else {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
    }
}
