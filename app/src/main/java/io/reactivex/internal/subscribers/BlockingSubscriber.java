package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class BlockingSubscriber<T> extends AtomicReference<IL> implements FlowableSubscriber<T>, IL {
    public static final Object TERMINATED = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    final Queue<Object> queue;

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public void onError(Throwable th) {
        this.queue.offer(NotificationLite.error(th));
    }

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public void onNext(T t) {
        this.queue.offer(NotificationLite.next(t));
    }

    public BlockingSubscriber(Queue<Object> queue) {
        this.queue = queue;
    }

    @Override // p078LiLlI.IL
    public void cancel() {
        if (SubscriptionHelper.cancel(this)) {
            this.queue.offer(TERMINATED);
        }
    }

    public boolean isCancelled() {
        if (get() == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.FlowableSubscriber, p078LiLlI.I1I
    public void onSubscribe(IL il2) {
        if (SubscriptionHelper.setOnce(this, il2)) {
            this.queue.offer(NotificationLite.subscription(this));
        }
    }

    @Override // p078LiLlI.IL
    public void request(long j) {
        get().request(j);
    }
}
