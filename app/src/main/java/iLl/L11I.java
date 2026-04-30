package iLl;

import com.novelah.App;
import xyz.fycz.myreader.greendao.gen.DaoMaster;
import xyz.fycz.myreader.greendao.gen.DaoSession;

/* JADX INFO: renamed from: iLl.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static DaoMaster f30155I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static L11I f30156ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILL f15466IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public DaoSession f30157IL1Iii;

    public static L11I IL1Iii() {
        if (f30156ILil == null) {
            synchronized (L11I.class) {
                try {
                    if (f30156ILil == null) {
                        f30156ILil = new L11I();
                    }
                } finally {
                }
            }
        }
        return f30156ILil;
    }

    public DaoSession ILil() {
        return this.f30157IL1Iii;
    }

    public L11I() {
        ILL ill = new ILL(App.instance, "finovel", null);
        f15466IL = ill;
        DaoMaster daoMaster = new DaoMaster(ill.getWritableDatabase());
        f30155I1I = daoMaster;
        this.f30157IL1Iii = daoMaster.newSession();
    }
}
