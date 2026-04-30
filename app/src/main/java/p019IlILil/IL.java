package p019IlILil;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: renamed from: IlIL丨il.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL implements ServiceConnection {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ iILLL1 f587ill;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        iILLL1 iilll1 = this.f587ill;
        iilll1.f21763ILil.m994IL("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        iilll1.I1I().post(new ILil(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        iILLL1 iilll1 = this.f587ill;
        iilll1.f21763ILil.m994IL("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        iilll1.I1I().post(new I1I(this));
    }

    public /* synthetic */ IL(iILLL1 iilll1, lLi1LL lli1ll) {
        Objects.requireNonNull(iilll1);
        this.f587ill = iilll1;
    }
}
