package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Objects;
import p019IlILil.L11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class bp extends bn {
    final /* synthetic */ bs c;
    private final L11 d;
    private final long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp(bs bsVar, TaskCompletionSource taskCompletionSource, long j) {
        super(bsVar, taskCompletionSource);
        Objects.requireNonNull(bsVar);
        this.c = bsVar;
        this.d = new L11("OnRequestIntegrityTokenCallback");
        this.e = j;
    }

    @Override // com.google.android.play.core.integrity.bn, p019IlILil.llI
    public final void c(Bundle bundle) throws RemoteException {
        super.c(bundle);
        this.d.m994IL("onRequestExpressIntegrityToken", new Object[0]);
        bs bsVar = this.c;
        ApiException apiExceptionA = bsVar.f.a(bundle);
        if (apiExceptionA != null) {
            this.a.trySetException(apiExceptionA);
            return;
        }
        long j = bundle.getLong("request.token.sid");
        bo boVar = new bo(this, bsVar.c, j);
        TaskCompletionSource taskCompletionSource = this.a;
        b bVar = new b();
        bVar.c(bundle.getString(BidResponsed.KEY_TOKEN));
        bVar.a(boVar);
        bVar.b(j);
        taskCompletionSource.trySetResult(bVar.d());
    }
}
