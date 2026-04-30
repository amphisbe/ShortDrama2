package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p078LiLlI.I1I;
import p078LiLlI.IL;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class FlowableDelaySubscriptionOther<T, U> extends Flowable<T> {
    final ILil main;
    final ILil other;

    public static final class MainSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, IL {
        private static final long serialVersionUID = 2259811067697317255L;
        final I1I downstream;
        final ILil main;
        final MainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        final AtomicReference<IL> upstream = new AtomicReference<>();

        public final class OtherSubscriber extends AtomicReference<IL> implements FlowableSubscriber<Object> {
            private static final long serialVersionUID = -3892798459447644106L;

            public OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
            public void onComplete() {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.next();
                }
            }

            @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
            public void onError(Throwable th) {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.downstream.onError(th);
                } else {
                    RxJavaPlugins.onError(th);
                }
            }

            @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
            public void onNext(Object obj) {
                IL il2 = get();
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (il2 != subscriptionHelper) {
                    lazySet(subscriptionHelper);
                    il2.cancel();
                    MainSubscriber.this.next();
                }
            }

            @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
            public void onSubscribe(IL il2) {
                if (SubscriptionHelper.setOnce(this, il2)) {
                    il2.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // p078LiLlI.IL
        public void cancel() {
            SubscriptionHelper.cancel(this.other);
            SubscriptionHelper.cancel(this.upstream);
        }

        public void next() {
            this.main.subscribe(this);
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
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onSubscribe(IL il2) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this, il2);
        }

        public MainSubscriber(I1I i1i, ILil iLil) {
            this.downstream = i1i;
            this.main = iLil;
        }

        @Override // p078LiLlI.IL
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                SubscriptionHelper.deferredRequest(this.upstream, this, j);
            }
        }
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        MainSubscriber mainSubscriber = new MainSubscriber(i1i, this.main);
        i1i.onSubscribe(mainSubscriber);
        this.other.subscribe(mainSubscriber.other);
    }

    public FlowableDelaySubscriptionOther(ILil iLil, ILil iLil2) {
        this.main = iLil;
        this.other = iLil2;
    }
}
