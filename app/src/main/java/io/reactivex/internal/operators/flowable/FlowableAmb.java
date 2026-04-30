package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p078LiLlI.I1I;
import p078LiLlI.IL;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class FlowableAmb<T> extends Flowable<T> {
    final ILil[] sources;
    final Iterable<? extends ILil> sourcesIterable;

    public static final class AmbCoordinator<T> implements IL {
        final I1I downstream;
        final AmbInnerSubscriber<T>[] subscribers;
        final AtomicInteger winner = new AtomicInteger();

        @Override // p078LiLlI.IL
        public void cancel() {
            if (this.winner.get() != -1) {
                this.winner.lazySet(-1);
                for (AmbInnerSubscriber<T> ambInnerSubscriber : this.subscribers) {
                    ambInnerSubscriber.cancel();
                }
            }
        }

        public void subscribe(ILil[] iLilArr) {
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.subscribers;
            int length = ambInnerSubscriberArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                ambInnerSubscriberArr[i] = new AmbInnerSubscriber<>(this, i2, this.downstream);
                i = i2;
            }
            this.winner.lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && this.winner.get() == 0; i3++) {
                iLilArr[i3].subscribe(ambInnerSubscriberArr[i3]);
            }
        }

        public boolean win(int i) {
            int i2 = 0;
            if (this.winner.get() != 0 || !this.winner.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.subscribers;
            int length = ambInnerSubscriberArr.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                if (i3 != i) {
                    ambInnerSubscriberArr[i2].cancel();
                }
                i2 = i3;
            }
            return true;
        }

        public AmbCoordinator(I1I i1i, int i) {
            this.downstream = i1i;
            this.subscribers = new AmbInnerSubscriber[i];
        }

        @Override // p078LiLlI.IL
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                int i = this.winner.get();
                if (i > 0) {
                    this.subscribers[i - 1].request(j);
                    return;
                }
                if (i == 0) {
                    for (AmbInnerSubscriber<T> ambInnerSubscriber : this.subscribers) {
                        ambInnerSubscriber.request(j);
                    }
                }
            }
        }
    }

    public static final class AmbInnerSubscriber<T> extends AtomicReference<IL> implements FlowableSubscriber<T>, IL {
        private static final long serialVersionUID = -1185974347409665484L;
        final I1I downstream;
        final int index;
        final AtomicLong missedRequested = new AtomicLong();
        final AmbCoordinator<T> parent;
        boolean won;

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            } else if (!this.parent.win(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onError(Throwable th) {
            if (this.won) {
                this.downstream.onError(th);
            } else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onError(th);
            } else {
                get().cancel();
                RxJavaPlugins.onError(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onNext(T t) {
            if (this.won) {
                this.downstream.onNext(t);
            } else if (!this.parent.win(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onNext(t);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onSubscribe(IL il2) {
            SubscriptionHelper.deferredSetOnce(this, this.missedRequested, il2);
        }

        @Override // p078LiLlI.IL
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.missedRequested, j);
        }

        public AmbInnerSubscriber(AmbCoordinator<T> ambCoordinator, int i, I1I i1i) {
            this.parent = ambCoordinator;
            this.index = i;
            this.downstream = i1i;
        }

        @Override // p078LiLlI.IL
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        int length;
        ILil[] iLilArr = this.sources;
        if (iLilArr == null) {
            iLilArr = new ILil[8];
            try {
                length = 0;
                for (ILil iLil : this.sourcesIterable) {
                    if (iLil == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), i1i);
                        return;
                    }
                    if (length == iLilArr.length) {
                        ILil[] iLilArr2 = new ILil[(length >> 2) + length];
                        System.arraycopy(iLilArr, 0, iLilArr2, 0, length);
                        iLilArr = iLilArr2;
                    }
                    int i = length + 1;
                    iLilArr[length] = iLil;
                    length = i;
                }
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                EmptySubscription.error(th, i1i);
                return;
            }
        } else {
            length = iLilArr.length;
        }
        if (length == 0) {
            EmptySubscription.complete(i1i);
        } else if (length == 1) {
            iLilArr[0].subscribe(i1i);
        } else {
            new AmbCoordinator(i1i, length).subscribe(iLilArr);
        }
    }

    public FlowableAmb(ILil[] iLilArr, Iterable<? extends ILil> iterable) {
        this.sources = iLilArr;
        this.sourcesIterable = iterable;
    }
}
