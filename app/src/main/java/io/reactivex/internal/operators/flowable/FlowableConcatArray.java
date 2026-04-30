package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p078LiLlI.I1I;
import p078LiLlI.IL;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class FlowableConcatArray<T> extends Flowable<T> {
    final boolean delayError;
    final ILil[] sources;

    public static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {
        private static final long serialVersionUID = -8158322871608889516L;
        final boolean delayError;
        final I1I downstream;
        List<Throwable> errors;
        int index;
        long produced;
        final ILil[] sources;
        final AtomicInteger wip;

        public ConcatArraySubscriber(ILil[] iLilArr, boolean z, I1I i1i) {
            super(false);
            this.downstream = i1i;
            this.sources = iLilArr;
            this.delayError = z;
            this.wip = new AtomicInteger();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onComplete() {
            if (this.wip.getAndIncrement() == 0) {
                ILil[] iLilArr = this.sources;
                int length = iLilArr.length;
                int i = this.index;
                while (i != length) {
                    ILil iLil = iLilArr[i];
                    if (iLil == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (!this.delayError) {
                            this.downstream.onError(nullPointerException);
                            return;
                        }
                        List arrayList = this.errors;
                        if (arrayList == null) {
                            arrayList = new ArrayList((length - i) + 1);
                            this.errors = arrayList;
                        }
                        arrayList.add(nullPointerException);
                        i++;
                    } else {
                        long j = this.produced;
                        if (j != 0) {
                            this.produced = 0L;
                            produced(j);
                        }
                        iLil.subscribe(this);
                        i++;
                        this.index = i;
                        if (this.wip.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list = this.errors;
                if (list == null) {
                    this.downstream.onComplete();
                } else if (list.size() == 1) {
                    this.downstream.onError(list.get(0));
                } else {
                    this.downstream.onError(new CompositeException(list));
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onError(Throwable th) {
            if (!this.delayError) {
                this.downstream.onError(th);
                return;
            }
            List arrayList = this.errors;
            if (arrayList == null) {
                arrayList = new ArrayList((this.sources.length - this.index) + 1);
                this.errors = arrayList;
            }
            arrayList.add(th);
            onComplete();
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onNext(T t) {
            this.produced++;
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
        public void onSubscribe(IL il2) {
            setSubscription(il2);
        }
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(I1I i1i) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.sources, this.delayError, i1i);
        i1i.onSubscribe(concatArraySubscriber);
        concatArraySubscriber.onComplete();
    }

    public FlowableConcatArray(ILil[] iLilArr, boolean z) {
        this.sources = iLilArr;
        this.delayError = z;
    }
}
