package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p078LiLlI.I1I;
import p078LiLlI.IL;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class CompletableAndThenPublisher<R> extends Flowable<R> {
    final ILil other;
    final CompletableSource source;

    public static final class AndThenPublisherSubscriber<R> extends AtomicReference<IL> implements FlowableSubscriber<R>, CompletableObserver, IL {
        private static final long serialVersionUID = -8948264376121066672L;
        final I1I downstream;
        ILil other;
        final AtomicLong requested = new AtomicLong();
        Disposable upstream;

        @Override // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // p078LiLlI.IL
        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onComplete() {
            ILil iLil = this.other;
            if (iLil == null) {
                this.downstream.onComplete();
            } else {
                this.other = null;
                iLil.subscribe(this);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // p078LiLlI.IL
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.requested, j);
        }

        public AndThenPublisherSubscriber(I1I i1i, ILil iLil) {
            this.downstream = i1i;
            this.other = iLil;
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onSubscribe(IL il2) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, il2);
        }
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        this.source.subscribe(new AndThenPublisherSubscriber(i1i, this.other));
    }

    public CompletableAndThenPublisher(CompletableSource completableSource, ILil iLil) {
        this.source = completableSource;
        this.other = iLil;
    }
}
