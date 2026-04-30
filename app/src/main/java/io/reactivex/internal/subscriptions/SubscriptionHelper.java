package io.reactivex.internal.subscriptions;

import androidx.lifecycle.L11I;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p078LiLlI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum SubscriptionHelper implements IL {
    CANCELLED;

    public static boolean setOnce(AtomicReference<IL> atomicReference, IL il2) {
        ObjectHelper.requireNonNull(il2, "s is null");
        if (L11I.IL1Iii(atomicReference, null, il2)) {
            return true;
        }
        il2.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(IL il2, IL il3) {
        if (il3 == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if (il2 == null) {
            return true;
        }
        il3.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // p078LiLlI.IL
    public void cancel() {
    }

    @Override // p078LiLlI.IL
    public void request(long j) {
    }

    public static boolean cancel(AtomicReference<IL> atomicReference) {
        IL andSet;
        IL il2 = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (il2 == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void reportMoreProduced(long j) {
        RxJavaPlugins.onError(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Subscription already set!"));
    }

    public static void deferredRequest(AtomicReference<IL> atomicReference, AtomicLong atomicLong, long j) {
        IL il2 = atomicReference.get();
        if (il2 != null) {
            il2.request(j);
            return;
        }
        if (validate(j)) {
            BackpressureHelper.add(atomicLong, j);
            IL il3 = atomicReference.get();
            if (il3 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    il3.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<IL> atomicReference, AtomicLong atomicLong, IL il2) {
        if (setOnce(atomicReference, il2)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                il2.request(andSet);
                return true;
            }
            return true;
        }
        return false;
    }

    public static boolean replace(AtomicReference<IL> atomicReference, IL il2) {
        IL il3;
        do {
            il3 = atomicReference.get();
            if (il3 == CANCELLED) {
                if (il2 != null) {
                    il2.cancel();
                    return false;
                }
                return false;
            }
        } while (!L11I.IL1Iii(atomicReference, il3, il2));
        return true;
    }

    public static boolean set(AtomicReference<IL> atomicReference, IL il2) {
        IL il3;
        do {
            il3 = atomicReference.get();
            if (il3 == CANCELLED) {
                if (il2 != null) {
                    il2.cancel();
                    return false;
                }
                return false;
            }
        } while (!L11I.IL1Iii(atomicReference, il3, il2));
        if (il3 != null) {
            il3.cancel();
            return true;
        }
        return true;
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.onError(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static boolean setOnce(AtomicReference<IL> atomicReference, IL il2, long j) {
        if (!setOnce(atomicReference, il2)) {
            return false;
        }
        il2.request(j);
        return true;
    }
}
