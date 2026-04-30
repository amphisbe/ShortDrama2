package com.google.android.gms.internal.p086firebaseauthapi;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.PhoneAuthCredential;
import p017IiLi.AbstractC1170Lil;
import p017IiLi.I11li1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@VisibleForTesting
final class zzaea implements zzadf {
    final /* synthetic */ zzady zza;

    private final void zza(zzaeg zzaegVar) {
        this.zza.zzi.execute(new zzaed(this, zzaegVar));
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zzb(String str) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 8, "Unexpected response type " + i);
        zza(new zzadz(this, str));
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zzc(String str) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 7, "Unexpected response type " + i);
        zzady.zza(this.zza);
    }

    public zzaea(zzady zzadyVar) {
        this.zza = zzadyVar;
    }

    private final void zza(Status status, AuthCredential authCredential, @Nullable String str, @Nullable String str2) {
        zzady.zza(this.zza, status);
        zzady zzadyVar = this.zza;
        zzadyVar.zzn = authCredential;
        zzadyVar.zzo = str;
        zzadyVar.zzp = str2;
        I11li1 i11li1 = zzadyVar.zzf;
        if (i11li1 != null) {
            i11li1.zza(status);
        }
        this.zza.zza(status);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zzb() throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 6, "Unexpected response type " + i);
        zzady.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zzc() throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 9, "Unexpected response type " + i);
        zzady.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(String str) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 8, "Unexpected response type " + i);
        this.zza.zzu = true;
        zza(new zzaeb(this, str));
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzafl zzaflVar) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 3, "Unexpected response type " + i);
        zzady zzadyVar = this.zza;
        zzadyVar.zzl = zzaflVar;
        zzady.zza(zzadyVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza() throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 5, "Unexpected response type " + i);
        zzady.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzzi zzziVar) {
        zza(zzziVar.zza(), zzziVar.zzb(), zzziVar.zzc(), zzziVar.zzd());
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzzl zzzlVar) {
        zzady zzadyVar = this.zza;
        zzadyVar.zzq = zzzlVar;
        zzadyVar.zza(AbstractC1170Lil.IL1Iii("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(Status status, PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 2, "Unexpected response type " + i);
        zza(status, phoneAuthCredential, null, null);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(Status status) throws RemoteException {
        String statusMessage = status.getStatusMessage();
        if (statusMessage != null) {
            if (statusMessage.contains("MISSING_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17081);
            } else if (statusMessage.contains("MISSING_MFA_ENROLLMENT_ID")) {
                status = new Status(17082);
            } else if (statusMessage.contains("INVALID_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17083);
            } else if (statusMessage.contains("MFA_ENROLLMENT_NOT_FOUND")) {
                status = new Status(17084);
            } else if (statusMessage.contains("ADMIN_ONLY_OPERATION")) {
                status = new Status(17085);
            } else if (statusMessage.contains("UNVERIFIED_EMAIL")) {
                status = new Status(17086);
            } else if (statusMessage.contains("SECOND_FACTOR_EXISTS")) {
                status = new Status(17087);
            } else if (statusMessage.contains("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                status = new Status(17088);
            } else if (statusMessage.contains("UNSUPPORTED_FIRST_FACTOR")) {
                status = new Status(17089);
            } else if (statusMessage.contains("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                status = new Status(17090);
            }
        }
        zzady zzadyVar = this.zza;
        if (zzadyVar.zza == 8) {
            zzadyVar.zzu = true;
            zza(new zzaee(this, status));
        } else {
            zzady.zza(zzadyVar, status);
            this.zza.zza(status);
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzagh zzaghVar) throws RemoteException {
        zzady zzadyVar = this.zza;
        zzadyVar.zzs = zzaghVar;
        zzady.zza(zzadyVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzagm zzagmVar) throws RemoteException {
        zzady zzadyVar = this.zza;
        zzadyVar.zzr = zzagmVar;
        zzady.zza(zzadyVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzagl zzaglVar, zzage zzageVar) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 2, "Unexpected response type: " + i);
        zzady zzadyVar = this.zza;
        zzadyVar.zzj = zzaglVar;
        zzadyVar.zzk = zzageVar;
        zzady.zza(zzadyVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(@Nullable zzagv zzagvVar) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 4, "Unexpected response type " + i);
        zzady zzadyVar = this.zza;
        zzadyVar.zzm = zzagvVar;
        zzady.zza(zzadyVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzaha zzahaVar) throws RemoteException {
        zzady.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzahh zzahhVar) throws RemoteException {
        zzady zzadyVar = this.zza;
        zzadyVar.zzt = zzahhVar;
        zzady.zza(zzadyVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(zzagl zzaglVar) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 1, "Unexpected response type: " + i);
        zzady zzadyVar = this.zza;
        zzadyVar.zzj = zzaglVar;
        zzady.zza(zzadyVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadf
    public final void zza(PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        int i = this.zza.zza;
        Preconditions.checkState(i == 8, "Unexpected response type " + i);
        this.zza.zzu = true;
        zza(new zzaec(this, phoneAuthCredential));
    }
}
