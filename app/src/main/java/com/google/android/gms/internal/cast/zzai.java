package com.google.android.gms.internal.cast;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.CastMediaControlIntent;
import com.google.android.gms.cast.framework.CastOptions;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.Session;
import com.google.android.gms.cast.framework.SessionProvider;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzai extends SessionProvider {
    private final CastOptions zza;
    private final zzbf zzb;

    @Override // com.google.android.gms.cast.framework.SessionProvider
    public final Session createSession(@Nullable String str) {
        return new CastSession(getContext(), getCategory(), str, this.zza, this.zzb, new com.google.android.gms.cast.framework.media.internal.zzv(getContext(), this.zza, this.zzb));
    }

    @Override // com.google.android.gms.cast.framework.SessionProvider
    public final boolean isSessionRecoverable() {
        return this.zza.getResumeSavedSession();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzai(Context context, CastOptions castOptions, zzbf zzbfVar) {
        String strCategoryForCast;
        if (castOptions.getSupportedNamespaces().isEmpty()) {
            strCategoryForCast = CastMediaControlIntent.categoryForCast(castOptions.getReceiverApplicationId());
        } else {
            strCategoryForCast = CastMediaControlIntent.categoryForCast(castOptions.getReceiverApplicationId(), castOptions.getSupportedNamespaces());
        }
        super(context, strCategoryForCast);
        this.zza = castOptions;
        this.zzb = zzbfVar;
    }
}
