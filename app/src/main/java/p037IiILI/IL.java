package p037IiILI;

import LI1.InterfaceC1247il;
import java.util.List;

/* JADX INFO: renamed from: I丨丨iILI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL implements Runnable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final /* synthetic */ lLi1LL f927L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ List f928ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1247il f929;

    public IL(lLi1LL lli1ll, List list, InterfaceC1247il interfaceC1247il) {
        this.f927L11 = lli1ll;
        this.f928ill = list;
        this.f929 = interfaceC1247il;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f927L11.f22007I1I.ILil(this.f928ill)) {
                lLi1LL.m1271IL(this.f927L11, this.f929);
            } else {
                lLi1LL.I1I(this.f927L11, this.f928ill, this.f929);
            }
        } catch (Exception unused) {
            this.f929.zzb(-11);
        }
    }
}
