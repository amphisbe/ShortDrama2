package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface zzbe extends IInterface {
    long zzb() throws RemoteException;

    IObjectWrapper zzc() throws RemoteException;

    void zzd(boolean z) throws RemoteException;

    void zze(@Nullable Bundle bundle) throws RemoteException;

    void zzf(@Nullable Bundle bundle) throws RemoteException;

    void zzg(@Nullable Bundle bundle) throws RemoteException;

    void zzh(@Nullable Bundle bundle) throws RemoteException;

    void zzi(@Nullable Bundle bundle) throws RemoteException;
}
