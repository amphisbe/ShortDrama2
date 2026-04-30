package com.google.android.gms.cast.framework;

import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzbj extends zzaz {
    private final SessionManagerListener zza;
    private final Class zzb;

    @Override // com.google.android.gms.cast.framework.zzba
    public final IObjectWrapper zzb() {
        return ObjectWrapper.wrap(this.zza);
    }

    public zzbj(SessionManagerListener sessionManagerListener, Class cls) {
        this.zza = sessionManagerListener;
        this.zzb = cls;
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzc(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionEnded((Session) this.zzb.cast(session), i);
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzd(IObjectWrapper iObjectWrapper) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionEnding((Session) this.zzb.cast(session));
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zze(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionResumeFailed((Session) this.zzb.cast(session), i);
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzf(IObjectWrapper iObjectWrapper, boolean z) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionResumed((Session) this.zzb.cast(session), z);
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzg(IObjectWrapper iObjectWrapper, String str) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionResuming((Session) this.zzb.cast(session), str);
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzh(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionStartFailed((Session) this.zzb.cast(session), i);
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzi(IObjectWrapper iObjectWrapper, String str) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionStarted((Session) this.zzb.cast(session), str);
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionStarting((Session) this.zzb.cast(session));
        }
    }

    @Override // com.google.android.gms.cast.framework.zzba
    public final void zzk(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        SessionManagerListener sessionManagerListener;
        Session session = (Session) ObjectWrapper.unwrap(iObjectWrapper);
        if (this.zzb.isInstance(session) && (sessionManagerListener = this.zza) != null) {
            sessionManagerListener.onSessionSuspended((Session) this.zzb.cast(session), i);
        }
    }
}
