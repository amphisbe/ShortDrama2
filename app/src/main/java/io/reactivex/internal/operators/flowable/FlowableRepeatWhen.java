package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p078LiLlI.I1I;
import p078LiLlI.IL;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class FlowableRepeatWhen<T> extends AbstractFlowableWithUpstream<T, T> {
    final Function<? super Flowable<Object>, ? extends ILil> handler;

    public static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object> {
        private static final long serialVersionUID = -2680129890138081029L;

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen.WhenSourceSubscriber, io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onComplete() {
            again(0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen.WhenSourceSubscriber, io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onError(Throwable th) {
            this.receiver.cancel();
            this.downstream.onError(th);
        }

        public RepeatWhenSubscriber(I1I i1i, FlowableProcessor<Object> flowableProcessor, IL il2) {
            super(i1i, flowableProcessor, il2);
        }
    }

    public static final class WhenReceiver<T, U> extends AtomicInteger implements FlowableSubscriber<Object>, IL {
        private static final long serialVersionUID = 2827772011130406689L;
        final ILil source;
        WhenSourceSubscriber<T, U> subscriber;
        final AtomicReference<IL> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        @Override // p078LiLlI.IL
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onComplete() {
            this.subscriber.cancel();
            this.subscriber.downstream.onComplete();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onError(Throwable th) {
            this.subscriber.cancel();
            this.subscriber.downstream.onError(th);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onSubscribe(IL il2) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, il2);
        }

        @Override // p078LiLlI.IL
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
        }

        public WhenReceiver(ILil iLil) {
            this.source = iLil;
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.upstream.get() != SubscriptionHelper.CANCELLED) {
                    this.source.subscribe(this.subscriber);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    public static abstract class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -5604623027276966720L;
        protected final I1I downstream;
        protected final FlowableProcessor<U> processor;
        private long produced;
        protected final IL receiver;

        public WhenSourceSubscriber(I1I i1i, FlowableProcessor<U> flowableProcessor, IL il2) {
            super(false);
            this.downstream = i1i;
            this.processor = flowableProcessor;
            this.receiver = il2;
        }

        public abstract /* synthetic */ void onComplete();

        public abstract /* synthetic */ void onError(Throwable th);

        public final void again(U u) {
            setSubscription(EmptySubscription.INSTANCE);
            long j = this.produced;
            if (j != 0) {
                this.produced = 0L;
                produced(j);
            }
            this.receiver.request(1L);
            this.processor.onNext(u);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public final void onNext(T t) {
            this.produced++;
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, p078LiLlI.IL
        public final void cancel() {
            super.cancel();
            this.receiver.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public final void onSubscribe(IL il2) {
            setSubscription(il2);
        }
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(i1i);
        FlowableProcessor<T> serialized = UnicastProcessor.create(8).toSerialized();
        try {
            ILil iLil = (ILil) ObjectHelper.requireNonNull(this.handler.apply(serialized), "handler returned a null Publisher");
            WhenReceiver whenReceiver = new WhenReceiver(this.source);
            RepeatWhenSubscriber repeatWhenSubscriber = new RepeatWhenSubscriber(serializedSubscriber, serialized, whenReceiver);
            whenReceiver.subscriber = repeatWhenSubscriber;
            i1i.onSubscribe(repeatWhenSubscriber);
            iLil.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptySubscription.error(th, i1i);
        }
    }

    public FlowableRepeatWhen(Flowable<T> flowable, Function<? super Flowable<Object>, ? extends ILil> function) {
        super(flowable);
        this.handler = function;
    }
}
