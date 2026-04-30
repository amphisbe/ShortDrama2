package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p078LiLlI.I1I;
import p078LiLlI.IL;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class FlowableSubscribeOn<T> extends AbstractFlowableWithUpstream<T, T> {
    final boolean nonScheduledRequests;
    final Scheduler scheduler;

    public static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements FlowableSubscriber<T>, IL, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final I1I downstream;
        final boolean nonScheduledRequests;
        ILil source;
        final Scheduler.Worker worker;
        final AtomicReference<IL> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        public static final class Request implements Runnable {
            final long n;
            final IL upstream;

            @Override // java.lang.Runnable
            public void run() {
                this.upstream.request(this.n);
            }

            public Request(IL il2, long j) {
                this.upstream = il2;
                this.n = j;
            }
        }

        @Override // p078LiLlI.IL
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onSubscribe(IL il2) {
            if (SubscriptionHelper.setOnce(this.upstream, il2)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, il2);
                }
            }
        }

        public void requestUpstream(long j, IL il2) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                il2.request(j);
            } else {
                this.worker.schedule(new Request(il2, j));
            }
        }

        public SubscribeOnSubscriber(I1I i1i, Scheduler.Worker worker, ILil iLil, boolean z) {
            this.downstream = i1i;
            this.worker = worker;
            this.source = iLil;
            this.nonScheduledRequests = !z;
        }

        @Override // p078LiLlI.IL
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                IL il2 = this.upstream.get();
                if (il2 != null) {
                    requestUpstream(j, il2);
                    return;
                }
                BackpressureHelper.add(this.requested, j);
                IL il3 = this.upstream.get();
                if (il3 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, il3);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            ILil iLil = this.source;
            this.source = null;
            iLil.subscribe(this);
        }
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        Scheduler.Worker workerCreateWorker = this.scheduler.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(i1i, workerCreateWorker, this.source, this.nonScheduledRequests);
        i1i.onSubscribe(subscribeOnSubscriber);
        workerCreateWorker.schedule(subscribeOnSubscriber);
    }

    public FlowableSubscribeOn(Flowable<T> flowable, Scheduler scheduler, boolean z) {
        super(flowable);
        this.scheduler = scheduler;
        this.nonScheduledRequests = z;
    }
}
