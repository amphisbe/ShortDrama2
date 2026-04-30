package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class FlowableConcatMapPublisher<T, R> extends Flowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends ILil> mapper;
    final int prefetch;
    final ILil source;

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe(this.source, i1i, this.mapper)) {
            return;
        }
        this.source.subscribe(FlowableConcatMap.subscribe(i1i, this.mapper, this.prefetch, this.errorMode));
    }

    public FlowableConcatMapPublisher(ILil iLil, Function<? super T, ? extends ILil> function, int i, ErrorMode errorMode) {
        this.source = iLil;
        this.mapper = function;
        this.prefetch = i;
        this.errorMode = errorMode;
    }
}
