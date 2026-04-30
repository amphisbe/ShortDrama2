package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class FlowableFromPublisher<T> extends Flowable<T> {
    final ILil publisher;

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        this.publisher.subscribe(i1i);
    }

    public FlowableFromPublisher(ILil iLil) {
        this.publisher = iLil;
    }
}
