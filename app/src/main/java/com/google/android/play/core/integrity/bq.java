package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import p019IlILil.L11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class bq extends bn {
    final /* synthetic */ bs c;
    private final L11 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq(bs bsVar, TaskCompletionSource taskCompletionSource) {
        super(bsVar, taskCompletionSource);
        Objects.requireNonNull(bsVar);
        this.c = bsVar;
        this.d = new L11("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.bn, p019IlILil.llI
    public final void e(Bundle bundle) throws RemoteException {
        super.e(bundle);
        this.d.m994IL("onWarmUpExpressIntegrityToken", new Object[0]);
        ApiException apiExceptionA = this.c.f.a(bundle);
        if (apiExceptionA != null) {
            this.a.trySetException(apiExceptionA);
        } else {
            this.a.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
