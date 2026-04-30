package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class FlowableScalarXMap {

    public static final class ScalarXMapFlowable<T, R> extends Flowable<R> {
        final Function<? super T, ? extends ILil> mapper;
        final T value;

        @Override // io.reactivex.Flowable
        public void subscribeActual(I1I i1i) {
            try {
                ILil iLil = (ILil) ObjectHelper.requireNonNull(this.mapper.apply(this.value), "The mapper returned a null Publisher");
                if (!(iLil instanceof Callable)) {
                    iLil.subscribe(i1i);
                    return;
                }
                try {
                    Object objCall = ((Callable) iLil).call();
                    if (objCall == null) {
                        EmptySubscription.complete(i1i);
                    } else {
                        i1i.onSubscribe(new ScalarSubscription(i1i, objCall));
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    EmptySubscription.error(th, i1i);
                }
            } catch (Throwable th2) {
                EmptySubscription.error(th2, i1i);
            }
        }

        public ScalarXMapFlowable(T t, Function<? super T, ? extends ILil> function) {
            this.value = t;
            this.mapper = function;
        }
    }

    public static <T, U> Flowable<U> scalarXMap(T t, Function<? super T, ? extends ILil> function) {
        return RxJavaPlugins.onAssembly(new ScalarXMapFlowable(t, function));
    }

    public static <T, R> boolean tryScalarXMapSubscribe(ILil iLil, I1I i1i, Function<? super T, ? extends ILil> function) {
        if (!(iLil instanceof Callable)) {
            return false;
        }
        try {
            I1.I1I i1i2 = (Object) ((Callable) iLil).call();
            if (i1i2 == null) {
                EmptySubscription.complete(i1i);
                return true;
            }
            try {
                ILil iLil2 = (ILil) ObjectHelper.requireNonNull(function.apply(i1i2), "The mapper returned a null Publisher");
                if (iLil2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) iLil2).call();
                        if (objCall == null) {
                            EmptySubscription.complete(i1i);
                            return true;
                        }
                        i1i.onSubscribe(new ScalarSubscription(i1i, objCall));
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        EmptySubscription.error(th, i1i);
                        return true;
                    }
                } else {
                    iLil2.subscribe(i1i);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                EmptySubscription.error(th2, i1i);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.throwIfFatal(th3);
            EmptySubscription.error(th3, i1i);
            return true;
        }
    }

    private FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }
}
