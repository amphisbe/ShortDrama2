package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class FlowableDefer<T> extends Flowable<T> {
    final Callable<? extends ILil> supplier;

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        try {
            ((ILil) ObjectHelper.requireNonNull(this.supplier.call(), "The publisher supplied is null")).subscribe(i1i);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptySubscription.error(th, i1i);
        }
    }

    public FlowableDefer(Callable<? extends ILil> callable) {
        this.supplier = callable;
    }
}
