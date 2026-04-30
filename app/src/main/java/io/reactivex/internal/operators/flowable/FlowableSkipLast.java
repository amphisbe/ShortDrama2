package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import p078LiLlI.I1I;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class FlowableSkipLast<T> extends AbstractFlowableWithUpstream<T, T> {
    final int skip;

    public static final class SkipLastSubscriber<T> extends ArrayDeque<T> implements FlowableSubscriber<T>, IL {
        private static final long serialVersionUID = -3807491841935125653L;
        final I1I downstream;
        final int skip;
        IL upstream;

        @Override // p078LiLlI.IL
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onNext(T t) {
            if (this.skip == size()) {
                this.downstream.onNext(poll());
            } else {
                this.upstream.request(1L);
            }
            offer(t);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onSubscribe(IL il2) {
            if (SubscriptionHelper.validate(this.upstream, il2)) {
                this.upstream = il2;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // p078LiLlI.IL
        public void request(long j) {
            this.upstream.request(j);
        }

        public SkipLastSubscriber(I1I i1i, int i) {
            super(i);
            this.downstream = i1i;
            this.skip = i;
        }
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        this.source.subscribe((FlowableSubscriber) new SkipLastSubscriber(i1i, this.skip));
    }

    public FlowableSkipLast(Flowable<T> flowable, int i) {
        super(flowable);
        this.skip = i;
    }
}
