package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<IL> implements Disposable {
    private static final long serialVersionUID = 2746389416410565408L;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        IL andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                IL il2 = get(i);
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (il2 != subscriptionHelper && (andSet = getAndSet(i, subscriptionHelper)) != subscriptionHelper && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }

    public ArrayCompositeSubscription(int i) {
        super(i);
    }

    public IL replaceResource(int i, IL il2) {
        IL il3;
        do {
            il3 = get(i);
            if (il3 == SubscriptionHelper.CANCELLED) {
                if (il2 != null) {
                    il2.cancel();
                    return null;
                }
                return null;
            }
        } while (!compareAndSet(i, il3, il2));
        return il3;
    }

    public boolean setResource(int i, IL il2) {
        IL il3;
        do {
            il3 = get(i);
            if (il3 == SubscriptionHelper.CANCELLED) {
                if (il2 != null) {
                    il2.cancel();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(i, il3, il2));
        if (il3 != null) {
            il3.cancel();
            return true;
        }
        return true;
    }
}
