package com.google.android.gms.internal.p084authapi;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface zbi extends IInterface {
    void zbb(Status status, AuthorizationResult authorizationResult) throws RemoteException;
}
