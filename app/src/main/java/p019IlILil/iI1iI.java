package p019IlILil;

import java.util.Objects;

/* JADX INFO: renamed from: IlIL丨il.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class iI1iI extends LlIl {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ iILLL1 f594ill;

    @Override // p019IlILil.LlIl
    public final void b() {
        iILLL1 iilll1 = this.f594ill;
        synchronized (iilll1.f602lLi1LL) {
            try {
                if (iilll1.f598Ll1.get() > 0 && iilll1.f598Ll1.decrementAndGet() > 0) {
                    iilll1.f21763ILil.m994IL("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (iilll1.f595ILl != null) {
                    iilll1.f21763ILil.m994IL("Unbind from service.", new Object[0]);
                    iilll1.f21761IL1Iii.unbindService(iilll1.f601lIiI);
                    iilll1.f600iILLL1 = false;
                    iilll1.f595ILl = null;
                    iilll1.f601lIiI = null;
                }
                iilll1.llliI();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public iI1iI(iILLL1 iilll1) {
        Objects.requireNonNull(iilll1);
        this.f594ill = iilll1;
    }
}
