package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableMap;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class FlowableMapPublisher<T, U> extends Flowable<U> {
    final Function<? super T, ? extends U> mapper;
    final ILil source;

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        this.source.subscribe(new FlowableMap.MapSubscriber(i1i, this.mapper));
    }

    public FlowableMapPublisher(ILil iLil, Function<? super T, ? extends U> function) {
        this.source = iLil;
        this.mapper = function;
    }
}
