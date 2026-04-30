package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import p019IlILil.InterfaceC1200LLlI1;
import p019IlILil.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class bm extends br {
    final /* synthetic */ Bundle a;
    final /* synthetic */ Activity b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ int d;
    final /* synthetic */ bs e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm(bs bsVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i) {
        super(bsVar, taskCompletionSource);
        this.a = bundle;
        this.b = activity;
        this.c = taskCompletionSource2;
        this.d = i;
        Objects.requireNonNull(bsVar);
        this.e = bsVar;
    }

    @Override // p019IlILil.LlIl
    public final void b() {
        bs bsVar = this.e;
        if (bs.m(bsVar)) {
            super.a(new StandardIntegrityException(-2, false, null));
            return;
        }
        try {
            iILLL1 iilll1 = bsVar.a;
            ((InterfaceC1200LLlI1) iilll1.Ilil()).IL1Iii(this.a, bsVar.e.a(this.b, this.c, iilll1));
        } catch (RemoteException e) {
            this.e.b.I1I(e, "requestAndShowDialog(%s)", Integer.valueOf(this.d));
            this.c.trySetException(new StandardIntegrityException(-100, false, e));
        }
    }
}
