package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Objects;
import p019IlILil.IIi;
import p019IlILil.L11;
import p019IlILil.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class aq extends IIi {
    final /* synthetic */ ar a;
    private final L11 b;
    private final TaskCompletionSource c;

    @Override // p019IlILil.LIll
    public final void b(Bundle bundle) {
        ar arVar = this.a;
        iILLL1 iilll1 = arVar.a;
        TaskCompletionSource taskCompletionSource = this.c;
        iilll1.m1010lL(taskCompletionSource);
        this.b.m994IL("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionA = arVar.f.a(bundle);
        if (apiExceptionA != null) {
            taskCompletionSource.trySetException(apiExceptionA);
            return;
        }
        String string = bundle.getString(BidResponsed.KEY_TOKEN);
        if (string == null) {
            taskCompletionSource.trySetException(new IntegrityServiceException(-100, false, null));
            return;
        }
        long j = bundle.getLong("request.token.sid");
        ap apVar = new ap(this, arVar.c, j);
        a aVar = new a();
        aVar.c(string);
        aVar.a(apVar);
        aVar.b(j);
        taskCompletionSource.trySetResult(aVar.d());
    }

    public aq(ar arVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(arVar);
        this.a = arVar;
        this.b = new L11("OnRequestIntegrityTokenCallback");
        this.c = taskCompletionSource;
    }
}
