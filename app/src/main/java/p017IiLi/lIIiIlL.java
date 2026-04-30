package p017IiLi;

import LLlIiil.ILil;
import com.google.android.gms.internal.p086firebaseauthapi.zzagv;

/* JADX INFO: renamed from: Ii丨丨Li.lIIiIlL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lIIiIlL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f21510I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f21511IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21512ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f339IL;

    public lIIiIlL(zzagv zzagvVar) {
        int i = 5;
        this.f21512ILil = zzagvVar.zzg() ? zzagvVar.zzc() : zzagvVar.zzb();
        this.f21510I1I = zzagvVar.zzb();
        ILil ill1li1l = null;
        if (!zzagvVar.zzh()) {
            this.f21511IL1Iii = 3;
            this.f339IL = null;
            return;
        }
        String strZzd = zzagvVar.zzd();
        strZzd.getClass();
        switch (strZzd) {
            case "REVERT_SECOND_FACTOR_ADDITION":
                i = 6;
                break;
            case "PASSWORD_RESET":
                i = 0;
                break;
            case "VERIFY_EMAIL":
                i = 1;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                break;
            case "EMAIL_SIGNIN":
                i = 4;
                break;
            case "RECOVER_EMAIL":
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        this.f21511IL1Iii = i;
        if (i == 4 || i == 3) {
            this.f339IL = null;
            return;
        }
        if (zzagvVar.zzf()) {
            ill1li1l = new I1IILIIL(zzagvVar.zzb(), C1.IL1Iii(zzagvVar.zza()));
        } else if (zzagvVar.zzg()) {
            ill1li1l = new lL(zzagvVar.zzc(), zzagvVar.zzb());
        } else if (zzagvVar.zze()) {
            ill1li1l = new ill1LI1l(zzagvVar.zzb());
        }
        this.f339IL = ill1li1l;
    }

    public final int IL1Iii() {
        return this.f21511IL1Iii;
    }
}
