package LI1;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: LI1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class llL1ii implements InterfaceC1247il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ Context f22371I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ I1I f22372IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ Intent f22373ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ iIi1 f1250IL;

    public llL1ii(iIi1 iii1, I1I i1i, Intent intent, Context context) {
        this.f1250IL = iii1;
        this.f22372IL1Iii = i1i;
        this.f22373ILil = intent;
        this.f22371I1I = context;
    }

    @Override // LI1.InterfaceC1247il
    public final void zza() {
        iIi1 iii1 = this.f1250IL;
        iii1.f1245iILLL1.post(new lIlii(iii1, this.f22372IL1Iii, 5, 0));
    }

    @Override // LI1.InterfaceC1247il
    public final void zzb(int i) {
        iIi1 iii1 = this.f1250IL;
        iii1.f1245iILLL1.post(new lIlii(iii1, this.f22372IL1Iii, 6, i));
    }

    @Override // LI1.InterfaceC1247il
    public final void zzc() {
        if (this.f22373ILil.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.f1250IL.f21994IL1Iii.ILil("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.f22373ILil.putExtra("triggered_from_app_after_verification", true);
            this.f22371I1I.sendBroadcast(this.f22373ILil);
        }
    }
}
