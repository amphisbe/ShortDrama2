package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class FlowableFlatMapPublisher<T, U> extends Flowable<U> {
    final int bufferSize;
    final boolean delayErrors;
    final Function<? super T, ? extends ILil> mapper;
    final int maxConcurrency;
    final ILil source;

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe(this.source, i1i, this.mapper)) {
            return;
        }
        this.source.subscribe(FlowableFlatMap.subscribe(i1i, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
    }

    public FlowableFlatMapPublisher(ILil iLil, Function<? super T, ? extends ILil> function, boolean z, int i, int i2) {
        this.source = iLil;
        this.mapper = function;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
    }
}
