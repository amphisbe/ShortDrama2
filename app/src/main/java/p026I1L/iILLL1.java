package p026I1L;

import java.util.LinkedList;

/* JADX INFO: renamed from: I丨1L.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile iILLL1 f21854ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LinkedList f21855IL1Iii = new LinkedList();

    public static iILLL1 I1I() {
        if (f21854ILil == null) {
            synchronized (iILLL1.class) {
                try {
                    if (f21854ILil == null) {
                        f21854ILil = new iILLL1();
                    }
                } finally {
                }
            }
        }
        return f21854ILil;
    }

    public void IL1Iii(lLi1LL lli1ll) {
        this.f21855IL1Iii.add(lli1ll);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL m1103IL() {
        return this.f21855IL1Iii.size() > 0 ? (lLi1LL) this.f21855IL1Iii.getLast() : new lLi1LL();
    }

    public void ILil() {
        lLi1LL lli1llM1103IL = m1103IL();
        if (lli1llM1103IL != null) {
            lli1llM1103IL.Ilil();
            this.f21855IL1Iii.remove(lli1llM1103IL);
        }
    }
}
