package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import p019IlILil.AbstractBinderC0020;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
class bn extends AbstractBinderC0020 {
    final TaskCompletionSource a;
    final /* synthetic */ bs b;

    @Override // p019IlILil.llI
    public final void b(Bundle bundle) throws RemoteException {
        this.b.a.m1010lL(this.a);
    }

    @Override // p019IlILil.llI
    public void c(Bundle bundle) throws RemoteException {
        this.b.a.m1010lL(this.a);
    }

    @Override // p019IlILil.llI
    public final void d(Bundle bundle) throws RemoteException {
        this.b.a.m1010lL(this.a);
    }

    @Override // p019IlILil.llI
    public void e(Bundle bundle) throws RemoteException {
        this.b.a.m1010lL(this.a);
    }

    public bn(bs bsVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(bsVar);
        this.b = bsVar;
        this.a = taskCompletionSource;
    }
}
