package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface zzam extends IInterface {
    void zze(boolean z, int i) throws RemoteException;

    void zzf(ApplicationMetadata applicationMetadata, @Nullable String str, String str2, boolean z) throws RemoteException;

    void zzg(int i) throws RemoteException;

    void zzh(@Nullable Bundle bundle) throws RemoteException;

    void zzi(ConnectionResult connectionResult) throws RemoteException;

    void zzj(int i) throws RemoteException;
}
