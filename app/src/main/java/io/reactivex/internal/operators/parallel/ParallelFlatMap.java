package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.parallel.ParallelFlowable;
import p078LiLlI.I1I;
import p078LiLlI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ParallelFlatMap<T, R> extends ParallelFlowable<R> {
    final boolean delayError;
    final Function<? super T, ? extends ILil> mapper;
    final int maxConcurrency;
    final int prefetch;
    final ParallelFlowable<T> source;

    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        return this.source.parallelism();
    }

    public ParallelFlatMap(ParallelFlowable<T> parallelFlowable, Function<? super T, ? extends ILil> function, boolean z, int i, int i2) {
        this.source = parallelFlowable;
        this.mapper = function;
        this.delayError = z;
        this.maxConcurrency = i;
        this.prefetch = i2;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(I1I[] i1iArr) {
        if (!validate(i1iArr)) {
            return;
        }
        int length = i1iArr.length;
        I1I[] i1iArr2 = new I1I[length];
        for (int i = 0; i < length; i++) {
            i1iArr2[i] = FlowableFlatMap.subscribe(i1iArr[i], this.mapper, this.delayError, this.maxConcurrency, this.prefetch);
        }
        this.source.subscribe(i1iArr2);
    }
}
