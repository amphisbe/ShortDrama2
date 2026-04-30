package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.operators.flowable.FlowableTake;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class FlowableTakePublisher<T> extends Flowable<T> {
    final long limit;
    final ILil source;

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        this.source.subscribe(new FlowableTake.TakeSubscriber(i1i, this.limit));
    }

    public FlowableTakePublisher(ILil iLil, long j) {
        this.source = iLil;
        this.limit = j;
    }
}
