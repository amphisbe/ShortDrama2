package LLlIiil;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p086firebaseauthapi.zzagl;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import p017IiLi.LIl;

/* JADX INFO: renamed from: LLlIiil.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class L1l implements p017IiLi.I11li1, LIl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f22848IL1Iii;

    public L1l(FirebaseAuth firebaseAuth) {
        this.f22848IL1Iii = firebaseAuth;
    }

    @Override // p017IiLi.LIl
    public final void IL1Iii(zzagl zzaglVar, FirebaseUser firebaseUser) {
        this.f22848IL1Iii.m6461L111(firebaseUser, zzaglVar, true, true);
    }

    @Override // p017IiLi.I11li1
    public final void zza(Status status) {
        int statusCode = status.getStatusCode();
        if (statusCode != 17011 && statusCode != 17021 && statusCode != 17005) {
            return;
        }
        this.f22848IL1Iii.m6468lIiI();
    }
}
