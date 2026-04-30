package p017IiLi;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.internal.p086firebaseauthapi.zzagl;
import com.google.firebase.lLi1LL;
import com.smartdigimkt.o1.b;

/* JADX INFO: renamed from: Ii丨丨Li.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C0015 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public volatile boolean f21538I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public volatile int f21539IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final llL1ii f21540ILil;

    public C0015(lLi1LL lli1ll) {
        this(lli1ll.m6751Ll1(), new llL1ii(lli1ll));
    }

    public C0015(Context context, llL1ii lll1ii) {
        this.f21538I1I = false;
        this.f21539IL1Iii = 0;
        this.f21540ILil = lll1ii;
        BackgroundDetector.initialize((Application) context.getApplicationContext());
        BackgroundDetector.getInstance().addListener(new IIiI(this));
    }

    public final void I1I(int i) {
        if (i > 0 && this.f21539IL1Iii == 0) {
            this.f21539IL1Iii = i;
            if (m472lLi1LL()) {
                this.f21540ILil.I1I();
            }
        } else if (i == 0 && this.f21539IL1Iii != 0) {
            this.f21540ILil.ILil();
        }
        this.f21539IL1Iii = i;
    }

    public final void ILil() {
        this.f21540ILil.ILil();
    }

    public final void Ilil(zzagl zzaglVar) {
        if (zzaglVar == null) {
            return;
        }
        long jZza = zzaglVar.zza();
        if (jZza <= 0) {
            jZza = b.P;
        }
        long jZzb = zzaglVar.zzb() + (jZza * 1000);
        llL1ii lll1ii = this.f21540ILil;
        lll1ii.f21521ILil = jZzb;
        lll1ii.f21519I1I = -1L;
        if (m472lLi1LL()) {
            this.f21540ILil.I1I();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m472lLi1LL() {
        return this.f21539IL1Iii > 0 && !this.f21538I1I;
    }
}
