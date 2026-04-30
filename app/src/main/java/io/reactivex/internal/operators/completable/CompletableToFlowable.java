package io.reactivex.internal.operators.completable;

import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.internal.observers.SubscriberCompletableObserver;
import p078LiLlI.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class CompletableToFlowable<T> extends Flowable<T> {
    final CompletableSource source;

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        this.source.subscribe(new SubscriberCompletableObserver(i1i));
    }

    public CompletableToFlowable(CompletableSource completableSource) {
        this.source = completableSource;
    }
}
