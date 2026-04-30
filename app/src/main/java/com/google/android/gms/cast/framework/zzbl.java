package com.google.android.gms.cast.framework;

import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzbl extends zzbb {
    final /* synthetic */ SessionProvider zza;

    @Override // com.google.android.gms.cast.framework.zzbc
    public final String zzc() {
        return this.zza.getCategory();
    }

    public /* synthetic */ zzbl(SessionProvider sessionProvider, zzbk zzbkVar) {
        this.zza = sessionProvider;
    }

    @Override // com.google.android.gms.cast.framework.zzbc
    @Nullable
    public final IObjectWrapper zzb(@Nullable String str) {
        Session sessionCreateSession = this.zza.createSession(str);
        if (sessionCreateSession == null) {
            return null;
        }
        return sessionCreateSession.zzn();
    }

    @Override // com.google.android.gms.cast.framework.zzbc
    public final boolean zzd() {
        return this.zza.isSessionRecoverable();
    }
}
