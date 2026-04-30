package io.reactivex;

import io.reactivex.annotations.NonNull;
import p078LiLlI.I1I;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface FlowableSubscriber<T> extends I1I {
    @Override // p078LiLlI.I1I
    /* synthetic */ void onComplete();

    @Override // p078LiLlI.I1I
    /* synthetic */ void onError(Throwable th);

    @Override // p078LiLlI.I1I
    /* synthetic */ void onNext(Object obj);

    @Override // p078LiLlI.I1I
    void onSubscribe(@NonNull IL il2);
}
