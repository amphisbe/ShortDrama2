package p019IlILil;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILil extends LlIl {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ IBinder f584ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ IL f585;

    public ILil(IL il2, IBinder iBinder) {
        this.f584ill = iBinder;
        Objects.requireNonNull(il2);
        this.f585 = il2;
    }

    @Override // p019IlILil.LlIl
    public final void b() {
        iILLL1 iilll1 = this.f585.f587ill;
        iilll1.f595ILl = (IInterface) iilll1.f599L11I.a(this.f584ill);
        iILLL1.iIi1(iilll1);
        iilll1.f600iILLL1 = false;
        Iterator it = iilll1.f596IL.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        iilll1.f596IL.clear();
    }
}
