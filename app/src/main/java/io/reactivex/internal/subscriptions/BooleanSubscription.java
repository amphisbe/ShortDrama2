package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicBoolean;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class BooleanSubscription extends AtomicBoolean implements IL {
    private static final long serialVersionUID = -8127758972444290902L;

    @Override // p078LiLlI.IL
    public void cancel() {
        lazySet(true);
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "BooleanSubscription(cancelled=" + get() + ")";
    }

    public boolean isCancelled() {
        return get();
    }

    @Override // p078LiLlI.IL
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }
}
