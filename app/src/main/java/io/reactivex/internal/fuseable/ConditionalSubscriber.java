package io.reactivex.internal.fuseable;

import io.reactivex.FlowableSubscriber;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface ConditionalSubscriber<T> extends FlowableSubscriber<T> {
    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    /* synthetic */ void onNext(Object obj);

    boolean tryOnNext(T t);
}
