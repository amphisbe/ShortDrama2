package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class DefaultSubscriber<T> implements FlowableSubscriber<T> {
    IL upstream;

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public abstract /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public abstract /* synthetic */ void onNext(Object obj);

    public final void cancel() {
        IL il2 = this.upstream;
        this.upstream = SubscriptionHelper.CANCELLED;
        il2.cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public final void onSubscribe(IL il2) {
        if (EndConsumerHelper.validate(this.upstream, il2, getClass())) {
            this.upstream = il2;
            onStart();
        }
    }

    public final void request(long j) {
        IL il2 = this.upstream;
        if (il2 != null) {
            il2.request(j);
        }
    }

    public void onStart() {
        request(Long.MAX_VALUE);
    }
}
